package com.ghost.browser;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.Gravity;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* Browser tabs: a single WebView whose pages are saved and restored per tab, kept on the phone. */
final class Tabs {
    static final class Tab {
        String id = UUID.randomUUID().toString().substring(0, 12);
        String url = "";
        String title = "";
        WebView web;
        long used = System.currentTimeMillis();
    }

    /** How many pages stay alive at once (the others are saved and reopened on demand). */
    int maxLive() {
        return this.act.getIos().getLowEnd() ? 2 : 4;
    }

    Tab tabFor(WebView v) {
        if (v == null || v.getTag() == null) {
            return null;
        }
        for (Tab t : this.list) {
            if (t.id.equals(v.getTag())) {
                return t;
            }
        }
        return null;
    }

    ArrayList<WebView> liveWebs() {
        ArrayList<WebView> out = new ArrayList<>();
        for (Tab t : this.list) {
            if (t.web != null) {
                out.add(t.web);
            }
        }
        return out;
    }

    private final LruCache<String, Bitmap> icons = new LruCache<>(24);

    private final MainActivity act;
    private final File dir;
    final ArrayList<Tab> list = new ArrayList<>();
    int cur = 0;
    FrameLayout overlay;
    private final LruCache<String, Bitmap> cache = new LruCache<>(10);

    Tabs(MainActivity act) {
        this.act = act;
        this.dir = new File(act.getFilesDir(), "tabs");
        this.dir.mkdirs();
        load();
        if (this.list.isEmpty()) {
            Tab t = new Tab();
            t.url = act.homeUrl;
            this.list.add(t);
            this.cur = 0;
        }
    }

    Tab current() {
        if (this.cur < 0 || this.cur >= this.list.size()) {
            this.cur = Math.max(0, Math.min(this.cur, this.list.size() - 1));
        }
        return this.list.get(this.cur);
    }

    int count() {
        return this.list.size();
    }

    // ---------- persistence ----------
    private void load() {
        try {
            File f = new File(this.dir, "tabs.json");
            if (!f.exists()) {
                return;
            }
            byte[] b = new byte[(int) f.length()];
            try (FileInputStream in = new FileInputStream(f)) {
                in.read(b);
            }
            JSONObject o = new JSONObject(new String(b, "UTF-8"));
            JSONArray a = o.getJSONArray("tabs");
            for (int i = 0; i < a.length(); i++) {
                JSONObject j = a.getJSONObject(i);
                Tab t = new Tab();
                t.id = j.getString("id");
                t.url = j.optString("url", "");
                t.title = j.optString("title", "");
                this.list.add(t);
            }
            this.cur = o.optInt("cur", 0);
        } catch (Throwable t) {
            this.list.clear();
        }
    }

    void save() {
        try {
            JSONArray a = new JSONArray();
            for (Tab t : this.list) {
                JSONObject j = new JSONObject();
                j.put("id", t.id);
                j.put("url", t.url);
                j.put("title", t.title);
                a.put(j);
            }
            JSONObject o = new JSONObject();
            o.put("tabs", a);
            o.put("cur", this.cur);
            try (FileOutputStream out = new FileOutputStream(new File(this.dir, "tabs.json"))) {
                out.write(o.toString().getBytes("UTF-8"));
            }
        } catch (Throwable t) {
            // saving is best effort
        }
    }

    void saveState(Tab t) {
        try {
            WebView w = t.web;
            if (w == null) {
                return;
            }
            Bundle b = new Bundle();
            if (w.saveState(b) == null) {
                return;
            }
            Parcel p = Parcel.obtain();
            try {
                p.writeBundle(b);
                try (FileOutputStream out = new FileOutputStream(new File(this.dir, "state-" + t.id + ".bin"))) {
                    out.write(p.marshall());
                }
            } finally {
                p.recycle();
            }
        } catch (Throwable e) {
            // best effort
        }
    }

    boolean restoreState(Tab t, WebView w) {
        File f = new File(this.dir, "state-" + t.id + ".bin");
        if (!f.exists()) {
            return false;
        }
        Parcel p = Parcel.obtain();
        try {
            byte[] b = new byte[(int) f.length()];
            try (FileInputStream in = new FileInputStream(f)) {
                in.read(b);
            }
            p.unmarshall(b, 0, b.length);
            p.setDataPosition(0);
            Bundle bundle = p.readBundle(Tabs.class.getClassLoader());
            return bundle != null && w.restoreState(bundle) != null;
        } catch (Throwable e) {
            return false;
        } finally {
            p.recycle();
        }
    }

