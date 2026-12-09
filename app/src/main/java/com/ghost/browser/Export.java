package com.ghost.browser;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: DevTools.kt */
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
            i.setType("text/plain");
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
        String where = Downloads.INSTANCE.saveBytes(act, str, "text/plain", bytes);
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
