package com.ghost.browser;

import android.content.Context;
import android.view.View;
import android.widget.ScrollView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ios.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/ghost/browser/MaxHeightScroll;", "Landroid/widget/ScrollView;", "ctx", "Landroid/content/Context;", "maxPx", "", "(Landroid/content/Context;I)V", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
