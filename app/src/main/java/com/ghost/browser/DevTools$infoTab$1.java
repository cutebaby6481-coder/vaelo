package com.ghost.browser;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DevTools.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class DevTools$infoTab$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ DevTools this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DevTools$infoTab$1(DevTools devTools) {
        super(0);
        this.this$0 = devTools;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MainActivity mainActivity;
        mainActivity = this.this$0.act;
        WebView web = mainActivity.getWeb();
        final DevTools devTools = this.this$0;
        web.evaluateJavascript("document.documentElement.outerHTML", new ValueCallback() { // from class: com.ghost.browser.DevTools$infoTab$1$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                DevTools$infoTab$1.invoke$lambda$0(DevTools.this, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(DevTools this$0, String r) {
        String html;
        MainActivity mainActivity;
        MainActivity mainActivity2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        html = this$0.unwrap(r);
        if (html.length() == 0) {
            mainActivity2 = this$0.act;
            mainActivity2.toast("Could not get HTML");
        } else {
            Export export = Export.INSTANCE;
            mainActivity = this$0.act;
            export.copy(mainActivity, html);
        }
    }
}
