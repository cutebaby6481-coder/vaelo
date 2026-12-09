package com.ghost.browser;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Icons.kt */
/* loaded from: classes3.dex */
public final class IconDrawable extends Drawable {
    private final Paint paint;
    private final Path path;
    private final float stroke;

    public IconDrawable(Path path, int color, float stroke) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.stroke = stroke;
        this.paint = new Paint(1);
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint.setStrokeJoin(Paint.Join.ROUND);
        this.paint.setColor(color);
        this.paint.setStrokeWidth(this.stroke);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect b = getBounds();
        Intrinsics.checkNotNullExpressionValue(b, "getBounds(...)");
        if (b.width() <= 0 || b.height() <= 0) {
            return;
        }
        float s = Math.min(b.width(), b.height()) / 24.0f;
        canvas.save();
        canvas.translate(b.left + ((b.width() - (s * 24.0f)) / 2.0f), b.top + ((b.height() - (24.0f * s)) / 2.0f));
        canvas.scale(s, s);
        canvas.drawPath(this.path, this.paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.paint.setAlpha(alpha);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf) {
        this.paint.setColorFilter(cf);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        return -3;
    }
}
