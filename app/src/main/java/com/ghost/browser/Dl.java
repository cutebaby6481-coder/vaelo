package com.ghost.browser;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.CookieManager;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* Download helpers: file type detection, naming, the Vaelo folder, notifications. */
final class Dl {
    static final String CH_PROGRESS = "vaelo_dl_progress";
    static final String CH_DONE = "vaelo_dl_done";

    private Dl() {
    }

    // ---------- storage ----------
    static boolean hasAllFiles(Context c) {
        if (Build.VERSION.SDK_INT >= 30) {
            return Environment.isExternalStorageManager();
        }
        return c.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    static File vaeloDir() {
        File d = new File(Environment.getExternalStorageDirectory(), "Vaelo");
        if (!d.exists()) {
            d.mkdirs();
        }
        return d;
    }

    static File uniqueFile(File dir, String name) {
        File f = new File(dir, name);
        if (!f.exists()) {
            return f;
        }
        String base = name;
        String ext = "";
        int dot = name.lastIndexOf('.');
        if (dot > 0) {
            base = name.substring(0, dot);
            ext = name.substring(dot);
        }
        for (int i = 1; i < 1000; i++) {
            f = new File(dir, base + " (" + i + ")" + ext);
            if (!f.exists()) {
                return f;
            }
        }
        return new File(dir, System.currentTimeMillis() + "-" + name);
    }

    static final class Saved {
        String name;
        String shown;
        String mime;
        Uri uri;
        long size;
    }

    static void copy(File from, File to) throws IOException {
        try (InputStream in = new FileInputStream(from); OutputStream out = new java.io.FileOutputStream(to)) {
            byte[] buf = new byte[65536];
            int n;
            while ((n = in.read(buf)) > 0) {
                out.write(buf, 0, n);
            }
        }
    }

    /** Moves a finished temp file to its final place. */
    static Saved publish(Context ctx, File tmp, String name, String mime) throws IOException {
        Saved s = new Saved();
        s.mime = mime;
        s.size = tmp.length();
        if (hasAllFiles(ctx)) {
            File dir = vaeloDir();
            if (dir.isDirectory() && dir.canWrite()) {
                File dst = uniqueFile(dir, name);
                if (!tmp.renameTo(dst)) {
                    copy(tmp, dst);
                    tmp.delete();
                }
                MediaScannerConnection.scanFile(ctx, new String[]{dst.getAbsolutePath()}, new String[]{mime}, null);
                s.name = dst.getName();
                s.shown = "Vaelo/" + dst.getName();
                s.uri = FileProvider.getUriForFile(ctx, ctx.getPackageName() + ".files", dst);
                return s;
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues cv = new ContentValues();
            cv.put("_display_name", name);
            cv.put("mime_type", mime);
            cv.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/Vaelo");
            cv.put("is_pending", 1);
            Uri uri = ctx.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
            if (uri == null) {
                throw new IOException("Could not create the file");
            }
            try (OutputStream out = ctx.getContentResolver().openOutputStream(uri); InputStream in = new FileInputStream(tmp)) {
                byte[] buf = new byte[65536];
                int n;
                while ((n = in.read(buf)) > 0) {
                    out.write(buf, 0, n);
                }
            }
            ContentValues done = new ContentValues();
            done.put("is_pending", 0);
            ctx.getContentResolver().update(uri, done, null, null);
            tmp.delete();
            s.name = name;
            s.shown = "Download/Vaelo/" + name;
            s.uri = uri;
            return s;
        }
        File dir = ctx.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (dir == null) {
            dir = ctx.getFilesDir();
        }
        dir.mkdirs();
        File dst = uniqueFile(dir, name);
        if (!tmp.renameTo(dst)) {
            copy(tmp, dst);
            tmp.delete();
        }
        s.name = dst.getName();
        s.shown = dst.getAbsolutePath();
        s.uri = FileProvider.getUriForFile(ctx, ctx.getPackageName() + ".files", dst);
        return s;
    }

    // ---------- names and file types ----------
    static String sniff(byte[] h, int n) {
        if (n < 4) {
            return null;
        }
        int b0 = h[0] & 0xFF;
        int b1 = h[1] & 0xFF;
        int b2 = h[2] & 0xFF;
        int b3 = h[3] & 0xFF;
        if (b0 == '%' && b1 == 'P' && b2 == 'D' && b3 == 'F') {
            return "pdf";
        }
        if (b0 == 0x89 && b1 == 'P' && b2 == 'N' && b3 == 'G') {
            return "png";
        }
        if (b0 == 0xFF && b1 == 0xD8 && b2 == 0xFF) {
            return "jpg";
        }
        if (b0 == 'G' && b1 == 'I' && b2 == 'F' && b3 == '8') {
            return "gif";
        }
        if (n >= 12 && b0 == 'R' && b1 == 'I' && b2 == 'F' && b3 == 'F') {
            String t = new String(h, 8, 4);
            if (t.equals("WEBP")) {
                return "webp";
            }
            if (t.equals("WAVE")) {
                return "wav";
            }
            if (t.startsWith("AVI")) {
                return "avi";
            }
        }
        if (n >= 12 && h[4] == 'f' && h[5] == 't' && h[6] == 'y' && h[7] == 'p') {
            String br = new String(h, 8, 4);
            if (br.startsWith("M4A")) {
                return "m4a";
            }
            if (br.startsWith("qt")) {
                return "mov";
            }
            if (br.startsWith("heic") || br.startsWith("heix") || br.startsWith("mif1")) {
                return "heic";
            }
            if (br.startsWith("avif")) {
                return "avif";
            }
            if (br.startsWith("3gp")) {
                return "3gp";
            }
            return "mp4";
        }
        if (b0 == 'I' && b1 == 'D' && b2 == '3') {
            return "mp3";
        }
        if (b0 == 0xFF && (b1 & 0xE0) == 0xE0) {
            return "mp3";
        }
        if (b0 == 'O' && b1 == 'g' && b2 == 'g' && b3 == 'S') {
            return "ogg";
        }
        if (b0 == 'f' && b1 == 'L' && b2 == 'a' && b3 == 'C') {
            return "flac";
        }
        if (b0 == 0x1A && b1 == 0x45 && b2 == 0xDF && b3 == 0xA3) {
            return "mkv";
        }
        if (b0 == 'P' && b1 == 'K' && b2 == 3 && b3 == 4) {
            return "zip";
        }
        if (b0 == 'R' && b1 == 'a' && b2 == 'r' && b3 == '!') {
            return "rar";
        }
        if (b0 == 0x37 && b1 == 0x7A && b2 == 0xBC && b3 == 0xAF) {
            return "7z";
        }
        if (b0 == 0x1F && b1 == 0x8B) {
            return "gz";
        }
        if (b0 == 'B' && b1 == 'Z' && b2 == 'h') {
            return "bz2";
        }
        if (b0 == 0xFD && b1 == '7' && b2 == 'z' && b3 == 'X') {
            return "xz";
        }
        if (b0 == 'M' && b1 == 'Z') {
            return "exe";
        }
        if (n >= 15 && new String(h, 0, 15).equals("SQLite format 3")) {
            return "db";
        }
        String start = new String(h, 0, Math.min(n, 64)).trim().toLowerCase(Locale.ROOT);
        if (start.startsWith("<!doctype html") || start.startsWith("<html")) {
            return "html";
        }
        return null;
    }

    static String cdName(String cd) {
        if (cd == null || cd.isEmpty()) {
            return null;
        }
        Matcher m = Pattern.compile("filename\\*\\s*=\\s*([^']*)'[^']*'([^;]+)", Pattern.CASE_INSENSITIVE).matcher(cd);
        if (m.find()) {
            try {
                String cs = m.group(1).trim();
                return URLDecoder.decode(m.group(2).trim().replace("+", "%2B"), cs.isEmpty() ? "UTF-8" : cs);
            } catch (Exception e) {
                // fall through
            }
        }
        m = Pattern.compile("filename\\s*=\\s*\"([^\"]+)\"", Pattern.CASE_INSENSITIVE).matcher(cd);
        if (m.find()) {
            return m.group(1).trim();
        }
        m = Pattern.compile("filename\\s*=\\s*([^;]+)", Pattern.CASE_INSENSITIVE).matcher(cd);
        if (m.find()) {
            return m.group(1).trim();
        }
        return null;
    }

    static String urlName(String url) {
        try {
            String path = Uri.parse(url).getLastPathSegment();
            if (path == null) {
                return null;
            }
            String d = URLDecoder.decode(path.replace("+", "%2B"), "UTF-8").trim();
            return d.isEmpty() ? null : d;
        } catch (Exception e) {
            return null;
        }
    }

    static String cleanName(String raw) {
        String n = raw == null ? "" : raw.replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "_").trim();
        while (n.startsWith(".")) {
            n = n.substring(1);
        }
        if (n.length() > 120) {
            int dot = n.lastIndexOf('.');
            String ext = dot > 0 && n.length() - dot <= 8 ? n.substring(dot) : "";
            n = n.substring(0, 110) + ext;
        }
        return n.isEmpty() ? "download-" + System.currentTimeMillis() : n;
    }

    static String mimeFor(String name, String mime) {
        String m = mime == null ? "" : mime.split(";")[0].trim().toLowerCase(Locale.ROOT);
        if (!m.isEmpty() && !m.equals("application/octet-stream") && !m.equals("binary/octet-stream")) {
            return m;
        }
        int dot = name.lastIndexOf('.');
        if (dot > 0) {
            String g = MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(dot + 1).toLowerCase(Locale.ROOT));
            if (g != null) {
                return g;
            }
        }
        return "application/octet-stream";
    }

