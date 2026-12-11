package com.ghost.browser;

import android.app.Notification;
import android.app.NotificationManager;
import android.net.Uri;
import android.webkit.ValueCallback;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* Saves the open page as a ZIP: the HTML plus every CSS, JS, image and font it links to. */
final class PageSaver {
    private static final String JS = "(function(){try{var out=[],seen={};"
            + "function add(raw){if(!raw)return;raw=String(raw).trim();if(!raw||/^(data:|javascript:|#|about:|blob:)/i.test(raw))return;var abs;try{abs=new URL(raw,document.baseURI).href}catch(e){return}"
            + "if(!/^https?:/i.test(abs))return;var k=raw+'|'+abs;if(seen[k])return;seen[k]=1;out.push([raw,abs])}"
            + "document.querySelectorAll('link[href]').forEach(function(e){var r=(e.getAttribute('rel')||'').toLowerCase();if(/stylesheet|icon|preload|prefetch|manifest|apple-touch/.test(r)||e.getAttribute('as'))add(e.getAttribute('href'))});"
            + "document.querySelectorAll('script[src]').forEach(function(e){add(e.getAttribute('src'))});"
            + "document.querySelectorAll('img,source,video,audio,track,embed,input[type=image]').forEach(function(e){add(e.getAttribute('src'));add(e.getAttribute('poster'));var ss=e.getAttribute('srcset');if(ss)ss.split(',').forEach(function(p){add(p.trim().split(/\\s+/)[0])})});"
            + "document.querySelectorAll('[style]').forEach(function(e){var m=(e.getAttribute('style')||'').match(/url\\(([^)]+)\\)/g);if(m)m.forEach(function(u){add(u.replace(/^url\\(\\s*['\"]?/,'').replace(/['\"]?\\s*\\)$/,''))})});"
            + "return JSON.stringify({html:'<!DOCTYPE html>\\n'+document.documentElement.outerHTML,base:document.baseURI,title:document.title,res:out})}catch(e){return ''}})()";

    private static final int MAX_FILES = 400;
    private static final long MAX_FILE = 30L * 1024 * 1024;
    private static final long MAX_TOTAL = 160L * 1024 * 1024;

    private PageSaver() {
    }

