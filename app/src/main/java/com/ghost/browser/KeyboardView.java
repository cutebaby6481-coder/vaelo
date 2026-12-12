package com.ghost.browser;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* The Vaelo keyboard: iPhone-style keys, English and Bangla (alphabet order), numbers and symbols. */
final class KeyboardView extends View {
    interface Listener {
        void onText(String s);

        void onDelete();

        void onEnter();

        void onFeedback(int kind);

        void onSystemKeyboard();

        void onLanguage(String lang);

        void onNeedContext();
    }

    // key types
    private static final int CHAR = 0;
    private static final int SHIFT = 1;
    private static final int DELETE = 2;
    private static final int NUM = 3;
    private static final int ABC = 4;
    private static final int SYM = 5;
    private static final int LANG = 6;
    private static final int SPACE = 7;
    private static final int RETURN = 8;
    private static final int BNTOG = 9;
    private static final int BNDIG = 10;

    static final int ROWS_H_DP = 240;
    static final int BUBBLE_DP = 62;

    private static final class Key {
        String label;
        String out;
        int type;
        float weight = 1.0f;
        RectF r = new RectF();
        float cx;
    }

    private static final String K_EN1 = "q w e r t y u i o p";
    private static final String K_EN2 = "a s d f g h j k l";
    private static final String K_EN3 = "z x c v b n m";
    private static final String K_NUM1 = "1 2 3 4 5 6 7 8 9 0";
    private static final String K_NUM2 = "- / : ; ( ) $ & @ \"";
    private static final String K_PUNCT = ". , ? ! '";
    private static final String K_SYM1 = "[ ] { } # % ^ * + =";
    private static final String K_SYM2 = "_ \\ | ~ < > \u20AC \u00A3 \u00A5 \u2022";
    private static final String K_BN1 = "\u0995 \u0996 \u0997 \u0998 \u0999 \u099A \u099B \u099C \u099D \u099E";
    private static final String K_BN2 = "\u099F \u09A0 \u09A1 \u09A2 \u09A3 \u09A4 \u09A5 \u09A6 \u09A7 \u09A8";
    private static final String K_BN3 = "\u09AA \u09AB \u09AC \u09AD \u09AE \u09AF \u09B0 \u09B2 \u09B6 \u09B7";
    private static final String K_BN4 = "\u09B8 \u09B9 \u0982 \u0983 \u0981 \u09CD \u09CE";
    private static final String K_BV1 = "\u0985 \u0986 \u0987 \u0988 \u0989 \u098A \u098B \u098F \u0990 \u0993";
    private static final String K_BV2 = "\u0994 \u09BE \u09BF \u09C0 \u09C1 \u09C2 \u09C3 \u09C7 \u09C8 \u09CB";
    private static final String K_BV3 = "\u09CC \u09DC \u09DD \u09DF \u0964 , . ? ! \u09CD";
    private static final String K_BV4 = "\u0982 \u0983 \u0981 \u09CE \u09BD ' -";
    private static final String K_BD1 = "\u09E7 \u09E8 \u09E9 \u09EA \u09EB \u09EC \u09ED \u09EE \u09EF \u09E6";
    private static final String K_BD2 = "\u09F3 \u0964 \u0965 \u2018 \u2019 \u201C \u201D \u2026 % +";

    private final Handler h = new Handler(Looper.getMainLooper());
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint txt = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint icon = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path path = new Path();
    private final ArrayList<Key> keys = new ArrayList<>();
    private final SparseArray<Key> down = new SparseArray<>();
    private final float d;
    private final boolean dark;

    Listener listener;
    private String lang = "en";
    private String layer = "en"; // en, num, sym, bn, bv, bd
    private boolean shift;
    private boolean caps;
    private boolean autoShift;
    private String kind = "text";
    private String hint = "";
    private boolean fieldAllowsCaps = true;
    private long lastShiftTap;
    private long lastSpaceTap;
    private char lastChar = 0;
    private Typeface tf = Typeface.DEFAULT;
    private Typeface tfBold = Typeface.DEFAULT_BOLD;
    private Key bubbleKey;
    private Runnable repeat;
    private Runnable longLang;
    private boolean langLongFired;

