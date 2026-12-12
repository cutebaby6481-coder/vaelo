package com.ghost.browser;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.text.Editable;
import android.text.InputType;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import org.json.JSONObject;

/* Controls the Vaelo keyboard: shows it for page text boxes and for the app's own input fields. */
final class Kb implements KeyboardView.Listener {
    static final int KEY = 0x7f0b0001;
    static volatile boolean enabled = true;
    static volatile boolean systemMode = false;

    interface Ctx {
        void got(String before);
    }

    interface Target {
        void commit(String s);

        void backspace();

        void enter();

        void context(Ctx cb);

        void useSystem();
    }

    private final MainActivity act;
    private KeyboardView view;
    private ViewGroup container;
    private Target target;
    private boolean sound = true;
    private boolean vibrate = true;
    private SoundPool pool;
    private int sKey;
    private int sDel;
    private int sMod;
    private boolean soundReady;

    Kb(MainActivity act) {
        this.act = act;
        Store st = act.getStore();
        enabled = st.getKbOn();
        this.sound = st.getKbSound();
        this.vibrate = st.getKbVib();
    }

    void setOptions(boolean sound, boolean vibrate) {
        this.sound = sound;
        this.vibrate = vibrate;
    }

    boolean isShowing() {
        return this.container != null && this.view != null && this.view.getParent() != null;
    }

    // original bottom padding of every container the keyboard has been put in (so it can never pile up)
    private final java.util.WeakHashMap<ViewGroup, Integer> basePad = new java.util.WeakHashMap<ViewGroup, Integer>();

    private final java.util.WeakHashMap<ViewGroup, Boolean> clipPad = new java.util.WeakHashMap<ViewGroup, Boolean>();

    private void restorePad(ViewGroup cont) {
        if (cont == null) {
            return;
        }
        Boolean clip = this.clipPad.remove(cont);
        if (clip != null) {
            cont.setClipToPadding(clip);
        }
        Integer base = this.basePad.remove(cont);
        if (base != null) {
            cont.setPadding(cont.getPaddingLeft(), cont.getPaddingTop(), cont.getPaddingRight(), base);
        }
    }

    private void removeFrom(ViewGroup p, KeyboardView v) {
        if (p == null || v == null) {
            return;
        }
        p.removeView(v);
        restorePad(p);
    }

    // ---------- keeping the phone's own keyboard away ----------
    private android.view.Window windowFor(ViewGroup cont) {
        Object tag = cont == null ? null : cont.getTag(KEY);
        return tag instanceof android.view.Window ? (android.view.Window) tag : this.act.getWindow();
    }