    /** Opens the saved page of the current tab (used at app start). */
    void restoreCurrent() {
        Tab t = current();
        WebView w = this.act.getWeb();
        t.web = w;
        w.setTag(t.id);
        if (!restoreState(t, w)) {
            w.loadUrl(t.url == null || t.url.isEmpty() ? this.act.homeUrl : t.url);
        }
    }

    /** A different site in this tab: forget the old site's icon so a wrong one is never shown. */
    void onNav(WebView view, String url) {
        Tab t = tabFor(view);
        if (t == null || url == null) {
            return;
        }
        String oldHost = hostOf(t.url);
        String newHost = hostOf(url);
        if (!newHost.equals(oldHost)) {
            this.icons.remove(t.id);
            new File(this.dir, "icon-" + t.id + ".png").delete();
        }
        t.url = url;
    }

    void onTitle(WebView view, String title) {
        Tab t = tabFor(view);
        if (t != null && title != null && !title.isEmpty()) {
            t.title = title;
        }
    }

    void onIcon(WebView view, Bitmap icon) {
        Tab t = tabFor(view);
        if (t == null || icon == null) {
            return;
        }
        storeIcon(t, icon);
    }

    private void storeIcon(Tab t, Bitmap icon) {
        try {
            Bitmap sm = Bitmap.createScaledBitmap(icon, 64, 64, true);
            this.icons.put(t.id, sm);
            try (FileOutputStream out = new FileOutputStream(new File(this.dir, "icon-" + t.id + ".png"))) {
                sm.compress(Bitmap.CompressFormat.PNG, 100, out);
            }
        } catch (Throwable e) {
            // best effort
        }
    }

    Bitmap icon(Tab t) {
        Bitmap b = this.icons.get(t.id);
        if (b != null) {
            return b;
        }
        File f = new File(this.dir, "icon-" + t.id + ".png");
        if (f.exists()) {
            b = BitmapFactory.decodeFile(f.getAbsolutePath());
            if (b != null) {
                this.icons.put(t.id, b);
            }
        }
        return b;
    }

