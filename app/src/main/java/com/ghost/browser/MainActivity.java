package com.ghost.browser;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.PixelCopy;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.WebViewAssetLoader;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: MainActivity.kt */
/* loaded from: classes3.dex */
public final class MainActivity extends Activity {
    ValueAnimator barAnim;
    boolean comboArmed;
    WebChromeClient.CustomViewCallback customCb;
    View customView;
    public DevTools devTools;
    GhostDl dl;
    boolean docStart;
    TextView fab;
    ValueCallback<Uri[]> fileCb;
    public Ios ios;
    IpWatch ipWatch;
    long leftAt;
    public Panel panel;
    View progressBar;
    final StatusBg statusBg = new StatusBg();
    int[] lastCols;
    Function1<Boolean, Unit> ownerCb;
    final int REQ_CONFIRM = 503;
    FrameLayout quickOverlay;
    FrameLayout root;
    Tabs tabs;
    Kb kb;
    boolean blocked;
    View downloadsOverlay;
    Function0<Unit> settingsClose;
    View settingsPage;
    boolean skipLockOnce;
    public Store store;
    Runnable themeTick;
    boolean unlocking;
    boolean volDn;
    boolean volUp;
    public WebView web;
    final Handler ui = new Handler(Looper.getMainLooper());
    String spoofJs = "";
    final HashSet<String> approved = new HashSet<>();
    int reqCode = 100;
    final HashMap<Integer, Function1<Boolean, Unit>> pendingPerm = new HashMap<>();
    int barColor = -1;
    volatile String pageUrl = "";
    final int REQ_FILE = 501;
    final int REQ_LOCK = 502;
    final String homeOrigin = "https://appassets.androidplatform.net";
    final String homeUrl = "https://appassets.androidplatform.net/assets/index.html";
    final int MATCH = -1;
    final int WRAP = -2;

