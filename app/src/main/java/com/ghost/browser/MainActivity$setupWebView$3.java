package com.ghost.browser;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.app.Dialog;
import kotlin.jvm.functions.Function0;
import kotlin.Unit;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* compiled from: MainActivity.kt */
/* loaded from: classes3.dex */
public final class MainActivity$setupWebView$3 extends WebChromeClient {
    final /* synthetic */ MainActivity this$0;

    MainActivity$setupWebView$3(MainActivity $receiver) {
        this.this$0 = $receiver;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView view, int newProgress) {
        if (view != this.this$0.getWeb()) {
            return;
        }
        String u;
        String str;
        View view2;
        if (view == null || (u = view.getUrl()) == null) {
            u = "";
        }
        str = this.this$0.homeOrigin;
        if (!KX.startsWith$default(u, str, false, 2, (Object) null)) {
            view2 = this.this$0.settingsPage;
            if (view2 == null) {
                this.this$0.setLoadProgress(newProgress);
                return;
            }
        }
        this.this$0.hideLoadProgress();
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView view, Bitmap icon) {
        if (this.this$0.tabs != null) {
            this.this$0.tabs.onIcon(view, icon);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView view, String title) {
        if (this.this$0.tabs != null) {
            this.this$0.tabs.onTitle(view, title);
        }
    }

    private String siteName(WebView view) {
        String u = view == null ? null : view.getUrl();
        if (u == null || u.startsWith(this.this$0.homeOrigin)) {
            return "Vaelo";
        }
        try {
            String h = android.net.Uri.parse(u).getHost();
            return h == null ? "This site" : h;
        } catch (Exception e) {
            return "This site";
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView view, String url, String message, final JsResult result) {
        Ios ios = this.this$0.getIos();
        java.util.ArrayList<AlertBtn> b = new java.util.ArrayList<>();
        b.add(new AlertBtn("OK", AlertBtn.BOLD, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                result.confirm();
                return Unit.INSTANCE;
            }
        }));
        ios.alert(this.this$0, siteName(view), message, null, b, false).show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView view, String url, String message, final JsResult result) {
        Ios ios = this.this$0.getIos();
        java.util.ArrayList<AlertBtn> b = new java.util.ArrayList<>();
        b.add(new AlertBtn("Cancel", AlertBtn.NORMAL, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                result.cancel();
                return Unit.INSTANCE;
            }
        }));
        b.add(new AlertBtn("OK", AlertBtn.BOLD, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                result.confirm();
                return Unit.INSTANCE;
            }
        }));
        final Dialog d = ios.alert(this.this$0, siteName(view), message, null, b, true);
        d.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(android.content.DialogInterface di) {
                result.cancel();
            }
        });
        d.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, final JsPromptResult result) {
        Ios ios = this.this$0.getIos();
        final EditText et = new EditText(this.this$0);
        this.this$0.kb.bind(et);
        et.setSingleLine(true);
        et.setTypeface(ios.REG);
        et.setTextSize(15.0f);
        et.setTextColor(ios.getTEXT());
        et.setHint(message);
        et.setHintTextColor(ios.getGRAY());
        if (defaultValue != null) {
            et.setText(defaultValue);
            et.setSelection(defaultValue.length());
        }
        et.setBackground(ios.glass(ios.dark ? 0x30FFFFFF : 0x99FFFFFF, 13, ios.CARD_LINE));
        et.setPadding(this.this$0.dp(14), this.this$0.dp(12), this.this$0.dp(14), this.this$0.dp(12));
        java.util.ArrayList<AlertBtn> b = new java.util.ArrayList<>();
        b.add(new AlertBtn("Cancel", AlertBtn.NORMAL, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                result.cancel();
                return Unit.INSTANCE;
            }
        }));
        b.add(new AlertBtn("OK", AlertBtn.BOLD, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                result.confirm(et.getText().toString());
                return Unit.INSTANCE;
            }
        }));
        final Dialog d = ios.alert(this.this$0, siteName(view), null, et, b, true);
        d.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(android.content.DialogInterface di) {
                result.cancel();
            }
        });
        d.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView view, String url, String message, final JsResult result) {
        Ios ios = this.this$0.getIos();
        java.util.ArrayList<AlertBtn> b = new java.util.ArrayList<>();
        b.add(new AlertBtn("Cancel", AlertBtn.NORMAL, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                result.cancel();
                return Unit.INSTANCE;
            }
        }));
        b.add(new AlertBtn("Leave", AlertBtn.DESTRUCTIVE, new Function0<Unit>() {
            @Override
            public Unit invoke() {
                result.confirm();
                return Unit.INSTANCE;
            }
        }));
        final Dialog d = ios.alert(this.this$0, "Leave this page?", "Changes you made may not be saved.", null, b, true);
        d.setOnCancelListener(new android.content.DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(android.content.DialogInterface di) {
                result.cancel();
            }
        });
        d.show();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage m) {
        if (m == null) {
            return false;
        }
        String sourceId = m.sourceId();
        if (sourceId == null) {
            sourceId = "";
        }
        String src = KX.substringAfterLast$default(sourceId, '/', (String) null, 2, (Object) null);
        ConsoleLog.INSTANCE.add(m.messageLevel().name(), m.message() + (src.length() > 0 ? "   (" + src + ":" + m.lineNumber() + ")" : ""));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ValueCallback valueCallback;
        int i;
        if (filePathCallback != null && fileChooserParams != null) {
            valueCallback = this.this$0.fileCb;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
            this.this$0.fileCb = filePathCallback;
            this.this$0.skipLockOnce = true;
            try {
                MainActivity mainActivity = this.this$0;
                Intent createIntent = fileChooserParams.createIntent();
                i = this.this$0.REQ_FILE;
                mainActivity.startActivityForResult(createIntent, i);
                return true;
            } catch (Exception e) {
                this.this$0.fileCb = null;
                filePathCallback.onReceiveValue(null);
                this.this$0.toast("Could not open the file picker");
                return false;
            }
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        if (view != null) {
            this.this$0.showCustomView(view, callback);
        } else if (callback != null) {
            callback.onCustomViewHidden();
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.this$0.hideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
        if (resultMsg == null) {
            return false;
        }
        if (!isUserGesture && this.this$0.getStore().getAdBlock()) {
            return false;
        }
        Object obj = resultMsg.obj;
        WebView.WebViewTransport webViewTransport = obj instanceof WebView.WebViewTransport ? (WebView.WebViewTransport) obj : null;
        if (webViewTransport == null) {
            return false;
        }
        WebView.WebViewTransport transport = webViewTransport;
        final WebView tmp = new WebView(this.this$0);
        final Ref.BooleanRef handled = new Ref.BooleanRef();
        final MainActivity mainActivity = this.this$0;
        tmp.setWebViewClient(new WebViewClient() { // from class: com.ghost.browser.MainActivity$setupWebView$3$onCreateWindow$1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest request) {
                Uri url;
                MainActivity$setupWebView$3.onCreateWindow$take(handled, mainActivity, tmp, (request == null || (url = request.getUrl()) == null) ? null : url.toString());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView v, String url, Bitmap favicon) {
                MainActivity$setupWebView$3.onCreateWindow$take(handled, mainActivity, tmp, url);
            }
        });
        transport.setWebView(tmp);
        resultMsg.sendToTarget();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateWindow$take(Ref.BooleanRef handled, final MainActivity this$0, final WebView tmp, final String u) {
        Handler handler;
        if (handled.element || u == null) {
            return;
        }
        if (KX.startsWith$default(u, "http://", false, 2, (Object) null) || KX.startsWith$default(u, "https://", false, 2, (Object) null)) {
            handled.element = true;
            handler = this$0.ui;
            handler.post(new Runnable() { // from class: com.ghost.browser.MainActivity$setupWebView$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity$setupWebView$3.onCreateWindow$take$lambda$0(this$0, u, tmp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateWindow$take$lambda$0(MainActivity this$0, String $u, WebView tmp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tmp, "$tmp");
        this$0.openUrl($u);
        tmp.stopLoading();
        tmp.destroy();
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(final String origin, final GeolocationPermissions.Callback callback) {
        this.this$0.withRuntime(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new Function1<Boolean, Unit>() { // from class: com.ghost.browser.MainActivity$setupWebView$3$onGeolocationPermissionsShowPrompt$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean granted) {
                GeolocationPermissions.Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.invoke(origin, granted, false);
                }
            }
        });
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(final PermissionRequest request) {
        if (request == null) {
            return;
        }
        final ArrayList wants = new ArrayList();
        final ArrayList runtime = new ArrayList();
        ArrayList names = new ArrayList();
        String[] resources = request.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        for (String res : resources) {
            if (Intrinsics.areEqual(res, "android.webkit.resource.VIDEO_CAPTURE")) {
                wants.add(res);
                runtime.add("android.permission.CAMERA");
                names.add("Camera");
            } else if (Intrinsics.areEqual(res, "android.webkit.resource.AUDIO_CAPTURE")) {
                wants.add(res);
                runtime.add("android.permission.RECORD_AUDIO");
                names.add("Microphone");
            }
        }
        if (wants.isEmpty()) {
            request.deny();
            return;
        }
        MainActivity mainActivity = this.this$0;
        String uri = request.getOrigin().toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        String str = "Wants to use: " + KX.joinToString$default(names, ", ", null, null, 0, null, null, 62, null);
        final MainActivity mainActivity2 = this.this$0;
        mainActivity.decide(uri, "media", str, new Function1<String, Unit>() { // from class: com.ghost.browser.MainActivity$setupWebView$3$onPermissionRequest$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String d) {
                Intrinsics.checkNotNullParameter(d, "d");
                if (Intrinsics.areEqual(d, "real")) {
                    MainActivity mainActivity3 = MainActivity$setupWebView$3.this.this$0;
                    Collection $this$toTypedArray$iv = runtime;
                    String[] strArr = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
                    final PermissionRequest permissionRequest = request;
                    final ArrayList<String> arrayList = wants;
                    mainActivity3.withRuntime(strArr, new Function1<Boolean, Unit>() { // from class: com.ghost.browser.MainActivity$setupWebView$3$onPermissionRequest$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean granted) {
                            PermissionRequest permissionRequest2 = permissionRequest;
                            if (granted) {
                                Collection $this$toTypedArray$iv2 = arrayList;
                                permissionRequest2.grant((String[]) $this$toTypedArray$iv2.toArray(new String[0]));
                            } else {
                                permissionRequest2.deny();
                            }
                        }
                    });
                    return;
                }
                request.deny();
            }
        });
    }
}
