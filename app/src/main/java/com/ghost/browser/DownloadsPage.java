package com.ghost.browser;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.provider.Settings;
import android.util.LruCache;
import android.view.Gravity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.io.InputStream;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* The page listing every file Vaelo has downloaded, opened from Settings or from a download notification. */
final class DownloadsPage {
    private final MainActivity act;
    private FrameLayout overlay;
    private LinearLayout list;
    private TextView countTv;
    private String filter = "all";
    private String highlight;
    private final LruCache<String, Bitmap> thumbs = new LruCache<>(30);

    DownloadsPage(MainActivity act) {
        this.act = act;
    }

    boolean isOpen() {
        return this.overlay != null;
    }

    void close() {
        if (this.overlay != null) {
            this.act.root.removeView(this.overlay);
            this.overlay = null;
            this.act.downloadsOverlay = null;
            this.act.readThemeColor(this.act.getWeb());
            if (!this.act.getFabHidden() && this.act.customView == null) {
                this.act.fab.setVisibility(View.VISIBLE);
            }
        }
    }

    private static String category(String mime, String name) {
        String m = mime == null ? "" : mime.toLowerCase(Locale.ROOT);
        String n = name == null ? "" : name.toLowerCase(Locale.ROOT);
        if (m.startsWith("image/")) {
            return "images";
        }
        if (m.startsWith("video/")) {
            return "videos";
        }
        if (m.startsWith("audio/")) {
            return "audio";
        }
        if (m.equals("application/vnd.android.package-archive") || n.endsWith(".apk")) {
            return "apps";
        }
        if (m.contains("pdf") || m.contains("document") || m.contains("msword") || m.contains("spreadsheet") || m.contains("presentation") || m.startsWith("text/")
                || n.endsWith(".pdf") || n.endsWith(".doc") || n.endsWith(".docx") || n.endsWith(".xls") || n.endsWith(".xlsx") || n.endsWith(".ppt") || n.endsWith(".pptx") || n.endsWith(".txt")) {
            return "documents";
        }
        return "other";
    }

    private static String iconFor(String cat) {
        switch (cat) {
            case "images":
                return "image";
            case "videos":
                return "monitor";
            case "audio":
                return "radio";
            case "apps":
                return "code";
            case "documents":
                return "clipboard";
            default:
                return "download";
        }
    }

