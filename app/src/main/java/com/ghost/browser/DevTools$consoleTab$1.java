package com.ghost.browser;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.EditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: DevTools.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class DevTools$consoleTab$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ EditText $et;
    final /* synthetic */ DevTools this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DevTools$consoleTab$1(EditText editText, DevTools devTools) {
        super(0);
        this.$et = editText;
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
        String code = StringsKt.trim((CharSequence) this.$et.getText().toString()).toString();
        if (code.length() > 0) {
            ConsoleLog.INSTANCE.add("INPUT", ">> " + code);
            mainActivity = this.this$0.act;
            WebView web = mainActivity.getWeb();
            final DevTools devTools = this.this$0;
            web.evaluateJavascript(code, new ValueCallback() { // from class: com.ghost.browser.DevTools$consoleTab$1$$ExternalSyntheticLambda0
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    DevTools$consoleTab$1.invoke$lambda$0(DevTools.this, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(DevTools this$0, String r) {
        SheetHandle sheetHandle;
        int i;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ConsoleLog.INSTANCE.add("RESULT", "<< " + (r == null ? "undefined" : r));
        sheetHandle = this$0.handle;
        if (sheetHandle != null) {
            i = this$0.tab;
            if (i == 0) {
                this$0.render();
            }
        }
    }
}