    /** Final file name with the REAL extension (from the file's first bytes, then the MIME type). */
    static String resolveName(String url, String cd, String mime, String hint, byte[] head, int headN) {
        String name = cdName(cd);
        if (name == null || name.isEmpty()) {
            name = hint;
        }
        if (name == null || name.isEmpty()) {
            name = urlName(url);
        }
        name = cleanName(name);
        String base = name;
        String ext = "";
        int dot = name.lastIndexOf('.');
        if (dot > 0 && name.length() - dot <= 8) {
            base = name.substring(0, dot);
            ext = name.substring(dot + 1).toLowerCase(Locale.ROOT);
        }
        String sniffed = head == null ? null : sniff(head, headN);
        String m = mime == null ? "" : mime.split(";")[0].trim().toLowerCase(Locale.ROOT);
        String mimeExt = null;
        if (!m.isEmpty() && !m.equals("application/octet-stream") && !m.equals("binary/octet-stream") && !m.equals("application/force-download") && !m.equals("application/x-download") && !m.equals("application/download")) {
            mimeExt = MimeTypeMap.getSingleton().getExtensionFromMimeType(m);
            if ("bin".equals(mimeExt)) {
                mimeExt = null;
            }
        }
        boolean junk = ext.isEmpty() || ext.equals("bin") || ext.equals("dat") || ext.equals("tmp") || ext.equals("download") || ext.equals("php") || ext.equals("asp") || ext.equals("aspx") || ext.equals("jsp") || ext.equals("cgi") || ext.equals("do") || ext.equals("action");
        if (!junk) {
            return name;
        }
        String use = sniffed != null && !sniffed.equals("html") ? sniffed : mimeExt;
        if (use == null) {
            return name;
        }
        return base + "." + use;
    }

