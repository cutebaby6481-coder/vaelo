package com.ghost.browser;

import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ios.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/ghost/browser/RowView;", "", "view", "Landroid/widget/LinearLayout;", "value", "Landroid/widget/TextView;", "(Landroid/widget/LinearLayout;Landroid/widget/TextView;)V", "getValue", "()Landroid/widget/TextView;", "getView", "()Landroid/widget/LinearLayout;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RowView {
    private final TextView value;
    private final LinearLayout view;

    public RowView(LinearLayout view, TextView value) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.value = value;
    }

    public final TextView getValue() {
        return this.value;
    }

    public final LinearLayout getView() {
        return this.view;
    }
}