    KeyboardView(Context ctx, boolean dark) {
        super(ctx);
        this.d = ctx.getResources().getDisplayMetrics().density;
        this.dark = dark;
        setLayerType(View.LAYER_TYPE_HARDWARE, null);
        this.txt.setTextAlign(Paint.Align.CENTER);
        this.icon.setStyle(Paint.Style.STROKE);
        this.icon.setStrokeCap(Paint.Cap.ROUND);
        this.icon.setStrokeJoin(Paint.Join.ROUND);
    }

    void setFonts(Typeface regular, Typeface medium) {
        this.tf = regular == null ? Typeface.DEFAULT : regular;
        this.tfBold = medium == null ? Typeface.DEFAULT_BOLD : medium;
        invalidate();
    }

    private int dp(float v) {
        return (int) (v * this.d + 0.5f);
    }

    int keysHeight() {
        return dp(ROWS_H_DP);
    }

    void showNumbers() {
        this.layer = "num";
        build();
        invalidate();
    }

    String lang() {
        return this.lang;
    }

    void setLang(String l) {
        this.lang = l;
        this.layer = l.equals("bn") ? "bn" : "en";
        this.shift = false;
        this.caps = false;
        build();
        invalidate();
    }

    void setField(String kind, String hint, boolean allowCaps) {
        this.kind = kind == null || kind.isEmpty() ? "text" : kind;
        this.hint = hint == null ? "" : hint;
        this.fieldAllowsCaps = allowCaps;
        if (this.layer.equals("num") || this.layer.equals("sym") || this.layer.equals("bd")) {
            this.layer = this.lang.equals("bn") ? "bn" : "en";
        }
        build();
        invalidate();
    }

    /** Called with the text before the cursor so the keyboard can start a sentence with a capital. */
    void setContextBefore(String before) {
        if (!this.lang.equals("en") || !this.fieldAllowsCaps || this.caps) {
            return;
        }
        boolean want = before == null || before.isEmpty() || before.endsWith("\n") || before.endsWith(". ") || before.endsWith("? ") || before.endsWith("! ");
        if (this.autoShift != want || (want && !this.shift)) {
            this.autoShift = want;
            this.shift = want;
            invalidate();
        }
    }

    // ---------- layout ----------
    private void addRow(ArrayList<ArrayList<Key>> rows, String spec, int type) {
        ArrayList<Key> r = new ArrayList<>();
        for (String s : spec.split(" ")) {
            Key k = new Key();
            k.type = type;
            k.out = s;
            k.label = s;
            if (s.length() == 1 && Character.getType(s.charAt(0)) == Character.NON_SPACING_MARK
                    || (s.length() == 1 && Character.getType(s.charAt(0)) == Character.COMBINING_SPACING_MARK)) {
                k.label = "\u25CC" + s;
            }
            r.add(k);
        }
        rows.add(r);
    }

    private Key fn(int type, String label) {
        Key k = new Key();
        k.type = type;
        k.label = label;
        k.out = label;
        return k;
    }

    private boolean emailOrUrl() {
        return this.kind.equals("email") || this.kind.equals("url");
    }