    // ---------- network ----------
    static HttpURLConnection open(String url, String ua, String referer, long from, int timeoutMs) throws IOException {
        String cur = url;
        for (int hop = 0; hop < 10; hop++) {
            HttpURLConnection c = (HttpURLConnection) new URL(cur).openConnection();
            c.setInstanceFollowRedirects(false);
            c.setConnectTimeout(timeoutMs);
            c.setReadTimeout(timeoutMs);
            c.setRequestProperty("User-Agent", ua == null || ua.isEmpty() ? "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 Chrome/126.0 Mobile Safari/537.36" : ua);
            c.setRequestProperty("Accept", "*/*");
            c.setRequestProperty("Accept-Encoding", "identity");
            if (referer != null && !referer.isEmpty()) {
                c.setRequestProperty("Referer", referer);
            }
            String ck = CookieManager.getInstance().getCookie(cur);
            if (ck != null && !ck.isEmpty()) {
                c.setRequestProperty("Cookie", ck);
            }
            if (from > 0) {
                c.setRequestProperty("Range", "bytes=" + from + "-");
            }
            int code = c.getResponseCode();
            if (code == 301 || code == 302 || code == 303 || code == 307 || code == 308) {
                String loc = c.getHeaderField("Location");
                c.disconnect();
                if (loc == null) {
                    throw new IOException("Bad redirect");
                }
                cur = new URL(new URL(cur), loc).toString();
                continue;
            }
            return c;
        }
        throw new IOException("Too many redirects");
    }

