package com.ghost.browser;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: Ios.kt */
/* loaded from: classes3.dex */
public final class Ios {
    final int ACC1;
    final int ACC2;
    final int BG;
    final int BLUE;
    final int CARD;
    final int CARD_LINE;
    final int CHEV;
    final int DLG;
    final int GRAY;
    final int GREEN;
    final int INDIGO;
    final int LABEL;
    final int LINE;
    final int MATCH;
    Typeface MEDIUM;
    Typeface REG;
    Typeface BOLD;
    final int ORANGE;
    final int PINK;
    final int PRESS;
    final int PURPLE;
    final int RED;
    final int SHEET;
    final int SOFT;
    final int SW_OFF;
    boolean lowEnd;
    boolean userLite;

    public final boolean getLowEnd() {
        return this.lowEnd;
    }

    /** True when effects should be reduced: either this phone looks weak, or the person turned "Reduce effects" on. */
    public final boolean getLite() {
        return this.lowEnd || this.userLite;
    }

    public final void setUserLite(boolean v) {
        this.userLite = v;
    }
    final int TEAL;
    final int TEXT;
    final int WRAP;
    final Context ctx;
    final boolean dark;

    public Ios(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.ctx = ctx;
        this.dark = (this.ctx.getResources().getConfiguration().uiMode & 48) == 32;
        this.ACC1 = -13978896;
        this.ACC2 = -13991952;
        this.BLUE = -13391627;
        this.GREEN = -13643142;
        this.ORANGE = -22733;
        this.TEAL = -13586233;
        this.INDIGO = -10785552;
        this.PURPLE = -7643914;
        this.PINK = -45683;
        this.RED = this.dark ? -38302 : -1751748;
        this.BG = this.dark ? -16052974 : -854534;
        this.TEXT = this.dark ? -854792 : -15459802;
        this.GRAY = this.dark ? -7629915 : -8550761;
        this.LABEL = this.dark ? -9208689 : -7695450;
        this.LINE = this.dark ? 318767103 : 252321340;
        this.CHEV = this.dark ? -10590342 : -5721922;
        try {
            android.app.ActivityManager am = (android.app.ActivityManager) ctx.getSystemService("activity");
            android.app.ActivityManager.MemoryInfo mi = new android.app.ActivityManager.MemoryInfo();
            am.getMemoryInfo(mi);
            this.lowEnd = am.isLowRamDevice() || mi.totalMem < 4700000000L;
        } catch (Throwable t) {
            this.lowEnd = false;
        }
        boolean blurOk = Build.VERSION.SDK_INT >= 31;
        this.CARD = this.dark ? 0x24FFFFFF : (blurOk ? 0xB8FFFFFF : 0xE6FFFFFF);
        this.CARD_LINE = this.dark ? 0x33FFFFFF : 0xCCFFFFFF;
        this.PRESS = this.dark ? 419430399 : 235544124;
        this.SW_OFF = this.dark ? -12959925 : -2696220;
        this.SHEET = this.dark ? (blurOk ? 0xCC14161C : 0xF214161C) : (blurOk ? 0xC8F2F4FA : 0xF2F2F4FA);
        this.DLG = this.dark ? (blurOk ? 0xD0181A21 : 0xF2181A21) : (blurOk ? 0xD2FFFFFF : 0xF5FFFFFF);
        this.SOFT = this.dark ? 201326591 : 151658044;
        this.MATCH = -1;
        this.WRAP = -2;
        applyFont(false);
    }

    /** phone = true uses the font set on the phone; false uses the app's own font (Inter). */
    final void applyFont(boolean phone) {
        if (!phone) {
            try {
                android.content.res.AssetManager am = this.ctx.getAssets();
                this.REG = Typeface.createFromAsset(am, "assets/fonts/Inter-Regular.ttf");
                this.MEDIUM = Typeface.createFromAsset(am, "assets/fonts/Inter-Medium.ttf");
                this.BOLD = Typeface.createFromAsset(am, "assets/fonts/Inter-SemiBold.ttf");
                return;
            } catch (Throwable t) {
                // fall back to the phone font
            }
        }
        this.REG = Typeface.create("sans-serif", 0);
        this.MEDIUM = Typeface.create("sans-serif-medium", 0);
        this.BOLD = Typeface.create("sans-serif", 1);
    }

    /** First color of the page background gradient (used to tint the status bar). */
    final int pageTop() {
        return this.dark ? 0xFF0A1226 : 0xFFE6EFFF;
    }

    public final Context getCtx() {
        return this.ctx;
    }

    public final boolean getDark() {
        return this.dark;
    }

    public final int getACC1() {
        return this.ACC1;
    }

    public final int getACC2() {
        return this.ACC2;
    }

    public final int getBLUE() {
        return this.BLUE;
    }

    public final int getGREEN() {
        return this.GREEN;
    }

    public final int getORANGE() {
        return this.ORANGE;
    }

    public final int getTEAL() {
        return this.TEAL;
    }

    public final int getINDIGO() {
        return this.INDIGO;
    }

    public final int getPURPLE() {
        return this.PURPLE;
    }

    public final int getPINK() {
        return this.PINK;
    }

    public final int getRED() {
        return this.RED;
    }

    public final int getBG() {
        return this.BG;
    }

    public final int getTEXT() {
        return this.TEXT;
    }

    public final int getGRAY() {
        return this.GRAY;
    }

    public final int getLABEL() {
        return this.LABEL;
    }

    public final int getLINE() {
        return this.LINE;
    }