    private void build() {
        this.keys.clear();
        ArrayList<ArrayList<Key>> rows = new ArrayList<>();
        boolean bn = this.layer.equals("bn") || this.layer.equals("bv");
        String l = this.layer;
        ArrayList<Key> last = null;
        int rowCount;
        if (l.equals("en")) {
            addRow(rows, K_EN1, CHAR);
            addRow(rows, K_EN2, CHAR);
            addRow(rows, K_EN3, CHAR);
            rows.get(2).add(0, fn(SHIFT, "shift"));
            rows.get(2).add(fn(DELETE, "del"));
        } else if (l.equals("num") || l.equals("sym")) {
            boolean num = l.equals("num");
            addRow(rows, num ? K_NUM1 : K_SYM1, CHAR);
            addRow(rows, num ? K_NUM2 : K_SYM2, CHAR);
            addRow(rows, K_PUNCT, CHAR);
            rows.get(2).add(0, fn(num ? SYM : (this.lang.equals("bn") ? BNDIG : NUM), num ? "#+=" : (this.lang.equals("bn") ? "\u09E7\u09E8\u09E9" : "123")));
            if (!num && this.lang.equals("bn")) {
                rows.get(2).get(0).label = "\u09E7\u09E8\u09E9";
            }
            rows.get(2).add(fn(DELETE, "del"));
        } else if (l.equals("bd")) {
            addRow(rows, K_BD1, CHAR);
            addRow(rows, K_BD2, CHAR);
            addRow(rows, K_PUNCT, CHAR);
            rows.get(2).add(0, fn(NUM, "123"));
            rows.get(2).add(fn(DELETE, "del"));
        } else if (l.equals("bn")) {
            addRow(rows, K_BN1, CHAR);
            addRow(rows, K_BN2, CHAR);
            addRow(rows, K_BN3, CHAR);
            addRow(rows, K_BN4, CHAR);
            rows.get(3).add(0, fn(BNTOG, "\u0985\u0986"));
            rows.get(3).add(fn(DELETE, "del"));
        } else {
            addRow(rows, K_BV1, CHAR);
            addRow(rows, K_BV2, CHAR);
            addRow(rows, K_BV3, CHAR);
            addRow(rows, K_BV4, CHAR);
            rows.get(3).add(0, fn(BNTOG, "\u0995\u0996"));
            rows.get(3).add(fn(DELETE, "del"));
        }
        // bottom row
        ArrayList<Key> bottom = new ArrayList<>();
        boolean letters = l.equals("en") || l.equals("bn") || l.equals("bv");
        bottom.add(fn(letters ? NUM : ABC, letters ? "123" : (this.lang.equals("bn") ? "\u0995\u0996" : "ABC")));
        bottom.add(fn(LANG, "lang"));
        Key space = fn(SPACE, "space");
        space.weight = 100;
        bottom.add(space);
        if (this.kind.equals("email")) {
            Key a = fn(CHAR, "@");
            a.out = "@";
            bottom.add(a);
            Key p = fn(CHAR, ".");
            p.out = ".";
            bottom.add(p);
        } else if (this.kind.equals("url")) {
            Key p = fn(CHAR, ".");
            p.out = ".";
            bottom.add(p);
            Key s = fn(CHAR, "/");
            s.out = "/";
            bottom.add(s);
        }
        bottom.add(fn(RETURN, returnLabel()));
        rows.add(bottom);
        for (ArrayList<Key> r : rows) {
            this.keys.addAll(r);
        }
        this.rowsCache = rows;
        layoutKeys();
    }

    private ArrayList<ArrayList<Key>> rowsCache = new ArrayList<>();

    private String returnLabel() {
        switch (this.hint) {
            case "go":
                return "go";
            case "search":
                return "search";
            case "send":
                return "send";
            case "next":
                return "next";
            case "done":
                return "done";
            default:
                return "return";
        }
    }

    private boolean blueReturn() {
        return this.hint.equals("go") || this.hint.equals("search") || this.hint.equals("send") || this.hint.equals("done");
    }

    @Override
    protected void onMeasure(int w, int hh) {
        setMeasuredDimension(View.MeasureSpec.getSize(w), keysHeight() + dp(BUBBLE_DP));
    }

    @Override
    protected void onSizeChanged(int w, int hh, int ow, int oh) {
        super.onSizeChanged(w, hh, ow, oh);
        if (this.keys.isEmpty()) {
            build();
        } else {
            layoutKeys();
        }
    }