    /** Returns {mime, size or "", file name or ""} without downloading the file. */
    static String[] probe(String url, String ua, String referer) {
        try {
            HttpURLConnection c = open(url, ua, referer, 0, 12000);
            c.setRequestProperty("Range", "bytes=0-0");
            String mime = c.getContentType();
            String cd = c.getHeaderField("Content-Disposition");
            long size = c.getContentLengthLong();
            String range = c.getHeaderField("Content-Range");
            if (range != null && range.contains("/")) {
                try {
                    size = Long.parseLong(range.substring(range.indexOf('/') + 1).trim());
                } catch (Exception e) {
                    // ignore
                }
            }
            c.disconnect();
            String nm = cdName(cd);
            return new String[]{mime == null ? "" : mime, size > 0 ? String.valueOf(size) : "", nm == null ? "" : nm};
        } catch (Exception e) {
            return new String[]{"", "", ""};
        }
    }

    // ---------- text helpers ----------
    static String size(long b) {
        if (b < 1024) {
            return b + " B";
        }
        double v = b / 1024.0;
        String[] u = {"KB", "MB", "GB", "TB"};
        int i = 0;
        while (v >= 1024 && i < u.length - 1) {
            v /= 1024.0;
            i++;
        }
        return String.format(Locale.US, v >= 100 ? "%.0f %s" : "%.1f %s", v, u[i]);
    }

    static String eta(long sec) {
        if (sec < 0) {
            return "";
        }
        if (sec < 60) {
            return sec + "s left";
        }
        if (sec < 3600) {
            return (sec / 60) + "m " + (sec % 60) + "s left";
        }
        return (sec / 3600) + "h " + ((sec % 3600) / 60) + "m left";
    }

    // ---------- notifications ----------
    static void channels(Context ctx) {
        NotificationManager nm = (NotificationManager) ctx.getSystemService("notification");
        NotificationChannel p = new NotificationChannel(CH_PROGRESS, "Downloads in progress", NotificationManager.IMPORTANCE_LOW);
        p.setShowBadge(false);
        nm.createNotificationChannel(p);
        NotificationChannel d = new NotificationChannel(CH_DONE, "Finished downloads", NotificationManager.IMPORTANCE_DEFAULT);
        nm.createNotificationChannel(d);
    }

