package com.ghost.browser;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* Window background that paints the status bar area with colors sampled from the page (left to right). */
final class StatusBg extends Drawable {
    private final Paint p = new Paint();
    private int[] cols = {-1};
    private int rest = -1;
    private int top = 0;

    void set(int[] c, int restColor, int topPx) {
        this.cols = c;
        this.rest = restColor;
        this.top = topPx;
        invalidateSelf();
    }

    @Override
    public void draw(Canvas cv) {
        Rect b = getBounds();
        this.p.setColor(this.rest);
        cv.drawRect(b, this.p);
        int n = this.cols.length;
        int w = b.width();
        for (int i = 0; i < n; i++) {
            this.p.setColor(this.cols[i]);
            int l = b.left + ((w * i) / n);
            int r = i == n - 1 ? b.right : b.left + ((w * (i + 1)) / n);
            cv.drawRect(l, b.top, r, b.top + this.top, this.p);
        }
    }

    @Override
    public void setAlpha(int a) {
    }

    @Override
    public void setColorFilter(ColorFilter f) {
    }

    @Override
    public int getOpacity() {
        return PixelFormat.OPAQUE;
    }
}