    private void layoutKeys() {
        int W = getWidth();
        if (W <= 0 || this.rowsCache.isEmpty()) {
            return;
        }
        float top = dp(BUBBLE_DP) + dp(8);
        int n = this.rowsCache.size();
        float gapY = dp(n >= 5 ? 9 : 11);
        float usable = keysHeight() - dp(8) - dp(5) - gapY * (n - 1);
        float rowH = usable / n;
        float side = dp(3);
        float gapX = dp(n >= 5 ? 5 : 6);
        for (int i = 0; i < n; i++) {
            ArrayList<Key> row = this.rowsCache.get(i);
            float y = top + i * (rowH + gapY);
            boolean bottomRow = i == n - 1;
            if (bottomRow) {
                float fnW = dp(46);
                float retW = dp(this.hint.isEmpty() ? 90 : 96);
                float extra = dp(36);
                float total = W - 2 * side;
                float used = 0;
                int gaps = row.size() - 1;
                for (Key k : row) {
                    if (k.type == SPACE) {
                        continue;
                    }
                    float wd = k.type == RETURN ? retW : (k.type == CHAR ? extra : fnW);
                    k.weight = wd;
                    used += wd;
                }
                float spaceW = total - used - gapX * gaps;
                float x = side;
                for (Key k : row) {
                    float wd = k.type == SPACE ? spaceW : k.weight;
                    k.r.set(x, y, x + wd, y + rowH);
                    x += wd + gapX;
                }
                continue;
            }
            int letters = 0;
            for (Key k : row) {
                if (k.type == CHAR) {
                    letters++;
                }
            }
            float unit = (W - 2 * side - 9 * gapX) / 10f;
            boolean hasFn = row.size() > letters;
            float x;
            if (!hasFn) {
                float rowW = letters * unit + (letters - 1) * gapX;
                x = (W - rowW) / 2f;
                for (Key k : row) {
                    k.r.set(x, y, x + unit, y + rowH);
                    x += unit + gapX;
                }
            } else {
                float fnW = (W - 2 * side - letters * unit - (row.size() - 1) * gapX) / 2f;
                x = side;
                for (Key k : row) {
                    float wd = k.type == CHAR ? unit : fnW;
                    k.r.set(x, y, x + wd, y + rowH);
                    x += wd + gapX;
                }
            }
        }
        for (Key k : this.keys) {
            k.cx = k.r.centerX();
        }
    }

    // ---------- drawing ----------
    private int bg() {
        return this.dark ? 0xFF2A2A2D : 0xFFD2D5DB;
    }

    private int keyColor() {
        return this.dark ? 0xFF676769 : 0xFFFFFFFF;
    }

    private int fnColor() {
        return this.dark ? 0xFF454547 : 0xFFAFB4BE;
    }

    private int shadowColor() {
        return this.dark ? 0xFF1B1B1D : 0xFF898C92;
    }

    private int textColor() {
        return this.dark ? 0xFFFFFFFF : 0xFF000000;
    }

    @Override
    protected void onDraw(Canvas c) {
        float band = dp(BUBBLE_DP);
        this.fill.setColor(bg());
        c.drawRect(0, band, getWidth(), getHeight(), this.fill);
        float rad = dp(5.5f);
        for (Key k : this.keys) {
            boolean pressed = isDown(k);
            boolean isFn = k.type != CHAR && k.type != SPACE;
            int col = isFn ? fnColor() : keyColor();
            if (k.type == RETURN && blueReturn()) {
                col = 0xFF0A7AFF;
            }
            if (pressed) {
                if (k.type == CHAR || k.type == SPACE) {
                    col = this.dark ? 0xFF8E8E90 : 0xFFAFB4BE;
                } else if (k.type == RETURN && blueReturn()) {
                    col = 0xFF0662CC;
                } else {
                    col = this.dark ? 0xFF676769 : 0xFFFFFFFF;
                }
            }
            if ((k.type == SHIFT && (this.shift || this.caps)) || (k.type == BNTOG && this.layer.equals("bv"))) {
                col = this.dark ? 0xFFFFFFFF : 0xFFFFFFFF;
            }
            this.fill.setColor(shadowColor());
            c.drawRoundRect(k.r.left, k.r.top + dp(1), k.r.right, k.r.bottom + dp(1), rad, rad, this.fill);
            this.fill.setColor(col);
            c.drawRoundRect(k.r, rad, rad, this.fill);
            drawLabel(c, k, pressed);
        }
        if (this.bubbleKey != null && this.bubbleKey.type == CHAR) {
            drawBubble(c, this.bubbleKey);
        }
    }

    private boolean isDown(Key k) {
        for (int i = 0; i < this.down.size(); i++) {
            if (this.down.valueAt(i) == k) {
                return true;
            }
        }
        return false;
    }

    private String shown(Key k) {
        if (k.type == CHAR && this.layer.equals("en") && k.label.length() == 1 && (this.shift || this.caps)) {
            return k.label.toUpperCase();
        }
        return k.label;
    }

