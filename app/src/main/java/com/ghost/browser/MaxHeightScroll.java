package com.ghost.browser;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ios.kt */
/* loaded from: classes3.dex */
public final class MaxHeightScroll extends ScrollView {
    private final int maxPx;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaxHeightScroll(Context ctx, int maxPx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.maxPx = maxPx;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.maxPx, Integer.MIN_VALUE));
    }
}
