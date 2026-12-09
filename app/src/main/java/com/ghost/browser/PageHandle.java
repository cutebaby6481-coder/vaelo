package com.ghost.browser;

import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
/* loaded from: classes3.dex */
public final class PageHandle {
    private final LinearLayout body;
    private final Function0<Unit> close;
    private final LinearLayout header;

    public PageHandle(LinearLayout header, LinearLayout body, Function0<Unit> close) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(close, "close");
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

    public final LinearLayout getHeader() {
        return this.header;
    }
}