    private void drawLabel(Canvas c, Key k, boolean pressed) {
        float cx = k.r.centerX();
        float cy = k.r.centerY();
        int tc = textColor();
        if (k.type == RETURN && blueReturn()) {
            tc = 0xFFFFFFFF;
        }
        switch (k.type) {
            case SHIFT:
                drawShift(c, cx, cy, tc);
                return;
            case DELETE:
                drawDelete(c, cx, cy, tc);
                return;
            case LANG:
                drawGlobe(c, cx, cy, tc);
                return;
            default:
                break;
        }
        this.txt.setColor(tc);
        String label = shown(k);
        boolean small = k.type == NUM || k.type == ABC || k.type == SYM || k.type == RETURN || k.type == BNDIG || k.type == BNTOG || k.type == SPACE;
        if (k.type == SPACE) {
            label = this.lang.equals("bn") ? "\u09AC\u09BE\u0982\u09B2\u09BE" : "space";
        }
        this.txt.setTypeface(small ? this.tfBold : this.tf);
        float size = small ? dp(15.5f) : (this.layer.equals("bn") || this.layer.equals("bv") ? dp(20) : dp(24));
        if (this.layer.equals("num") || this.layer.equals("sym") || this.layer.equals("bd")) {
            size = k.type == CHAR ? dp(22) : dp(15.5f);
        }
        this.txt.setTextSize(size);
        Paint.FontMetrics fm = this.txt.getFontMetrics();
        c.drawText(label, cx, cy - (fm.ascent + fm.descent) / 2f, this.txt);
    }

    private void drawShift(Canvas c, float cx, float cy, int tc) {
        float s = dp(10);
        this.icon.setColor(tc);
        this.icon.setStrokeWidth(dp(1.8f));
        boolean on = this.shift || this.caps;
        this.icon.setStyle(on ? Paint.Style.FILL_AND_STROKE : Paint.Style.STROKE);
        this.path.reset();
        this.path.moveTo(cx, cy - s);
        this.path.lineTo(cx + s * 1.05f, cy + s * 0.1f);
        this.path.lineTo(cx + s * 0.45f, cy + s * 0.1f);
        this.path.lineTo(cx + s * 0.45f, cy + s * 0.85f);
        this.path.lineTo(cx - s * 0.45f, cy + s * 0.85f);
        this.path.lineTo(cx - s * 0.45f, cy + s * 0.1f);
        this.path.lineTo(cx - s * 1.05f, cy + s * 0.1f);
        this.path.close();
        c.drawPath(this.path, this.icon);
        if (this.caps) {
            this.icon.setStyle(Paint.Style.STROKE);
            c.drawLine(cx - s * 0.45f, cy + s * 1.2f, cx + s * 0.45f, cy + s * 1.2f, this.icon);
        }
        this.icon.setStyle(Paint.Style.STROKE);
    }

    private void drawDelete(Canvas c, float cx, float cy, int tc) {
        float w = dp(12);
        float hh = dp(8.5f);
        this.icon.setColor(tc);
        this.icon.setStyle(Paint.Style.STROKE);
        this.icon.setStrokeWidth(dp(1.7f));
        this.path.reset();
        this.path.moveTo(cx - w, cy);
        this.path.lineTo(cx - w * 0.45f, cy - hh);
        this.path.lineTo(cx + w, cy - hh);
        this.path.lineTo(cx + w, cy + hh);
        this.path.lineTo(cx - w * 0.45f, cy + hh);
        this.path.close();
        c.drawPath(this.path, this.icon);
        float x0 = cx + w * 0.15f;
        float q = dp(4);
        c.drawLine(x0 - q, cy - q, x0 + q, cy + q, this.icon);
        c.drawLine(x0 - q, cy + q, x0 + q, cy - q, this.icon);
    }

    private void drawGlobe(Canvas c, float cx, float cy, int tc) {
        float r = dp(9.5f);
        this.icon.setColor(tc);
        this.icon.setStyle(Paint.Style.STROKE);
        this.icon.setStrokeWidth(dp(1.5f));
        c.drawCircle(cx, cy - dp(3), r, this.icon);
        c.drawLine(cx - r, cy - dp(3), cx + r, cy - dp(3), this.icon);
        c.drawOval(cx - r * 0.45f, cy - dp(3) - r, cx + r * 0.45f, cy - dp(3) + r, this.icon);
        this.txt.setColor(tc);
        this.txt.setTypeface(this.tfBold);
        this.txt.setTextSize(dp(9));
        c.drawText(this.lang.equals("bn") ? "\u09AC\u09BE\u0982" : "EN", cx, cy + dp(15), this.txt);
    }