    void open(String highlightId) {
        if (this.overlay != null) {
            return;
        }
        this.highlight = highlightId;
        final Ios ios = this.act.getIos();
        FrameLayout ov = new FrameLayout(this.act);
        ov.setBackground(ios.pageBg());
        ov.setClickable(true);
        ov.setElevation(this.act.dp(70));
        LinearLayout col = new LinearLayout(this.act);
        col.setOrientation(LinearLayout.VERTICAL);
        ov.addView(col, new FrameLayout.LayoutParams(-1, -1));

        LinearLayout head = new LinearLayout(this.act);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(this.act.dp(16), this.act.statusBarTop() + this.act.dp(10), this.act.dp(16), this.act.dp(6));
        LinearLayout titles = new LinearLayout(this.act);
        titles.setOrientation(LinearLayout.VERTICAL);
        TextView title = ios.text("Downloads", 25.0f, ios.getTEXT(), true);
        title.setLetterSpacing(-0.02f);
        titles.addView(title);
        this.countTv = ios.text("", 13.0f, ios.getGRAY(), false);
        titles.addView(this.countTv);
        head.addView(titles, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView done = ios.medium("Done", 16.0f, ios.getBLUE());
        done.setPadding(this.act.dp(10), this.act.dp(8), this.act.dp(6), this.act.dp(8));
        done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DownloadsPage.this.close();
            }
        });
        head.addView(done);
        col.addView(head, new LinearLayout.LayoutParams(-1, -2));

        LinearLayout chips = new LinearLayout(this.act);
        chips.setOrientation(LinearLayout.HORIZONTAL);
        ScrollView chipScroll = new ScrollView(this.act);
        chipScroll.setHorizontalScrollBarEnabled(false);
        // ScrollView is vertical by default; use a plain HorizontalScrollView instead
        android.widget.HorizontalScrollView hsv = new android.widget.HorizontalScrollView(this.act);
        hsv.setHorizontalScrollBarEnabled(false);
        hsv.setPadding(this.act.dp(12), 0, this.act.dp(12), 0);
        String[][] cats = {{"all", "All"}, {"images", "Images"}, {"videos", "Videos"}, {"audio", "Audio"}, {"apps", "Apps"}, {"documents", "Documents"}, {"other", "Other"}};
        final TextView[] chipViews = new TextView[cats.length];
        for (int i = 0; i < cats.length; i++) {
            final String key = cats[i][0];
            TextView chip = ios.text(cats[i][1], 13.0f, ios.getTEXT(), false);
            chip.setPadding(this.act.dp(14), this.act.dp(8), this.act.dp(14), this.act.dp(8));
            LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(-2, -2);
            clp.rightMargin = this.act.dp(8);
            chipViews[i] = chip;
            final TextView[] all = chipViews;
            chip.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    DownloadsPage.this.filter = key;
                    for (TextView c : all) {
                        if (c != null) {
                            styleChip(ios, c, c == v);
                        }
                    }
                    DownloadsPage.this.refresh();
                }
            });
            chips.addView(chip, clp);
        }
        hsv.addView(chips);
        col.addView(hsv, new LinearLayout.LayoutParams(-1, -2));
        for (TextView c : chipViews) {
            styleChip(ios, c, "all".equals(this.filter) && c.getText().toString().equals("All"));
        }

        ScrollView sv = new ScrollView(this.act);
        sv.setVerticalScrollBarEnabled(false);
        this.list = new LinearLayout(this.act);
        this.list.setOrientation(LinearLayout.VERTICAL);
        this.list.setPadding(this.act.dp(16), this.act.dp(8), this.act.dp(16), this.act.dp(8));
        sv.addView(this.list, new android.view.ViewGroup.LayoutParams(-1, -2));
        col.addView(sv, new LinearLayout.LayoutParams(-1, 0, 1.0f));

        LinearLayout bar = new LinearLayout(this.act);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setPadding(this.act.dp(16), this.act.dp(8), this.act.dp(16), this.act.dp(16));
        TextView folder = ios.ghostButton("Open Vaelo folder", new Function0<Unit>() {
            @Override
            public Unit invoke() {
                DownloadsPage.this.openFolder();
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(0, -2, 1.0f);
        flp.rightMargin = this.act.dp(6);
        TextView clear = ios.ghostButton("Clear all", new Function0<Unit>() {
            @Override
            public Unit invoke() {
                DownloadsPage.this.confirmClearAll();
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams clp2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        clp2.leftMargin = this.act.dp(6);
        bar.addView(folder, flp);
        bar.addView(clear, clp2);
        col.addView(bar, new LinearLayout.LayoutParams(-1, -2));

        this.overlay = ov;
        this.act.downloadsOverlay = ov;
        this.act.root.addView(ov, new FrameLayout.LayoutParams(-1, -1));
        this.act.paintBar(new int[]{ios.pageTop()});
        this.act.fab.setVisibility(View.GONE);
        this.act.hideLoadProgress();
        refresh();
    }

    private void styleChip(Ios ios, TextView chip, boolean on) {
        chip.setBackground(on ? ios.pillGlass(ios.getBLUE(), ios.getBLUE()) : ios.pillGlass(ios.dark ? 0x26FFFFFF : 0x14000000, ios.CARD_LINE));
        chip.setTextColor(on ? -1 : ios.getTEXT());
    }

    private void refresh() {
        this.list.removeAllViews();
        ArrayList<DownloadsStore.Entry> all = DownloadsStore.all(this.act);
        ArrayList<DownloadsStore.Entry> shown = new ArrayList<>();
        for (DownloadsStore.Entry e : all) {
            if ("all".equals(this.filter) || category(e.mime, e.name).equals(this.filter)) {
                shown.add(e);
            }
        }
        this.countTv.setText(all.size() + (all.size() == 1 ? " file" : " files") + " \u00b7 " + Dl.size(DownloadsStore.totalSize(all)));
        if (shown.isEmpty()) {
            LinearLayout empty = new LinearLayout(this.act);
            empty.setOrientation(LinearLayout.VERTICAL);
            empty.setGravity(Gravity.CENTER_HORIZONTAL);
            empty.setPadding(0, this.act.dp(60), 0, 0);
            TextView t = this.act.getIos().text("No downloads yet", 15.0f, this.act.getIos().getGRAY(), false);
            empty.addView(t);
            this.list.addView(empty, new LinearLayout.LayoutParams(-1, -2));
            return;
        }
        for (DownloadsStore.Entry e : shown) {
            this.list.addView(row(e), new LinearLayout.LayoutParams(-1, -2));
        }
    }

    private View row(final DownloadsStore.Entry e) {
        final Ios ios = this.act.getIos();
        LinearLayout row = new LinearLayout(this.act);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(this.act.dp(10), this.act.dp(10), this.act.dp(8), this.act.dp(10));
        boolean hi = this.highlight != null && this.highlight.equals(e.id);
        row.setBackground(ios.glass(hi ? (ios.dark ? 0x3D0A84FF : 0x220A84FF) : ios.CARD, 18, hi ? ios.getBLUE() : ios.CARD_LINE));
        LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(-1, -2);
        rlp.bottomMargin = this.act.dp(8);

        FrameLayout tbox = new FrameLayout(this.act);
        GradientDrawable tbg = new GradientDrawable();
        tbg.setCornerRadius(this.act.dp(12));
        tbg.setColor(ios.dark ? 0x22FFFFFF : 0x10000000);
        tbox.setBackground(tbg);
        tbox.setClipToOutline(true);
        tbox.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        final ImageView iv = new ImageView(this.act);
        String cat = category(e.mime, e.name);
        if (cat.equals("images") || cat.equals("videos")) {
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            Bitmap cached = this.thumbs.get(e.id);
            if (cached != null) {
                iv.setImageBitmap(cached);
            } else {
                iv.setImageDrawable(Icons.INSTANCE.drawable(iconFor(cat), ios.getGRAY(), 2.0f));
                loadThumb(e, cat, iv);
            }
        } else {
            iv.setPadding(this.act.dp(12), this.act.dp(12), this.act.dp(12), this.act.dp(12));
            iv.setImageDrawable(Icons.INSTANCE.drawable(iconFor(cat), ios.getBLUE(), 2.0f));
        }
        tbox.addView(iv, new FrameLayout.LayoutParams(-1, -1));
        row.addView(tbox, new LinearLayout.LayoutParams(this.act.dp(48), this.act.dp(48)));

        LinearLayout mid = new LinearLayout(this.act);
        mid.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams mlp = new LinearLayout.LayoutParams(0, -2, 1.0f);
        mlp.leftMargin = this.act.dp(12);
        mlp.rightMargin = this.act.dp(6);
        TextView name = ios.medium(e.name.isEmpty() ? "Download" : e.name, 14.5f, ios.getTEXT());
        name.setMaxLines(1);
        name.setEllipsize(android.text.TextUtils.TruncateAt.MIDDLE);
        mid.addView(name);
        String sub = e.state.equals("failed")
                ? "Failed" + (e.fail.isEmpty() ? "" : " \u00b7 " + e.fail)
                : Dl.size(e.size) + " \u00b7 " + DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, Locale.getDefault()).format(new Date(e.time));
        TextView subTv = ios.text(sub, 12.0f, e.state.equals("failed") ? ios.getRED() : ios.getGRAY(), false);
        subTv.setMaxLines(1);
        subTv.setEllipsize(android.text.TextUtils.TruncateAt.END);
        mid.addView(subTv);
        row.addView(mid, mlp);

        TextView menu = ios.text("\u22ef", 20.0f, ios.getGRAY(), true);
        menu.setPadding(this.act.dp(10), this.act.dp(6), this.act.dp(6), this.act.dp(6));
        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DownloadsPage.this.rowMenu(e);
            }
        });
        row.addView(menu);

        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (e.state.equals("failed")) {
                    DownloadsPage.this.act.toast("This download failed and has nothing to open");
                    return;
                }
                DownloadsPage.this.openEntry(e);
            }
        });
        FrameLayout wrap = new FrameLayout(this.act);
        wrap.addView(row, new FrameLayout.LayoutParams(-1, -2));
        wrap.setLayoutParams(rlp);
        return wrap;
    }

    private void loadThumb(final DownloadsStore.Entry e, final String cat, final ImageView iv) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                Bitmap bmp = null;
                try {
                    Uri u = Uri.parse(e.uri);
                    if (cat.equals("images")) {
                        ContentResolver cr = DownloadsPage.this.act.getContentResolver();
                        BitmapFactory.Options o = new BitmapFactory.Options();
                        o.inJustDecodeBounds = true;
                        try (InputStream in = cr.openInputStream(u)) {
                            BitmapFactory.decodeStream(in, null, o);
                        }
                        int s = 1;
                        while (o.outWidth / (s * 2) >= 240 && o.outHeight / (s * 2) >= 240) {
                            s *= 2;
                        }
                        BitmapFactory.Options o2 = new BitmapFactory.Options();
                        o2.inSampleSize = s;
                        try (InputStream in2 = cr.openInputStream(u)) {
                            bmp = BitmapFactory.decodeStream(in2, null, o2);
                        }
                    } else {
                        MediaMetadataRetriever r = new MediaMetadataRetriever();
                        r.setDataSource(DownloadsPage.this.act, u);
                        bmp = r.getFrameAtTime(0);
                        r.release();
                    }
                } catch (Throwable t) {
                    bmp = null;
                }
                final Bitmap fb = bmp;
                if (fb != null) {
                    DownloadsPage.this.thumbs.put(e.id, fb);
                }
                DownloadsPage.this.act.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (fb != null && DownloadsPage.this.overlay != null) {
                            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            iv.setPadding(0, 0, 0, 0);
                            iv.setImageBitmap(fb);
                        }
                    }
                });
            }
        }).start();
    }

    private void openEntry(DownloadsStore.Entry e) {
        if (e.uri == null || e.uri.isEmpty()) {
            this.act.toast("This file can't be found anymore");
            return;
        }
        Uri u = Uri.parse(e.uri);
        String mime = e.mime == null || e.mime.isEmpty() ? "*/*" : e.mime;
        Intent v = new Intent(Intent.ACTION_VIEW);
        v.setDataAndType(u, mime);
        v.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            this.act.startActivity(Intent.createChooser(v, "Open with"));
        } catch (Exception ex) {
            this.act.toast("No app found to open this file");
        }
    }

    private void rowMenu(final DownloadsStore.Entry e) {
        final Ios ios = this.act.getIos();
        LinearLayout box = new LinearLayout(this.act);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(this.act.dp(10), this.act.dp(4), this.act.dp(10), this.act.dp(10));
        box.addView(ios.text(e.name, 15.0f, ios.getTEXT(), true));
        final SheetHandle h = ios.sheetFit(this.act, "Options", 0.42f);
        LinearLayout card = ios.card();
        card.addView(simpleRow(ios, "forward", "Share", new Function0<Unit>() {
            @Override
            public Unit invoke() {
                h.getClose().invoke();
                Intent send = new Intent(Intent.ACTION_SEND);
                send.setType(e.mime.isEmpty() ? "*/*" : e.mime);
                send.putExtra(Intent.EXTRA_STREAM, Uri.parse(e.uri));
                send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                DownloadsPage.this.act.startActivity(Intent.createChooser(send, "Share"));
                return Unit.INSTANCE;
            }
        }));
        card.addView(simpleRow(ios, "compass", "Open folder", new Function0<Unit>() {
            @Override
            public Unit invoke() {
                h.getClose().invoke();
                DownloadsPage.this.openFolder();
                return Unit.INSTANCE;
            }
        }));
        card.addView(simpleRow(ios, "trash", "Delete", new Function0<Unit>() {
            @Override
            public Unit invoke() {
                h.getClose().invoke();
                DownloadsStore.remove(DownloadsPage.this.act, e.id);
                DownloadsPage.this.refresh();
                return Unit.INSTANCE;
            }
        }));
        h.getBody().addView(card);
        h.getDialog().show();
    }

    private View simpleRow(Ios ios, String icon, String label, final Function0<Unit> onClick) {
        LinearLayout row = new LinearLayout(this.act);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(this.act.dp(10), this.act.dp(13), this.act.dp(10), this.act.dp(13));
        ImageView iv = new ImageView(this.act);
        iv.setImageDrawable(Icons.INSTANCE.drawable(icon, ios.getTEXT(), 2.0f));
        row.addView(iv, new LinearLayout.LayoutParams(this.act.dp(22), this.act.dp(22)));
        TextView tv = ios.text(label, 15.5f, ios.getTEXT(), false);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(-1, -2);
        tlp.leftMargin = this.act.dp(12);
        row.addView(tv, tlp);
        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onClick.invoke();
            }
        });
        return row;
    }

    private void openFolder() {
        try {
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setDataAndType(android.provider.MediaStore.Downloads.EXTERNAL_CONTENT_URI, "resource/folder");
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            this.act.startActivity(i);
        } catch (Exception e) {
            this.act.toast("Open your Files app and look for the Vaelo folder");
        }
    }

    private void confirmClearAll() {
        final Ios ios = this.act.getIos();
        java.util.ArrayList<AlertBtn> b = new java.util.ArrayList<>();
        b.add(new AlertBtn("Cancel", 0, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                return Unit.INSTANCE;
            }
        }));
        b.add(new AlertBtn("Clear", 2, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                DownloadsStore.clearAll(DownloadsPage.this.act);
                DownloadsPage.this.refresh();
                return Unit.INSTANCE;
            }
        }));
        ios.alert(this.act, "Clear all downloads?", "This removes every entry from this list. The files themselves are not deleted.", null, b, true).show();
    }
}
