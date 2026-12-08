package com.ghost.browser;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import androidx.webkit.internal.AssetHelper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: DevTools.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\r\u001a\u00020\b¨\u0006\u000e"}, d2 = {"Lcom/ghost/browser/Export;", "", "()V", "copy", "", "act", "Lcom/ghost/browser/MainActivity;", "text", "", "save", "prefix", "share", "title", "stamp", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Export {
    public static final Export INSTANCE = new Export();

    private Export() {
    }

    public final String stamp() {
        String format = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final void share(MainActivity act, String title, String text) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Intent i = new Intent("android.intent.action.SEND");
            i.setType(AssetHelper.DEFAULT_MIME_TYPE);
            i.putExtra("android.intent.extra.SUBJECT", title);
            i.putExtra("android.intent.extra.TEXT", text);
            act.startActivity(Intent.createChooser(i, title));
        } catch (Exception e) {
            act.toast("Could not share");
        }
    }

    public final void save(MainActivity act, String prefix, String text) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(text, "text");
        String str = prefix + "-" + stamp() + ".txt";
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String where = Downloads.INSTANCE.saveBytes(act, str, AssetHelper.DEFAULT_MIME_TYPE, bytes);
        act.toast(where != null ? "Saved: " + where : "Could not save the file");
    }

    public final void copy(MainActivity act, String text) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Object systemService = act.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager cm = (ClipboardManager) systemService;
            cm.setPrimaryClip(ClipData.newPlainText("vaelo", text));
            act.toast("Copied");
        } catch (Exception e) {
            act.toast("Could not copy");
        }
    }
}
