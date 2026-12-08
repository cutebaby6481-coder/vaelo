package com.ghost.browser;

import android.app.Dialog;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ios.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/ghost/browser/SheetHandle;", "", "dialog", "Landroid/app/Dialog;", "header", "Landroid/widget/LinearLayout;", "body", "close", "Lkotlin/Function0;", "", "(Landroid/app/Dialog;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Lkotlin/jvm/functions/Function0;)V", "getBody", "()Landroid/widget/LinearLayout;", "getClose", "()Lkotlin/jvm/functions/Function0;", "getDialog", "()Landroid/app/Dialog;", "getHeader", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
