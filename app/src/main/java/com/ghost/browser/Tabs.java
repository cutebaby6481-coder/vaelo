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
    }

    private final MainActivity act;
    private final File dir;
    final ArrayList<Tab> list = new ArrayList<>();
    int cur = 0;
    boolean pendingClear = false;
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
            WebView w = this.act.getWeb();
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

    boolean restoreState(Tab t) {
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
            return bundle != null && this.act.getWeb().restoreState(bundle) != null;
        } catch (Throwable e) {
            return false;
        } finally {
            p.recycle();
        }
    }

    /** Opens the saved page of the current tab (used at app start). */
    void restoreCurrent() {
        Tab t = current();
        if (!restoreState(t)) {
            this.act.getWeb().loadUrl(t.url == null || t.url.isEmpty() ? this.act.homeUrl : t.url);
        }
    }

    void onPageFinished(WebView view, String url) {
        Tab t = current();
        if (this.pendingClear) {
            this.pendingClear = false;
            view.clearHistory();
        }
        if (url != null && !url.isEmpty()) {
            t.url = url;
        }
        String title = view.getTitle();
        t.title = title == null ? "" : title;
        save();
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
        saveState(current());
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
    void newTab() {
        saveState(current());
        Tab t = new Tab();
        t.url = this.act.homeUrl;
        this.list.add(t);
        this.cur = this.list.size() - 1;
        this.pendingClear = true;
        close();
        this.act.getWeb().loadUrl(this.act.homeUrl);
        save();
    }

    void switchTo(int idx) {
        if (idx < 0 || idx >= this.list.size()) {
            return;
        }
        if (idx != this.cur) {
            saveState(current());
            this.cur = idx;
            Tab t = current();
            close();
            if (!restoreState(t)) {
                this.act.getWeb().loadUrl(t.url == null || t.url.isEmpty() ? this.act.homeUrl : t.url);
            }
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
        new File(this.dir, "state-" + gone.id + ".bin").delete();
        new File(this.dir, "thumb-" + gone.id + ".jpg").delete();
        this.cache.remove(gone.id);
        boolean wasCurrent = idx == this.cur;
        this.list.remove(idx);
        if (this.list.isEmpty()) {
            Tab t = new Tab();
            t.url = this.act.homeUrl;
            this.list.add(t);
            this.cur = 0;
            this.pendingClear = true;
            close();
            this.act.getWeb().loadUrl(this.act.homeUrl);
        } else if (wasCurrent) {
            this.cur = Math.min(idx, this.list.size() - 1);
            Tab t = current();
            close();
            if (!restoreState(t)) {
                this.act.getWeb().loadUrl(t.url == null || t.url.isEmpty() ? this.act.homeUrl : t.url);
            }
        } else {
            if (idx < this.cur) {
                this.cur--;
            }
            build();
        }
        save();
    }

    void closeAll() {
        for (Tab t : this.list) {
            new File(this.dir, "state-" + t.id + ".bin").delete();
            new File(this.dir, "thumb-" + t.id + ".jpg").delete();
            this.cache.remove(t.id);
        }
        this.list.clear();
        Tab t = new Tab();
        t.url = this.act.homeUrl;
        this.list.add(t);
        this.cur = 0;
        this.pendingClear = true;
        close();
        this.act.getWeb().loadUrl(this.act.homeUrl);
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
        TextView done = pill("Done", ios.getBLUE(), -1);
        done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Tabs.this.close();
            }
        });
        head.addView(done);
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

        LinearLayout bar = new LinearLayout(this.act);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER);
        bar.setPadding(this.act.dp(16), this.act.dp(10), this.act.dp(16), this.act.dp(14));
        TextView closeAll = pill("Close all", ios.dark ? 0x33FFFFFF : 0x14000000, ios.getTEXT());
        closeAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Tabs.this.closeAll();
            }
        });
        TextView add = pill("+  New tab", ios.getBLUE(), -1);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Tabs.this.newTab();
            }
        });
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(0, -2, 1.0f);
        alp.rightMargin = this.act.dp(6);
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(0, -2, 1.0f);
        blp.leftMargin = this.act.dp(6);
        bar.addView(closeAll, alp);
        bar.addView(add, blp);
        col.addView(bar, new LinearLayout.LayoutParams(-1, -2));

        this.overlay = ov;
        this.act.root.addView(ov, new FrameLayout.LayoutParams(-1, -1));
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
