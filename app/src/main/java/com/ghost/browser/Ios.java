package com.ghost.browser;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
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
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0006J \u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020\u0006J\u0016\u0010B\u001a\u00020<2\u0006\u0010C\u001a\u00020>2\u0006\u0010=\u001a\u00020>J\u0016\u0010D\u001a\u00020<2\u0006\u0010C\u001a\u00020>2\u0006\u0010E\u001a\u00020>J@\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010M\u001a\u0004\u0018\u00010@2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020P0O2\u0006\u0010Q\u001a\u000205J&\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020K2\u0006\u0010U\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u0006J,\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020K2\u0006\u0010[\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\f\u0010]\u001a\b\u0012\u0004\u0012\u00020<0^J\u0016\u0010_\u001a\u00020>2\u0006\u0010`\u001a\u00020K2\u0006\u0010a\u001a\u00020\u0006J\u0006\u0010=\u001a\u00020>J\u000e\u0010b\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006J\u000e\u0010c\u001a\u00020Y2\u0006\u0010`\u001a\u00020KJ\u001c\u0010d\u001a\u00020Y2\u0006\u0010Z\u001a\u00020K2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020<0^J \u0010e\u001a\u0002092\u0006\u0010f\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u00062\u0006\u0010g\u001a\u00020\u0006H\u0002J\u001a\u0010h\u001a\u00020<2\b\u0010i\u001a\u0004\u0018\u00010j2\u0006\u0010k\u001a\u00020lH\u0002J\u0016\u0010m\u001a\u0002092\u0006\u0010n\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0006J\u001e\u0010o\u001a\u0002092\u0006\u0010U\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0006J\b\u0010p\u001a\u00020\u0006H\u0002J\u000e\u0010q\u001a\u00020Y2\u0006\u0010`\u001a\u00020KJ(\u0010r\u001a\u00020>2\u0006\u0010T\u001a\u00020K2\u0006\u0010J\u001a\u00020K2\u0006\u0010s\u001a\u00020K2\b\u0010t\u001a\u0004\u0018\u00010KJ\u0010\u0010u\u001a\u00020<2\b\u0010i\u001a\u0004\u0018\u00010jJ\u001e\u0010v\u001a\u00020S2\u0006\u0010w\u001a\u00020K2\u0006\u0010x\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u0006J\u0006\u0010y\u001a\u00020>J\u0018\u0010z\u001a\u00020\u00062\u0006\u0010{\u001a\u00020\u00062\u0006\u0010|\u001a\u00020lH\u0002J\"\u0010}\u001a\u00020Y2\u0006\u0010`\u001a\u00020K2\b\b\u0002\u0010~\u001a\u00020l2\b\b\u0002\u0010x\u001a\u00020\u0006J\u0006\u0010\u007f\u001a\u000209JM\u0010\u0080\u0001\u001a\u00020<2\u0007\u0010\u0081\u0001\u001a\u00020@2\u001a\u0010\u0082\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020K0\u0083\u00010O2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010K2\u0014\u0010\u0085\u0001\u001a\u000f\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020<0\u0086\u0001J\n\u0010\u0087\u0001\u001a\u00030\u0088\u0001H\u0002J\u001b\u0010\u0089\u0001\u001a\u00030\u0088\u00012\u0006\u0010:\u001a\u00020\u00062\u0007\u0010n\u001a\u00030\u008a\u0001H\u0002J\u0017\u0010\u008b\u0001\u001a\u0002092\u0006\u0010x\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0006Jd\u0010\u008c\u0001\u001a\u00030\u008d\u00012\b\u0010T\u001a\u0004\u0018\u00010K2\u0007\u0010\u008e\u0001\u001a\u00020\u00062\u0006\u0010J\u001a\u00020K2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010K2\u000b\b\u0002\u0010\u008f\u0001\u001a\u0004\u0018\u00010K2\t\b\u0002\u0010\u0090\u0001\u001a\u0002052\t\b\u0002\u0010\u0091\u0001\u001a\u00020\u00062\u0010\b\u0002\u0010]\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010^J5\u0010\u0092\u0001\u001a\u00020>2\r\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020K0O2\u0007\u0010\u0094\u0001\u001a\u00020\u00062\u0014\u0010\u0095\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020<0\u0086\u0001J!\u0010\u0096\u0001\u001a\u00030\u0097\u00012\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\u0007\u0010\u0098\u0001\u001a\u00020lJ\u000f\u0010\u0099\u0001\u001a\u00020@2\u0006\u0010E\u001a\u00020\u0006JK\u0010\u009a\u0001\u001a\u00020>2\b\u0010T\u001a\u0004\u0018\u00010K2\u0007\u0010\u008e\u0001\u001a\u00020\u00062\u0006\u0010J\u001a\u00020K2\b\u0010s\u001a\u0004\u0018\u00010K2\u0007\u0010\u009b\u0001\u001a\u0002052\u0014\u0010\u009c\u0001\u001a\u000f\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020<0\u0086\u0001J.\u0010\u009d\u0001\u001a\u00020Y2\u0006\u0010`\u001a\u00020K2\b\b\u0002\u0010~\u001a\u00020l2\b\b\u0002\u0010x\u001a\u00020\u00062\t\b\u0002\u0010\u009e\u0001\u001a\u000205J\u0019\u0010\u009f\u0001\u001a\u00020S2\u0006\u0010T\u001a\u00020K2\u0006\u0010x\u001a\u00020\u0006H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\bR\u0014\u0010\u0016\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\bR\u0014\u0010\u0018\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\bR\u0011\u0010\u001a\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\bR\u0011\u0010\u001c\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR\u000e\u0010\u001e\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR\u0014\u0010#\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\bR\u000e\u0010%\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\bR\u0011\u0010(\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\bR\u000e\u0010*\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\bR\u0011\u0010/\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\bR\u000e\u00101\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u00104\u001a\u000205¢\u0006\b\n\u0000\u001a\u0004\b6\u00107¨\u0006 \u0001"}, d2 = {"Lcom/ghost/browser/Ios;", "", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ACC1", "", "getACC1", "()I", "ACC2", "getACC2", "BG", "getBG", "BLUE", "getBLUE", "CARD", "CARD_LINE", "CHEV", "getCHEV", "DLG", "GRAY", "getGRAY", "GREEN", "getGREEN", "INDIGO", "getINDIGO", "LABEL", "getLABEL", "LINE", "getLINE", "MATCH", "MEDIUM", "Landroid/graphics/Typeface;", "ORANGE", "getORANGE", "PINK", "getPINK", "PRESS", "PURPLE", "getPURPLE", "RED", "getRED", "SHEET", "SOFT", "SW_OFF", "TEAL", "getTEAL", "TEXT", "getTEXT", "WRAP", "getCtx", "()Landroid/content/Context;", "dark", "", "getDark", "()Z", "accent", "Landroid/graphics/drawable/GradientDrawable;", "radiusDp", "add", "", "card", "Landroid/widget/LinearLayout;", "v", "Landroid/view/View;", "inset", "addCard", "parent", "addHero", "h", "alert", "Landroid/app/Dialog;", "act", "Landroid/app/Activity;", "title", "", "message", "content", "buttons", "", "Lcom/ghost/browser/AlertBtn;", "cancelable", "badge", "Landroid/widget/ImageView;", "icon", "c1", "c2", "sizeDp", "bigButton", "Landroid/widget/TextView;", "label", "bg", "fg", "onClick", "Lkotlin/Function0;", "bullet", "t", "dotColor", "dp", "footer", "ghostButton", "glass", "fill", "stroke", "glassWindow", "w", "Landroid/view/Window;", "dim", "", "grad2", "base", "gradient", "hairPx", "header", "hero", "sub", "tag", "hideBars", "iconView", "name", "color", "infoBox", "lighten", "c", "f", "medium", "size", "pageBg", "popupMenu", "anchor", "items", "Lkotlin/Pair;", "current", "onPick", "Lkotlin/Function1;", "pressable", "Landroid/graphics/drawable/StateListDrawable;", "pressableRound", "Landroid/graphics/drawable/Drawable;", "rounded", "row", "Lcom/ghost/browser/RowView;", "tileColor", "value", "chevron", "titleColor", "segmented", "labels", "selected", "onSelect", "sheet", "Lcom/ghost/browser/SheetHandle;", "frac", "spacer", "switchRow", "checked", "onChange", "text", "bold", "tile", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Ios {
    private final int ACC1;
    private final int ACC2;
    private final int BG;
    private final int BLUE;
    private final int CARD;
    private final int CARD_LINE;
    private final int CHEV;
    private final int DLG;
    private final int GRAY;
    private final int GREEN;
    private final int INDIGO;
    private final int LABEL;
    private final int LINE;
    private final int MATCH;
    private final Typeface MEDIUM;
    private final int ORANGE;
    private final int PINK;
    private final int PRESS;
    private final int PURPLE;
    private final int RED;
    private final int SHEET;
    private final int SOFT;
    private final int SW_OFF;
    private final int TEAL;
    private final int TEXT;
    private final int WRAP;
    private final Context ctx;
    private final boolean dark;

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
        this.CARD = this.dark ? 268435455 : -1;
        this.CARD_LINE = this.dark ? 352321535 : 302652988;
        this.PRESS = this.dark ? 419430399 : 235544124;
        this.SW_OFF = this.dark ? -12959925 : -2696220;
        this.SHEET = this.dark ? -15395042 : -591620;
        this.DLG = this.dark ? -15131612 : -1;
        this.SOFT = this.dark ? 201326591 : 151658044;
        this.MATCH = -1;
        this.WRAP = -2;
        Typeface create = Typeface.create("sans-serif-medium", 0);
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        this.MEDIUM = create;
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

    private final int hairPx() {
        return Math.max(1, (int) (this.ctx.getResources().getDisplayMetrics().density * 0.9f));
    }

    private final int lighten(int c, float f) {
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
        int[] c = this.dark ? new int[]{-15459285, -16052974, -16250611} : new int[]{-460034, -985862, -1446154};
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, c);
        g.setGradientType(0);
        return g;
    }

    private final GradientDrawable glass(int fill, int radiusDp, int stroke) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill);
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
        if (bold) {
            v.setTypeface(v.getTypeface(), 1);
        }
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

    private final StateListDrawable pressable() {
        StateListDrawable s = new StateListDrawable();
        s.addState(new int[]{android.R.attr.state_pressed}, new ColorDrawable(this.PRESS));
        s.addState(new int[0], new ColorDrawable(0));
        return s;
    }

    private final StateListDrawable pressableRound(int radiusDp, Drawable base) {
        StateListDrawable s = new StateListDrawable();
        GradientDrawable p = new GradientDrawable();
        p.setColor(this.PRESS);
        p.setCornerRadius(dp(radiusDp));
        s.addState(new int[]{android.R.attr.state_pressed}, p);
        s.addState(new int[0], base);
        return s;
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

    public final LinearLayout card() {
        LinearLayout c = new LinearLayout(this.ctx);
        c.setOrientation(1);
        c.setBackground(glass(this.CARD, 20, this.CARD_LINE));
        c.setClipToOutline(true);
        c.setElevation(this.dark ? 0.0f : dp(2));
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

    private final ImageView tile(String icon, int color) {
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
        mid.addView(tt);
        if (sub != null) {
            TextView s = text$default(this, sub, 12.0f, this.GRAY, false, 8, null);
            s.setMaxLines(2);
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
                    Function0.this.invoke();
                }
            });
        }
        return new RowView(r, vv);
    }

    public final LinearLayout switchRow(String icon, int tileColor, String title, String sub, boolean checked, final Function1<? super Boolean, Unit> onChange) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        RowView rv = row$default(this, icon, tileColor, title, sub, null, false, 0, null, 240, null);
        final Switch sw = new Switch(this.ctx);
        sw.setChecked(checked);
        int[][] states = {new int[]{android.R.attr.state_checked}, new int[0]};
        sw.setTrackTintList(new ColorStateList(states, new int[]{this.ACC2, this.SW_OFF}));
        sw.setThumbTintList(ColorStateList.valueOf(-1));
        sw.setSplitTrack(false);
        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda12
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                Ios.switchRow$lambda$1(Function1.this, compoundButton, z);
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
        t.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.bigButton$lambda$3(Function0.this, view);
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
        t.setBackground(pressableRound(15, glass(this.dark ? 318767103 : -920327, 15, this.CARD_LINE)));
        t.setMinimumHeight(dp(52));
        t.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.ghostButton$lambda$4(Function0.this, view);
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
        wrap.setBackground(glass(this.dark ? 268435455 : 218766908, 16, this.CARD_LINE));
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
                    Ios.segmented$lambda$5(i2, onSelect, tvs, this, view);
                }
            });
            tvs.add(t);
            wrap.addView(t, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
            i = i3;
        }
        segmented$paint(tvs, this, selected);
        return wrap;
    }

    private static final void segmented$paint(ArrayList<TextView> arrayList, Ios this$0, int sel) {
        Iterator<TextView> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i;
            i++;
            TextView t = it.next();
            if (i2 == sel) {
                t.setBackground(this$0.accent(12));
                t.setTextColor(-1);
                t.setTypeface(Typeface.create("sans-serif-medium", 1));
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
        container.setBackground(glass(this.DLG, 18, this.CARD_LINE));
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
            Pair item = it.next();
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

    private final void glassWindow(Window w, float dim) {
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
                lp.setBlurBehindRadius(dp(38));
                w.setAttributes(lp);
            } catch (Exception e) {
            }
        }
    }

    public final SheetHandle sheet(Activity act, String title, float frac) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(title, "title");
        Dialog d = new Dialog(act, android.R.style.Theme.Translucent.NoTitleBar);
        int screenH = act.getResources().getDisplayMetrics().heightPixels;
        final int sheetH = (int) (screenH * frac);
        FrameLayout root = new FrameLayout(act);
        final LinearLayout panel = new LinearLayout(act);
        panel.setOrientation(1);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(this.SHEET);
        float r = dp(26);
        bg.setCornerRadii(new float[]{r, r, r, r, 0.0f, 0.0f, 0.0f, 0.0f});
        panel.setBackground(bg);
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
        panel.addView(scroll, new LinearLayout.LayoutParams(this.MATCH, 0, 1.0f));
        root.addView(panel, new FrameLayout.LayoutParams(this.MATCH, sheetH, 80));
        d.setContentView(root);
        Ref.BooleanRef closing = new Ref.BooleanRef();
        final Function0 close = new Ios$sheet$close$1(closing, panel, sheetH, d);
        done.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.sheet$lambda$7(Function0.this, view);
            }
        });
        root.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Ios$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Ios.sheet$lambda$8(Function0.this, view);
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
        panel.animate().translationY(0.0f).setDuration(260L).setInterpolator(new DecelerateInterpolator()).start();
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
        final Dialog d = new Dialog(act, android.R.style.Theme.Translucent.NoTitleBar);
        DisplayMetrics dm = act.getResources().getDisplayMetrics();
        int cardW = Math.min((int) (dm.widthPixels * 0.88f), dp(348));
        FrameLayout root2 = new FrameLayout(act);
        LinearLayout card2 = new LinearLayout(act);
        card2.setOrientation(1);
        card2.setBackground(glass(this.DLG, 26, this.CARD_LINE));
        card2.setClipToOutline(true);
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
                bt.setBackground(pressableRound(15, accent(15)));
            } else {
                it = it2;
                if (b.getKind() == 2) {
                    bt = medium(b.getLabel(), 16.0f, this.RED);
                    bt.setBackground(pressableRound(15, rounded(this.dark ? 452942418 : 400901436, 15)));
                } else {
                    bt = medium(b.getLabel(), 16.0f, this.TEXT);
                    bt.setBackground(pressableRound(15, glass(this.dark ? 318767103 : -920327, 15, this.CARD_LINE)));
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
        card.setScaleX(0.93f);
        card.setScaleY(0.93f);
        card.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(190L).start();
    }
}
