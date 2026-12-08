package com.ghost.browser;

import android.graphics.Path;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.PathParser;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Icons.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eR\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/ghost/browser/Icons;", "", "()V", "paths", "", "", "getPaths", "()Ljava/util/Map;", "drawable", "Landroid/graphics/drawable/Drawable;", "name", "color", "", "strokePx", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Icons {
    public static final Icons INSTANCE = new Icons();
    private static final Map<String, String> paths = MapsKt.mapOf(TuplesKt.to("back", "M15 5l-7 7 7 7"), TuplesKt.to("forward", "M9 5l7 7-7 7"), TuplesKt.to("refresh", "M20 12a8 8 0 1 1-2.6-5.9 M20 4v5h-5"), TuplesKt.to("home", "M4 11l8-7 8 7 M6 9.5V20h12V9.5 M10 20v-6h4v6"), TuplesKt.to("search", "M11 4a7 7 0 1 0 0 14 7 7 0 0 0 0-14z M16.5 16.5L21 21"), TuplesKt.to("globe", "M12 3a9 9 0 1 0 0 18 9 9 0 0 0 0-18z M3 12h18 M12 3c3.5 3.5 3.5 14.5 0 18 M12 3c-3.5 3.5-3.5 14.5 0 18"), TuplesKt.to("settings", "M4 8h9 M17 8h3 M4 16h3 M11 16h9 M13 8a2 2 0 1 0 4 0 2 2 0 1 0-4 0 M7 16a2 2 0 1 0 4 0 2 2 0 1 0-4 0"), TuplesKt.to("phone", "M8 2h8a2 2 0 0 1 2 2v16a2 2 0 0 1-2 2H8a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2z M11 18.5h2"), TuplesKt.to("plus", "M12 5v14 M5 12h14"), TuplesKt.to("monitor", "M4 5h16a1 1 0 0 1 1 1v10a1 1 0 0 1-1 1H4a1 1 0 0 1-1-1V6a1 1 0 0 1 1-1z M9 21h6 M12 17v4"), TuplesKt.to("pin", "M12 21s-7-6.5-7-12a7 7 0 0 1 14 0c0 5.5-7 12-7 12z M12 6.5a2.5 2.5 0 1 0 0 5 2.5 2.5 0 0 0 0-5z"), TuplesKt.to("signal", "M5 20v-4 M10 20v-8 M15 20V8 M20 20V4"), TuplesKt.to("fingerprint", "M12 4a7 7 0 0 0-7 7v2 M12 4a7 7 0 0 1 7 7v3 M12 8a3 3 0 0 0-3 3v3a6 6 0 0 1-1 3 M12 8a3 3 0 0 1 3 3v3a9 9 0 0 1-2 5 M12 12v3a12 12 0 0 1-2 5"), TuplesKt.to("battery", "M4 8h13a1 1 0 0 1 1 1v6a1 1 0 0 1-1 1H4a1 1 0 0 1-1-1V9a1 1 0 0 1 1-1z M21 11v2 M6 11v2 M9 11v2"), TuplesKt.to("radio", "M12 12h.01 M8.5 8.5a5 5 0 0 0 0 7 M15.5 8.5a5 5 0 0 1 0 7 M5.5 5.5a9 9 0 0 0 0 13 M18.5 5.5a9 9 0 0 1 0 13"), TuplesKt.to("compass", "M12 3a9 9 0 1 0 0 18 9 9 0 0 0 0-18z M15.5 8.5l-2 5-5 2 2-5z"), TuplesKt.to("clipboard", "M9 3.5h6v3H9z M8 5H7a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V7a2 2 0 0 0-2-2h-1"), TuplesKt.to("camera", "M4 7h3l2-3h6l2 3h3a1 1 0 0 1 1 1v10a1 1 0 0 1-1 1H4a1 1 0 0 1-1-1V8a1 1 0 0 1 1-1z M12 10a3.5 3.5 0 1 0 0 7 3.5 3.5 0 0 0 0-7z"), TuplesKt.to("copy", "M9 9h10a1 1 0 0 1 1 1v10a1 1 0 0 1-1 1H9a1 1 0 0 1-1-1V10a1 1 0 0 1 1-1z M5 15H4a1 1 0 0 1-1-1V4a1 1 0 0 1 1-1h10a1 1 0 0 1 1 1v1"), TuplesKt.to("trash", "M4 7h16 M9 7V4h6v3 M6 7l1 13h10l1-13 M10 11v5 M14 11v5"), TuplesKt.to("code", "M8 7l-5 5 5 5 M16 7l5 5-5 5 M14 4l-4 16"), TuplesKt.to("check", "M12 3a9 9 0 1 0 0 18 9 9 0 0 0 0-18z M8 12l3 3 5-6"), TuplesKt.to("shield", "M12 3l8 3v6c0 5-3.5 8-8 9-4.5-1-8-4-8-9V6z M9 12l2 2 4-4"), TuplesKt.to("block", "M12 3a9 9 0 1 0 0 18 9 9 0 0 0 0-18z M5.6 5.6l12.8 12.8"), TuplesKt.to("eyeoff", "M3 3l18 18 M10.6 6.1A10 10 0 0 1 12 6c5 0 8.5 4 9.5 6a14 14 0 0 1-2.6 3.4 M6.5 7.7A14 14 0 0 0 2.5 12c1 2 4.5 6 9.5 6 1.2 0 2.3-.2 3.3-.6"), TuplesKt.to("lock", "M6 11h12a1 1 0 0 1 1 1v8a1 1 0 0 1-1 1H6a1 1 0 0 1-1-1v-8a1 1 0 0 1 1-1z M8 11V8a4 4 0 0 1 8 0v3"), TuplesKt.to("dice", "M5 3h14a2 2 0 0 1 2 2v14a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2z M8 8h.01 M16 8h.01 M12 12h.01 M8 16h.01 M16 16h.01"), TuplesKt.to("image", "M5 4h14a2 2 0 0 1 2 2v12a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V6a2 2 0 0 1 2-2z M8.5 8.5a1.5 1.5 0 1 0 0 3 1.5 1.5 0 0 0 0-3z M21 16l-5-5-8 8"), TuplesKt.to("textsize", "M3 19l5-14 5 14 M4.8 14h6.4 M15 19l3-8 3 8 M16.2 16.5h3.6"), TuplesKt.to("warn", "M12 3l10 18H2z M12 10v5 M12 18h.01"));

    private Icons() {
    }

    public final Map<String, String> getPaths() {
        return paths;
    }

    public static /* synthetic */ Drawable drawable$default(Icons icons, String str, int i, float f, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = 2.0f;
        }
        return icons.drawable(str, i, f);
    }

    public final Drawable drawable(String name, int color, float strokePx) {
        Intrinsics.checkNotNullParameter(name, "name");
        String d = paths.get(name);
        if (d == null) {
            String str = paths.get("settings");
            Intrinsics.checkNotNull(str);
            d = str;
        }
        Path p = PathParser.createPathFromPathData(d);
        Intrinsics.checkNotNullExpressionValue(p, "createPathFromPathData(...)");
        return new IconDrawable(p, color, strokePx);
    }
}