    /* renamed from: prefs$delegate, reason: from kotlin metadata */
    final Lazy prefs = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.ghost.browser.MainActivity$prefs$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return MainActivity.this.getSharedPreferences("ghost", 0);
        }
    });
    final Runnable unhideRun = new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda15
        @Override // java.lang.Runnable
        public final void run() {
            MainActivity.unhideRun$lambda$0(MainActivity.this);
        }
    };

    /* renamed from: assetLoader$delegate, reason: from kotlin metadata */
    final Lazy assetLoader = LazyKt.lazy(new Function0<WebViewAssetLoader>() { // from class: com.ghost.browser.MainActivity$assetLoader$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final WebViewAssetLoader invoke() {
            WebViewAssetLoader build = new WebViewAssetLoader.Builder().addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(MainActivity.this)).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return build;
        }
    });

    public final Store getStore() {
        Store store = this.store;
        if (store != null) {
            return store;
        }
        Intrinsics.throwUninitializedPropertyAccessException("store");
        return null;
    }

    public final void setStore(Store store) {
        Intrinsics.checkNotNullParameter(store, "<set-?>");
        this.store = store;
    }

    public final WebView getWeb() {
        WebView webView = this.web;
        if (webView != null) {
            return webView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("web");
        return null;
    }

    public final void setWeb(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "<set-?>");
        this.web = webView;
    }

    public final Ios getIos() {
        Ios ios = this.ios;
        if (ios != null) {
            return ios;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ios");
        return null;
    }

    public final void setIos(Ios ios) {
        Intrinsics.checkNotNullParameter(ios, "<set-?>");
        this.ios = ios;
    }

    public final Panel getPanel() {
        Panel panel = this.panel;
        if (panel != null) {
            return panel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("panel");
        return null;
    }

    public final void setPanel(Panel panel) {
        Intrinsics.checkNotNullParameter(panel, "<set-?>");
        this.panel = panel;
    }

    public final DevTools getDevTools() {
        DevTools devTools = this.devTools;
        if (devTools != null) {
            return devTools;
        }
        Intrinsics.throwUninitializedPropertyAccessException("devTools");
        return null;
    }

    public final void setDevTools(DevTools devTools) {
        Intrinsics.checkNotNullParameter(devTools, "<set-?>");
        this.devTools = devTools;
    }

    public final boolean getDocStart() {
        return this.docStart;
    }

    public final void setDocStart(boolean z) {
        this.docStart = z;
    }

    final SharedPreferences getPrefs() {
        Object value = this.prefs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getFabHidden() {
        return getPrefs().getBoolean("fab_hidden", false);
    }

    final void setFabHidden(boolean v) {
        getPrefs().edit().putBoolean("fab_hidden", v).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unhideRun$lambda$0(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.comboArmed = false;
        if (this$0.getFabHidden()) {
            this$0.setFabHidden(false);
            if (this$0.fab != null) {
                TextView textView = this$0.fab;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fab");
                    textView = null;
                }
                textView.setVisibility(0);
            }
            this$0.toast("Floating button restored");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebViewAssetLoader getAssetLoader() {
        return (WebViewAssetLoader) this.assetLoader.getValue();
    }

    final int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!Guard.check(this)) {
            this.blocked = true;
            return;
        }
        setStore(new Store(this));
        setIos(new Ios(this));
        getIos().applyFont(getStore().getPhoneFont());
        this.kb = new Kb(this);
        getIos().setUserLite(getStore().getLiteMode());
        getWindow().setSoftInputMode(Kb.enabled ? 51 : 16);
        setPanel(new Panel(this, getStore(), getIos()));
        setDevTools(new DevTools(this, getIos()));
        this.ipWatch = new IpWatch(this, getStore());
        this.dl = new GhostDl(this);
        InputStream open = KX.open(getAssets(), "spoof.js");
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            BufferedReader it = bufferedReader;
            String readText = TextStreamsKt.readText(it);
            CloseableKt.closeFinally(bufferedReader, null);
            this.spoofJs = readText;
            applyLocale();
            int chrome = getIos().getDark() ? -16052974 : -1;
            this.barColor = chrome;
            getWindow().setBackgroundDrawable(this.statusBg);
            paintBar(new int[]{chrome});
            getWindow().setNavigationBarColor(chrome);
            WindowInsetsControllerCompat wic = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
            Intrinsics.checkNotNullExpressionValue(wic, "getInsetsController(...)");
            wic.setAppearanceLightStatusBars(!getIos().getDark());
            wic.setAppearanceLightNavigationBars(!getIos().getDark());
            if (savedInstanceState == null && getStore().getRandomNoise()) {
                LinkedHashMap m = new LinkedHashMap(Store.get$default(getStore(), null, 1, null));
                m.put("canvasNoise", String.valueOf(new Random().nextInt(99998) + 1));
                getStore().save(getStore().getActive(), m);
            }
            Blocker.INSTANCE.init(this);
            buildUi();
            setupWebView();
            applyOptions();
            applyProxy();
            if (savedInstanceState == null && getStore().getClearOnExit()) {
                clearAllData();
            }
            if (getStore().getAppLock() && canLock()) {
                requestUnlock();
            }
            this.approved.add(this.homeOrigin);
            if (!this.docStart) {
                toast("WebView is outdated - please update it");
            }
            if (Build.VERSION.SDK_INT >= 33) {
                withRuntime(new String[]{"android.permission.POST_NOTIFICATIONS"}, new Function1<Boolean, Unit>() { // from class: com.ghost.browser.MainActivity$onCreate$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean it2) {
                    }
                });
            }
            this.tabs = new Tabs(this);
            this.tabs.restoreCurrent();
        } finally {
        }
        if ("com.ghost.browser.OPEN_DOWNLOADS".equals(getIntent().getAction())) {
            final String hi = getIntent().getStringExtra("downloadId");
            this.root.post(new Runnable() {
                @Override
                public void run() {
                    new DownloadsPage(MainActivity.this).open(hi);
                }
            });
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        startThemeWatch();
        if (this.fab != null && this.customView == null && this.settingsPage == null) {
            TextView textView = this.fab;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fab");
                textView = null;
            }
            textView.setVisibility(getFabHidden() ? 8 : 0);
        }
        if (getStore().getAppLock() && !this.unlocking && this.leftAt > 0 && !this.skipLockOnce && System.currentTimeMillis() - this.leftAt > 15000 && canLock()) {
            requestUnlock();
        }
        this.skipLockOnce = false;
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.blocked) {
            return;
        }
        stopThemeWatch();
        if (this.tabs != null) {
            this.tabs.onStop();
        }
        this.leftAt = System.currentTimeMillis();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (!this.blocked && isFinishing() && getStore().getClearOnExit()) {
            clearAllData();
        }
        super.onDestroy();
    }

    final void applyLiteNow() {
        boolean lite = getIos().getLite();
        forEachWeb(new Function1<WebView, Unit>() {
            @Override
            public Unit invoke(WebView w) {
                w.evaluateJavascript("document.documentElement.classList.toggle('lite'," + lite + ")", null);
                return Unit.INSTANCE;
            }
        });
    }

    final void applyPhoneFont(WebView v) {
        if (v == null) {
            return;
        }
        String css = "html,body,body *:not(i):not(svg):not(svg *):not([class*=icon i]):not([class*=fa- i]):not([class*=material i]):not(code):not(pre):not(kbd):not(samp){font-family:system-ui,Roboto,sans-serif !important}";
        String js = "(function(){if(location.hostname==='appassets.androidplatform.net'){document.documentElement.classList.toggle('phonefont'," + getStore().getPhoneFont() + ");return}var id='__vaelo_font';var e=document.getElementById(id);" + (getStore().getPhoneFont()
                ? "if(!e){e=document.createElement('style');e.id=id;(document.head||document.documentElement).appendChild(e)}e.textContent=\"" + css + "\";"
                : "if(e)e.remove();") + "})()";
        v.evaluateJavascript(js, null);
    }

    public final void confirmOwner(Function1<Boolean, Unit> cb) {
        Object systemService = getSystemService("keyguard");
        KeyguardManager km = (KeyguardManager) systemService;
        Intent i = km.createConfirmDeviceCredentialIntent("Vaelo", "Confirm it is you to turn on App lock");
        if (i == null) {
            cb.invoke(Boolean.FALSE);
            return;
        }
        this.ownerCb = cb;
        this.unlocking = true;
        try {
            startActivityForResult(i, this.REQ_CONFIRM);
        } catch (Exception e) {
            this.unlocking = false;
            this.ownerCb = null;
            cb.invoke(Boolean.FALSE);
        }
    }

    public final boolean canLock() {
        Object systemService = getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        KeyguardManager km = (KeyguardManager) systemService;
        return km.isDeviceSecure();
    }

    final void requestUnlock() {
        Object systemService = getSystemService("keyguard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        KeyguardManager km = (KeyguardManager) systemService;
        Intent i = km.createConfirmDeviceCredentialIntent("Vaelo", "Unlock to continue");
        if (i == null) {
            return;
        }
        FrameLayout frameLayout = this.root;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.setVisibility(4);
        this.unlocking = true;
        try {
            startActivityForResult(i, this.REQ_LOCK);
        } catch (Exception e) {
            this.unlocking = false;
            FrameLayout frameLayout3 = this.root;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("root");
            } else {
                frameLayout2 = frameLayout3;
            }
            frameLayout2.setVisibility(0);
        }
    }

    public final void applyOptions() {
        if (getStore().getScreenSecure()) {
            getWindow().addFlags(8192);
        } else {
            getWindow().clearFlags(8192);
        }
        forEachWeb(new Function1<WebView, Unit>() {
            @Override
            public Unit invoke(WebView w) {
                w.getSettings().setLoadsImagesAutomatically(!MainActivity.this.getStore().getBlockImages());
                w.getSettings().setTextZoom(MainActivity.this.getStore().getTextZoom());
                return Unit.INSTANCE;
            }
        });
    }

    public final void applyProxy() {
        try {
            if (!WebViewFeature.isFeatureSupported(WebViewFeature.PROXY_OVERRIDE)) {
                return;
            }
            Executor direct = new Executor() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda5
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            };
            if (getStore().getProxy().length() == 0) {
                ProxyController.getInstance().clearProxyOverride(direct, new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivity.applyProxy$lambda$3();
                    }
                });
            } else {
                ProxyConfig cfg = new ProxyConfig.Builder().addProxyRule(getStore().getProxy()).build();
                Intrinsics.checkNotNullExpressionValue(cfg, "build(...)");
                ProxyController.getInstance().setProxyOverride(cfg, direct, new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivity.applyProxy$lambda$4();
                    }
                });
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyProxy$lambda$3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyProxy$lambda$4() {
    }

    public final void clearAllData() {
        try {
            CookieManager.getInstance().removeAllCookies(null);
            CookieManager.getInstance().flush();
            WebStorage.getInstance().deleteAllData();
            getWeb().clearCache(true);
            getWeb().clearHistory();
        } catch (Exception e) {
        }
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        if (this.blocked) {
            super.onBackPressed();
            return;
        }
        if (this.downloadsOverlay != null) {
            this.root.removeView(this.downloadsOverlay);
            this.downloadsOverlay = null;
            readThemeColor(getWeb());
            if (!getFabHidden() && this.customView == null) {
                this.fab.setVisibility(View.VISIBLE);
            }
            return;
        }
        if (this.kb != null && this.kb.isShowing()) {
            this.kb.hide();
            return;
        }
        if (this.tabs != null && this.tabs.isOpen()) {
            this.tabs.close();
            return;
        }
        if (this.settingsPage != null) {
            closeSettingsPage();
            return;
        }
        if (this.quickOverlay != null) {
            closeQuickMenu();
            return;
        }
        if (this.customView != null) {
            hideCustomView();
        } else if (getWeb().canGoBack()) {
            getWeb().goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 24) {
            this.volUp = true;
        }
        if (keyCode == 25) {
            this.volDn = true;
        }
        if (this.volUp && this.volDn && getFabHidden() && !this.comboArmed) {
            this.comboArmed = true;
            this.ui.postDelayed(this.unhideRun, 2000L);
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (keyCode == 24) {
            this.volUp = false;
        }
        if (keyCode == 25) {
            this.volDn = false;
        }
        if (!this.volUp || !this.volDn) {
            this.comboArmed = false;
            this.ui.removeCallbacks(this.unhideRun);
        }
        return super.onKeyUp(keyCode, event);
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (this.blocked) {
            return;
        }
        FrameLayout frameLayout = null;
        if (requestCode == this.REQ_CONFIRM) {
            this.unlocking = false;
            this.leftAt = System.currentTimeMillis();
            Function1<Boolean, Unit> ocb = this.ownerCb;
            this.ownerCb = null;
            if (ocb != null) {
                ocb.invoke(Boolean.valueOf(resultCode == -1));
            }
            return;
        }
        if (requestCode == this.REQ_LOCK) {
            this.unlocking = false;
            this.leftAt = System.currentTimeMillis();
            if (resultCode == -1) {
                FrameLayout frameLayout2 = this.root;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("root");
                } else {
                    frameLayout = frameLayout2;
                }
                frameLayout.setVisibility(0);
                return;
            }
            finish();
            return;
        }
        if (requestCode == this.REQ_FILE) {
            ValueCallback cb = this.fileCb;
            this.fileCb = null;
            if (cb != null) {
                cb.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(resultCode, data));
            }
        }
    }

    final void setFullscreen(boolean on) {
        WindowInsetsControllerCompat c = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(c, "getInsetsController(...)");
        if (on) {
            c.setSystemBarsBehavior(2);
            c.hide(WindowInsetsCompat.Type.systemBars());
        } else {
            c.show(WindowInsetsCompat.Type.systemBars());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCustomView(View view, WebChromeClient.CustomViewCallback cb) {
        if (this.customView != null) {
            if (cb != null) {
                cb.onCustomViewHidden();
                return;
            }
            return;
        }
        closeQuickMenu();
        this.customView = view;
        this.customCb = cb;
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout frameLayout = this.root;
        TextView textView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(view, new FrameLayout.LayoutParams(this.MATCH, this.MATCH));
        TextView textView2 = this.fab;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
        } else {
            textView = textView2;
        }
        textView.setVisibility(8);
        setFullscreen(true);
        setRequestedOrientation(6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideCustomView() {
        View v = this.customView;
        if (v == null) {
            return;
        }
        FrameLayout frameLayout = this.root;
        TextView textView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.removeView(v);
        this.customView = null;
        WebChromeClient.CustomViewCallback cb = this.customCb;
        this.customCb = null;
        if (cb != null) {
            cb.onCustomViewHidden();
        }
        TextView textView2 = this.fab;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
        } else {
            textView = textView2;
        }
        textView.setVisibility(getFabHidden() ? 8 : 0);
        setFullscreen(false);
        setRequestedOrientation(-1);
    }

    final int statusBarTop() {
        Insets insets;
        FrameLayout frameLayout = this.root;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        WindowInsetsCompat insets2 = ViewCompat.getRootWindowInsets(frameLayout);
        int top = (insets2 == null || (insets = insets2.getInsets(WindowInsetsCompat.Type.statusBars())) == null) ? 0 : insets.top;
        if (top > 0) {
            return top;
        }
        int id = getResources().getIdentifier("status_bar_height", "dimen", "android");
        return id > 0 ? getResources().getDimensionPixelSize(id) : dp(24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoadProgress(int p) {
        if (this.progressBar == null) {
            return;
        }
        View view = this.progressBar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view = null;
        }
        view.setY(0.0f);
        if (p < 100) {
            View view3 = this.progressBar;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.progressBar;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                view4 = null;
            }
            view4.setAlpha(1.0f);
            View view5 = this.progressBar;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            } else {
                view2 = view5;
            }
            view2.animate().scaleX(p / 100.0f).setDuration(120L).start();
            return;
        }
        View view6 = this.progressBar;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            view2 = view6;
        }
        view2.animate().scaleX(1.0f).setDuration(120L).withEndAction(new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.setLoadProgress$lambda$6(MainActivity.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLoadProgress$lambda$6(final MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.progressBar;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view = null;
        }
        view.animate().alpha(0.0f).setDuration(250L).withEndAction(new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.setLoadProgress$lambda$6$lambda$5(this$0);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLoadProgress$lambda$6$lambda$5(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.progressBar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view = null;
        }
        view.setVisibility(8);
        View view3 = this$0.progressBar;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            view2 = view3;
        }
        view2.setScaleX(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoadProgress() {
        if (this.progressBar == null) {
            return;
        }
        View view = this.progressBar;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view = null;
        }
        view.animate().cancel();
        View view3 = this.progressBar;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view3 = null;
        }
        view3.setVisibility(8);
        View view4 = this.progressBar;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view4 = null;
        }
        view4.setAlpha(1.0f);
        View view5 = this.progressBar;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        } else {
            view2 = view5;
        }
        view2.setScaleX(0.0f);
    }

    final int chromeColor() {
        return getIos().getDark() ? -16052974 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetBar() {
        applyBar(chromeColor());
    }

    final void setBarIcons(int color) {
        double r = Color.red(color) / 255.0d;
        double g = Color.green(color) / 255.0d;
        double b = Color.blue(color) / 255.0d;
        double lum = (0.299d * r) + (0.587d * g) + (0.114d * b);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (insetsController == null) {
            return;
        }
        insetsController.setAppearanceLightStatusBars(lum > 0.6d);
    }

    boolean sampling;

    final void sampleTop() {
        if (this.sampling || Build.VERSION.SDK_INT < 26) {
            return;
        }
        View w = getWeb();
        if (w == null || w.getWidth() <= 0 || w.getVisibility() != 0) {
            return;
        }
        int[] loc = new int[2];
        w.getLocationInWindow(loc);
        int y = loc[1] + dp(5);
        final int n = 24;
        final Bitmap bmp = Bitmap.createBitmap(n, 1, Bitmap.Config.ARGB_8888);
        this.sampling = true;
        try {
            PixelCopy.request(getWindow(), new Rect(0, y, w.getWidth(), y + 2), bmp, new PixelCopy.OnPixelCopyFinishedListener() {
                @Override
                public void onPixelCopyFinished(int result) {
                    MainActivity.this.sampling = false;
                    if (result != 0) {
                        return;
                    }
                    int[] cols = new int[n];
                    boolean same = true;
                    for (int i = 0; i < n; i++) {
                        cols[i] = bmp.getPixel(i, 0) | -16777216;
                        if (cols[i] != cols[0]) {
                            same = false;
                        }
                    }
                    MainActivity.this.paintBar(same ? new int[]{cols[0]} : cols);
                }
            }, this.ui);
        } catch (Throwable t) {
            this.sampling = false;
        }
    }

    final int sbPx() {
        int id = getResources().getIdentifier("status_bar_height", "dimen", "android");
        return id > 0 ? getResources().getDimensionPixelSize(id) : dp(24);
    }

    final void paintBar(int[] cols) {
        if (this.lastCols != null && java.util.Arrays.equals(this.lastCols, cols)) {
            return;
        }
        this.lastCols = cols;
        this.barColor = cols[0];
        this.statusBg.set(cols, chromeColor(), sbPx());
        getWindow().setStatusBarColor(cols.length == 1 ? cols[0] : 0);
        long r = 0;
        long g = 0;
        long b = 0;
        for (int c : cols) {
            r += Color.red(c);
            g += Color.green(c);
            b += Color.blue(c);
        }
        int n = cols.length;
        setBarIcons(Color.rgb((int) (r / n), (int) (g / n), (int) (b / n)));
    }

    final void applyBar(int color) {
        paintBar(new int[]{color});
    }

    final void startThemeWatch() {
        stopThemeWatch();
        Runnable runnable = new Runnable() { // from class: com.ghost.browser.MainActivity$startThemeWatch$r$1
            @Override // java.lang.Runnable
            public void run() {
                Handler handler;
                View view;
                View view2;
                if (MainActivity.this.web != null) {
                    view = MainActivity.this.settingsPage;
                    if (view == null) {
                        view2 = MainActivity.this.customView;
                        if (view2 == null && (MainActivity.this.tabs == null || !MainActivity.this.tabs.isOpen()) && (MainActivity.this.kb == null || !MainActivity.this.kb.isShowing())) {
                            MainActivity.this.readThemeColor(MainActivity.this.getWeb());
                        }
                    }
                }
                handler = MainActivity.this.ui;
                handler.postDelayed(this, getIos().getLite() ? 1500L : 900L);
            }
        };
        this.themeTick = runnable;
        this.ui.postDelayed(runnable, 400L);
    }

    final void stopThemeWatch() {
        Runnable r = this.themeTick;
        if (r != null) {
            this.ui.removeCallbacks(r);
        }
        this.themeTick = null;
    }

    final String unquoteJs(String r) {
        if (r == null) {
            return "";
        }
        String s = StringsKt.trim((CharSequence) r).toString();
        if (Intrinsics.areEqual(s, "null")) {
            return "";
        }
        if (s.length() >= 2 && KX.startsWith$default(s, "\"", false, 2, (Object) null) && KX.endsWith$default(s, "\"", false, 2, (Object) null)) {
            String substring = s.substring(1, s.length() - 1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            s = substring;
        }
        return KX.replace$default(s, "\\\"", "\"", false, 4, (Object) null);
    }

    final Integer parseCssColor(String raw) {
        String s = StringsKt.trim((CharSequence) raw).toString();
        if (s.length() == 0) {
            return null;
        }
        try {
            if (KX.startsWith$default(s, "#", false, 2, (Object) null)) {
                return Integer.valueOf(Color.parseColor(s));
            }
            if (!KX.startsWith$default(s, "rgb", false, 2, (Object) null)) {
                return null;
            }
            String inside = KX.substringBefore$default(KX.substringAfter$default(s, '(', (String) null, 2, (Object) null), ')', (String) null, 2, (Object) null);
            Iterable $this$map$iv = KX.split$default((CharSequence) inside, new String[]{","}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
            }
            List parts = (List) destination$iv$iv;
            if (parts.size() < 3) {
                return null;
            }
            float aa = parts.size() >= 4 ? Float.parseFloat((String) parts.get(3)) : 1.0f;
            if (aa < 0.5f) {
                return null;
            }
            return Integer.valueOf(Color.rgb((int) Float.parseFloat((String) parts.get(0)), (int) Float.parseFloat((String) parts.get(1)), (int) Float.parseFloat((String) parts.get(2))));
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readThemeColor(WebView view) {
        if (view != null) {
            view.evaluateJavascript("(function(){try{var m=document.querySelector('meta[name=\"theme-color\"]');if(m&&m.content&&/^\\s*(#|rgb)/i.test(m.content))return 'T|'+m.content.trim();if(location.hostname==='appassets.androidplatform.net'){var bb=getComputedStyle(document.documentElement).getPropertyValue('--base').trim();if(bb)return 'T|'+bb}var W=innerWidth,K=20,o=[];function pc(s){var r=/rgba?\\(([^)]+)\\)/.exec(s);if(!r)return null;var p=r[1].split(',').map(parseFloat);return (p.length>3&&p[3]<0.5)?null:p[0]+' '+p[1]+' '+p[2]}for(var i=0;i<K;i++){var x=Math.min(W-1,Math.floor((i+0.5)*W/K)),st=document.elementsFromPoint(x,2),c=null;for(var j=0;j<st.length&&!c;j++)c=pc(getComputedStyle(st[j]).backgroundColor);if(!c)c=pc(getComputedStyle(document.documentElement).backgroundColor);o.push(c||'255 255 255')}return 'S|'+o.join(',')}catch(e){return ''}})()", new ValueCallback() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda12
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    MainActivity.readThemeColor$lambda$9(MainActivity.this, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readThemeColor$lambda$9(MainActivity this$0, String r) {
        String v = this$0.unquoteJs(r);
        if (v.length() < 3) {
            return;
        }
        String body = v.substring(2);
        if (v.startsWith("T|")) {
            Integer color = this$0.parseCssColor(body);
            if (color != null) {
                this$0.paintBar(new int[]{color.intValue()});
            }
            return;
        }
        if (v.startsWith("S|")) {
            if (!this$0.getStore().getScreenSecure()) {
                this$0.sampleTop();
                return;
            }
            String[] parts = body.split(",");
            int[] cols = new int[parts.length];
            boolean same = true;
            for (int i = 0; i < parts.length; i++) {
                String[] p = parts[i].trim().split(" ");
                int c = -1;
                if (p.length >= 3) {
                    try {
                        c = Color.rgb((int) Float.parseFloat(p[0]), (int) Float.parseFloat(p[1]), (int) Float.parseFloat(p[2]));
                    } catch (Exception e) {
                        c = -1;
                    }
                }
                cols[i] = c;
                if (c != cols[0]) {
                    same = false;
                }
            }
            this$0.paintBar(same ? new int[]{cols[0]} : cols);
        }
    }

    public final void toast(final String m) {
        Intrinsics.checkNotNullParameter(m, "m");
        runOnUiThread(new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.toast$lambda$12(MainActivity.this, m);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toast$lambda$12(final MainActivity this$0, String m) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(m, "$m");
        if (this$0.root == null) {
            return;
        }
        final TextView t = new TextView(this$0);
        t.setText(m);
        t.setTextSize(14.0f);
        t.setTextColor(-1);
        t.setGravity(17);
        t.setSingleLine(true);
        t.setMaxLines(1);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setPadding(this$0.dp(18), this$0.dp(11), this$0.dp(18), this$0.dp(11));
        t.setBackground(this$0.getIos().rounded(-231986130, 20));
        t.setElevation(this$0.dp(16));
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(this$0.WRAP, this$0.WRAP, 49);
        lp.topMargin = this$0.statusBarTop() + this$0.dp(10);
        lp.leftMargin = this$0.dp(16);
        lp.rightMargin = this$0.dp(16);
        t.setAlpha(0.0f);
        t.setTranslationY(-this$0.dp(20));
        FrameLayout frameLayout = this$0.root;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(t, lp);
        t.animate().alpha(1.0f).translationY(0.0f).setDuration(200L).start();
        this$0.ui.postDelayed(new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.toast$lambda$12$lambda$11(t, this$0);
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toast$lambda$12$lambda$11(final TextView t, final MainActivity this$0) {
        Intrinsics.checkNotNullParameter(t, "$t");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        t.animate().alpha(0.0f).setDuration(250L).withEndAction(new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.toast$lambda$12$lambda$11$lambda$10(this$0, t);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toast$lambda$12$lambda$11$lambda$10(MainActivity this$0, TextView t) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(t, "$t");
        FrameLayout frameLayout = this$0.root;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.removeView(t);
    }

    final void applyLocale() {
        try {
            String str = (String) Store.get$default(getStore(), null, 1, null).get("langs");
            if (str == null) {
                str = "en-US";
            }
            Iterable $this$map$iv = KX.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it2 = (String) element$iv$iv;
                if (it2.length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            List tags = (List) destination$iv$iv2;
            if (!tags.isEmpty()) {
                LocaleList.setDefault(LocaleList.forLanguageTags(KX.joinToString$default(tags, ",", null, null, 0, null, null, 62, null)));
            }
        } catch (Exception e) {
        }
    }

    public final void applyProfile() {
        forEachWeb(new Function1<WebView, Unit>() {
            @Override
            public Unit invoke(WebView w) {
                w.getSettings().setUserAgentString((String) Store.get$default(MainActivity.this.getStore(), null, 1, null).get("ua"));
                return Unit.INSTANCE;
            }
        });
        applyLocale();
    }

    public final void goHome() {
        getWeb().loadUrl(this.homeUrl);
    }

    final void buildUi() {
        this.root = new FrameLayout(this);
        this.root.setTag(Kb.KEY, Boolean.TRUE);
        FrameLayout frameLayout = this.root;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.setBackgroundColor(getIos().getBG());
        setWeb(new VaeloWebView(this));
        FrameLayout frameLayout2 = this.root;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout2 = null;
        }
        frameLayout2.addView(getWeb(), new FrameLayout.LayoutParams(this.MATCH, this.MATCH));
        this.fab = new TextView(this);
        GradientDrawable outer = getIos().glass(0xC01C1F27, 18, 0x66FFFFFF);
        GradientDrawable ring = new GradientDrawable();
        ring.setShape(1);
        ring.setColor(1090519039);
        GradientDrawable inner = new GradientDrawable();
        inner.setShape(1);
        inner.setColor(-218103809);
        LayerDrawable ld = new LayerDrawable(new Drawable[]{outer, ring, inner});
        ld.setLayerInset(1, dp(8), dp(8), dp(8), dp(8));
        ld.setLayerInset(2, dp(14), dp(14), dp(14), dp(14));
        TextView textView = this.fab;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView = null;
        }
        textView.setBackground(ld);
        TextView textView2 = this.fab;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView2 = null;
        }
        textView2.setElevation(dp(8));
        TextView textView3 = this.fab;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView3 = null;
        }
        textView3.setAlpha(0.92f);
        FrameLayout frameLayout3 = this.root;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout3 = null;
        }
        TextView textView4 = this.fab;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView4 = null;
        }
        frameLayout3.addView(textView4, new FrameLayout.LayoutParams(dp(52), dp(52), 8388659));
        this.progressBar = new View(this);
        View view = this.progressBar;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view = null;
        }
        view.setBackground(getIos().gradient(0xFF5AC8FA, 0xFF0A84FF, 2));
        View view2 = this.progressBar;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view2 = null;
        }
        view2.setElevation(dp(20));
        View view3 = this.progressBar;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view3 = null;
        }
        view3.setPivotX(0.0f);
        View view4 = this.progressBar;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view4 = null;
        }
        view4.setScaleX(0.0f);
        View view5 = this.progressBar;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view5 = null;
        }
        view5.setVisibility(8);
        FrameLayout frameLayout4 = this.root;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout4 = null;
        }
        View view6 = this.progressBar;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            view6 = null;
        }
        frameLayout4.addView(view6, new FrameLayout.LayoutParams(this.MATCH, dp(3), 48));
        FrameLayout frameLayout5 = this.root;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout5 = null;
        }
        setContentView(frameLayout5);
        TextView textView5 = this.fab;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView5 = null;
        }
        textView5.setVisibility(getFabHidden() ? 8 : 0);
        FrameLayout frameLayout6 = this.root;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout6 = null;
        }
        frameLayout6.post(new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.buildUi$lambda$15(MainActivity.this);
            }
        });
        setupFab();
        fabShimmer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildUi$lambda$15(MainActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.fab;
        FrameLayout frameLayout = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView = null;
        }
        FrameLayout frameLayout2 = this$0.root;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout2 = null;
        }
        textView.setX(frameLayout2.getWidth() - this$0.dp(58));
        TextView textView2 = this$0.fab;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView2 = null;
        }
        float statusBarTop = this$0.statusBarTop();
        FrameLayout frameLayout3 = this$0.root;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        } else {
            frameLayout = frameLayout3;
        }
        textView2.setY(Math.max(statusBarTop, frameLayout.getHeight() * 0.55f));
    }

    final void fabShimmer() {
        if (getIos().getLite()) {
            return;
        }
        final TextView f = this.fab;
        final int size = dp(56);
        final View band = new View(this);
        int bw = Math.max(dp(26), 1);
        android.graphics.LinearGradient lg = new android.graphics.LinearGradient(0, 0, bw, 0,
                new int[]{0x00FFFFFF, getIos().dark ? 0x40FFFFFF : 0x66FFFFFF, getIos().dark ? 0x70FFFFFF : 0x99FFFFFF, getIos().dark ? 0x40FFFFFF : 0x66FFFFFF, 0x00FFFFFF},
                new float[]{0.0f, 0.35f, 0.5f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
        android.graphics.Paint p = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
        p.setShader(lg);
        android.graphics.drawable.ShapeDrawable sd = new android.graphics.drawable.ShapeDrawable(new android.graphics.drawable.shapes.RoundRectShape(new float[]{dp(18), dp(18), dp(18), dp(18), dp(18), dp(18), dp(18), dp(18)}, null, null));
        sd.getPaint().set(p);
        band.setBackground(sd);
        band.setElevation(dp(9));
        band.setAlpha(0.0f);
        this.root.addView(band, new FrameLayout.LayoutParams(size, size));
        final Runnable[] loop = new Runnable[1];
        loop[0] = new Runnable() {
            @Override
            public void run() {
                if (!band.isAttachedToWindow() || f == null) {
                    return;
                }
                band.setX(f.getX());
                band.setY(f.getY());
                band.setTranslationX(f.getX() - size);
                band.setAlpha(f.getVisibility() == View.VISIBLE ? 1.0f : 0.0f);
                band.animate().translationX(f.getX() + size).setDuration(950L)
                        .setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator())
                        .withEndAction(new Runnable() {
                            @Override
                            public void run() {
                                band.setAlpha(0.0f);
                                if (band.isAttachedToWindow()) {
                                    band.postDelayed(loop[0], 4500L);
                                }
                            }
                        }).start();
            }
        };
        band.postDelayed(loop[0], 1200L);
    }

    final void setupFab() {
        final Ref.FloatRef dX = new Ref.FloatRef();
        final Ref.FloatRef dY = new Ref.FloatRef();
        final Ref.FloatRef downX = new Ref.FloatRef();
        final Ref.FloatRef downY = new Ref.FloatRef();
        final Ref.BooleanRef moved = new Ref.BooleanRef();
        final Ref.BooleanRef longDone = new Ref.BooleanRef();
        final Runnable longRun = new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.setupFab$lambda$16(moved, longDone, MainActivity.this);
            }
        };
        TextView textView = this.fab;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView = null;
        }
        textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean z;
                z = MainActivity.setupFab$lambda$17(dX, dY, downX, downY, moved, longDone, MainActivity.this, longRun, view, motionEvent);
                return z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupFab$lambda$16(Ref.BooleanRef moved, Ref.BooleanRef longDone, MainActivity this$0) {
        Intrinsics.checkNotNullParameter(moved, "$moved");
        Intrinsics.checkNotNullParameter(longDone, "$longDone");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!moved.element) {
            longDone.element = true;
            this$0.closeQuickMenu();
            this$0.setFabHidden(true);
            TextView textView = this$0.fab;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fab");
                textView = null;
            }
            textView.setVisibility(8);
            this$0.toast("Button hidden - press Vol + and Vol - together to show");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupFab$lambda$17(Ref.FloatRef dX, Ref.FloatRef dY, Ref.FloatRef downX, Ref.FloatRef downY, Ref.BooleanRef moved, Ref.BooleanRef longDone, MainActivity this$0, Runnable longRun, View v, MotionEvent e) {
        float tx;
        Intrinsics.checkNotNullParameter(dX, "$dX");
        Intrinsics.checkNotNullParameter(dY, "$dY");
        Intrinsics.checkNotNullParameter(downX, "$downX");
        Intrinsics.checkNotNullParameter(downY, "$downY");
        Intrinsics.checkNotNullParameter(moved, "$moved");
        Intrinsics.checkNotNullParameter(longDone, "$longDone");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(longRun, "$longRun");
        switch (e.getActionMasked()) {
            case 0:
                dX.element = v.getX() - e.getRawX();
                dY.element = v.getY() - e.getRawY();
                downX.element = e.getRawX();
                downY.element = e.getRawY();
                moved.element = false;
                longDone.element = false;
                v.animate().scaleX(0.9f).scaleY(0.9f).setDuration(80L).start();
                this$0.ui.postDelayed(longRun, 700L);
                break;
            case 1:
                this$0.ui.removeCallbacks(longRun);
                v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                if (moved.element) {
                    float x = v.getX() + (v.getWidth() / 2.0f);
                    FrameLayout frameLayout = this$0.root;
                    if (frameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        frameLayout = null;
                    }
                    if (x < frameLayout.getWidth() / 2.0f) {
                        tx = this$0.dp(6);
                    } else {
                        FrameLayout frameLayout2 = this$0.root;
                        if (frameLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("root");
                            frameLayout2 = null;
                        }
                        tx = (frameLayout2.getWidth() - v.getWidth()) - this$0.dp(6);
                    }
                    v.animate().x(tx).setDuration(200L).start();
                } else if (!longDone.element) {
                    this$0.toggleQuickMenu();
                }
                break;
            case 2:
                if (Math.abs(e.getRawX() - downX.element) > this$0.dp(8) || Math.abs(e.getRawY() - downY.element) > this$0.dp(8)) {
                    moved.element = true;
                    this$0.ui.removeCallbacks(longRun);
                }
                if (moved.element) {
                    FrameLayout frameLayout3 = this$0.root;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        frameLayout3 = null;
                    }
                    float maxX = Math.max(0.0f, frameLayout3.getWidth() - v.getWidth());
                    float minY = this$0.statusBarTop();
                    FrameLayout frameLayout4 = this$0.root;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        frameLayout4 = null;
                    }
                    float maxY = Math.max(minY, (frameLayout4.getHeight() - v.getHeight()) - this$0.dp(16));
                    v.setX(RangesKt.coerceIn(e.getRawX() + dX.element, 0.0f, maxX));
                    v.setY(RangesKt.coerceIn(e.getRawY() + dY.element, minY, maxY));
                }
                break;
            case 3:
                this$0.ui.removeCallbacks(longRun);
                v.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                break;
        }
        return true;
    }

    final void toggleQuickMenu() {
        if (this.quickOverlay != null) {
            closeQuickMenu();
        } else {
            openQuickMenu();
        }
    }

    final void setContentBlur(boolean on) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                getWeb().setRenderEffect((on && !getIos().getLite()) ? RenderEffect.createBlurEffect(dp(20), dp(20), Shader.TileMode.CLAMP) : null);
            } catch (Exception e) {
            }
        }
    }

    final View centerDot() {
        View v = new View(this);
        GradientDrawable outer = new GradientDrawable();
        outer.setShape(1);
        outer.setColor(0x33FFFFFF);
        outer.setStroke(getIos().hairPx(), 0x80FFFFFF);
        GradientDrawable dot = new GradientDrawable();
        dot.setShape(1);
        dot.setColor(-218103809);
        LayerDrawable ld = new LayerDrawable(new Drawable[]{outer, dot});
        ld.setLayerInset(1, dp(19), dp(19), dp(19), dp(19));
        v.setBackground(ld);
        v.setElevation(dp(10));
        return v;
    }

    final View menuButton(String icon, boolean accent, final Function0<Unit> action) {
        FrameLayout box = new FrameLayout(this);
        ImageView iv = new ImageView(this);
        iv.setImageDrawable(Icons.INSTANCE.drawable(icon, -1, 2.0f));
        iv.setPadding(dp(15), dp(15), dp(15), dp(15));
        Ios ios = getIos();
        iv.setBackground(accent ? ios.gradient(ios.getACC1(), ios.getACC2(), 27) : ios.glass(0x40FFFFFF, 27, 0x8CFFFFFF));
        iv.setOutlineProvider(android.view.ViewOutlineProvider.BACKGROUND);
        iv.setClipToOutline(true);
        iv.setElevation(dp(3));
        box.addView(iv, new FrameLayout.LayoutParams(dp(56), dp(56)));
        if (icon.equals("tabs") && this.tabs != null) {
            TextView cnt = new TextView(this);
            cnt.setText(String.valueOf(this.tabs.count()));
            cnt.setTextColor(-1);
            cnt.setTextSize(11.5f);
            cnt.setTypeface(ios.MEDIUM);
            cnt.setGravity(17);
            cnt.setElevation(dp(9));
            box.addView(cnt, new FrameLayout.LayoutParams(dp(56), dp(56)));
        }
        box.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                action.invoke();
            }
        });
        return box;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void menuButton$lambda$18(Function0 action, View it) {
        Intrinsics.checkNotNullParameter(action, "$action");
        action.invoke();
    }

    final void openQuickMenu() {
        TextView textView = this.fab;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView = null;
        }
        float x = textView.getX();
        TextView textView2 = this.fab;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView2 = null;
        }
        float cx = x + (textView2.getWidth() / 2.0f);
        TextView textView3 = this.fab;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView3 = null;
        }
        float y = textView3.getY();
        TextView textView4 = this.fab;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView4 = null;
        }
        float cy = y + (textView4.getHeight() / 2.0f);
        FrameLayout overlay = new FrameLayout(this);
        View scrim = new View(this);
        scrim.setBackgroundColor(1291845632);
        scrim.setAlpha(0.0f);
        scrim.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.openQuickMenu$lambda$19(MainActivity.this, view);
            }
        });
        overlay.addView(scrim, new FrameLayout.LayoutParams(this.MATCH, this.MATCH));
        View dot = centerDot();
        overlay.addView(dot, new FrameLayout.LayoutParams(dp(52), dp(52)));
        dot.setX(cx - dp(26));
        dot.setY(cy - dp(26));
        dot.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.openQuickMenu$lambda$20(MainActivity.this, view);
            }
        });
        String str = "settings";
        List items = KX.listOf(new Pair[]{TuplesKt.to("home", new Function0<Unit>() { // from class: com.ghost.browser.MainActivity$openQuickMenu$items$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.goHome();
                MainActivity.this.closeQuickMenu();
            }
        }), TuplesKt.to("tabs", new Function0<Unit>() { // from class: com.ghost.browser.MainActivity$openQuickMenu$items$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.closeQuickMenu();
                MainActivity.this.tabs.open();
            }
        }), TuplesKt.to("refresh", new Function0<Unit>() { // from class: com.ghost.browser.MainActivity$openQuickMenu$items$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.closeQuickMenu();
                MainActivity.this.getWeb().reload();
            }
        }), TuplesKt.to("settings", new Function0<Unit>() { // from class: com.ghost.browser.MainActivity$openQuickMenu$items$4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity.this.closeQuickMenu();
                MainActivity.this.getPanel().open();
            }
        })});
        FrameLayout frameLayout = this.root;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        boolean onRight = cx > ((float) frameLayout.getWidth()) / 2.0f;
        float edge = dp(150);
        boolean nearTop = cy < ((float) statusBarTop()) + edge;
        FrameLayout frameLayout2 = this.root;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout2 = null;
        }
        boolean nearBottom = cy > ((float) frameLayout2.getHeight()) - edge;
        boolean corner = nearTop || nearBottom;
        double spread = corner ? 90.0d : 120.0d;
        double base = corner ? onRight ? nearTop ? 225.0d : 135.0d : nearTop ? -45.0d : 45.0d : onRight ? 180.0d : 0.0d;
        float gapNeed = ((dp(66) * 1.22f) * (items.size() - 1)) / ((float) Math.toRadians(spread));
        float dp = dp(118);
        FrameLayout frameLayout3 = this.root;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout3 = null;
        }
        int width = frameLayout3.getWidth();
        FrameLayout frameLayout4 = this.root;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout4 = null;
        }
        float wanted = Math.min(dp, Math.min(width, frameLayout4.getHeight()) * 0.3f);
        float radius = Math.max(gapNeed, wanted);
        float half = dp(24);
        Iterator it = items.iterator();
        int i = 0;
        while (true) {
            boolean onRight2 = onRight;
            if (!it.hasNext()) {
                break;
            }
            int i2 = i;
            i++;
            Pair item = (Pair) it.next();
            float edge2 = edge;
            float wanted2 = wanted;
            boolean nearBottom2 = nearBottom;
            double frac = i2 / ((double) (items.size() - 1));
            double ang = Math.toRadians((base - (spread / 2)) + (spread * frac));
            double frac2 = cx;
            View scrim2 = scrim;
            float targetX = (float) ((frac2 + (radius * Math.cos(ang))) - dp(28));
            float targetY = (float) ((cy - (radius * Math.sin(ang))) - dp(28));
            View btn = menuButton((String) item.getFirst(), Intrinsics.areEqual(item.getFirst(), str), (Function0) item.getSecond());
            overlay.addView(btn, new FrameLayout.LayoutParams(dp(56), dp(56)));
            btn.setX(cx - dp(28));
            btn.setY(cy - dp(28));
            btn.setAlpha(0.0f);
            btn.setScaleX(0.6f);
            btn.setScaleY(0.6f);
            btn.animate().x(targetX).y(targetY).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(i2 * 30).setDuration(220L).setInterpolator(new DecelerateInterpolator()).start();
            scrim = scrim2;
            radius = radius;
            edge = edge2;
            onRight = onRight2;
            nearTop = nearTop;
            items = items;
            wanted = wanted2;
            nearBottom = nearBottom2;
            str = str;
        }
        View scrim3 = scrim;
        FrameLayout frameLayout5 = this.root;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout5 = null;
        }
        frameLayout5.addView(overlay, new FrameLayout.LayoutParams(this.MATCH, this.MATCH));
        this.quickOverlay = overlay;
        TextView textView5 = this.fab;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
            textView5 = null;
        }
        textView5.setVisibility(4);
        setContentBlur(true);
        scrim3.animate().alpha(1.0f).setDuration(180L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openQuickMenu$lambda$19(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.closeQuickMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openQuickMenu$lambda$20(MainActivity this$0, View it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.closeQuickMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeQuickMenu() {
        final FrameLayout overlay = this.quickOverlay;
        if (overlay == null) {
            return;
        }
        TextView textView = null;
        this.quickOverlay = null;
        setContentBlur(false);
        if (!getFabHidden() && this.customView == null) {
            TextView textView2 = this.fab;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fab");
            } else {
                textView = textView2;
            }
            textView.setVisibility(0);
        }
        overlay.animate().alpha(0.0f).setDuration(150L).withEndAction(new Runnable() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.closeQuickMenu$lambda$21(MainActivity.this, overlay);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void closeQuickMenu$lambda$21(MainActivity this$0, FrameLayout overlay) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(overlay, "$overlay");
        FrameLayout frameLayout = this$0.root;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.removeView(overlay);
    }

    public final PageHandle openSettingsPage(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        closeSettingsPage();
        final LinearLayout page = new LinearLayout(this);
        page.setOrientation(1);
        page.setBackground(getIos().pageBg());
        page.setElevation(dp(12));
        page.setClickable(true);
        LinearLayout top = new LinearLayout(this);
        top.setOrientation(0);
        top.setGravity(16);
        top.setPadding(dp(16), statusBarTop() + dp(10), dp(12), dp(10));
        TextView tt = getIos().text(title, 25.0f, getIos().getTEXT(), true);
        tt.setLetterSpacing(-0.02f);
        top.addView(tt, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
        TextView done = getIos().medium("Done", 16.0f, getIos().getBLUE());
        done.setPadding(dp(10), dp(8), dp(6), dp(8));
        top.addView(done);
        page.addView(top, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(1);
        header.setPadding(dp(14), 0, dp(14), dp(4));
        page.addView(header, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        ScrollView scroll = new ScrollView(this);
        scroll.setVerticalScrollBarEnabled(false);
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(1);
        body.setPadding(0, 0, 0, dp(40));
        scroll.addView(body, new ViewGroup.LayoutParams(this.MATCH, this.WRAP));
        page.addView(scroll, new LinearLayout.LayoutParams(this.MATCH, 0, 1.0f));
        FrameLayout frameLayout = this.root;
        TextView textView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            frameLayout = null;
        }
        frameLayout.addView(page, new FrameLayout.LayoutParams(this.MATCH, this.MATCH));
        this.settingsPage = page;
        paintBar(new int[]{getIos().pageTop()});
        TextView textView2 = this.fab;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fab");
        } else {
            textView = textView2;
        }
        textView.setVisibility(8);
        hideLoadProgress();
        final Function0 close = new Function0<Unit>() { // from class: com.ghost.browser.MainActivity$openSettingsPage$close$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                View view;
                FrameLayout frameLayout2;
                boolean fabHidden;
                View view2;
                TextView textView3;
                view = MainActivity.this.settingsPage;
                if (view == page) {
                    frameLayout2 = MainActivity.this.root;
                    TextView textView4 = null;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("root");
                        frameLayout2 = null;
                    }
                    frameLayout2.removeView(page);
                    MainActivity.this.settingsPage = null;
                    MainActivity.this.settingsClose = null;
                    MainActivity.this.readThemeColor(MainActivity.this.getWeb());
                    fabHidden = MainActivity.this.getFabHidden();
                    if (!fabHidden) {
                        view2 = MainActivity.this.customView;
                        if (view2 == null) {
                            textView3 = MainActivity.this.fab;
                            if (textView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("fab");
                            } else {
                                textView4 = textView3;
                            }
                            textView4.setVisibility(0);
                        }
                    }
                    MainActivity.this.readThemeColor(MainActivity.this.getWeb());
                }
            }
        };
        this.settingsClose = close;
        done.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.openSettingsPage$lambda$22(close, view);
            }
        });
        return new PageHandle(header, body, close);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSettingsPage$lambda$22(Function0 close, View it) {
        Intrinsics.checkNotNullParameter(close, "$close");
        close.invoke();
    }

    public final void closeSettingsPage() {
        Function0<Unit> function0 = this.settingsClose;
        if (function0 != null) {
            function0.invoke();
        }
    }

    final WebView createTabWebView() {
        WebView nw = new VaeloWebView(this);
        setWeb(nw);
        setupWebView();
        return nw;
    }

    final void forEachWeb(Function1<WebView, Unit> fn) {
        if (this.tabs == null) {
            fn.invoke(getWeb());
            return;
        }
        for (WebView w : this.tabs.liveWebs()) {
            fn.invoke(w);
        }
    }

    final void setupWebView() {
        WebSettings s = getWeb().getSettings();
        Intrinsics.checkNotNullExpressionValue(s, "getSettings(...)");
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setGeolocationEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setBuiltInZoomControls(true);
        s.setDisplayZoomControls(false);
        s.setUseWideViewPort(true);
        s.setLoadWithOverviewMode(true);
        GhostDl ghostDl = null;
        s.setUserAgentString((String) Store.get$default(getStore(), null, 1, null).get("ua"));
        s.setSupportMultipleWindows(true);
        s.setJavaScriptCanOpenWindowsAutomatically(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(getWeb(), true);
        getWeb().addJavascriptInterface(new GhostBridge(this, getStore()), "GhostBridge");
        WebView web = getWeb();
        GhostDl ghostDl2 = this.dl;
        if (ghostDl2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dl");
        } else {
            ghostDl = ghostDl2;
        }
        web.addJavascriptInterface(ghostDl, "GhostDl");
        getWeb().setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                WebView.HitTestResult r = MainActivity.this.getWeb().getHitTestResult();
                int t = r.getType();
                if ((t == 5 || t == 8) && r.getExtra() != null) {
                    final String u = r.getExtra();
                    final long t0 = MediaSheet.last;
                    MainActivity.this.ui.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (MediaSheet.last == t0) {
                                String page = MainActivity.this.getWeb().getUrl();
                                MediaSheet.show(MainActivity.this, "{\"type\":\"image\",\"url\":" + org.json.JSONObject.quote(u) + ",\"page\":" + org.json.JSONObject.quote(page == null ? "" : page) + "}");
                            }
                        }
                    }, 340L);
                }
                return false;
            }
        });
        getWeb().setDownloadListener(new DownloadListener() { // from class: com.ghost.browser.MainActivity$$ExternalSyntheticLambda4
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                MainActivity.setupWebView$lambda$23(MainActivity.this, str, str2, str3, str4, j);
            }
        });
        this.docStart = WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT);
        if (this.docStart) {
            WebViewCompat.addDocumentStartJavaScript(getWeb(), KbdJs.JS, SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(getWeb(), SelectJs.JS, SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(getWeb(), DateTimeJs.JS, SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(getWeb(), ColorJs.JS, SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(getWeb(), MediaJs.JS, SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES));
            WebViewCompat.addDocumentStartJavaScript(getWeb(), this.spoofJs, SetsKt.setOf(ProxyConfig.MATCH_ALL_SCHEMES));
            if (getIos().getLite()) {
                WebViewCompat.addDocumentStartJavaScript(getWeb(), "document.documentElement.classList.add('lite')", SetsKt.setOf("https://appassets.androidplatform.net"));
            }
        }
        getWeb().setWebViewClient(new WebViewClient() { // from class: com.ghost.browser.MainActivity$setupWebView$2
            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                String str;
                if (MainActivity.this.tabs != null) {
                    MainActivity.this.tabs.onNav(view, url);
                }
                if (view == MainActivity.this.getWeb()) {
                    MainActivity.this.pageUrl = url == null ? "" : url;
                    if (MainActivity.this.kb != null) {
                        MainActivity.this.kb.hide();
                    }
                }
                if (!MainActivity.this.getDocStart() && view != null) {
                    str = MainActivity.this.spoofJs;
                    view.evaluateJavascript(KbdJs.JS, null);
                    view.evaluateJavascript(SelectJs.JS, null);
                    view.evaluateJavascript(DateTimeJs.JS, null);
                    view.evaluateJavascript(ColorJs.JS, null);
                    view.evaluateJavascript(MediaJs.JS, null);
                    view.evaluateJavascript(str, null);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageCommitVisible(WebView view, String url) {
                MainActivity.this.applyPhoneFont(view);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                MainActivity.this.applyPhoneFont(view);
                if (MainActivity.this.getStore().getAdBlock() && view != null) {
                    view.evaluateJavascript(Blocker.cosmeticJs, null);
                }
                if (view == MainActivity.this.getWeb()) {
                    MainActivity.this.readThemeColor(view);
                }
                if (MainActivity.this.tabs != null) {
                    MainActivity.this.tabs.onPageFinished(view, url);
                }
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
                WebViewAssetLoader assetLoader;
                IpWatch ipWatch;
                String str;
                if (request == null) {
                    return null;
                }
                assetLoader = MainActivity.this.getAssetLoader();
                WebResourceResponse local = assetLoader.shouldInterceptRequest(request.getUrl());
                if (local != null) {
                    return local;
                }
                String host = request.getUrl().getHost();
                if (host == null) {
                    host = "";
                }
                String path = request.getUrl().getPath();
                String path2 = path != null ? path : "";
                Stats.INSTANCE.getReq().incrementAndGet();
                String tag = "";
                boolean block = false;
                if (!request.isForMainFrame()) {
                    if ((host.length() > 0) && IpHosts.INSTANCE.matches(host, path2)) {
                        if (MainActivity.this.getStore().getIpBlock()) {
                            block = true;
                            tag = "IP lookup (blocked)";
                            Stats.INSTANCE.getIp().incrementAndGet();
                        } else {
                            tag = "IP lookup";
                        }
                        ipWatch = MainActivity.this.ipWatch;
                        if (ipWatch == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ipWatch");
                            ipWatch = null;
                        }
                        MainActivity mainActivity = MainActivity.this;
                        str = MainActivity.this.pageUrl;
                        String originOf = mainActivity.originOf(str);
                        if (originOf == null) {
                            originOf = MainActivity.this.pageUrl;
                        }
                        ipWatch.report(originOf, host, block);
                    } else if (MainActivity.this.getStore().getAdBlock() && Blocker.INSTANCE.matches(host, path2)) {
                        block = true;
                        tag = "Ad / tracker";
                        Stats.INSTANCE.getAds().incrementAndGet();
                    }
                }
                NetLog netLog = NetLog.INSTANCE;
                long currentTimeMillis = System.currentTimeMillis();
                String method = request.getMethod();
                if (method == null) {
                    method = "GET";
                }
                String str2 = method;
                String uri = request.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                boolean isForMainFrame = request.isForMainFrame();
                Map<String, String> requestHeaders = request.getRequestHeaders();
                if (requestHeaders == null) {
                    requestHeaders = MapsKt.emptyMap();
                }
                netLog.add(new NetEntry(currentTimeMillis, str2, uri, isForMainFrame, tag, block, requestHeaders));
                if (block) {
                    return new WebResourceResponse("text/plain", "UTF-8", 403, "Blocked", new HashMap(), new ByteArrayInputStream(new byte[0]));
                }
                return null;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(final WebView view, WebResourceRequest request) {
                String o;
                HashSet hashSet;
                if (request == null) {
                    return false;
                }
                final String u = request.getUrl().toString();
                Intrinsics.checkNotNullExpressionValue(u, "toString(...)");
                boolean ok = KX.startsWith$default(u, "http://", false, 2, (Object) null) || KX.startsWith$default(u, "https://", false, 2, (Object) null) || KX.startsWith$default(u, "about:", false, 2, (Object) null) || KX.startsWith$default(u, "data:", false, 2, (Object) null) || KX.startsWith$default(u, "blob:", false, 2, (Object) null);
                if (!ok) {
                    return true;
                }
                if (MainActivity.this.getStore().getPreAsk() && request.isForMainFrame() && Intrinsics.areEqual(request.getMethod(), "GET") && (o = MainActivity.this.originOf(u)) != null) {
                    hashSet = MainActivity.this.approved;
                    if (!hashSet.contains(o) && !MainActivity.this.getStore().hasRules(o)) {
                        MainActivity.this.getPanel().siteModeDialog(o, new Function0<Unit>() { // from class: com.ghost.browser.MainActivity$setupWebView$2$shouldOverrideUrlLoading$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                WebView webView = view;
                                if (webView != null) {
                                    webView.loadUrl(u);
                                }
                            }
                        });
                        return true;
                    }
                }
                return false;
            }
        });
        getWeb().setWebChromeClient(new MainActivity$setupWebView$3(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupWebView$lambda$23(MainActivity this$0, String url, String userAgent, String contentDisposition, String mimetype, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(url);
        this$0.handleDownload(url, userAgent, contentDisposition, mimetype);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void withRuntime(String[] perms, Function1<? super Boolean, Unit> cb) {
        Collection destination$iv$iv = new ArrayList();
        int length = perms.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String str = perms[i];
            if (checkSelfPermission(str) != 0) {
                destination$iv$iv.add(str);
            }
            i++;
        }
        List need = (List) destination$iv$iv;
        if (need.isEmpty()) {
            cb.invoke(true);
            return;
        }
        int code = this.reqCode;
        this.reqCode = code + 1;
        this.pendingPerm.put(Integer.valueOf(code), (Function1<Boolean, Unit>) cb);
        List $this$toTypedArray$iv = need;
        requestPermissions((String[]) $this$toTypedArray$iv.toArray(new String[0]), code);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007d A[EDGE_INSN: B:44:0x007d->B:38:0x007d BREAK  A[LOOP:2: B:32:0x0069->B:35:0x0079], SYNTHETIC] */
    @Override // android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (this.blocked) {
            return;
        }
        Function1<Boolean, Unit> cb = this.pendingPerm.remove(Integer.valueOf(requestCode));
        if (cb == null) {
            return;
        }
        boolean any = false;
        for (int g : grantResults) {
            if (g == 0) { any = true; break; }
        }
        boolean all = grantResults.length != 0;
        for (int g : grantResults) {
            if (g != 0) { all = false; break; }
        }
        boolean isLocation = false;
        for (String p : permissions) {
            if ("android.permission.ACCESS_FINE_LOCATION".equals(p)) { isLocation = true; break; }
        }
        cb.invoke(Boolean.valueOf(isLocation ? any : all));
    }

    final void handleDownload(String url, String ua, String cd, String mime) {
        handleDownload(url, ua, cd, mime, getWeb() == null ? null : getWeb().getUrl());
    }

    final void askDownloadPermissions() {
        Store st = getStore();
        if (Build.VERSION.SDK_INT >= 30 && !Dl.hasAllFiles(this) && !st.getAskedAllFiles()) {
            st.setAskedAllFiles(true);
            showFolderPrompt();
        } else if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0 && !st.getAskedNotif()) {
            st.setAskedNotif(true);
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 777);
        } else if (Build.VERSION.SDK_INT < 30 && !Dl.hasAllFiles(this) && !st.getAskedAllFiles()) {
            st.setAskedAllFiles(true);
            requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 778);
        }
    }

    final void showFolderPrompt() {
        final SheetHandle h = getIos().sheetFit(this, "Vaelo folder", 0.6f);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(8), dp(18), dp(10));
        box.addView(getIos().text("Save downloads in your own folder", 17.0f, getIos().getTEXT(), true));
        TextView msg = getIos().text("Allow Vaelo to create a Vaelo folder on your phone and keep every download there. On the next screen, turn on the switch for Vaelo. Until then, files go to Download/Vaelo.", 13.5f, getIos().getGRAY(), false);
        LinearLayout.LayoutParams mlp = new LinearLayout.LayoutParams(-1, -2);
        mlp.topMargin = dp(8);
        box.addView(msg, mlp);
        TextView allow = getIos().bigButton("Allow", getIos().getBLUE(), -1, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                h.getClose().invoke();
                MainActivity.this.skipLockOnce = true;
                try {
                    MainActivity.this.startActivity(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", Uri.parse("package:" + MainActivity.this.getPackageName())));
                } catch (Exception e) {
                    try {
                        MainActivity.this.startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
                    } catch (Exception e2) {
                        MainActivity.this.toast("Open Settings and allow file access for Vaelo");
                    }
                }
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(-1, -2);
        alp.topMargin = dp(16);
        box.addView(allow, alp);
        TextView later = getIos().ghostButton("Not now", new Function0<Unit>() {
            @Override
            public Unit invoke() {
                h.getClose().invoke();
                return Unit.INSTANCE;
            }
        });
        LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(-1, -2);
        llp.topMargin = dp(10);
        box.addView(later, llp);
        h.getBody().addView(box);
        h.getDialog().show();
    }

    final void handleDownload(String url, String ua, String cd, String mime, String referer) {
        try {
            askDownloadPermissions();
            String hint = Dl.cdName(cd);
            if (KX.startsWith$default(url, "blob:", false, 2, (Object) null)) {
                String id = this.dl.expect();
                String fb = hint == null ? "" : hint;
                String js = "(function(u,id,fb){var n=(window.__ghn&&window.__ghn[u])||fb;fetch(u).then(function(r){return r.blob()}).then(function(b){var D=window.GhostDl,size=b.size,pos=0,C=786432;D.begin(id,n,b.type,String(size));(function next(){if(pos>=size){D.end(id);return}var rd=new FileReader();rd.onload=function(){var s=String(rd.result);D.chunk(id,s.substring(s.indexOf(',')+1));pos+=C;next()};rd.onerror=function(){D.fail(id,'read')};rd.readAsDataURL(b.slice(pos,pos+C))})()}).catch(function(e){window.GhostDl.fail(id,String(e))})})(" + org.json.JSONObject.quote(url) + "," + org.json.JSONObject.quote(id) + "," + org.json.JSONObject.quote(fb) + ")";
                getWeb().evaluateJavascript(js, null);
                toast("Downloading...");
                return;
            }
            if (KX.startsWith$default(url, "data:", false, 2, (Object) null)) {
                final Pair<String, byte[]> p = Downloads.INSTANCE.fromDataUrl(url);
                if (p == null) {
                    toast("Download failed");
                    return;
                }
                final String nm = hint == null ? "download" : hint;
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            Dl.Saved s = Dl.saveBytes(MainActivity.this, nm, p.getFirst(), p.getSecond());
                            Dl.notifyDone(MainActivity.this, (int) (System.nanoTime() & 0x3FFFFFFF), s);
                            MainActivity.this.toast("Downloaded: " + s.shown);
                        } catch (Exception e) {
                            MainActivity.this.toast("Download failed: " + e.getMessage());
                        }
                    }
                }).start();
                return;
            }
            Dl.enqueue(this, url, ua, referer, cd, mime, hint);
            toast("Download started");
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            toast("Download failed: " + message);
        }
    }

    public final String originOf(String url) {
        String h;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Uri u = Uri.parse(url);
            String sc = u.getScheme();
            if (sc == null) {
                return null;
            }
            if ((!Intrinsics.areEqual(sc, "http") && !Intrinsics.areEqual(sc, "https")) || (h = u.getHost()) == null) {
                return null;
            }
            int port = u.getPort();
            int def = Intrinsics.areEqual(sc, "https") ? 443 : 80;
            return ((port == -1 || port == def) ? new StringBuilder().append(sc).append("://").append(h) : new StringBuilder().append(sc).append("://").append(h).append(":").append(port)).toString();
        } catch (Exception e) {
            return null;
        }
    }

    public final void markApproved(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.approved.add(origin);
    }

    public final void go(String input) {
        String url;
        Intrinsics.checkNotNullParameter(input, "input");
        String t = StringsKt.trim((CharSequence) input).toString();
        if (t.length() == 0) {
            return;
        }
        if (KX.startsWith$default(t, "http://", false, 2, (Object) null) || KX.startsWith$default(t, "https://", false, 2, (Object) null)) {
            url = t;
        } else {
            url = (KX.contains$default((CharSequence) t, (CharSequence) " ", false, 2, (Object) null) || !KX.contains$default((CharSequence) t, (CharSequence) ".", false, 2, (Object) null)) ? "https://www.google.com/search?q=" + Uri.encode(t) : "https://" + t;
        }
        openUrl(url);
    }

    public final void openUrl(final String rawUrl) {
        Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
        final String url = rawUrl;
        String o = originOf(url);
        if (getStore().getPreAsk() && o != null && !this.approved.contains(o) && !getStore().hasRules(o)) {
            getPanel().siteModeDialog(o, new Function0<Unit>() { // from class: com.ghost.browser.MainActivity$openUrl$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MainActivity.this.getWeb().loadUrl(url);
                }
            });
        } else {
            getWeb().loadUrl(url);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final String dLabel(String d) {
        Intrinsics.checkNotNullParameter(d, "d");
        switch (d.hashCode()) {
            case 96889:
                if (d.equals("ask")) {
                    return "Ask every time";
                }
                break;
            case 3135317:
                if (d.equals("fake")) {
                    return "Fake";
                }
                break;
            case 3496350:
                if (d.equals("real")) {
                    return "Real";
                }
                break;
            case 93832333:
                if (d.equals("block")) {
                    return "Block";
                }
                break;
        }
        return d;
    }

    public final String logLine(String origin, String title, String detail, String result) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(result, "result");
        String t = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
        return t + "  " + origin + "\n" + title + ": " + detail + "  ->  " + result;
    }

    public final void decide(final String origin, final String group, final String detail, final Function1<? super String, Unit> cb) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(cb, "cb");
        String str = Fields.INSTANCE.getGroupTitles().get(group);
        if (str == null) {
            str = group;
        }
        final String title = str;
        if (Intrinsics.areEqual(group, "webrtc")) {
            IpWatch ipWatch = this.ipWatch;
            if (ipWatch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ipWatch");
                ipWatch = null;
            }
            IpWatch.report$default(ipWatch, origin, "WebRTC", false, 4, null);
        }
        String rule = getStore().rule(origin, group);
        if (rule != null) {
            GhostLog.INSTANCE.add(logLine(origin, title, detail, dLabel(rule) + " (saved rule)"));
            cb.invoke(rule);
            return;
        }
        String m = getStore().mode(group);
        if (!Intrinsics.areEqual(m, "ask")) {
            GhostLog.INSTANCE.add(logLine(origin, title, detail, dLabel(m) + " (default mode)"));
            cb.invoke((Intrinsics.areEqual(m, "fake") && Fields.INSTANCE.forGroup(group).isEmpty()) ? "block" : m);
        } else {
            getPanel().askDialog(origin, group, detail, new Function2<String, Boolean, Unit>() { // from class: com.ghost.browser.MainActivity$decide$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str2, Boolean bool) {
                    invoke(str2, bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(String dec, boolean remember) {
                    Intrinsics.checkNotNullParameter(dec, "dec");
                    if (remember) {
                        MainActivity.this.getStore().setRule(origin, group, dec);
                    }
                    GhostLog.INSTANCE.add(MainActivity.this.logLine(origin, title, detail, MainActivity.this.dLabel(dec)));
                    cb.invoke(dec);
                }
            });
        }
    }
}