    private void drawBubble(Canvas c, Key k) {
        float bw = Math.max(k.r.width() * 1.55f, dp(46));
        float bh = k.r.height() * 1.45f;
        float left = Math.max(dp(2), Math.min(getWidth() - bw - dp(2), k.cx - bw / 2f));
        float bottom = k.r.top + dp(3);
        float top = bottom - bh;
        float min = dp(2);
        if (top < min) {
            top = min;
            bottom = top + bh;
        }
        RectF rr = new RectF(left, top, left + bw, bottom);
        float rad = dp(10);
        this.fill.setColor(0x33000000);
        c.drawRoundRect(rr.left, rr.top + dp(2), rr.right, rr.bottom + dp(2), rad, rad, this.fill);
        this.fill.setColor(this.dark ? 0xFF8A8A8D : 0xFFFFFFFF);
        c.drawRoundRect(rr, rad, rad, this.fill);
        this.txt.setColor(this.dark ? 0xFFFFFFFF : 0xFF000000);
        this.txt.setTypeface(this.tf);
        this.txt.setTextSize(dp(34));
        Paint.FontMetrics fm = this.txt.getFontMetrics();
        c.drawText(shown(k), rr.centerX(), rr.centerY() - (fm.ascent + fm.descent) / 2f, this.txt);
    }

    // ---------- touch ----------
    private Key hit(float x, float y) {
        Key best = null;
        float bestD = Float.MAX_VALUE;
        float padX = dp(3);
        float padY = dp(5);
        for (Key k : this.keys) {
            RectF r = k.r;
            if (x >= r.left - padX && x <= r.right + padX && y >= r.top - padY && y <= r.bottom + padY) {
                float dx = x - r.centerX();
                float dy = y - r.centerY();
                float dd = dx * dx + dy * dy;
                if (dd < bestD) {
                    bestD = dd;
                    best = k;
                }
            }
        }
        return best;
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        int action = e.getActionMasked();
        int idx = e.getActionIndex();
        int id = e.getPointerId(idx);
        switch (action) {
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_POINTER_DOWN: {
                float x = e.getX(idx);
                float y = e.getY(idx);
                if (y < dp(BUBBLE_DP) + dp(2) && this.down.size() == 0) {
                    return false;
                }
                Key k = hit(x, y);
                if (k == null) {
                    return true;
                }
                press(id, k);
                return true;
            }
            case MotionEvent.ACTION_MOVE:
                for (int i = 0; i < e.getPointerCount(); i++) {
                    int pid = e.getPointerId(i);
                    Key cur = this.down.get(pid);
                    if (cur == null) {
                        continue;
                    }
                    Key now = hit(e.getX(i), e.getY(i));
                    if (now != null && now != cur && cur.type == CHAR && now.type == CHAR) {
                        this.down.put(pid, now);
                        this.bubbleKey = now;
                        if (this.listener != null) {
                            this.listener.onFeedback(0);
                        }
                        invalidate();
                    }
                }
                return true;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP: {
                Key k = this.down.get(id);
                this.down.remove(id);
                if (k != null) {
                    release(k, true);
                }
                if (this.down.size() == 0) {
                    this.bubbleKey = null;
                }
                invalidate();
                return true;
            }
            case MotionEvent.ACTION_CANCEL:
                for (int i = 0; i < this.down.size(); i++) {
                    release(this.down.valueAt(i), false);
                }
                this.down.clear();
                this.bubbleKey = null;
                invalidate();
                return true;
            default:
                return true;
        }
    }

