package com.ghost.browser;

import android.webkit.JavascriptInterface;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: GhostBridge.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0007J\b\u0010\r\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/ghost/browser/GhostBridge;", "", "act", "Lcom/ghost/browser/MainActivity;", "store", "Lcom/ghost/browser/Store;", "(Lcom/ghost/browser/MainActivity;Lcom/ghost/browser/Store;)V", "lock", "ask", "", "group", "detail", "origin", "family", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GhostBridge {
    private final MainActivity act;
    private final Object lock;
    private final Store store;

    public GhostBridge(MainActivity act, Store store) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(store, "store");
        this.act = act;
        this.store = store;
        this.lock = new Object();
    }

    @JavascriptInterface
    public final String family() {
        String str = (String) Store.get$default(this.store, null, 1, null).get("family");
        return str == null ? "" : str;
    }

    @JavascriptInterface
    public final String ask(final String group, final String detail, final String origin) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(origin, "origin");
        final AtomicReference result = new AtomicReference("block");
        synchronized (this.lock) {
            final CountDownLatch latch = new CountDownLatch(1);
            this.act.runOnUiThread(new Runnable() { // from class: com.ghost.browser.GhostBridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    GhostBridge.ask$lambda$1$lambda$0(GhostBridge.this, origin, group, detail, result, latch);
                }
            });
            latch.await(120L, TimeUnit.SECONDS);
        }
        JSONObject o = new JSONObject();
        o.put("mode", result.get());
        o.put("v", new JSONObject(Store.get$default(this.store, null, 1, null)));
        JSONObject cfg = new JSONObject();
        cfg.put("worker", this.store.getWorkerPatch());
        o.put("cfg", cfg);
        String jSONObject = o.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ask$lambda$1$lambda$0(GhostBridge this$0, String origin, String group, String detail, final AtomicReference result, final CountDownLatch latch) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(origin, "$origin");
        Intrinsics.checkNotNullParameter(group, "$group");
        Intrinsics.checkNotNullParameter(detail, "$detail");
        Intrinsics.checkNotNullParameter(result, "$result");
        Intrinsics.checkNotNullParameter(latch, "$latch");
        this$0.act.decide(origin, group, detail, new Function1<String, Unit>() { // from class: com.ghost.browser.GhostBridge$ask$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String d) {
                Intrinsics.checkNotNullParameter(d, "d");
                result.set(d);
                latch.countDown();
            }
        });
    }
}
