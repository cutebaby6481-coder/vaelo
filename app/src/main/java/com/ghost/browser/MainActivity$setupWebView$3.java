package com.ghost.browser;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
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
@Metadata(d1 = {"\u0000i\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J,\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001c\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001cH\u0016J2\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0014\u0010\u001f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016¨\u0006%"}, d2 = {"com/ghost/browser/MainActivity$setupWebView$3", "Landroid/webkit/WebChromeClient;", "onConsoleMessage", "", "m", "Landroid/webkit/ConsoleMessage;", "onCreateWindow", "view", "Landroid/webkit/WebView;", "isDialog", "isUserGesture", "resultMsg", "Landroid/os/Message;", "onGeolocationPermissionsShowPrompt", "", "origin", "", "callback", "Landroid/webkit/GeolocationPermissions$Callback;", "onHideCustomView", "onPermissionRequest", "request", "Landroid/webkit/PermissionRequest;", "onProgressChanged", "newProgress", "", "onShowCustomView", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "onShowFileChooser", "webView", "filePathCallback", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "fileChooserParams", "Landroid/webkit/WebChromeClient$FileChooserParams;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MainActivity$setupWebView$3 extends WebChromeClient {
    final /* synthetic */ MainActivity this$0;

    MainActivity$setupWebView$3(MainActivity $receiver) {
        this.this$0 = $receiver;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView view, int newProgress) {
        String u;
        String str;
        View view2;
        if (view == null || (u = view.getUrl()) == null) {
            u = "";
        }
        str = this.this$0.homeOrigin;
        if (!StringsKt.startsWith$default(u, str, false, 2, (Object) null)) {
            view2 = this.this$0.settingsPage;
            if (view2 == null) {
                this.this$0.setLoadProgress(newProgress);
                return;
            }
        }
        this.this$0.hideLoadProgress();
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
        String src = StringsKt.substringAfterLast$default(sourceId, '/', (String) null, 2, (Object) null);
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
                MainActivity$setupWebView$3.onCreateWindow$take(Ref.BooleanRef.this, mainActivity, tmp, (request == null || (url = request.getUrl()) == null) ? null : url.toString());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView v, String url, Bitmap favicon) {
                MainActivity$setupWebView$3.onCreateWindow$take(Ref.BooleanRef.this, mainActivity, tmp, url);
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
        if (StringsKt.startsWith$default(u, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(u, "https://", false, 2, (Object) null)) {
            handled.element = true;
            handler = this$0.ui;
            handler.post(new Runnable() { // from class: com.ghost.browser.MainActivity$setupWebView$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity$setupWebView$3.onCreateWindow$take$lambda$0(MainActivity.this, u, tmp);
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
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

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
        String str = "Wants to use: " + CollectionsKt.joinToString$default(names, ", ", null, null, 0, null, null, 62, null);
        final MainActivity mainActivity2 = this.this$0;
        mainActivity.decide(uri, "media", str, new Function1<String, Unit>() { // from class: com.ghost.browser.MainActivity$setupWebView$3$onPermissionRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String d) {
                Intrinsics.checkNotNullParameter(d, "d");
                if (Intrinsics.areEqual(d, "real")) {
                    MainActivity mainActivity3 = MainActivity.this;
                    Collection $this$toTypedArray$iv = runtime;
                    String[] strArr = (String[]) $this$toTypedArray$iv.toArray(new String[0]);
                    final PermissionRequest permissionRequest = request;
                    final ArrayList<String> arrayList = wants;
                    mainActivity3.withRuntime(strArr, new Function1<Boolean, Unit>() { // from class: com.ghost.browser.MainActivity$setupWebView$3$onPermissionRequest$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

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