    /** The phone keyboard must not open while the Vaelo keyboard is in use: hide it a few times right after it tries. */
    private void quietPhoneKeyboard(final ViewGroup cont) {
        windowFor(cont).setSoftInputMode(51);
        int[] delays = {0, 60, 150, 320, 600};
        for (int dl : delays) {
            cont.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (Kb.this.isShowing() && !systemMode && Kb.this.container == cont) {
                        InputMethodManager imm = (InputMethodManager) Kb.this.act.getSystemService("input_method");
                        imm.hideSoftInputFromWindow(cont.getWindowToken(), 0);
                    }
                }
            }, dl);
        }
    }

    // ---------- finding where to put the keyboard ----------
    private ViewGroup containerFor(View v) {
        View p = v;
        while (p != null) {
            if (p instanceof ViewGroup && p.getTag(KEY) != null) {
                return (ViewGroup) p;
            }
            ViewParent pp = p.getParent();
            p = pp instanceof View ? (View) pp : null;
        }
        return this.act.root;
    }

    // ---------- web pages ----------
    void fromWeb(boolean show, String type, String hint, String autocap) {
        if (!enabled) {
            return;
        }
        if (!show) {
            if (systemMode) {
                this.act.getWindow().setSoftInputMode(51);
            }
            systemMode = false;
            hide();
            return;
        }
        if (systemMode) {
            return;
        }
        String h = hint == null ? "" : hint.toLowerCase();
        if (h.isEmpty() && "search".equals(type)) {
            h = "search";
        }
        String ac = autocap == null ? "" : autocap.toLowerCase();
        boolean caps = !(ac.equals("off") || ac.equals("none") || type.equals("password") || type.equals("email") || type.equals("url") || type.equals("search") || type.equals("number") || type.equals("tel"));
        present(this.act.root, new WebTarget(), type, h, caps);
        final WebView w = this.act.getWeb();
        w.postDelayed(new Runnable() {
            @Override
            public void run() {
                w.evaluateJavascript("(function(){var e=document.activeElement;if(e&&e.scrollIntoView)e.scrollIntoView({block:'center',behavior:'instant'})})()", null);
            }
        }, 320);
    }

    private final class WebTarget implements Target {
        private WebView w() {
            return Kb.this.act.getWeb();
        }

        private String find() {
            return "var d=document;try{while(d.activeElement&&d.activeElement.tagName==='IFRAME'&&d.activeElement.contentDocument)d=d.activeElement.contentDocument}catch(x){}";
        }

        @Override
        public void commit(String s) {
            w().evaluateJavascript("(function(t){" + find() + "if(!d.execCommand('insertText',false,t)){var e=d.activeElement;if(e&&typeof e.value==='string'){var ds=Object.getOwnPropertyDescriptor(Object.getPrototypeOf(e),'value');if(ds&&ds.set){ds.set.call(e,e.value+t);e.dispatchEvent(new Event('input',{bubbles:true}))}}}})(" + JSONObject.quote(s) + ")", null);
        }

        @Override
        public void backspace() {
            w().evaluateJavascript("(function(){" + find() + "if(!d.execCommand('delete')){var e=d.activeElement;if(e&&typeof e.value==='string'&&e.value.length){var ds=Object.getOwnPropertyDescriptor(Object.getPrototypeOf(e),'value');if(ds&&ds.set){ds.set.call(e,e.value.slice(0,-1));e.dispatchEvent(new Event('input',{bubbles:true}))}}}})()", null);
        }

        @Override
        public void enter() {
            w().evaluateJavascript("(function(){" + find() + "var e=d.activeElement;if(!e)return;function k(n){return e.dispatchEvent(new KeyboardEvent(n,{key:'Enter',code:'Enter',keyCode:13,which:13,bubbles:true,cancelable:true}))}"
                    + "if(e.tagName==='TEXTAREA'||e.isContentEditable){if(k('keydown')){if(!d.execCommand('insertLineBreak'))d.execCommand('insertText',false,'\\n')}k('keyup')}"
                    + "else{var ok=k('keydown');k('keypress');k('keyup');if(ok&&e.form){if(e.form.requestSubmit)e.form.requestSubmit();else e.form.submit()}}})()", null);
        }

        @Override
        public void context(final Ctx cb) {
            w().evaluateJavascript("(function(){" + find() + "var e=d.activeElement;if(e&&typeof e.value==='string'&&e.selectionStart!=null)return e.value.slice(Math.max(0,e.selectionStart-3),e.selectionStart);"
                    + "if(e&&e.isContentEditable){var s=d.getSelection();if(s&&s.anchorNode&&s.anchorNode.textContent)return s.anchorNode.textContent.slice(Math.max(0,s.anchorOffset-3),s.anchorOffset);return ''}return ''})()", new android.webkit.ValueCallback<String>() {
                @Override
                public void onReceiveValue(String v) {
                    try {
                        cb.got(new org.json.JSONArray("[" + v + "]").getString(0));
                    } catch (Exception e) {
                        cb.got("");
                    }
                }
            });
        }

        @Override
        public void useSystem() {
            WebView w = w();
            systemMode = true;
            InputMethodManager imm = (InputMethodManager) Kb.this.act.getSystemService("input_method");
            w.requestFocus();
            imm.restartInput(w);
            imm.showSoftInput(w, 0);
        }
    }

    // ---------- the app's own text fields ----------
    void bind(final EditText et) {
        et.setShowSoftInputOnFocus(!enabled);
        et.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean has) {
                if (!enabled) {
                    return;
                }
                if (has) {
                    Kb.this.showEdit(et);
                } else {
                    et.post(new Runnable() {
                        @Override
                        public void run() {
                            if (Kb.this.target instanceof EditTarget && ((EditTarget) Kb.this.target).et == et && !et.hasFocus()) {
                                Kb.this.hide();
                            }
                        }
                    });
                }
            }
        });
        et.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (enabled && !Kb.this.isShowing()) {
                    Kb.this.showEdit(et);
                }
            }
        });
    }

    private void showEdit(EditText et) {
        systemMode = false;
        boolean multi = (et.getInputType() & InputType.TYPE_TEXT_FLAG_MULTI_LINE) != 0 || et.getMinLines() > 1;
        present(containerFor(et), new EditTarget(et, multi), "text", "", true);
        final EditText f = et;
        et.postDelayed(new Runnable() {
            @Override
            public void run() {
                f.requestRectangleOnScreen(new android.graphics.Rect(0, 0, f.getWidth(), f.getHeight()), false);
            }
        }, 300);
    }

    private final class EditTarget implements Target {
        final EditText et;
        final boolean multi;

        EditTarget(EditText et, boolean multi) {
            this.et = et;
            this.multi = multi;
        }

        @Override
        public void commit(String s) {
            Editable ed = this.et.getText();
            int a = Math.max(0, this.et.getSelectionStart());
            int b = Math.max(0, this.et.getSelectionEnd());
            ed.replace(Math.min(a, b), Math.max(a, b), s);
        }

        @Override
        public void backspace() {
            Editable ed = this.et.getText();
            int a = Math.max(0, this.et.getSelectionStart());
            int b = Math.max(0, this.et.getSelectionEnd());
            if (a != b) {
                ed.delete(Math.min(a, b), Math.max(a, b));
            } else if (a > 0) {
                int from = a - 1;
                if (from > 0 && Character.isLowSurrogate(ed.charAt(from)) && Character.isHighSurrogate(ed.charAt(from - 1))) {
                    from--;
                }
                ed.delete(from, a);
            }
        }

        @Override
        public void enter() {
            if (this.multi) {
                commit("\n");
            } else {
                this.et.onEditorAction(EditorInfo.IME_ACTION_DONE);
                Kb.this.hide();
                this.et.clearFocus();
            }
        }

        @Override
        public void context(Ctx cb) {
            int a = Math.max(0, this.et.getSelectionStart());
            String t = this.et.getText().toString();
            cb.got(t.substring(Math.max(0, a - 3), Math.min(a, t.length())));
        }

        @Override
        public void useSystem() {
            this.et.setShowSoftInputOnFocus(true);
            Kb.this.hide();
            InputMethodManager imm = (InputMethodManager) Kb.this.act.getSystemService("input_method");
            this.et.requestFocus();
            imm.showSoftInput(this.et, 0);
        }
    }

    // ---------- showing and hiding ----------
    private void present(ViewGroup cont, Target t, String type, String hint, boolean caps) {
        if (this.view != null && this.container != cont) {
            detach(false);
        }
        if (this.view == null) {
            this.view = new KeyboardView(this.act, this.act.getIos().getDark());
            this.view.listener = this;
            this.view.setFonts(this.act.getIos().REG, this.act.getIos().MEDIUM);
            this.view.setLang(this.act.getStore().getKbLang());
        }
        this.target = t;
        this.view.setField(type, hint, caps);
        if (type.equals("number") || type.equals("tel")) {
            this.view.showNumbers();
        }
        attach(cont);
        quietPhoneKeyboard(cont);
        t.context(new Ctx() {
            @Override
            public void got(String before) {
                if (Kb.this.view != null) {
                    Kb.this.view.setContextBefore(before);
                }
            }
        });
    }

    private void attach(final ViewGroup cont) {
        final KeyboardView v = this.view;
        if (v.getParent() == cont) {
            this.container = cont;
            v.animate().cancel();
            v.setTranslationY(0);
            v.setVisibility(View.VISIBLE);
            v.setAlpha(1f);
            return;
        }
        if (v.getParent() instanceof ViewGroup) {
            // the keyboard was left in another container: take it out first
            removeFrom((ViewGroup) v.getParent(), v);
        }
        this.container = cont;
        int keysH = v.keysHeight();
        int total = keysH + (int) (KeyboardView.BUBBLE_DP * this.act.getResources().getDisplayMetrics().density + 0.5f);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-1, total, Gravity.BOTTOM);
        lp.bottomMargin = -keysH;
        Integer base = this.basePad.get(cont);
        if (base == null) {
            base = cont.getPaddingBottom();
            this.basePad.put(cont, base);
        }
        // the keyboard sits inside the bottom padding; without this Android clips it away and only the key-pop bubble shows
        if (!this.clipPad.containsKey(cont)) {
            this.clipPad.put(cont, cont.getClipToPadding());
        }
        cont.setClipToPadding(false);
        cont.setPadding(cont.getPaddingLeft(), cont.getPaddingTop(), cont.getPaddingRight(), base + keysH);
        cont.addView(v, lp);
        v.bringToFront();
        try {
            // the glass blur on sheet windows can hide the keyboard on some phones, so switch it off while typing
            android.view.Window kw = windowFor(cont);
            if (kw != null && android.os.Build.VERSION.SDK_INT >= 31) {
                kw.clearFlags(android.view.WindowManager.LayoutParams.FLAG_BLUR_BEHIND);
                android.view.WindowManager.LayoutParams kla = kw.getAttributes();
                kla.setBlurBehindRadius(0);
                kw.setAttributes(kla);
            }
        } catch (Throwable ignore) {
        }
        v.setVisibility(View.VISIBLE);
        v.setAlpha(1f);
        v.setTranslationY(total);
        v.animate().translationY(0).setDuration(260).setInterpolator(new DecelerateInterpolator(1.6f)).start();
        // safety net: if the slide-in animation is cancelled or never runs, still put the keyboard in place
        cont.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (Kb.this.view == v && Kb.this.container == cont && v.getParent() == cont) {
                    v.animate().cancel();
                    v.setTranslationY(0);
                    v.setVisibility(View.VISIBLE);
                    v.setAlpha(1f);
                }
            }
        }, 450);
    }

    private void detach(boolean animate) {
        final KeyboardView v = this.view;
        if (v == null) {
            return;
        }
        final ViewGroup p = v.getParent() instanceof ViewGroup ? (ViewGroup) v.getParent() : null;
        if (animate && p != null) {
            v.animate().translationY(v.getHeight()).setDuration(200).withEndAction(new Runnable() {
                @Override
                public void run() {
                    if (v.getParent() == p) {
                        removeFrom(p, v);
                    }
                }
            }).start();
        } else {
            v.animate().cancel();
            if (p != null) {
                removeFrom(p, v);
            }
        }
        this.container = null;
        this.target = null;
        if (!animate) {
            this.view = null;
        }
    }

    void hide() {
        if (this.view == null || this.view.getParent() == null || !(this.view.getParent() instanceof ViewGroup)) {
            return;
        }
        final KeyboardView fv = this.view;
        final ViewGroup fc = (ViewGroup) fv.getParent();
        this.container = null;
        this.target = null;
        final Runnable remove = new Runnable() {
            @Override
            public void run() {
                if (fv.getParent() == fc && (Kb.this.view != fv || Kb.this.container == null)) {
                    removeFrom(fc, fv);
                }
            }
        };
        fv.animate().translationY(fv.getHeight()).setDuration(200).withEndAction(remove).start();
        // safety net: the end action is skipped when the animation gets cancelled
        fc.postDelayed(remove, 450);
    }

    void onSettingChanged() {
        this.act.getWindow().setSoftInputMode(enabled ? 51 : 16);
        hide();
        systemMode = false;
        WebView w = this.act.getWeb();
        InputMethodManager imm = (InputMethodManager) this.act.getSystemService("input_method");
        imm.restartInput(w);
    }

    // ---------- KeyboardView.Listener ----------
    @Override
    public void onText(String s) {
        if (this.target != null) {
            this.target.commit(s);
        }
    }

    @Override
    public void onDelete() {
        if (this.target != null) {
            this.target.backspace();
        }
    }

    @Override
    public void onEnter() {
        if (this.target != null) {
            this.target.enter();
        }
    }

    @Override
    public void onNeedContext() {
        if (this.target != null) {
            this.target.context(new Ctx() {
                @Override
                public void got(String before) {
                    if (Kb.this.view != null) {
                        Kb.this.view.setContextBefore(before);
                    }
                }
            });
        }
    }

    @Override
    public void onSystemKeyboard() {
        Target t = this.target;
        if (t != null) {
            windowFor(this.container).setSoftInputMode(16);
            hide();
            t.useSystem();
        }
    }

    @Override
    public void onLanguage(String lang) {
        this.act.getStore().setKbLang(lang);
    }

    @Override
    public void onFeedback(int kind) {
        if (this.vibrate && this.view != null) {
            this.view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
        }
        if (this.sound) {
            playSound(kind);
        }
    }

    // ---------- key sounds (a short click made in code) ----------
    private void playSound(int kind) {
        try {
            if (this.pool == null) {
                AudioAttributes aa = new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build();
                this.pool = new SoundPool.Builder().setMaxStreams(4).setAudioAttributes(aa).build();
                final Context c = this.act;
                this.sKey = this.pool.load(wav(c, "k1.wav", 2300, 22, 120), 1);
                this.sDel = this.pool.load(wav(c, "k2.wav", 1500, 26, 100), 1);
                this.sMod = this.pool.load(wav(c, "k3.wav", 1900, 24, 110), 1);
                this.pool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                    @Override
                    public void onLoadComplete(SoundPool sp, int id, int status) {
                        Kb.this.soundReady = true;
                    }
                });
            }
            if (this.soundReady) {
                this.pool.play(kind == 1 ? this.sDel : (kind == 2 ? this.sMod : this.sKey), 0.55f, 0.55f, 1, 0, 1.0f);
            }
        } catch (Throwable t) {
            // sound is optional
        }
    }

    private static String wav(Context c, String name, double freq, int ms, double decay) throws Exception {
        File f = new File(c.getCacheDir(), name);
        if (f.exists() && f.length() > 100) {
            return f.getAbsolutePath();
        }
        int rate = 22050;
        int n = rate * ms / 1000;
        ByteArrayOutputStream pcm = new ByteArrayOutputStream();
        java.util.Random rnd = new java.util.Random(7);
        for (int i = 0; i < n; i++) {
            double t = i / (double) rate;
            double env = Math.exp(-t * decay * 6.0 / (ms / 10.0));
            double v = Math.sin(2 * Math.PI * freq * t) * 0.55 + (rnd.nextDouble() * 2 - 1) * 0.35;
            short s = (short) (v * env * 9000);
            pcm.write(s & 0xFF);
            pcm.write((s >> 8) & 0xFF);
        }
        byte[] data = pcm.toByteArray();
        try (FileOutputStream out = new FileOutputStream(f)) {
            java.nio.ByteBuffer bb = java.nio.ByteBuffer.allocate(44).order(java.nio.ByteOrder.LITTLE_ENDIAN);
            bb.put("RIFF".getBytes()).putInt(36 + data.length).put("WAVE".getBytes()).put("fmt ".getBytes());
            bb.putInt(16).putShort((short) 1).putShort((short) 1).putInt(rate).putInt(rate * 2).putShort((short) 2).putShort((short) 16);
            bb.put("data".getBytes()).putInt(data.length);
            out.write(bb.array());
            out.write(data);
        }
        return f.getAbsolutePath();
    }
}
