package com.ghost.browser;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;

/* A vertical LinearLayout that wraps its content but never grows past maxPx (or the space left above the keyboard). */
final class MaxHeightLinear extends LinearLayout {
    private final int maxPx;

    MaxHeightLinear(Context ctx, int maxPx) {
        super(ctx);
        this.maxPx = maxPx;
    }

    @Override
    protected void onMeasure(int widthSpec, int heightSpec) {
        int mode = View.MeasureSpec.getMode(heightSpec);
        int size = View.MeasureSpec.getSize(heightSpec);
        int cap = mode == View.MeasureSpec.UNSPECIFIED ? this.maxPx : Math.min(this.maxPx, size);
        super.onMeasure(widthSpec, View.MeasureSpec.makeMeasureSpec(cap, View.MeasureSpec.AT_MOST));
    }
}