    public final int getCHEV() {
        return this.CHEV;
    }

    public final int dp(int v) {
        return (int) (v * this.ctx.getResources().getDisplayMetrics().density);
    }

    final int hairPx() {
        return Math.max(1, (int) (this.ctx.getResources().getDisplayMetrics().density * 0.9f));
    }

    final int lighten(int c, float f) {
        int r = (int) (Color.red(c) + ((255 - Color.red(c)) * f));
        int g = (int) (Color.green(c) + ((255 - Color.green(c)) * f));
        int b = (int) (Color.blue(c) + ((255 - Color.blue(c)) * f));
        return Color.argb(Color.alpha(c), r, g, b);
    }

    public final GradientDrawable rounded(int color, int radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    public final GradientDrawable gradient(int c1, int c2, int radiusDp) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{c1, c2});
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    public final GradientDrawable grad2(int base, int radiusDp) {
        return gradient(lighten(base, 0.28f), base, radiusDp);
    }

    public final GradientDrawable accent(int radiusDp) {
        return gradient(this.ACC1, this.ACC2, radiusDp);
    }

    public final GradientDrawable pageBg() {
        int[] c = this.dark ? new int[]{0xFF0A1226, 0xFF120E2A, 0xFF1B0F22} : new int[]{0xFFE6EFFF, 0xFFEFE9FF, 0xFFFCEAF2};
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, c);
        g.setGradientType(0);
        return g;
    }

    /** A thin, bright curved highlight along the top edge: the "Liquid Glass" sheen. */
    /**
     * A diagonal band of light that periodically sweeps across a glass surface -- the
     * "catching the light" shimmer Liquid Glass surfaces have. Cheap: one static gradient
     * Drawable, just translated across the view, and it fully stops (no timers at all)
     * once Reduce effects is on or the surface is off screen.
     */
    final void shimmer(View host, int radiusDp) {
        if (getLite()) {
            return;
        }
        final FrameLayout wrap = host instanceof FrameLayout ? (FrameLayout) host : null;
        ViewGroup parent = (host.getParent() instanceof ViewGroup) ? (ViewGroup) host.getParent() : null;
        final View band = new View(this.ctx);
        int w = Math.max(dp(140), 1);
        LinearGradient lg = new LinearGradient(0, 0, w, 0,
                new int[]{0x00FFFFFF, this.dark ? 0x2EFFFFFF : 0x4DFFFFFF, this.dark ? 0x59FFFFFF : 0x80FFFFFF, this.dark ? 0x2EFFFFFF : 0x4DFFFFFF, 0x00FFFFFF},
                new float[]{0.0f, 0.35f, 0.5f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
        final android.graphics.Paint p = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        p.setShader(lg);
        android.graphics.drawable.ShapeDrawable sd = new android.graphics.drawable.ShapeDrawable(new android.graphics.drawable.shapes.RectShape());
        sd.getPaint().set(p);
        band.setBackground(sd);
        band.setRotation(-18.0f);
        band.setAlpha(0.0f);
        if (host instanceof ViewGroup) {
            ((ViewGroup) host).addView(band, new FrameLayout.LayoutParams(w, -1));
        } else if (parent != null) {
            return;
        }
        final int bandW = w;
        final Runnable[] loop = new Runnable[1];
        loop[0] = new Runnable() {
            @Override
            public void run() {
                if (band.getWindowToken() == null || !band.isAttachedToWindow()) {
                    return;
                }
                int hostW = host.getWidth();
                if (hostW <= 0) {
                    band.postDelayed(loop[0], 400L);
                    return;
                }
                band.setTranslationX(-bandW * 1.4f);
                band.setAlpha(1.0f);
                band.animate().translationX(hostW + bandW * 0.4f).setDuration(1100L)
                        .setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator())
                        .withEndAction(new Runnable() {
                            @Override
                            public void run() {
                                if (band.isAttachedToWindow()) {
                                    band.postDelayed(loop[0], 4200L);
                                }
                            }
                        }).start();
            }
        };
        band.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            @Override
            public void onViewAttachedToWindow(View v) {
                band.postDelayed(loop[0], 500L);
            }

            @Override
            public void onViewDetachedFromWindow(View v) {
                band.animate().cancel();
                band.removeCallbacks(loop[0]);
            }
        });
    }

    final View sheen(int radiusDp) {
        View v = new View(this.ctx);
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{0x00FFFFFF, (this.dark ? 0x59FFFFFF : 0x99FFFFFF), 0x00FFFFFF});
        g.setCornerRadii(new float[]{dp(radiusDp), dp(radiusDp), dp(radiusDp), dp(radiusDp), 0, 0, 0, 0});
        v.setBackground(g);
        return v;
    }

    /** A soft squash-and-spring press, with a glow that follows the finger -- the "Liquid Glass" touch feel. */
    final void liquidPress(final View v) {
        final TouchGlow glow = new TouchGlow(this.dark);
        glow.setRadiusPx(Math.max(v.getWidth(), dp(70)));
        v.setForeground(glow);
        v.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, android.view.MotionEvent e) {
                switch (e.getActionMasked()) {
                    case android.view.MotionEvent.ACTION_DOWN:
                        glow.setRadiusPx(Math.max(view.getWidth(), dp(70)));
                        glow.setCenter(e.getX(), e.getY());
                        glow.setGlow(1.0f);
                        view.invalidate();
                        view.animate().cancel();
                        view.animate().scaleX(0.95f).scaleY(0.90f).setDuration(90L).start();
                        break;
                    case android.view.MotionEvent.ACTION_MOVE: {
                        glow.setCenter(e.getX(), e.getY());
                        view.invalidate();
                        float w = Math.max(1, view.getWidth());
                        float hh = Math.max(1, view.getHeight());
                        float dx = (e.getX() - w / 2f) / w;
                        float dy = (e.getY() - hh / 2f) / hh;
                        float maxNudge = dp(3);
                        view.setTranslationX(Math.max(-maxNudge, Math.min(maxNudge, dx * maxNudge * 2)));
                        view.setTranslationY(Math.max(-maxNudge, Math.min(maxNudge, dy * maxNudge * 2)));
                        break;
                    }
                    case android.view.MotionEvent.ACTION_UP:
                    case android.view.MotionEvent.ACTION_CANCEL:
                        view.animate().cancel();
                        view.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(3.2f)).start();
                        android.animation.ValueAnimator fade = android.animation.ValueAnimator.ofFloat(1.0f, 0.0f);
                        fade.setDuration(260L);
                        fade.addUpdateListener(new android.animation.ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public void onAnimationUpdate(android.animation.ValueAnimator a) {
                                glow.setGlow((Float) a.getAnimatedValue());
                                view.invalidate();
                            }
                        });
                        fade.start();
                        break;
                    default:
                        break;
                }
                return false;
            }
        });
    }

    final GradientDrawable glass(int fill, int radiusDp, int stroke) {
        int top = Color.argb(Math.min(255, Color.alpha(fill) + 22), Math.min(255, Color.red(fill) + 18), Math.min(255, Color.green(fill) + 18), Math.min(255, Color.blue(fill) + 18));
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{top, fill});
        g.setCornerRadius(dp(radiusDp));
        g.setStroke(hairPx(), stroke);
        return g;
    }

    public static /* synthetic */ TextView text$default(Ios ios, String str, float f, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 16.0f;
        }
        if ((i2 & 4) != 0) {
            i = ios.TEXT;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        return ios.text(str, f, i, z);
    }

    public final TextView text(String t, float size, int color, boolean bold) {
        Intrinsics.checkNotNullParameter(t, "t");
        TextView v = new TextView(this.ctx);
        v.setText(t);
        v.setTextSize(size);
        v.setTextColor(color);
        v.setTypeface(bold ? this.BOLD : this.REG);
        return v;
    }

    public static /* synthetic */ TextView medium$default(Ios ios, String str, float f, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 16.0f;
        }
        if ((i2 & 4) != 0) {
            i = ios.TEXT;
        }
        return ios.medium(str, f, i);
    }

    public final TextView medium(String t, float size, int color) {
        Intrinsics.checkNotNullParameter(t, "t");
        TextView v = new TextView(this.ctx);
        v.setText(t);
        v.setTextSize(size);
        v.setTextColor(color);
        v.setTypeface(this.MEDIUM);
        return v;
    }

    public final void hideBars(Window w) {
    }

    final Drawable pressable() {
        return new android.graphics.drawable.RippleDrawable(android.content.res.ColorStateList.valueOf(this.PRESS), null, null);
    }

    final Drawable pressableRound(int radiusDp, Drawable base) {
        GradientDrawable mask = new GradientDrawable();
        mask.setColor(-1);
        mask.setCornerRadius(dp(radiusDp));
        return new android.graphics.drawable.RippleDrawable(android.content.res.ColorStateList.valueOf(this.PRESS), base, mask);
    }

    public final TextView header(String t) {
        Intrinsics.checkNotNullParameter(t, "t");
        TextView v = new TextView(this.ctx);
        String upperCase = t.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        v.setText(upperCase);
        v.setTextSize(11.5f);
        v.setTextColor(this.LABEL);
        v.setTypeface(this.MEDIUM);
        v.setLetterSpacing(0.09f);
        v.setPadding(dp(28), dp(22), dp(18), dp(9));
        return v;
    }

    public final TextView footer(String t) {
        Intrinsics.checkNotNullParameter(t, "t");
        TextView v = text$default(this, t, 12.0f, this.GRAY, false, 8, null);
        v.setPadding(dp(28), dp(9), dp(24), dp(2));
        v.setLineSpacing(dp(2), 1.0f);
        return v;
    }

    /** Best-effort iOS-like colors for a native NumberPicker wheel (reflection; fails quietly on odd OEM builds). */
    final void styleWheel(android.widget.NumberPicker np) {
        int text = this.dark ? 0xFFFFFFFF : 0xFF1C1C1E;
        int dim = this.dark ? 0x66FFFFFF : 0x4D1C1C1E;
        try {
            java.lang.reflect.Field wf = android.widget.NumberPicker.class.getDeclaredField("mSelectorWheelPaint");
            wf.setAccessible(true);
            Object paint = wf.get(np);
            if (paint instanceof android.graphics.Paint) {
                ((android.graphics.Paint) paint).setColor(dim);
                ((android.graphics.Paint) paint).setTypeface(this.REG);
            }
        } catch (Throwable t) {
            // ignore
        }
        try {
            java.lang.reflect.Field df = android.widget.NumberPicker.class.getDeclaredField("mSelectionDivider");
            df.setAccessible(true);
            df.set(np, new android.graphics.drawable.ColorDrawable(this.dark ? 0x30FFFFFF : 0x1E000000));
        } catch (Throwable t) {
            // ignore
        }
        final int fText = text;
        Runnable recolor = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < np.getChildCount(); i++) {
                    View c = np.getChildAt(i);
                    if (c instanceof android.widget.EditText) {
                        ((android.widget.EditText) c).setTextColor(fText);
                        ((android.widget.EditText) c).setTypeface(Ios.this.BOLD);
                        ((android.widget.EditText) c).setCursorVisible(false);
                        ((android.widget.EditText) c).setHighlightColor(0x00000000);
                    }
                }
            }
        };
        recolor.run();
        np.getViewTreeObserver().addOnGlobalLayoutListener(new android.view.ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                recolor.run();
            }
        });
        np.setOnValueChangedListener(new android.widget.NumberPicker.OnValueChangeListener() {
            @Override
            public void onValueChange(android.widget.NumberPicker picker, int oldVal, int newVal) {
                recolor.run();
                np.postDelayed(recolor, 16);
                np.postDelayed(recolor, 90);
            }
        });
        np.setPadding(dp(4), np.getPaddingTop(), dp(4), np.getPaddingBottom());
    }

    public final LinearLayout card() {
        LinearLayout c = new LinearLayout(this.ctx);
        c.setOrientation(1);
        c.setBackground(glass(this.CARD, 22, this.CARD_LINE));
        c.setClipToOutline(true);
        c.setElevation(0.0f);
        return c;
    }

    public final void addCard(LinearLayout parent, LinearLayout card) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(card, "card");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
        lp.leftMargin = dp(14);
        lp.rightMargin = dp(14);
        parent.addView(card, lp);
    }

    public static /* synthetic */ void add$default(Ios ios, LinearLayout linearLayout, View view, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 16;
        }
        ios.add(linearLayout, view, i);
    }

    public final void add(LinearLayout card, View v, int inset) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(v, "v");
        if (card.getChildCount() > 0) {
            View sep = new View(this.ctx);
            sep.setBackgroundColor(this.LINE);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.MATCH, hairPx());
            lp.leftMargin = dp(inset);
            card.addView(sep, lp);
        }
        card.addView(v, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
    }

    public final ImageView iconView(String name, int color, int sizeDp) {
        Intrinsics.checkNotNullParameter(name, "name");
        ImageView v = new ImageView(this.ctx);
        v.setImageDrawable(Icons.drawable$default(Icons.INSTANCE, name, color, 0.0f, 4, null));
        v.setLayoutParams(new LinearLayout.LayoutParams(dp(sizeDp), dp(sizeDp)));
        return v;
    }

    public final ImageView badge(String icon, int c1, int c2, int sizeDp) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        ImageView v = new ImageView(this.ctx);
        v.setImageDrawable(Icons.INSTANCE.drawable(icon, -1, 2.3f));
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{c1, c2});
        g.setShape(1);
        v.setBackground(g);
        int pad = Math.max(1, (int) (sizeDp * 0.26f));
        v.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        v.setLayoutParams(new LinearLayout.LayoutParams(dp(sizeDp), dp(sizeDp)));
        return v;
    }

    final ImageView tile(String icon, int color) {
        ImageView t = new ImageView(this.ctx);
        t.setImageDrawable(Icons.INSTANCE.drawable(icon, -1, 2.1f));
        t.setPadding(dp(8), dp(8), dp(8), dp(8));
        t.setBackground(grad2(color, 11));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(36), dp(36));
        lp.rightMargin = dp(13);
        t.setLayoutParams(lp);
        return t;
    }

    public static /* synthetic */ RowView row$default(Ios ios, String str, int i, String str2, String str3, String str4, boolean z, int i2, Function0 function0, int i3, Object obj) {
        return ios.row(str, i, str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? ios.TEXT : i2, (i3 & 128) != 0 ? null : function0);
    }

    public final RowView row(String icon, int tileColor, String title, String sub, String value, boolean chevron, int titleColor, final Function0<Unit> onClick) {
        TextView vv;
        Intrinsics.checkNotNullParameter(title, "title");
        LinearLayout r = new LinearLayout(this.ctx);
        r.setOrientation(0);
        r.setGravity(16);
        r.setMinimumHeight(dp(56));
        r.setPadding(dp(15), dp(11), dp(14), dp(11));
        if (icon != null) {
            r.addView(tile(icon, tileColor));
        }
        LinearLayout mid = new LinearLayout(this.ctx);
        mid.setOrientation(1);
        TextView tt = medium(title, 15.5f, titleColor);
        tt.setMaxLines(2);
        tt.setEllipsize(TextUtils.TruncateAt.END);
        mid.addView(tt);
        if (sub != null) {
            TextView s = text$default(this, sub, 12.0f, this.GRAY, false, 8, null);
            s.setMaxLines(1);
            s.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
            slp.topMargin = dp(1);
            mid.addView(s, slp);
        }
        r.addView(mid, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
        if (value == null) {
            vv = null;
        } else {
            TextView t = medium(value, 14.5f, this.GRAY);
            t.setMaxWidth(dp(165));
            t.setMaxLines(1);
            t.setEllipsize(TextUtils.TruncateAt.END);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.WRAP, this.WRAP);
            lp.leftMargin = dp(8);
            r.addView(t, lp);
            vv = t;
        }
        if (chevron) {
            TextView c = text$default(this, "›", 21.0f, this.CHEV, false, 8, null);
            LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(this.WRAP, this.WRAP);
            lp2.leftMargin = dp(7);
            r.addView(c, lp2);
        }
        if (onClick != null) {
            r.setBackground(pressable());
            r.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onClick.invoke();
                }
            });
        }
        return new RowView(r, vv);
    }

    final void styleSwitch(final Switch sw) {
        sw.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, android.view.MotionEvent e) {
                if (e.getActionMasked() == android.view.MotionEvent.ACTION_UP) {
                    view.animate().cancel();
                    view.setScaleX(1.14f);
                    view.setScaleY(1.14f);
                    view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(340L).setInterpolator(new OvershootInterpolator(5.0f)).start();
                }
                return false;
            }
        });

        int trackW = dp(50);
        int trackH = dp(30);
        GradientDrawable on = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0xFF30D158, 0xFF28B84C});
        on.setCornerRadius(trackH);
        on.setSize(trackW, trackH);
        on.setStroke(hairPx(), 0x5530D158);
        GradientDrawable off = new GradientDrawable();
        off.setColor(this.dark ? 0x3DFFFFFF : 0x2E3C3C43);
        off.setCornerRadius(trackH);
        off.setSize(trackW, trackH);
        off.setStroke(dp(1), this.dark ? 0x55FFFFFF : 0x553C3C43);
        StateListDrawable track = new StateListDrawable();
        track.addState(new int[]{android.R.attr.state_checked}, on);
        track.addState(new int[0], off);
        int thumbSize = dp(26);
        GradientDrawable thumb = new GradientDrawable();
        thumb.setShape(GradientDrawable.OVAL);
        thumb.setColor(-1);
        thumb.setSize(thumbSize, thumbSize);
        thumb.setStroke(hairPx(), 0x22000000);
        android.graphics.drawable.InsetDrawable thumbInset = new android.graphics.drawable.InsetDrawable(thumb, dp(2));
        sw.setTrackDrawable(track);
        sw.setThumbDrawable(thumbInset);
        sw.setSplitTrack(false);
        sw.setShowText(false);
        sw.setElevation(0.0f);
    }

    final GradientDrawable pillGlass(int fill, int stroke) {
        int top = Color.argb(Math.min(255, Color.alpha(fill) + 26), Math.min(255, Color.red(fill) + 20), Math.min(255, Color.green(fill) + 20), Math.min(255, Color.blue(fill) + 20));
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{top, fill});
        g.setCornerRadius(999.0f);
        g.setStroke(hairPx(), stroke);
        return g;
    }

    public final LinearLayout switchRow(String icon, int tileColor, String title, String sub, boolean checked, final Function1<? super Boolean, Unit> onChange) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        RowView rv = row$default(this, icon, tileColor, title, sub, null, false, 0, null, 240, null);
        final Switch sw = new Switch(this.ctx);
        sw.setChecked(checked);
        styleSwitch(sw);
        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda12
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Ios.switchRow$lambda$1(onChange, compoundButton, z);
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.WRAP, this.WRAP);
        lp.leftMargin = dp(6);
        rv.getView().addView(sw, lp);
        rv.getView().setBackground(pressable());
        rv.getView().setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.switchRow$lambda$2(sw, view);
            }
        });
        return rv.getView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void switchRow$lambda$1(Function1 onChange, CompoundButton compoundButton, boolean c) {
        Intrinsics.checkNotNullParameter(onChange, "$onChange");
        onChange.invoke(Boolean.valueOf(c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void switchRow$lambda$2(Switch sw, View it) {
        Intrinsics.checkNotNullParameter(sw, "$sw");
        sw.setChecked(!sw.isChecked());
    }

    public final LinearLayout hero(String icon, String title, String sub, String tag) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sub, "sub");
        LinearLayout h = new LinearLayout(this.ctx);
        h.setOrientation(0);
        h.setGravity(16);
        h.setPadding(dp(16), dp(15), dp(16), dp(15));
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-13980690, -10789648, -7651856});
        g.setCornerRadius(dp(22));
        g.setStroke(hairPx(), 0x66FFFFFF);
        h.setBackground(g);
        h.setElevation(dp(4));
        ImageView box = new ImageView(this.ctx);
        box.setImageDrawable(Icons.INSTANCE.drawable(icon, -1, 2.1f));
        box.setPadding(dp(11), dp(11), dp(11), dp(11));
        box.setBackground(rounded(872415231, 14));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(dp(46), dp(46));
        blp.rightMargin = dp(14);
        h.addView(box, blp);
        LinearLayout mid = new LinearLayout(this.ctx);
        mid.setOrientation(1);
        mid.addView(text(title, 16.5f, -1, true));
        mid.addView(text$default(this, sub, 12.5f, -419430401, false, 8, null));
        h.addView(mid, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
        if (tag != null) {
            TextView b = medium(tag, 11.0f, -1);
            b.setPadding(dp(11), dp(6), dp(11), dp(6));
            b.setBackground(rounded(956301311, 20));
            b.setLetterSpacing(0.05f);
            h.addView(b);
        }
        return h;
    }

    public final void addHero(LinearLayout parent, LinearLayout h) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(h, "h");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
        lp.leftMargin = dp(14);
        lp.rightMargin = dp(14);
        lp.topMargin = dp(4);
        parent.addView(h, lp);
    }

    public final LinearLayout infoBox() {
        LinearLayout b = new LinearLayout(this.ctx);
        b.setOrientation(1);
        b.setBackground(glass(this.SOFT, 14, this.CARD_LINE));
        b.setClipToOutline(true);
        return b;
    }

    public final LinearLayout bullet(String t, int dotColor) {
        Intrinsics.checkNotNullParameter(t, "t");
        LinearLayout r = new LinearLayout(this.ctx);
        r.setOrientation(0);
        r.setPadding(dp(13), dp(10), dp(13), dp(10));
        View d = new View(this.ctx);
        GradientDrawable g = new GradientDrawable();
        g.setShape(1);
        g.setColor(dotColor);
        d.setBackground(g);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(dp(7), dp(7));
        dlp.topMargin = dp(6);
        dlp.rightMargin = dp(9);
        r.addView(d, dlp);
        TextView tv = text$default(this, t, 12.5f, this.dark ? -3946284 : -12498598, false, 8, null);
        tv.setLineSpacing(dp(2), 1.0f);
        r.addView(tv, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
        return r;
    }

    public final TextView bigButton(String label, int bg, int fg, final Function0<Unit> onClick) {
        Drawable base;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        TextView t = medium(label, 16.0f, fg);
        t.setGravity(17);
        if (Color.alpha(bg) < 255) {
            base = rounded(bg, 15);
        } else if (bg == this.BLUE || bg == this.ACC2) {
            base = accent(15);
        } else {
            base = grad2(bg, 15);
        }
        t.setBackground(pressableRound(15, base));
        t.setMinimumHeight(dp(52));
        liquidPress(t);
        t.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.bigButton$lambda$3(onClick, view);
            }
        });
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bigButton$lambda$3(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public final TextView ghostButton(String label, final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        TextView t = medium(label, 16.0f, this.TEXT);
        t.setGravity(17);
        t.setBackground(pressableRound(15, glass(this.dark ? 0x2EFFFFFF : 0x99FFFFFF, 15, this.CARD_LINE)));
        t.setMinimumHeight(dp(52));
        liquidPress(t);
        t.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.ghostButton$lambda$4(onClick, view);
            }
        });
        return t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ghostButton$lambda$4(Function0 onClick, View it) {
        Intrinsics.checkNotNullParameter(onClick, "$onClick");
        onClick.invoke();
    }

    public final View spacer(int h) {
        View v = new View(this.ctx);
        v.setLayoutParams(new LinearLayout.LayoutParams(this.MATCH, dp(h)));
        return v;
    }

    public final LinearLayout segmented(List<String> labels, int selected, final Function1<? super Integer, Unit> onSelect) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        LinearLayout wrap = new LinearLayout(this.ctx);
        wrap.setOrientation(0);
        wrap.setBackground(glass(this.dark ? 0x2EFFFFFF : 0x80FFFFFF, 16, this.CARD_LINE));
        wrap.setPadding(dp(5), dp(5), dp(5), dp(5));
        final ArrayList tvs = new ArrayList();
        int i = 0;
        for (String l : labels) {
            final int i2 = i;
            int i3 = i + 1;
            TextView t = text$default(this, l, 13.0f, this.LABEL, false, 8, null);
            t.setGravity(17);
            t.setPadding(0, dp(9), 0, dp(9));
            t.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ios.segmented$lambda$5(i2, onSelect, tvs, Ios.this, view);
                }
            });
            tvs.add(t);
            wrap.addView(t, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
            i = i3;
        }
        segmented$paint(tvs, this, selected);
        return wrap;
    }

    static final void segmented$paint(ArrayList<TextView> arrayList, Ios this$0, int sel) {
        Iterator<TextView> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i;
            i++;
            TextView t = it.next();
            if (i2 == sel) {
                t.setBackground(this$0.accent(12));
                t.setTextColor(-1);
                t.setTypeface(this$0.BOLD);
            } else {
                t.setBackground(null);
                t.setTextColor(this$0.LABEL);
                t.setTypeface(this$0.MEDIUM);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void segmented$lambda$5(int $i, Function1 onSelect, ArrayList tvs, Ios this$0, View it) {
        Intrinsics.checkNotNullParameter(onSelect, "$onSelect");
        Intrinsics.checkNotNullParameter(tvs, "$tvs");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        segmented$paint(tvs, this$0, $i);
        onSelect.invoke(Integer.valueOf($i));
    }

    public final void popupMenu(View anchor, List<Pair<String, String>> items, String current, final Function1<? super String, Unit> onPick) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onPick, "onPick");
        LinearLayout container = new LinearLayout(this.ctx);
        int i = 1;
        container.setOrientation(1);
        container.setBackground(glass(this.dark ? 0xF21A1D24 : 0xF5FFFFFF, 20, this.CARD_LINE));
        container.setClipToOutline(true);
        container.setPadding(0, dp(5), 0, dp(5));
        final PopupWindow popup = new PopupWindow((View) container, dp(240), this.WRAP, true);
        popup.setElevation(dp(18));
        popup.setBackgroundDrawable(new ColorDrawable(0));
        popup.setOutsideTouchable(true);
        Iterator<Pair<String, String>> it = items.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int index = i2;
            int i3 = i2 + i;
            Pair<String, String> item = it.next();
            final String id = item.getFirst();
            String label = item.getSecond();
            if (index > 0) {
                View sep = new View(this.ctx);
                sep.setBackgroundColor(this.LINE);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.MATCH, hairPx());
                lp.leftMargin = dp(16);
                container.addView(sep, lp);
            }
            LinearLayout rowL = new LinearLayout(this.ctx);
            rowL.setOrientation(0);
            rowL.setGravity(16);
            rowL.setMinimumHeight(dp(48));
            Iterator<Pair<String, String>> it2 = it;
            rowL.setPadding(dp(16), dp(8), dp(14), dp(8));
            rowL.setBackground(pressable());
            rowL.addView(medium(label, 15.5f, Intrinsics.areEqual(id, current) ? this.BLUE : this.TEXT), new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
            if (Intrinsics.areEqual(id, current)) {
                ImageView chk = new ImageView(this.ctx);
                chk.setImageDrawable(Icons.drawable$default(Icons.INSTANCE, "check", this.BLUE, 0.0f, 4, null));
                chk.setLayoutParams(new LinearLayout.LayoutParams(dp(20), dp(20)));
                rowL.addView(chk);
            }
            rowL.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ios.popupMenu$lambda$6(popup, onPick, id, view);
                }
            });
            container.addView(rowL, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
            it = it2;
            i2 = i3;
            i = 1;
        }
        popup.showAsDropDown(anchor, anchor.getWidth() - dp(240), -(anchor.getHeight() / 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void popupMenu$lambda$6(PopupWindow popup, Function1 onPick, String id, View it) {
        Intrinsics.checkNotNullParameter(popup, "$popup");
        Intrinsics.checkNotNullParameter(onPick, "$onPick");
        Intrinsics.checkNotNullParameter(id, "$id");
        popup.dismiss();
        onPick.invoke(id);
    }

    final void glassWindow(Window w, float dim) {
        if (w == null) {
            return;
        }
        w.setBackgroundDrawable(new ColorDrawable(0));
        w.setLayout(this.MATCH, this.MATCH);
        w.addFlags(2);
        w.setDimAmount(dim);
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                w.addFlags(4);
                WindowManager.LayoutParams lp = w.getAttributes();
                lp.setBlurBehindRadius(dp(this.lowEnd ? 18 : 46));
                w.setAttributes(lp);
            } catch (Exception e) {
            }
        }
    }

    public final SheetHandle sheet(Activity act, String title, float frac) {
        return sheetImpl(act, title, frac, false);
    }

    public final SheetHandle sheetFit(Activity act, String title, float maxFrac) {
        return sheetImpl(act, title, maxFrac, true);
    }

    final SheetHandle sheetImpl(Activity act, String title, float frac, final boolean fit) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(title, "title");
        Dialog d = new Dialog(act, android.R.style.Theme_Translucent_NoTitleBar);
        int screenH = act.getResources().getDisplayMetrics().heightPixels;
        final int sheetH = (int) (screenH * frac);
        FrameLayout root = new FrameLayout(act);
        root.setTag(Kb.KEY, d.getWindow());
        final LinearLayout panel = fit ? new MaxHeightLinear(act, sheetH) : new LinearLayout(act);
        panel.setOrientation(1);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(this.SHEET);
        float r = dp(30);
        bg.setCornerRadii(new float[]{r, r, r, r, 0.0f, 0.0f, 0.0f, 0.0f});
        bg.setStroke(hairPx(), this.dark ? 0x40FFFFFF : 0xE6FFFFFF);
        panel.setBackground(bg);
        shimmer(panel, 30);
        View handle = new View(act);
        handle.setBackground(rounded(this.dark ? 1040187391 : 805306368, 3));
        LinearLayout.LayoutParams hlp = new LinearLayout.LayoutParams(dp(38), dp(5));
        hlp.gravity = 1;
        hlp.topMargin = dp(9);
        panel.addView(handle, hlp);
        LinearLayout top = new LinearLayout(act);
        top.setOrientation(0);
        top.setGravity(16);
        top.setPadding(dp(20), dp(12), dp(16), dp(8));
        TextView tt = text(title, 25.0f, this.TEXT, true);
        tt.setLetterSpacing(-0.02f);
        top.addView(tt, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
        TextView done = medium("Done", 16.0f, this.BLUE);
        done.setPadding(dp(10), dp(8), dp(4), dp(8));
        top.addView(done);
        panel.addView(top);
        LinearLayout header = new LinearLayout(act);
        header.setOrientation(1);
        header.setPadding(dp(14), 0, dp(14), dp(4));
        panel.addView(header, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        ScrollView scroll = new ScrollView(act);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout body = new LinearLayout(act);
        body.setOrientation(1);
        body.setPadding(0, 0, 0, dp(40));
        scroll.addView(body, new ViewGroup.LayoutParams(this.MATCH, this.WRAP));
        panel.addView(scroll, fit ? new LinearLayout.LayoutParams(this.MATCH, this.WRAP) : new LinearLayout.LayoutParams(this.MATCH, 0, 1.0f));
        root.addView(panel, new FrameLayout.LayoutParams(this.MATCH, fit ? this.WRAP : sheetH, 80));
        d.setContentView(root);
        if (d.getWindow() != null) {
            d.getWindow().setSoftInputMode(Kb.enabled ? 51 : 16);
        }
        root.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            @Override
            public void onLayoutChange(View v, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
                if (fit) {
                    return;
                }
                int want = Math.min(sheetH, b - t - v.getPaddingBottom());
                ViewGroup.LayoutParams plp = panel.getLayoutParams();
                if (want > 0 && plp.height != want) {
                    plp.height = want;
                    panel.setLayoutParams(plp);
                }
            }
        });
        Ref.BooleanRef closing = new Ref.BooleanRef();
        final Function0 close = new Ios$sheet$close$1(closing, panel, sheetH, d);
        done.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.sheet$lambda$7(close, view);
            }
        });
        root.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.sheet$lambda$8(close, view);
            }
        });
        panel.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.sheet$lambda$9(view);
            }
        });
        glassWindow(d.getWindow(), 0.3f);
        d.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Ios.sheet$lambda$10(panel, sheetH, dialogInterface);
            }
        });
        return new SheetHandle(d, header, body, close);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sheet$lambda$7(Function0 close, View it) {
        Intrinsics.checkNotNullParameter(close, "$close");
        close.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sheet$lambda$8(Function0 close, View it) {
        Intrinsics.checkNotNullParameter(close, "$close");
        close.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sheet$lambda$9(View it) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sheet$lambda$10(LinearLayout panel, int $sheetH, DialogInterface it) {
        Intrinsics.checkNotNullParameter(panel, "$panel");
        panel.setTranslationY($sheetH);
        panel.animate().translationY(0.0f).setDuration(380L).setInterpolator(new OvershootInterpolator(0.9f)).start();
    }

    public final Dialog alert(Activity act, String title, String message, View content, List<AlertBtn> buttons, boolean cancelable) {
        LinearLayout head;
        LinearLayout card;
        FrameLayout root;
        boolean z;
        Iterator<AlertBtn> it;
        TextView bt;
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        final Dialog d = new Dialog(act, android.R.style.Theme_Translucent_NoTitleBar);
        DisplayMetrics dm = act.getResources().getDisplayMetrics();
        int cardW = Math.min((int) (dm.widthPixels * 0.88f), dp(348));
        FrameLayout root2 = new FrameLayout(act);
        root2.setTag(Kb.KEY, d.getWindow());
        LinearLayout card2 = new LinearLayout(act);
        card2.setOrientation(1);
        card2.setBackground(glass(this.DLG, 26, this.CARD_LINE));
        card2.setClipToOutline(true);
        card2.addView(sheen(26), new LinearLayout.LayoutParams(this.MATCH, dp(1)));
        shimmer(card2, 26);
        card2.setElevation(dp(10));
        LinearLayout head2 = new LinearLayout(act);
        head2.setOrientation(1);
        head2.setPadding(dp(20), dp(22), dp(20), dp(10));
        TextView t = text(title, 17.5f, this.TEXT, true);
        t.setGravity(17);
        head2.addView(t);
        if (message == null) {
            head = head2;
            card = card2;
            root = root2;
            z = false;
        } else {
            card = card2;
            root = root2;
            TextView m = text$default(this, message, 13.0f, this.GRAY, false, 8, null);
            m.setGravity(17);
            z = false;
            m.setPadding(0, dp(7), 0, 0);
            m.setLineSpacing(dp(3), 1.0f);
            head = head2;
            head.addView(m);
        }
        final LinearLayout card3 = card;
        card3.addView(head, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        if (content != null) {
            MaxHeightScroll sc = new MaxHeightScroll(act, (int) (dm.heightPixels * 0.46f));
            sc.setVerticalScrollBarEnabled(z);
            sc.addView(content, new ViewGroup.LayoutParams(this.MATCH, this.WRAP));
            LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
            clp.leftMargin = dp(18);
            clp.rightMargin = dp(18);
            card3.addView(sc, clp);
        }
        LinearLayout acts = new LinearLayout(act);
        acts.setOrientation(1);
        acts.setPadding(dp(16), dp(14), dp(16), dp(18));
        Iterator<AlertBtn> it2 = buttons.iterator();
        while (it2.hasNext()) {
            final AlertBtn b = it2.next();
            if (b.getKind() == 1) {
                it = it2;
                bt = medium(b.getLabel(), 16.0f, -1);
                bt.setBackground(pressableRound(999, accent(999)));
            } else {
                it = it2;
                if (b.getKind() == 2) {
                    bt = medium(b.getLabel(), 16.0f, this.RED);
                    bt.setBackground(pressableRound(999, rounded(this.dark ? 452942418 : 400901436, 999)));
                } else {
                    bt = medium(b.getLabel(), 16.0f, this.TEXT);
                    bt.setBackground(pressableRound(999, glass(this.dark ? 0x2EFFFFFF : 0x99FFFFFF, 15, this.CARD_LINE)));
                }
            }
            bt.setGravity(17);
            bt.setMinimumHeight(dp(50));
            bt.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ios.alert$lambda$11(d, b, view);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
            if (acts.getChildCount() > 0) {
                lp.topMargin = dp(9);
            }
            acts.addView(bt, lp);
            it2 = it;
        }
        card3.addView(acts, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        root.addView(card3, new FrameLayout.LayoutParams(cardW, this.WRAP, 17));
        d.setContentView(root);
        if (d.getWindow() != null) {
            d.getWindow().setSoftInputMode(Kb.enabled ? 51 : 16);
        }
        d.setCancelable(cancelable);
        if (cancelable) {
            root.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Ios.alert$lambda$12(d, view);
                }
            });
        }
        card3.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.alert$lambda$13(view);
            }
        });
        glassWindow(d.getWindow(), 0.38f);
        Window window = d.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        d.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Ios.alert$lambda$14(card3, dialogInterface);
            }
        });
        d.show();
        return d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void alert$lambda$11(Dialog d, AlertBtn b, View it) {
        Intrinsics.checkNotNullParameter(d, "$d");
        Intrinsics.checkNotNullParameter(b, "$b");
        d.dismiss();
        b.getAction().invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void alert$lambda$12(Dialog d, View it) {
        Intrinsics.checkNotNullParameter(d, "$d");
        d.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void alert$lambda$13(View it) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void alert$lambda$14(LinearLayout card, DialogInterface it) {
        Intrinsics.checkNotNullParameter(card, "$card");
        card.setAlpha(0.0f);
        card.setScaleX(0.82f);
        card.setScaleY(0.82f);
        card.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(340L).setInterpolator(new OvershootInterpolator(1.4f)).start();
    }
}
