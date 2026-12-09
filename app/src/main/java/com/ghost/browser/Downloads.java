package com.ghost.browser;

import android.app.DownloadManager;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.webkit.CookieManager;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import java.io.File;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: Downloads.kt */
/* loaded from: classes3.dex */
public final class Downloads {
    public static final Downloads INSTANCE = new Downloads();

    private Downloads() {
    }

    private final String cleanName(String raw, String mime) {
        String ext;
        String n = StringsKt.trim((CharSequence) new Regex("[\\\\/:*?\"<>|]").replace(raw, "_")).toString();
        if (n.length() == 0) {
            n = "download-" + System.currentTimeMillis();
        }
        return (KX.contains$default((CharSequence) n, '.', false, 2, (Object) null) || (ext = MimeTypeMap.getSingleton().getExtensionFromMimeType(mime)) == null) ? n : n + "." + ext;
    }

    public final String saveBytes(Context ctx, String rawName, String rawMime, byte[] data) {
        OutputStream out;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(rawName, "rawName");
        Intrinsics.checkNotNullParameter(rawMime, "rawMime");
        Intrinsics.checkNotNullParameter(data, "data");
        String mime = StringsKt.isBlank(rawMime) ? "application/octet-stream" : rawMime;
        String name = cleanName(rawName, mime);
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentValues cv = new ContentValues();
                cv.put("_display_name", name);
                cv.put("mime_type", mime);
                cv.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
                cv.put("is_pending", (Integer) 1);
                Uri uri = ctx.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
                if (uri == null || (out = ctx.getContentResolver().openOutputStream(uri)) == null) {
                    return null;
                }
                OutputStream outputStream = out;
                try {
                    OutputStream it = outputStream;
                    it.write(data);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, null);
                    ContentValues done = new ContentValues();
                    done.put("is_pending", (Integer) 0);
                    ctx.getContentResolver().update(uri, done, null, null);
                    return "Download/" + name;
                } finally {
                }
            } else {
                File dir = ctx.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
                if (dir == null) {
                    dir = ctx.getFilesDir();
                }
                dir.mkdirs();
                File f = new File(dir, name);
                int i = 1;
                while (f.exists()) {
                    f = new File(dir, "(" + i + ") " + name);
                    i++;
                }
                FilesKt.writeBytes(f, data);
                return f.getAbsolutePath();
            }
        } catch (Exception e) {
            return null;
        }
    }

    public final String startHttp(Context ctx, String url, String ua, String cd, String mime) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(url, "url");
        String guessFileName = URLUtil.guessFileName(url, cd, mime);
        Intrinsics.checkNotNullExpressionValue(guessFileName, "guessFileName(...)");
        String name = cleanName(guessFileName, mime == null ? "" : mime);
        DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url));
        String str = mime;
        if (!(str == null || StringsKt.isBlank(str))) {
            req.setMimeType(mime);
        }
        String ck = CookieManager.getInstance().getCookie(url);
        String str2 = ck;
        if (!(str2 == null || str2.length() == 0)) {
            req.addRequestHeader("Cookie", ck);
        }
        String str3 = ua;
        if (!(str3 == null || str3.length() == 0)) {
            req.addRequestHeader("User-Agent", ua);
        }
        req.setNotificationVisibility(1);
        if (Build.VERSION.SDK_INT >= 29) {
            req.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, name);
        } else {
            req.setDestinationInExternalFilesDir(ctx, Environment.DIRECTORY_DOWNLOADS, name);
        }
        Object systemService = ctx.getSystemService("download");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        DownloadManager dm = (DownloadManager) systemService;
        dm.enqueue(req);
        return name;
    }

    public final Pair<String, byte[]> fromDataUrl(String url) {
        byte[] bytes;
        Intrinsics.checkNotNullParameter(url, "url");
        int comma = KX.indexOf$default((CharSequence) url, ',', 0, false, 6, (Object) null);
        if (!KX.startsWith$default(url, "data:", false, 2, (Object) null) || comma < 0) {
            return null;
        }
        String head = url.substring(5, comma);
        Intrinsics.checkNotNullExpressionValue(head, "substring(...)");
        String body = url.substring(comma + 1);
        Intrinsics.checkNotNullExpressionValue(body, "substring(...)");
        String mime = KX.substringBefore$default(head, ';', (String) null, 2, (Object) null);
        if (StringsKt.isBlank(mime)) {
            mime = "text/plain";
        }
        if (KX.endsWith$default(head, ";base64", false, 2, (Object) null)) {
            bytes = Base64.decode(body, 0);
        } else {
            String decode = Uri.decode(body);
            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
            bytes = decode.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        return new Pair<>(mime, bytes);
    }
}
