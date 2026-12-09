package com.ghost.browser;

import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ios.kt */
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
