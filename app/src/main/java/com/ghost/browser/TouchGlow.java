package com.ghost.browser;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/** A soft circle of light that follows a finger across a glass surface, like light catching the touch point. */
final class TouchGlow extends Drawable {
    private float cx = -1.0f;
    private float cy = -1.0f;
    private float a = 0.0f;
    private float radiusPx = 60.0f;
    private final boolean dark;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    TouchGlow(boolean dark) {
        this.dark = dark;
    }

    void setRadiusPx(float r) {
        this.radiusPx = r;
    }

    void setCenter(float x, float y) {
        this.cx = x;
        this.cy = y;
    }

    void setGlow(float alpha) {
        this.a = alpha;
    }

    @Override
    public void draw(Canvas c) {
        if (this.a <= 0.01f || this.cx < 0.0f) {
            return;
        }
        int core = this.dark ? 0xFFFFFFFF : 0xFFFFFFFF;
        int peak = (int) (this.a * (this.dark ? 150 : 110));
        this.paint.setShader(new RadialGradient(this.cx, this.cy, Math.max(this.radiusPx, 1.0f),
                new int[]{Color.argb(peak, 255, 255, 255), Color.argb(0, 255, 255, 255)},
                new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        c.drawRect(getBounds(), this.paint);
    }

    @Override
    public void setAlpha(int alpha) {
    }

    @Override
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }
}
