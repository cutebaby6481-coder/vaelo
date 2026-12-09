package com.ghost.browser;

import android.app.Dialog;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ios.kt */
/* loaded from: classes3.dex */
public final class SheetHandle {
    private final LinearLayout body;
    private final Function0<Unit> close;
    private final Dialog dialog;
    private final LinearLayout header;

    public SheetHandle(Dialog dialog, LinearLayout header, LinearLayout body, Function0<Unit> close) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(close, "close");
        this.dialog = dialog;
        this.header = header;
        this.body = body;
        this.close = close;
    }

    public final LinearLayout getBody() {
        return this.body;
    }

    public final Function0<Unit> getClose() {
        return this.close;
    }

    public final Dialog getDialog() {
        return this.dialog;
    }

    public final LinearLayout getHeader() {
        return this.header;
    }
}
