package com.ghost.browser;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaMetadataRetriever;
import android.view.Gravity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* The sheet that opens when you long-press an image or a video on a page. */
final class MediaSheet {
    static volatile long last = 0;

    private MediaSheet() {
    }

    static void show(final MainActivity act, String json) {
        long now = System.currentTimeMillis();
        if (now - last < 900) {
            return;
        }
        last = now;
        final String type;
        final String url;
        final String poster;
        final String page;
        try {
            JSONObject o = new JSONObject(json);
            type = o.optString("type", "image");
            url = o.optString("url", "");
            poster = o.optString("poster", "");
            page = o.optString("page", "");
        } catch (Exception e) {
            return;
        }
        if (page.startsWith(act.homeOrigin)) {
            return;
        }
        final boolean video = type.equals("video");
        final Ios ios = act.getIos();
        final String ua = act.getWeb().getSettings().getUserAgentString();
        final SheetHandle h = ios.sheetFit(act, video ? "Video" : "Image", 0.88f);

        LinearLayout box = new LinearLayout(act);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(act.dp(16), act.dp(6), act.dp(16), act.dp(8));

        FrameLayout thumbBox = new FrameLayout(act);
        GradientDrawable tbg = new GradientDrawable();
        tbg.setCornerRadius(act.dp(18));
        tbg.setColor(ios.dark ? 0x22FFFFFF : 0x14000000);
        thumbBox.setBackground(tbg);
        thumbBox.setClipToOutline(true);
        thumbBox.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        final ImageView iv = new ImageView(act);
        iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        thumbBox.addView(iv, new FrameLayout.LayoutParams(-1, -1));
        if (video) {
            TextView play = new TextView(act);
            play.setText("\u25B6");
            play.setTextColor(-1);
            play.setTextSize(20.0f);
            play.setGravity(Gravity.CENTER);
            GradientDrawable pbg = new GradientDrawable();
            pbg.setShape(GradientDrawable.OVAL);
            pbg.setColor(0x99000000);
            play.setBackground(pbg);
            thumbBox.addView(play, new FrameLayout.LayoutParams(act.dp(54), act.dp(54), Gravity.CENTER));
        }
        box.addView(thumbBox, new LinearLayout.LayoutParams(-1, act.dp(200)));

        String shownUrl = url.length() > 90 ? url.substring(0, 87) + "..." : url;
        final TextView nameTv = ios.text(video ? "Video" : "Image", 16.0f, ios.getTEXT(), true);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(-1, -2);
        nlp.topMargin = act.dp(14);
        box.addView(nameTv, nlp);
        final TextView infoTv = ios.text(url.isEmpty() ? "Streaming video" : "Checking file...", 13.0f, ios.getGRAY(), false);
        box.addView(infoTv, new LinearLayout.LayoutParams(-1, -2));
        TextView linkTv = ios.text(shownUrl, 11.5f, ios.getGRAY(), false);
        LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(-1, -2);
        llp.topMargin = act.dp(4);
        box.addView(linkTv, llp);

        final boolean streaming = url.isEmpty();
        final String[] mimeBox = {""};
        TextView dlBtn = ios.bigButton("Download", ios.getBLUE(), -1, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                if (streaming) {
                    act.toast("This video plays in pieces, so it can't be saved directly");
                    return Unit.INSTANCE;
                }
                h.getClose().invoke();
                act.handleDownload(url, ua, null, mimeBox[0], page);
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(-1, -2);
        blp.topMargin = act.dp(16);
        box.addView(dlBtn, blp);
        TextView copyBtn = ios.ghostButton("Copy link", new Function0<Unit>() {
            @Override
            public Unit invoke() {
                if (streaming) {
                    act.toast("No direct link for this video");
                    return Unit.INSTANCE;
                }
                ClipboardManager cm = (ClipboardManager) act.getSystemService("clipboard");
                cm.setPrimaryClip(ClipData.newPlainText("link", url));
                act.toast("Link copied");
                h.getClose().invoke();
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(-1, -2);
        clp.topMargin = act.dp(10);
        box.addView(copyBtn, clp);

        h.getBody().addView(box);
        h.getDialog().show();

        if (url.isEmpty() && poster.isEmpty()) {
            return;
        }
        final String thumbUrl = (video && !poster.isEmpty()) ? poster : url;
        new Thread(new Runnable() {
            @Override
            public void run() {
                final Bitmap bmp = loadThumb(thumbUrl, video && poster.isEmpty(), url, ua, page);
                final String[] info = url.isEmpty() || url.startsWith("data:") || url.startsWith("blob:") ? new String[]{"", "", ""} : Dl.probe(url, ua, page);
                act.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (!h.getDialog().isShowing()) {
                            return;
                        }
                        if (bmp != null) {
                            iv.setImageBitmap(bmp);
                        }
                        mimeBox[0] = info[0];
                        String nm = Dl.resolveName(url, null, info[0], null, null, 0);
                        if (!info[2].isEmpty()) {
                            nm = Dl.cleanName(info[2]);
                        }
                        nameTv.setText(nm);
                        StringBuilder sb = new StringBuilder();
                        String m = info[0].split(";")[0].trim();
                        if (!m.isEmpty()) {
                            sb.append(m.contains("/") ? m.substring(m.indexOf('/') + 1).toUpperCase(Locale.ROOT) : m);
                        }
                        if (!info[1].isEmpty()) {
                            try {
                                if (sb.length() > 0) {
                                    sb.append(" | ");
                                }
                                sb.append(Dl.size(Long.parseLong(info[1])));
                            } catch (Exception e) {
                                // ignore
                            }
                        }
                        infoTv.setText(sb.length() == 0 ? (video ? "Video" : "Image") : sb.toString());
                    }
                });
            }
        }).start();
    }

    private static Bitmap loadThumb(String thumbUrl, boolean frame, String videoUrl, String ua, String referer) {
        try {
            if (frame) {
                MediaMetadataRetriever r = new MediaMetadataRetriever();
                HashMap<String, String> hd = new HashMap<>();
                hd.put("User-Agent", ua);
                if (referer != null && !referer.isEmpty()) {
                    hd.put("Referer", referer);
                }
                String ck = android.webkit.CookieManager.getInstance().getCookie(videoUrl);
                if (ck != null) {
                    hd.put("Cookie", ck);
                }
                r.setDataSource(videoUrl, hd);
                Bitmap f = r.getFrameAtTime(1000000L);
                r.release();
                return f;
            }
            byte[] data;
            if (thumbUrl.startsWith("data:")) {
                kotlin.Pair<String, byte[]> p = Downloads.INSTANCE.fromDataUrl(thumbUrl);
                if (p == null) {
                    return null;
                }
                data = p.getSecond();
            } else {
                HttpURLConnection c = Dl.open(thumbUrl, ua, referer, 0, 12000);
                if (c.getResponseCode() >= 400) {
                    return null;
                }
                ByteArrayOutputStream bo = new ByteArrayOutputStream();
                try (InputStream in = c.getInputStream()) {
                    byte[] buf = new byte[32768];
                    int n;
                    while ((n = in.read(buf)) > 0 && bo.size() < 8 * 1024 * 1024) {
                        bo.write(buf, 0, n);
                    }
                }
                c.disconnect();
                data = bo.toByteArray();
            }
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(data, 0, data.length, o);
            int s = 1;
            while (o.outWidth / (s * 2) >= 700 && o.outHeight / (s * 2) >= 700) {
                s *= 2;
            }
            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = s;
            return BitmapFactory.decodeByteArray(data, 0, data.length, o2);
        } catch (Throwable t) {
            return null;
        }
    }
}