    private void fetchIcon(final Tab t) {
        final String host = hostOf(t.url);
        if (host.isEmpty() || t.url.startsWith(this.act.homeUrl) || icon(t) != null) {
            return;
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    java.net.HttpURLConnection c = Dl.open("https://" + host + "/favicon.ico", null, null, 0, 8000);
                    if (c.getResponseCode() < 400) {
                        try (java.io.InputStream in = c.getInputStream()) {
                            Bitmap bm = BitmapFactory.decodeStream(in);
                            if (bm != null) {
                                Tabs.this.storeIcon(t, bm);
                            }
                        }
                    }
                    c.disconnect();
                } catch (Throwable e) {
                    // no icon
                }
            }
        }).start();
    }

    void onPageFinished(WebView view, String url) {
        Tab t = tabFor(view);
        if (t == null) {
            return;
        }
        if (url != null && !url.isEmpty()) {
            t.url = url;
        }
        String title = view.getTitle();
        t.title = title == null ? "" : title;
        save();
        fetchIcon(t);
        if (view != this.act.getWeb()) {
            return;
        }
        final String id = t.id;
        view.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (Tabs.this.overlay == null && Tabs.this.current().id.equals(id)) {
                    Tabs.this.capture(Tabs.this.current(), null);
                }
            }
        }, 900L);
    }

    void onStop() {
        for (Tab t : this.list) {
            saveState(t);
        }
        save();
    }

    // ---------- thumbnails ----------
    Bitmap thumb(Tab t) {
        Bitmap b = this.cache.get(t.id);
        if (b != null) {
            return b;
        }
        File f = new File(this.dir, "thumb-" + t.id + ".jpg");
        if (f.exists()) {
            b = BitmapFactory.decodeFile(f.getAbsolutePath());
            if (b != null) {
                this.cache.put(t.id, b);
            }
        }
        return b;
    }

    void capture(final Tab t, final Runnable done) {
        try {
            final WebView w = this.act.getWeb();
            if (Build.VERSION.SDK_INT < 26 || w == null || w.getWidth() <= 0 || w.getHeight() <= 0 || w.getVisibility() != View.VISIBLE) {
                if (done != null) {
                    done.run();
                }
                return;
            }
            int[] loc = new int[2];
            w.getLocationInWindow(loc);
            int tw = 420;
            int th = Math.max(1, (int) (tw * (w.getHeight() / (float) w.getWidth())));
            final Bitmap bmp = Bitmap.createBitmap(tw, th, Bitmap.Config.ARGB_8888);
            Rect src = new Rect(loc[0], loc[1], loc[0] + w.getWidth(), loc[1] + w.getHeight());
            PixelCopy.request(this.act.getWindow(), src, bmp, new PixelCopy.OnPixelCopyFinishedListener() {
                @Override
                public void onPixelCopyFinished(int result) {
                    if (result == 0) {
                        Tabs.this.cache.put(t.id, bmp);
                        try (FileOutputStream out = new FileOutputStream(new File(Tabs.this.dir, "thumb-" + t.id + ".jpg"))) {
                            bmp.compress(Bitmap.CompressFormat.JPEG, 72, out);
                        } catch (Throwable e) {
                            // ignore
                        }
                    }
                    if (done != null) {
                        done.run();
                    }
                }
            }, this.act.ui);
        } catch (Throwable e) {
            if (done != null) {
                done.run();
            }
        }
    }

    // ---------- actions ----------
    private void detach(WebView w) {
        if (w != null && w.getParent() != null) {
            this.act.root.removeView(w);
        }
    }

    /** Shows the given tab: reuses its live page when it has one, otherwise opens it again. */
    private void activate(Tab t) {
        if (this.act.kb != null) {
            this.act.kb.hide();
        }
        WebView old = this.act.getWeb();
        Tab oldTab = tabFor(old);
        if (oldTab != null && oldTab != t) {
            saveState(oldTab);
            try {
                old.onPause();
            } catch (Throwable ignore) {
                // ignore
            }
        }
        if (t.web != null) {
            if (t.web != old) {
                detach(old);
                detach(t.web);
                this.act.root.addView(t.web, 0, new FrameLayout.LayoutParams(-1, -1));
                this.act.setWeb(t.web);
            }
            t.web.onResume();
        } else {
            detach(old);
            WebView nw = this.act.createTabWebView();
            nw.setTag(t.id);
            t.web = nw;
            this.act.root.addView(nw, 0, new FrameLayout.LayoutParams(-1, -1));
            this.act.setWeb(nw);
            if (!restoreState(t, nw)) {
                nw.loadUrl(t.url == null || t.url.isEmpty() ? this.act.homeUrl : t.url);
            }
        }
        t.used = System.currentTimeMillis();
        evict();
    }

    /** Frees the pages that were used longest ago, keeping their saved state. */
    private void evict() {
        while (true) {
            int live = 0;
            Tab lru = null;
            for (Tab t : this.list) {
                if (t.web != null) {
                    live++;
                    if (t.web != this.act.getWeb() && (lru == null || t.used < lru.used)) {
                        lru = t;
                    }
                }
            }
            if (live <= maxLive() || lru == null) {
                return;
            }
            saveState(lru);
            WebView w = lru.web;
            lru.web = null;
            detach(w);
            try {
                w.destroy();
            } catch (Throwable e) {
                // ignore
            }
        }
    }

    private void destroyTab(Tab t) {
        if (t.web != null) {
            WebView w = t.web;
            t.web = null;
            detach(w);
            try {
                w.destroy();
            } catch (Throwable e) {
                // ignore
            }
        }
        new File(this.dir, "state-" + t.id + ".bin").delete();
        new File(this.dir, "thumb-" + t.id + ".jpg").delete();
        new File(this.dir, "icon-" + t.id + ".png").delete();
        this.cache.remove(t.id);
        this.icons.remove(t.id);
    }

    void newTab() {
        Tab t = new Tab();
        t.url = this.act.homeUrl;
        this.list.add(t);
        this.cur = this.list.size() - 1;
        close();
        activate(t);
        save();
    }

    void switchTo(int idx) {
        if (idx < 0 || idx >= this.list.size()) {
            return;
        }
        if (idx != this.cur) {
            this.cur = idx;
            close();
            activate(current());
        } else {
            close();
        }
        save();
    }

    void closeTab(int idx) {
        if (idx < 0 || idx >= this.list.size()) {
            return;
        }
        Tab gone = this.list.get(idx);
        boolean wasCurrent = idx == this.cur;
        this.list.remove(idx);
        if (this.list.isEmpty()) {
            Tab t = new Tab();
            t.url = this.act.homeUrl;
            this.list.add(t);
            this.cur = 0;
            close();
            activate(t);
            destroyTab(gone);
        } else if (wasCurrent) {
            this.cur = Math.min(idx, this.list.size() - 1);
            close();
            Tab t = current();
            activate(t);
            destroyTab(gone);
        } else {
            if (idx < this.cur) {
                this.cur--;
            }
            destroyTab(gone);
            build();
        }
        save();
    }

    // ---------- overview screen ----------
    void open() {
        if (this.overlay != null) {
            return;
        }
        capture(current(), new Runnable() {
            @Override
            public void run() {
                Tabs.this.saveState(Tabs.this.current());
                Tabs.this.build();
            }
        });
    }

    void close() {
        if (this.overlay != null) {
            this.act.root.removeView(this.overlay);
            this.overlay = null;
            this.act.readThemeColor(this.act.getWeb());
        }
    }

    boolean isOpen() {
        return this.overlay != null;
    }

    private static String hostOf(String url) {
        try {
            String h = android.net.Uri.parse(url).getHost();
            return h == null ? "" : (h.startsWith("www.") ? h.substring(4) : h);
        } catch (Exception e) {
            return "";
        }
    }

    private String titleOf(Tab t) {
        if (t.url != null && t.url.startsWith(this.act.homeUrl)) {
            return "Home";
        }
        if (t.title != null && !t.title.trim().isEmpty()) {
            return t.title.trim();
        }
        String h = hostOf(t.url);
        return h.isEmpty() ? "New tab" : h;
    }

    void build() {
        final Ios ios = this.act.getIos();
        if (this.overlay != null) {
            this.act.root.removeView(this.overlay);
            this.overlay = null;
        }
        FrameLayout ov = new FrameLayout(this.act);
        ov.setBackground(ios.pageBg());
        ov.setClickable(true);
        ov.setElevation(this.act.dp(60));
        LinearLayout col = new LinearLayout(this.act);
        col.setOrientation(LinearLayout.VERTICAL);
        ov.addView(col, new FrameLayout.LayoutParams(-1, -1));

        LinearLayout head = new LinearLayout(this.act);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(this.act.dp(20), this.act.dp(16), this.act.dp(16), this.act.dp(8));
        LinearLayout titles = new LinearLayout(this.act);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.addView(ios.text("Tabs", 26.0f, ios.getTEXT(), true));
        titles.addView(ios.text(count() + (count() == 1 ? " open tab" : " open tabs"), 13.0f, ios.getGRAY(), false));
        head.addView(titles, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView add = pill("+  New tab", ios.getBLUE(), -1);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Tabs.this.newTab();
            }
        });
        head.addView(add);
        col.addView(head, new LinearLayout.LayoutParams(-1, -2));

        ScrollView sv = new ScrollView(this.act);
        sv.setVerticalScrollBarEnabled(false);
        LinearLayout grid = new LinearLayout(this.act);
        grid.setOrientation(LinearLayout.VERTICAL);
        grid.setPadding(this.act.dp(12), this.act.dp(6), this.act.dp(12), this.act.dp(20));
        sv.addView(grid, new ViewGroup.LayoutParams(-1, -2));
        col.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1.0f));

        DisplayMetrics dm = this.act.getResources().getDisplayMetrics();
        int cardW = (dm.widthPixels - this.act.dp(24) - this.act.dp(16)) / 2;
        int thumbH = (int) (cardW * 1.28f);
        for (int i = 0; i < this.list.size(); i += 2) {
            LinearLayout row = new LinearLayout(this.act);
            row.setOrientation(LinearLayout.HORIZONTAL);
            for (int k = 0; k < 2; k++) {
                int idx = i + k;
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -2, 1.0f);
                lp.setMargins(this.act.dp(4), this.act.dp(4), this.act.dp(4), this.act.dp(8));
                if (idx < this.list.size()) {
                    row.addView(card(idx, thumbH), lp);
                } else {
                    row.addView(new View(this.act), lp);
                }
            }
            grid.addView(row, new LinearLayout.LayoutParams(-1, -2));
        }

        this.overlay = ov;
        this.act.root.addView(ov, new FrameLayout.LayoutParams(-1, -1));
        this.act.paintBar(new int[]{ios.pageTop()});
        // scroll so the current tab is visible
        final int curRow = this.cur / 2;
        final ScrollView fsv = sv;
        final int rowH = thumbH + this.act.dp(70);
        sv.post(new Runnable() {
            @Override
            public void run() {
                fsv.scrollTo(0, Math.max(0, curRow * rowH - rowH / 2));
            }
        });
    }

    private TextView pill(String label, int bg, int fg) {
        Ios ios = this.act.getIos();
        TextView tv = new TextView(this.act);
        tv.setText(label);
        tv.setTextColor(fg);
        tv.setTextSize(15.0f);
        tv.setTypeface(ios.MEDIUM);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(this.act.dp(20), this.act.dp(12), this.act.dp(20), this.act.dp(12));
        tv.setBackground(ios.glass(bg, 22, ios.dark ? 0x33FFFFFF : 0x22000000));
        return tv;
    }

    private View card(final int idx, int thumbH) {
        final Ios ios = this.act.getIos();
        final Tab t = this.list.get(idx);
        boolean selected = idx == this.cur;
        LinearLayout c = new LinearLayout(this.act);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(this.act.dp(8), this.act.dp(8), this.act.dp(8), this.act.dp(8));
        GradientDrawable bg = ios.glass(ios.CARD, 20, selected ? ios.getBLUE() : ios.CARD_LINE);
        if (selected) {
            bg.setStroke(this.act.dp(2), ios.getBLUE());
        }
        c.setBackground(bg);

        LinearLayout top = new LinearLayout(this.act);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        String host = hostOf(t.url);
        Bitmap fav = icon(t);
        if (fav != null) {
            ImageView fi = new ImageView(this.act);
            fi.setImageBitmap(fav);
            fi.setScaleType(ImageView.ScaleType.FIT_CENTER);
            GradientDrawable fb = new GradientDrawable();
            fb.setCornerRadius(this.act.dp(6));
            fb.setColor(ios.dark ? 0x22FFFFFF : 0x10000000);
            fi.setBackground(fb);
            fi.setClipToOutline(true);
            fi.setOutlineProvider(android.view.ViewOutlineProvider.BACKGROUND);
            fi.setPadding(this.act.dp(2), this.act.dp(2), this.act.dp(2), this.act.dp(2));
            top.addView(fi, new LinearLayout.LayoutParams(this.act.dp(22), this.act.dp(22)));
        } else {
            TextView badge = new TextView(this.act);
            badge.setText((host.isEmpty() ? "V" : host.substring(0, 1)).toUpperCase());
            badge.setTextColor(-1);
            badge.setTextSize(11.0f);
            badge.setGravity(Gravity.CENTER);
            GradientDrawable bb = new GradientDrawable();
            bb.setShape(GradientDrawable.OVAL);
            bb.setColor(ios.getBLUE());
            badge.setBackground(bb);
            top.addView(badge, new LinearLayout.LayoutParams(this.act.dp(22), this.act.dp(22)));
        }
        TextView title = ios.text(titleOf(t), 12.5f, ios.getTEXT(), true);
        title.setSingleLine(true);
        title.setEllipsize(android.text.TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(0, -2, 1.0f);
        tlp.leftMargin = this.act.dp(8);
        top.addView(title, tlp);
        TextView x = new TextView(this.act);
        x.setText("\u2715");
        x.setTextColor(ios.getGRAY());
        x.setTextSize(14.0f);
        x.setGravity(Gravity.CENTER);
        x.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Tabs.this.closeTab(idx);
            }
        });
        top.addView(x, new LinearLayout.LayoutParams(this.act.dp(32), this.act.dp(32)));
        c.addView(top, new LinearLayout.LayoutParams(-1, -2));

        FrameLayout tbox = new FrameLayout(this.act);
        GradientDrawable tbg = new GradientDrawable();
        tbg.setCornerRadius(this.act.dp(14));
        tbg.setColor(ios.dark ? 0x22FFFFFF : 0x12000000);
        tbox.setBackground(tbg);
        tbox.setClipToOutline(true);
        tbox.setOutlineProvider(android.view.ViewOutlineProvider.BACKGROUND);
        Bitmap bm = thumb(t);
        if (bm != null) {
            ImageView iv = new ImageView(this.act);
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            iv.setImageBitmap(bm);
            tbox.addView(iv, new FrameLayout.LayoutParams(-1, -1));
        } else {
            TextView big = new TextView(this.act);
            big.setText((host.isEmpty() ? "V" : host.substring(0, 1)).toUpperCase());
            big.setTextSize(34.0f);
            big.setTextColor(ios.getGRAY());
            big.setGravity(Gravity.CENTER);
            tbox.addView(big, new FrameLayout.LayoutParams(-1, -1));
        }
        LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(-1, thumbH);
        tl.topMargin = this.act.dp(8);
        c.addView(tbox, tl);
        c.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Tabs.this.switchTo(idx);
            }
        });
        return c;
    }
}