    static PendingIntent openApp(Context ctx) {
        Intent i = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
        if (i == null) {
            i = new Intent();
        }
        return PendingIntent.getActivity(ctx, 0, i, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
    }

    static void notifyDone(Context ctx, int id, Saved s) {
        String entryId = DownloadsStore.recordDone(ctx, s);
        try {
            channels(ctx);
            NotificationManager nm = (NotificationManager) ctx.getSystemService("notification");
            Intent v = new Intent(ctx, MainActivity.class);
            v.setAction("com.ghost.browser.OPEN_DOWNLOADS");
            v.putExtra("downloadId", entryId);
            v.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            PendingIntent pi = PendingIntent.getActivity(ctx, id, v, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
            Notification.Builder b = new Notification.Builder(ctx, CH_DONE)
                    .setSmallIcon(R.drawable.ic_stat_ghost)
                    .setContentTitle(s.name)
                    .setContentText("Download complete | " + size(s.size))
                    .setSubText("Saved in " + s.shown.substring(0, s.shown.lastIndexOf('/') < 0 ? s.shown.length() : s.shown.lastIndexOf('/')))
                    .setContentIntent(pi)
                    .setAutoCancel(true)
                    .setOnlyAlertOnce(true);
            nm.notify(id, b.build());
        } catch (Throwable t) {
            // notification is optional
        }
    }

    static void notifyFail(Context ctx, int id, String name, String why, Intent retry) {
        DownloadsStore.recordFail(ctx, name, why);
        try {
            channels(ctx);
            NotificationManager nm = (NotificationManager) ctx.getSystemService("notification");
            Notification.Builder b = new Notification.Builder(ctx, CH_DONE)
                    .setSmallIcon(R.drawable.ic_stat_ghost)
                    .setContentTitle(name == null ? "Download failed" : name)
                    .setContentText("Download failed | " + why)
                    .setContentIntent(openApp(ctx))
                    .setAutoCancel(true);
            if (retry != null) {
                PendingIntent r = PendingIntent.getService(ctx, id, retry, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
                b.addAction(new Notification.Action.Builder(android.graphics.drawable.Icon.createWithResource(ctx, R.drawable.ic_stat_ghost), "Retry", r).build());
            }
            nm.notify(id, b.build());
        } catch (Throwable t) {
            // notification is optional
        }
    }

    // ---------- entry points ----------
    static void enqueue(Context ctx, String url, String ua, String referer, String cd, String mime, String hint) {
        Intent i = new Intent(ctx, DownloadService.class);
        i.setAction(DownloadService.A_ADD);
        i.putExtra("url", url);
        i.putExtra("ua", ua);
        i.putExtra("ref", referer);
        i.putExtra("cd", cd);
        i.putExtra("mime", mime);
        i.putExtra("hint", hint);
        ctx.startForegroundService(i);
    }

    /** Saves bytes that are already in memory (data: links). */
    static Saved saveBytes(Context ctx, String name, String mime, byte[] data) throws IOException {
        File tmp = new File(ctx.getCacheDir(), "dl-" + System.nanoTime() + ".part");
        try (OutputStream out = new java.io.FileOutputStream(tmp)) {
            out.write(data);
        }
        return finish(ctx, tmp, null, null, mime, name);
    }

    /** Looks at the real bytes of a finished temp file, picks the right name and moves it into the Vaelo folder. */
    static Saved finish(Context ctx, File tmp, String url, String cd, String mime, String hint) throws IOException {
        byte[] head = new byte[4096];
        int n = 0;
        try (InputStream in = new FileInputStream(tmp)) {
            n = in.read(head);
        }
        if (n < 0) {
            n = 0;
        }
        String name = resolveName(url == null ? "" : url, cd, mime, hint, head, n);
        String real = sniff(head, n);
        String declared = name.contains(".") ? name.substring(name.lastIndexOf('.') + 1).toLowerCase(Locale.ROOT) : "";
        if ("html".equals(real) && !declared.equals("html") && !declared.equals("htm") && !declared.equals("xhtml")) {
            tmp.delete();
            throw new IOException("The site sent a web page instead of the file");
        }
        return publish(ctx, tmp, name, mimeFor(name, mime));
    }
}
