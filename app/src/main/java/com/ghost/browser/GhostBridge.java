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
    public final void kbd(final int show, final String type, final String hint, final String autocap) {
        this.act.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (GhostBridge.this.act.kb != null) {
                    GhostBridge.this.act.kb.fromWeb(show == 1, type, hint, autocap);
                }
            }
        });
    }

    @JavascriptInterface
    public final void openDateTime(final String json) {
        this.act.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                DateTimePicker.show(GhostBridge.this.act, json);
            }
        });
    }

    @JavascriptInterface
    public final void openColor(final String json) {
        this.act.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                ColorSheet.show(GhostBridge.this.act, json);
            }
        });
    }

    @JavascriptInterface
    public final void openSelect(final String json) {
        this.act.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                SelectSheet.show(GhostBridge.this.act, json);
            }
        });
    }

    @JavascriptInterface
    public final void media(final String json) {
        this.act.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                MediaSheet.show(GhostBridge.this.act, json);
            }
        });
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
            try {
                latch.await(120L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        JSONObject o = new JSONObject();
        KX.put(o, "mode", result.get());
        KX.put(o, "v", KX.json(Store.get$default(this.store, null, 1, null)));
        JSONObject cfg = new JSONObject();
        KX.put(cfg, "worker", this.store.getWorkerPatch());
        KX.put(o, "cfg", cfg);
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