    private void press(int id, final Key k) {
        this.down.put(id, k);
        if (k.type == CHAR) {
            this.bubbleKey = k;
        }
        if (this.listener != null) {
            this.listener.onFeedback(k.type == DELETE ? 1 : (k.type == CHAR ? 0 : 2));
        }
        if (k.type == DELETE) {
            doDelete();
            cancelRepeat();
            this.repeat = new Runnable() {
                int n = 0;

                @Override
                public void run() {
                    if (KeyboardView.this.isDown(k)) {
                        KeyboardView.this.doDelete();
                        if (KeyboardView.this.listener != null) {
                            KeyboardView.this.listener.onFeedback(1);
                        }
                        n++;
                        KeyboardView.this.h.postDelayed(this, n > 12 ? 35 : 70);
                    }
                }
            };
            this.h.postDelayed(this.repeat, 420);
        } else if (k.type == LANG) {
            this.langLongFired = false;
            this.longLang = new Runnable() {
                @Override
                public void run() {
                    if (KeyboardView.this.isDown(k)) {
                        KeyboardView.this.langLongFired = true;
                        if (KeyboardView.this.listener != null) {
                            KeyboardView.this.listener.onSystemKeyboard();
                        }
                    }
                }
            };
            this.h.postDelayed(this.longLang, 550);
        }
        invalidate();
    }

    private void cancelRepeat() {
        if (this.repeat != null) {
            this.h.removeCallbacks(this.repeat);
            this.repeat = null;
        }
    }

    private void release(Key k, boolean commit) {
        cancelRepeat();
        if (this.longLang != null) {
            this.h.removeCallbacks(this.longLang);
            this.longLang = null;
        }
        if (!commit) {
            return;
        }
        switch (k.type) {
            case CHAR:
                typeChar(k);
                break;
            case SPACE:
                typeSpace();
                break;
            case RETURN:
                if (this.listener != null) {
                    this.listener.onEnter();
                    this.listener.onNeedContext();
                }
                this.lastChar = '\n';
                break;
            case SHIFT:
                long now = System.currentTimeMillis();
                if (now - this.lastShiftTap < 350 && this.shift) {
                    this.caps = true;
                } else if (this.caps) {
                    this.caps = false;
                    this.shift = false;
                } else {
                    this.shift = !this.shift;
                }
                this.autoShift = false;
                this.lastShiftTap = now;
                break;
            case NUM:
                this.layer = "num";
                build();
                break;
            case ABC:
                this.layer = this.lang.equals("bn") ? "bn" : "en";
                build();
                break;
            case SYM:
                this.layer = "sym";
                build();
                break;
            case BNDIG:
                this.layer = "bd";
                build();
                break;
            case BNTOG:
                this.layer = this.layer.equals("bn") ? "bv" : "bn";
                build();
                break;
            case LANG:
                if (!this.langLongFired) {
                    switchLanguage();
                }
                break;
            default:
                break;
        }
        invalidate();
    }

    private void switchLanguage() {
        String next = this.lang.equals("en") ? "bn" : "en";
        setLang(next);
        if (this.listener != null) {
            this.listener.onLanguage(next);
            this.listener.onNeedContext();
        }
    }

    private void typeChar(Key k) {
        String out = k.out;
        if (this.layer.equals("en") && out.length() == 1 && (this.shift || this.caps)) {
            out = out.toUpperCase();
        }
        if (this.listener != null) {
            this.listener.onText(out);
        }
        this.lastChar = out.isEmpty() ? 0 : out.charAt(out.length() - 1);
        if (this.layer.equals("en")) {
            if (this.shift && !this.caps) {
                this.shift = false;
                this.autoShift = false;
            }
        } else if (this.layer.equals("bv")) {
            this.layer = "bn";
            build();
        }
        if (out.equals(".") || out.equals("?") || out.equals("!") || out.equals("\u0964")) {
            if (this.listener != null) {
                this.listener.onNeedContext();
            }
        }
    }

    private void typeSpace() {
        long now = System.currentTimeMillis();
        boolean doubleSpace = this.lang.equals("en") && now - this.lastSpaceTap < 450 && Character.isLetterOrDigit(this.lastCharBeforeSpace);
        if (doubleSpace && this.listener != null) {
            this.listener.onDelete();
            this.listener.onText(". ");
            this.lastSpaceTap = 0;
            this.lastChar = ' ';
            this.listener.onNeedContext();
            return;
        }
        this.lastCharBeforeSpace = this.lastChar;
        this.lastSpaceTap = now;
        if (this.listener != null) {
            this.listener.onText(" ");
            this.listener.onNeedContext();
        }
        this.lastChar = ' ';
    }

    private char lastCharBeforeSpace = 0;

    private void doDelete() {
        if (this.listener != null) {
            this.listener.onDelete();
            this.listener.onNeedContext();
        }
    }
}