    static void start(final MainActivity act) {
        String cur = act.getWeb().getUrl();
        if (cur == null || cur.startsWith(act.homeOrigin) || !cur.startsWith("http")) {
            act.toast("Open a website first");
            return;
        }
        act.toast("Saving page...");
        final String ua = act.getWeb().getSettings().getUserAgentString();
        act.getWeb().evaluateJavascript(JS, new ValueCallback<String>() {
            @Override
            public void onReceiveValue(final String value) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            PageSaver.run(act, value, ua);
                        } catch (Throwable t) {
                            act.toast("Could not save the page: " + (t.getMessage() == null ? "error" : t.getMessage()));
                        }
                    }
                }).start();
            }
        });
    }

    private static final class Res {
        String raw;
        String abs;
        String local;
        byte[] data;
        String mime = "";
    }

    private static String ext(String name) {
        int d = name.lastIndexOf('.');
        return d > 0 && name.length() - d <= 6 ? name.substring(d + 1).toLowerCase(Locale.ROOT) : "";
    }

    /** Local file name inside the ZIP for a URL. */
    private static String localFor(String abs) {
        try {
            Uri u = Uri.parse(abs);
            String host = u.getHost() == null ? "site" : u.getHost();
            String path = u.getPath() == null || u.getPath().isEmpty() || u.getPath().equals("/") ? "/index" : u.getPath();
            if (path.endsWith("/")) {
                path += "index";
            }
            String q = u.getQuery();
            String name = ("assets/" + host + path).replaceAll("[^A-Za-z0-9._/\\-]", "_");
            while (name.contains("..")) {
                name = name.replace("..", "_");
            }
            if (q != null && !q.isEmpty()) {
                int d = name.lastIndexOf('.');
                String tag = "_" + Integer.toHexString(q.hashCode());
                name = d > name.lastIndexOf('/') ? name.substring(0, d) + tag + name.substring(d) : name + tag;
            }
            if (ext(name).isEmpty()) {
                name += ".res";
            }
            return name;
        } catch (Exception e) {
            return "assets/file-" + Integer.toHexString(abs.hashCode());
        }
    }

    private static String relative(String fromFile, String toFile) {
        String[] a = fromFile.split("/");
        String[] b = toFile.split("/");
        int i = 0;
        while (i < a.length - 1 && i < b.length - 1 && a[i].equals(b[i])) {
            i++;
        }
        StringBuilder sb = new StringBuilder();
        for (int k = i; k < a.length - 1; k++) {
            sb.append("../");
        }
        for (int k = i; k < b.length; k++) {
            sb.append(b[k]);
            if (k < b.length - 1) {
                sb.append('/');
            }
        }
        return sb.toString();
    }

    private static byte[] fetch(String url, String ua, String referer, Res r) {
        try {
            HttpURLConnection c = Dl.open(url, ua, referer, 0, 15000);
            if (c.getResponseCode() >= 400) {
                c.disconnect();
                return null;
            }
            String ct = c.getContentType();
            r.mime = ct == null ? "" : ct.toLowerCase(Locale.ROOT);
            long len = c.getContentLengthLong();
            if (len > MAX_FILE) {
                c.disconnect();
                return null;
            }
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            try (InputStream in = c.getInputStream()) {
                byte[] buf = new byte[32768];
                int n;
                while ((n = in.read(buf)) > 0) {
                    bo.write(buf, 0, n);
                    if (bo.size() > MAX_FILE) {
                        c.disconnect();
                        return null;
                    }
                }
            }
            c.disconnect();
            return bo.toByteArray();
        } catch (Throwable t) {
            return null;
        }
    }

    private static void progress(MainActivity act, int done, int total) {
        try {
            Dl.channels(act);
            NotificationManager nm = (NotificationManager) act.getSystemService("notification");
            Notification.Builder b = new Notification.Builder(act, Dl.CH_PROGRESS)
                    .setSmallIcon(R.drawable.ic_stat_ghost)
                    .setContentTitle("Saving page")
                    .setContentText(done + " of " + total + " files")
                    .setProgress(total, done, false)
                    .setOngoing(true)
                    .setOnlyAlertOnce(true);
            nm.notify(7001, b.build());
        } catch (Throwable t) {
            // optional
        }
    }

    private static void run(final MainActivity act, String value, final String ua) throws Exception {
        String json = new JSONArray("[" + value + "]").getString(0);
        if (json == null || json.isEmpty()) {
            act.toast("Could not read the page");
            return;
        }
        JSONObject o = new JSONObject(json);
        String html = o.getString("html");
        final String base = o.optString("base", "");
        JSONArray arr = o.getJSONArray("res");
        final ArrayList<Res> items = new ArrayList<>();
        final HashMap<String, Res> byAbs = new HashMap<>();
        for (int i = 0; i < arr.length() && items.size() < MAX_FILES; i++) {
            JSONArray p = arr.getJSONArray(i);
            Res r = new Res();
            r.raw = p.getString(0);
            r.abs = p.getString(1);
            r.local = localFor(r.abs);
            items.add(r);
            if (!byAbs.containsKey(r.abs)) {
                byAbs.put(r.abs, r);
            }
        }
        ExecutorService pool = Executors.newFixedThreadPool(6);
        ArrayList<Future<?>> fs = new ArrayList<>();
        final int[] done = {0};
        final long[] total = {0};
        ArrayList<Res> unique = new ArrayList<>(byAbs.values());
        for (final Res r : unique) {
            fs.add(pool.submit(new Runnable() {
                @Override
                public void run() {
                    byte[] d = fetch(r.abs, ua, base, r);
                    synchronized (done) {
                        if (d != null && total[0] + d.length <= MAX_TOTAL) {
                            r.data = d;
                            total[0] += d.length;
                        }
                        done[0]++;
                    }
                    progress(act, done[0], byAbs.size());
                }
            }));
        }
        for (Future<?> f : fs) {
            f.get();
        }
        // stylesheets: also take the fonts and images they point to (two levels deep)
        Pattern urlP = Pattern.compile("url\\(\\s*['\"]?([^'\")]+)['\"]?\\s*\\)|@import\\s+['\"]([^'\"]+)['\"]");
        for (int level = 0; level < 2; level++) {
            ArrayList<Res> cssList = new ArrayList<>();
            for (Res r : byAbs.values()) {
                if (r.data != null && (r.mime.contains("text/css") || ext(r.local).equals("css")) && !r.mime.equals("css-done" + level)) {
                    cssList.add(r);
                }
            }
            ArrayList<Res> fresh = new ArrayList<>();
            for (Res css : cssList) {
                String text = new String(css.data, "UTF-8");
                Matcher m = urlP.matcher(text);
                while (m.find() && byAbs.size() + fresh.size() < MAX_FILES) {
                    String raw = m.group(1) != null ? m.group(1) : m.group(2);
                    if (raw == null || raw.startsWith("data:") || raw.startsWith("#")) {
                        continue;
                    }
                    String abs;
                    try {
                        abs = new URI(css.abs).resolve(raw.trim()).toString();
                    } catch (Exception e) {
                        continue;
                    }
                    if (!abs.startsWith("http") || byAbs.containsKey(abs)) {
                        continue;
                    }
                    Res r = new Res();
                    r.raw = raw;
                    r.abs = abs;
                    r.local = localFor(abs);
                    byAbs.put(abs, r);
                    fresh.add(r);
                }
            }
            if (fresh.isEmpty()) {
                break;
            }
            ArrayList<Future<?>> fs2 = new ArrayList<>();
            for (final Res r : fresh) {
                fs2.add(pool.submit(new Runnable() {
                    @Override
                    public void run() {
                        byte[] d = fetch(r.abs, ua, base, r);
                        synchronized (done) {
                            if (d != null && total[0] + d.length <= MAX_TOTAL) {
                                r.data = d;
                                total[0] += d.length;
                            }
                        }
                    }
                }));
            }
            for (Future<?> f : fs2) {
                f.get();
            }
        }
        pool.shutdown();

        // rewrite links so the saved page opens offline
        html = html.replaceAll("(?is)<base\\b[^>]*>", "");
        for (Res r : items) {
            if (r.data == null) {
                continue;
            }
            String rel = r.local;
            html = html.replace("\"" + r.raw + "\"", "\"" + rel + "\"").replace("'" + r.raw + "'", "'" + rel + "'");
            String esc = r.raw.replace("&", "&amp;");
            if (!esc.equals(r.raw)) {
                html = html.replace("\"" + esc + "\"", "\"" + rel + "\"").replace("'" + esc + "'", "'" + rel + "'");
            }
        }
        File tmp = new File(act.getCacheDir(), "page-" + System.nanoTime() + ".part");
        int files = 0;
        try (ZipOutputStream zip = new ZipOutputStream(new FileOutputStream(tmp))) {
            zip.putNextEntry(new ZipEntry("index.html"));
            zip.write(html.getBytes("UTF-8"));
            zip.closeEntry();
            java.util.HashSet<String> used = new java.util.HashSet<>();
            for (Res r : byAbs.values()) {
                if (r.data == null || !used.add(r.local)) {
                    continue;
                }
                byte[] out = r.data;
                if (r.mime.contains("text/css") || ext(r.local).equals("css")) {
                    String text = new String(r.data, "UTF-8");
                    Matcher m = urlP.matcher(text);
                    StringBuffer sb = new StringBuffer();
                    while (m.find()) {
                        String raw = m.group(1) != null ? m.group(1) : m.group(2);
                        String rep = m.group(0);
                        try {
                            if (raw != null && !raw.startsWith("data:") && !raw.startsWith("#")) {
                                String abs = new URI(r.abs).resolve(raw.trim()).toString();
                                Res t = byAbs.get(abs);
                                if (t != null && t.data != null) {
                                    String relp = relative(r.local, t.local);
                                    rep = m.group(1) != null ? "url(\"" + relp + "\")" : "@import \"" + relp + "\"";
                                }
                            }
                        } catch (Exception e) {
                            // keep the original text
                        }
                        m.appendReplacement(sb, Matcher.quoteReplacement(rep));
                    }
                    m.appendTail(sb);
                    out = sb.toString().getBytes("UTF-8");
                }
                zip.putNextEntry(new ZipEntry(r.local));
                zip.write(out);
                zip.closeEntry();
                files++;
            }
            zip.putNextEntry(new ZipEntry("source-url.txt"));
            zip.write((base + "\n").getBytes("UTF-8"));
            zip.closeEntry();
        }
        String host = Uri.parse(base).getHost();
        String name = (host == null ? "page" : host.replace("www.", "")) + "-" + new SimpleDateFormat("yyyyMMdd-HHmm", Locale.US).format(new Date()) + ".zip";
        Dl.Saved s = Dl.publish(act, tmp, name, "application/zip");
        try {
            ((NotificationManager) act.getSystemService("notification")).cancel(7001);
        } catch (Throwable t) {
            // ignore
        }
        Dl.notifyDone(act, (int) (System.nanoTime() & 0x3FFFFFFF), s);
        act.toast("Page saved (" + (files + 1) + " files): " + s.shown);
    }
}
