package com.ghost.browser;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ghost.browser.Presets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* compiled from: Panel.kt */
/* loaded from: classes3.dex */
public final class Panel {
    final int MATCH;
    final int WRAP;
    final MainActivity act;
    PageHandle handle;
    final Store store;
    int tab;
    final Ios ui;
    final Handler uiH;
    TextView vpnSub;
    Runnable vpnTick;
    ImageView vpnTile;
    TextView vpnTitle;

    public Panel(MainActivity act, Store store, Ios ui) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.act = act;
        this.store = store;
        this.ui = ui;
        this.MATCH = -1;
        this.WRAP = -2;
        this.uiH = new Handler(Looper.getMainLooper());
    }

    public final void open() {
        PageHandle h = this.act.openSettingsPage("Settings");
        this.handle = h;
        LinearLayout seg = this.ui.segmented(KX.listOf(new String[]{"Browser", "Profile", "Rules", "Log"}), this.tab, new Function1<Integer, Unit>() { // from class: com.ghost.browser.Panel$open$seg$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                Panel.this.tab = i;
                Panel.this.render();
            }
        });
        h.getHeader().addView(seg);
        render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void render() {
        PageHandle h = this.handle;
        if (h == null) {
        }
        stopVpnWatch();
        this.vpnTitle = null;
        this.vpnSub = null;
        this.vpnTile = null;
        h.getBody().removeAllViews();
        switch (this.tab) {
            case 0:
                browserTab(h.getBody());
                break;
            case 1:
                profileTab(h.getBody());
                break;
            case 2:
                rulesTab(h.getBody());
                break;
            default:
                logTab(h.getBody());
                break;
        }
    }

    static /* synthetic */ void addPadded$default(Panel panel, LinearLayout linearLayout, View view, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 12;
        }
        panel.addPadded(linearLayout, view, i);
    }

    final void addPadded(LinearLayout parent, View v, int topDp) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
        lp.leftMargin = this.ui.dp(14);
        lp.rightMargin = this.ui.dp(14);
        lp.topMargin = this.ui.dp(topDp);
        parent.addView(v, lp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final String modeLabel(String k) {
        switch (k.hashCode()) {
            case 96889:
                if (k.equals("ask")) {
                    return "Ask every time";
                }
                break;
            case 3135317:
                if (k.equals("fake")) {
                    return "Always fake";
                }
                break;
            case 3496350:
                if (k.equals("real")) {
                    return "Always real";
                }
                break;
            case 93832333:
                if (k.equals("block")) {
                    return "Always block";
                }
                break;
        }
        return k;
    }

    final String num(int n) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(n)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pickList(String title, List<Pair<String, String>> items, String current, final Function1<? super String, Unit> onPick) {
        final SheetHandle h = this.ui.sheetFit(this.act, title, 0.7f);
        LinearLayout c = this.ui.card();
        for (Pair<String, String> pair : items) {
            final String id = pair.component1();
            String label = pair.component2();
            RowView r = this.ui.row(null, 0, label, null, Intrinsics.areEqual(id, current) ? "✓" : null, false, this.ui.getTEXT(), new Function0<Unit>() { // from class: com.ghost.browser.Panel$pickList$r$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    h.getClose().invoke();
                    onPick.invoke(id);
                }
            });
            TextView value = r.getValue();
            if (value != null) {
                value.setTextColor(this.ui.getBLUE());
            }
            Ios.add$default(this.ui, c, r.getView(), 0, 4, null);
        }
        h.getBody().addView(this.ui.spacer(8));
        this.ui.addCard(h.getBody(), c);
        h.getDialog().show();
    }

    final boolean vpnActive() {
        ConnectivityManager cm;
        try {
            Object systemService = this.act.getSystemService("connectivity");
            cm = (ConnectivityManager) systemService;
            Network active = cm.getActiveNetwork();
            NetworkCapabilities caps = active == null ? null : cm.getNetworkCapabilities(active);
            if (caps != null && caps.hasTransport(4)) {
                return true;
            }
        } catch (Throwable th) {
            return false;
        }
        Network[] allNetworks = cm.getAllNetworks();
        Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
        for (Network n : allNetworks) {
            NetworkCapabilities caps2 = cm.getNetworkCapabilities(n);
            if (caps2 != null && caps2.hasTransport(4)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void paintVpn() {
        boolean on = vpnActive();
        Ios ios = this.ui;
        int c = on ? ios.getGREEN() : ios.getORANGE();
        TextView textView = this.vpnTitle;
        if (textView != null) {
            textView.setText(on ? "VPN is on" : "VPN is off");
        }
        TextView textView2 = this.vpnTitle;
        if (textView2 != null) {
            textView2.setTextColor(c);
        }
        TextView textView3 = this.vpnSub;
        if (textView3 != null) {
            textView3.setText(on ? "Your traffic goes through the VPN" : "Your real IP is visible to sites");
        }
        ImageView imageView = this.vpnTile;
        if (imageView == null) {
            return;
        }
        imageView.setBackground(this.ui.grad2(c, 11));
    }

    final void startVpnWatch() {
        stopVpnWatch();
        Runnable runnable = new Runnable() { // from class: com.ghost.browser.Panel$startVpnWatch$r$1
            @Override // java.lang.Runnable
            public void run() {
                TextView v;
                Handler handler;
                v = Panel.this.vpnTitle;
                if (v == null || !v.isAttachedToWindow()) {
                    Panel.this.vpnTick = null;
                    return;
                }
                Panel.this.paintVpn();
                handler = Panel.this.uiH;
                handler.postDelayed(this, 3000L);
            }
        };
        this.vpnTick = runnable;
        this.uiH.postDelayed(runnable, 3000L);
    }

    final void stopVpnWatch() {
        Runnable r = this.vpnTick;
        if (r != null) {
            this.uiH.removeCallbacks(r);
        }
        this.vpnTick = null;
    }

    final LinearLayout vpnRow() {
        LinearLayout r = new LinearLayout(this.act);
        r.setOrientation(0);
        r.setGravity(16);
        r.setMinimumHeight(this.ui.dp(56));
        r.setPadding(this.ui.dp(15), this.ui.dp(11), this.ui.dp(14), this.ui.dp(11));
        ImageView tile = new ImageView(this.act);
        tile.setImageDrawable(Icons.INSTANCE.drawable("lock", -1, 2.1f));
        tile.setPadding(this.ui.dp(8), this.ui.dp(8), this.ui.dp(8), this.ui.dp(8));
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(this.ui.dp(36), this.ui.dp(36));
        tlp.rightMargin = this.ui.dp(13);
        r.addView(tile, tlp);
        LinearLayout mid = new LinearLayout(this.act);
        mid.setOrientation(1);
        TextView t = this.ui.medium("VPN", 15.5f, this.ui.getTEXT());
        TextView s = Ios.text$default(this.ui, "", 12.0f, this.ui.getGRAY(), false, 8, null);
        mid.addView(t);
        mid.addView(s);
        r.addView(mid, new LinearLayout.LayoutParams(0, this.WRAP, 1.0f));
        this.vpnTitle = t;
        this.vpnSub = s;
        this.vpnTile = tile;
        paintVpn();
        startVpnWatch();
        return r;
    }

    final void browserTab(LinearLayout b) {
        String adSub;
        b.addView(this.ui.spacer(6));
        this.ui.addHero(b, this.ui.hero("shield", "Vaelo", "Fingerprint protection is on", "ON"));
        if (!this.act.getDocStart()) {
            LinearLayout w = this.ui.card();
            RowView r = Ios.row$default(this.ui, "warn", this.ui.getRED(), "WebView is outdated", "The spoofing script applies a moment after a page loads. Update Android System WebView from the Play Store.", null, false, 0, null, 240, null);
            this.ui.add(w, r.getView(), 58);
            b.addView(this.ui.spacer(14));
            this.ui.addCard(b, w);
        }
        b.addView(this.ui.header("Connection"));
        LinearLayout c1 = this.ui.card();
        this.ui.add(c1, vpnRow(), 58);
        this.ui.addCard(b, c1);
        b.addView(this.ui.header("Tools"));
        LinearLayout c2 = this.ui.card();
        this.ui.add(c2, Ios.row$default(this.ui, "code", this.ui.getINDIGO(), "DevTools", "Console, Network, Cookies, Storage, Info", null, true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$browserTab$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                mainActivity = Panel.this.act;
                mainActivity.getDevTools().open();
            }
        }, 64, null).getView(), 58);
        this.ui.add(c2, Ios.row$default(this.ui, "download", this.ui.getBLUE(), "Downloads", "Files Vaelo has downloaded", null, true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$downloadsRow$1
            @Override
            public Unit invoke() {
                new DownloadsPage(Panel.this.act).open(null);
                return Unit.INSTANCE;
            }
        }, 64, null).getView(), 58);
        this.ui.add(c2, Ios.row$default(this.ui, "check", this.ui.getGREEN(), "Profile check", "Check that device, language, timezone and GPS all match", null, true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$browserTab$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Panel.this.consistencyDialog();
            }
        }, 64, null).getView(), 58);
        this.ui.addCard(b, c2);
        b.addView(this.ui.header("Protection"));
        LinearLayout c3 = this.ui.card();
        if (Blocker.INSTANCE.ready()) {
            adSub = "Blocking " + num(Blocker.INSTANCE.size()) + " known domains. Turn off if a site breaks";
        } else {
            adSub = "Loading the blocklist. Turn off if a site breaks";
        }
        this.ui.add(c3, this.ui.switchRow("shield", this.ui.getRED(), "Block ads & trackers", adSub, this.store.getAdBlock(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                MainActivity mainActivity;
                store = Panel.this.store;
                store.setAdBlock(it);
                mainActivity = Panel.this.act;
                mainActivity.toast("Applies after reloading the page");
            }
        }), 58);
        this.ui.add(c3, this.ui.switchRow("block", this.ui.getPINK(), "Block IP lookup", "Stops sites from finding your real IP through lookup services like ipify and ipinfo.", this.store.getIpBlock(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                MainActivity mainActivity;
                store = Panel.this.store;
                store.setIpBlock(it);
                mainActivity = Panel.this.act;
                mainActivity.toast(it ? "IP lookup blocking on" : "Only a notification will show");
            }
        }), 58);
        this.ui.add(c3, this.ui.switchRow("search", this.ui.getORANGE(), "Notify on IP request", "Get an alert when a site tries to read your IP through WebRTC or an IP lookup.", this.store.getIpAlert(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                store = Panel.this.store;
                store.setIpAlert(it);
            }
        }), 58);
        this.ui.add(c3, this.ui.switchRow("globe", this.ui.getINDIGO(), "Ask before new sites", "Choose what each site can see before it opens.", this.store.getPreAsk(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                store = Panel.this.store;
                store.setPreAsk(it);
            }
        }), 58);
        this.ui.add(c3, this.ui.switchRow("settings", this.ui.getGRAY(), "Spoof in Web Workers too", "Turn this off if a site stops working.", this.store.getWorkerPatch(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$7
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                MainActivity mainActivity;
                store = Panel.this.store;
                store.setWorkerPatch(it);
                mainActivity = Panel.this.act;
                mainActivity.toast("Applies after reloading the page");
            }
        }), 58);
        this.ui.addCard(b, c3);
        b.addView(this.ui.header("Privacy & Options"));
        LinearLayout c5 = this.ui.card();
        this.ui.add(c5, this.ui.switchRow("eyeoff", this.ui.getRED(), "Screenshot block", "Screenshots and screen recordings show a black screen.", this.store.getScreenSecure(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$8
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                MainActivity mainActivity;
                store = Panel.this.store;
                store.setScreenSecure(it);
                mainActivity = Panel.this.act;
                mainActivity.applyOptions();
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("textsize", this.ui.getPINK(), "Use my phone's font", "On: websites use the font set on your phone. Off: the default font.", this.store.getPhoneFont(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$phoneFont$1
            @Override
            public Unit invoke(Boolean on) {
                Panel.this.store.setPhoneFont(on.booleanValue());
                Panel.this.ui.applyFont(on.booleanValue());
                Panel.this.act.forEachWeb(new Function1<WebView, Unit>() {
                    @Override
                    public Unit invoke(WebView w) {
                        Panel.this.act.applyPhoneFont(w);
                        return Unit.INSTANCE;
                    }
                });
                Panel.this.render();
                return Unit.INSTANCE;
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("keyboard", this.ui.getBLUE(), "Vaelo keyboard", "An iPhone-style keyboard with English and Bangla. Off uses your phone's keyboard.", Kb.enabled, new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$kbOn$1
            @Override
            public Unit invoke(Boolean on) {
                Panel.this.store.setKbOn(on.booleanValue());
                Kb.enabled = on.booleanValue();
                Panel.this.act.kb.onSettingChanged();
                return Unit.INSTANCE;
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("keyboard", this.ui.getTEAL(), "Key sounds", "Plays a soft click when you press a key.", this.store.getKbSound(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$kbSound$1
            @Override
            public Unit invoke(Boolean on) {
                Panel.this.store.setKbSound(on.booleanValue());
                Panel.this.act.kb.setOptions(on.booleanValue(), Panel.this.store.getKbVib());
                return Unit.INSTANCE;
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("keyboard", this.ui.getORANGE(), "Key vibration", "A light tap you can feel on every key.", this.store.getKbVib(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$kbVib$1
            @Override
            public Unit invoke(Boolean on) {
                Panel.this.store.setKbVib(on.booleanValue());
                Panel.this.act.kb.setOptions(Panel.this.store.getKbSound(), on.booleanValue());
                return Unit.INSTANCE;
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("sparkles", this.ui.getPURPLE(), "Reduce effects", "Turns off blur and bounce animations for a faster, simpler look. Vaelo also turns this on by itself on a slower phone.", this.store.getLiteMode(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$liteMode$1
            @Override
            public Unit invoke(Boolean on) {
                Panel.this.store.setLiteMode(on.booleanValue());
                Panel.this.ui.setUserLite(on.booleanValue());
                Panel.this.act.applyLiteNow();
                return Unit.INSTANCE;
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("lock", this.ui.getINDIGO(), "App lock", "Unlock with your phone PIN, pattern or fingerprint every time you open Vaelo.", this.store.getAppLock(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$9
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                MainActivity mainActivity;
                Store store2;
                MainActivity mainActivity2;
                Panel.this.store.setAppLock(false);
                if (it) {
                    if (!Panel.this.act.canLock()) {
                        Panel.this.act.toast("Set a screen lock on your phone first");
                        Panel.this.render();
                        return;
                    }
                    Panel.this.act.confirmOwner(new Function1<Boolean, Unit>() {
                        @Override
                        public Unit invoke(Boolean ok) {
                            if (ok.booleanValue()) {
                                Panel.this.store.setAppLock(true);
                            } else {
                                Panel.this.act.toast("Could not confirm. App lock was not turned on");
                            }
                            Panel.this.render();
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("trash", this.ui.getORANGE(), "Clear data on open / close", "Cookies, cache and site data are cleared automatically.", this.store.getClearOnExit(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$10
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                store = Panel.this.store;
                store.setClearOnExit(it);
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("dice", this.ui.getPURPLE(), "New canvas fingerprint every launch", "Randomizes the canvas noise each time Vaelo starts.", this.store.getRandomNoise(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$11
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                store = Panel.this.store;
                store.setRandomNoise(it);
            }
        }), 58);
        this.ui.add(c5, this.ui.switchRow("image", this.ui.getTEAL(), "Block images", "Saves data and loads pages faster.", this.store.getBlockImages(), new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$browserTab$12
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                Store store;
                MainActivity mainActivity;
                MainActivity mainActivity2;
                store = Panel.this.store;
                store.setBlockImages(it);
                mainActivity = Panel.this.act;
                mainActivity.applyOptions();
                mainActivity2 = Panel.this.act;
                mainActivity2.toast("Applies after reloading the page");
            }
        }), 58);
        this.ui.add(c5, Ios.row$default(this.ui, "textsize", this.ui.getBLUE(), "Text size", null, this.store.getTextZoom() + "%", true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$browserTab$13
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Store store;
                Panel panel = Panel.this;
                Iterable $this$map$iv = KX.listOf(new String[]{"80", "100", "120", "150", "180"});
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it = (String) item$iv$iv;
                    destination$iv$iv.add(new Pair(it, it + "%"));
                }
                store = Panel.this.store;
                String valueOf = String.valueOf(store.getTextZoom());
                final Panel panel2 = Panel.this;
                panel.pickList("Text size", (List) destination$iv$iv, valueOf, new Function1<String, Unit>() { // from class: com.ghost.browser.Panel$browserTab$13.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String id) {
                        Store store2;
                        MainActivity mainActivity;
                        Intrinsics.checkNotNullParameter(id, "id");
                        store2 = Panel.this.store;
                        store2.setTextZoom(Integer.parseInt(id));
                        mainActivity = Panel.this.act;
                        mainActivity.applyOptions();
                        Panel.this.render();
                    }
                });
            }
        }, 64, null).getView(), 58);
        this.ui.addCard(b, c5);
        b.addView(this.ui.header("Data"));
        LinearLayout c4 = this.ui.card();
        RowView clear = this.ui.row("trash", this.ui.getRED(), "Clear cookies, cache & storage", null, null, false, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.Panel$browserTab$clear$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Ios ios;
                MainActivity mainActivity;
                ios = Panel.this.ui;
                mainActivity = Panel.this.act;
                final Panel panel = Panel.this;
                ios.alert(mainActivity, "Clear everything?", "You will be signed out of logged-in sites.", null, KX.listOf(new AlertBtn[]{new AlertBtn("Clear", 2, new Function0<Unit>() { // from class: com.ghost.browser.Panel$browserTab$clear$1.1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        MainActivity mainActivity2;
                        MainActivity mainActivity3;
                        MainActivity mainActivity4;
                        CookieManager.getInstance().removeAllCookies(null);
                        CookieManager.getInstance().flush();
                        WebStorage.getInstance().deleteAllData();
                        mainActivity2 = Panel.this.act;
                        mainActivity2.getWeb().clearCache(true);
                        mainActivity3 = Panel.this.act;
                        mainActivity3.getWeb().clearHistory();
                        mainActivity4 = Panel.this.act;
                        mainActivity4.toast("Cleared");
                    }
                }), new AlertBtn("Cancel", 1, new Function0<Unit>() { // from class: com.ghost.browser.Panel$browserTab$clear$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }
                })}), true);
            }
        });
        this.ui.add(c4, clear.getView(), 58);
        this.ui.addCard(b, c4);
        b.addView(this.ui.footer("Your settings stay on this phone. Nothing is sent anywhere."));
    }

    final LinearLayout fieldRow(String label, String value, Map<String, EditText> editors, String key) {
        LinearLayout l = new LinearLayout(this.act);
        l.setOrientation(1);
        l.setPadding(this.ui.dp(15), this.ui.dp(9), this.ui.dp(15), this.ui.dp(5));
        l.addView(Ios.text$default(this.ui, label, 11.5f, this.ui.getGRAY(), false, 8, null));
        EditText et = new EditText(this.act);
        this.act.kb.bind(et);
        et.setText(value);
        et.setSingleLine(true);
        et.setTypeface(this.ui.REG);
        et.setTextSize(15.0f);
        et.setTextColor(this.ui.getTEXT());
        et.setBackground(null);
        et.setPadding(0, this.ui.dp(4), 0, this.ui.dp(6));
        editors.put(key, et);
        l.addView(et);
        return l;
    }

    final void profileTab(LinearLayout b) {
        LinearLayout c0;
        int i;
        int i2;
        Map vals;
        Map icons;
        Map vals2 = Store.get$default(this.store, null, 1, null);
        b.addView(this.ui.header("Device & Country"));
        LinearLayout c02 = this.ui.card();
        this.ui.add(c02, Ios.row$default(this.ui, "phone", this.ui.getBLUE(), "Phone", null, this.store.getActive(), true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$profileTab$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Store store;
                Store store2;
                Panel panel = Panel.this;
                store = Panel.this.store;
                Iterable $this$map$iv = store.names();
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    String it = (String) item$iv$iv;
                    destination$iv$iv.add(new Pair(it, it));
                }
                store2 = Panel.this.store;
                String active = store2.getActive();
                final Panel panel2 = Panel.this;
                panel.pickList("Choose phone", (List) destination$iv$iv, active, new Function1<String, Unit>() { // from class: com.ghost.browser.Panel$profileTab$1.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String id) {
                        Store store3;
                        MainActivity mainActivity;
                        MainActivity mainActivity2;
                        MainActivity mainActivity3;
                        Intrinsics.checkNotNullParameter(id, "id");
                        store3 = Panel.this.store;
                        store3.setActive(id);
                        mainActivity = Panel.this.act;
                        mainActivity.applyProfile();
                        mainActivity2 = Panel.this.act;
                        mainActivity2.getWeb().reload();
                        mainActivity3 = Panel.this.act;
                        mainActivity3.toast("Device: " + id);
                        Panel.this.render();
                    }
                });
            }
        }, 64, null).getView(), 58);
        Ios ios = this.ui;
        Ios ios2 = this.ui;
        int green = this.ui.getGREEN();
        String str = (String) vals2.get("tz");
        ios.add(c02, Ios.row$default(ios2, "globe", green, "Country & timezone", null, str == null ? "" : str, true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$profileTab$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Panel panel = Panel.this;
                Iterable $this$mapIndexed$iv = Presets.INSTANCE.getCountries();
                int $i$f$mapIndexed = 0;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                int index$iv$iv = 0;
                for (Object item$iv$iv : $this$mapIndexed$iv) {
                    int index$iv$iv2 = index$iv$iv + 1;
                    if (index$iv$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Presets.Country c = (Presets.Country) item$iv$iv;
                    destination$iv$iv.add(new Pair(String.valueOf(index$iv$iv), c.getName() + "  (" + c.getTz() + ")"));
                    index$iv$iv = index$iv$iv2;
                    $this$mapIndexed$iv = $this$mapIndexed$iv;
                    $i$f$mapIndexed = $i$f$mapIndexed;
                }
                List arrayList = (List) destination$iv$iv;
                final Panel panel2 = Panel.this;
                panel.pickList("Choose country", arrayList, null, new Function1<String, Unit>() { // from class: com.ghost.browser.Panel$profileTab$2.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                        invoke2(str2);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String id) {
                        Store store;
                        Store store2;
                        Store store3;
                        MainActivity mainActivity;
                        MainActivity mainActivity2;
                        MainActivity mainActivity3;
                        Intrinsics.checkNotNullParameter(id, "id");
                        Presets.Country c2 = Presets.INSTANCE.getCountries().get(Integer.parseInt(id));
                        store = Panel.this.store;
                        LinkedHashMap m = new LinkedHashMap(Store.get$default(store, null, 1, null));
                        m.put("tz", c2.getTz());
                        m.put("lang", c2.getLang());
                        m.put("langs", c2.getLangs());
                        m.put("lat", c2.getLat());
                        m.put("lon", c2.getLon());
                        Fields.INSTANCE.sanitize(m);
                        store2 = Panel.this.store;
                        store3 = Panel.this.store;
                        store2.save(store3.getActive(), m);
                        mainActivity = Panel.this.act;
                        mainActivity.applyProfile();
                        mainActivity2 = Panel.this.act;
                        mainActivity2.getWeb().reload();
                        mainActivity3 = Panel.this.act;
                        mainActivity3.toast("Country: " + c2.getName());
                        Panel.this.render();
                    }
                });
            }
        }, 64, null).getView(), 58);
        this.ui.add(c02, this.ui.row("trash", this.ui.getRED(), "Delete this profile", null, null, false, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.Panel$profileTab$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Panel.this.ui.alert(Panel.this.act, "Delete this profile?", "This device profile and its saved values will be removed. This can't be undone.", null, KX.listOf(new AlertBtn[]{new AlertBtn("Cancel", 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$deleteProfile$cancel$1
                    @Override
                    public Unit invoke() {
                        return Unit.INSTANCE;
                    }
                }), new AlertBtn("Delete", 2, new Function0<Unit>() { // from class: com.ghost.browser.Panel$deleteProfile$confirm$1
                    @Override
                    public Unit invoke() {
                        Panel.this.store.delete(Panel.this.store.getActive());
                        Panel.this.act.applyProfile();
                        Panel.this.render();
                        return Unit.INSTANCE;
                    }
                })}), true);
            }
        }).getView(), 58);
        this.ui.addCard(b, c02);
        b.addView(this.ui.footer("Each phone preset has its own browser ID, screen, GPU and OS. You can also edit the values below."));
        final LinkedHashMap<String, EditText> editors = new LinkedHashMap<>();
        int i3 = 3;
        Map icons2 = MapsKt.mapOf(TuplesKt.to("device", "phone"), TuplesKt.to("screen", "monitor"), TuplesKt.to("locale", "globe"), TuplesKt.to("location", "pin"), TuplesKt.to("network", "signal"), TuplesKt.to("fingerprint", "fingerprint"), TuplesKt.to("battery", "battery"), TuplesKt.to("webrtc", "radio"), TuplesKt.to("sensors", "compass"), TuplesKt.to("clipboard", "clipboard"), TuplesKt.to("media", "camera"));
        List colors = KX.listOf(new Integer[]{Integer.valueOf(this.ui.getBLUE()), Integer.valueOf(this.ui.getTEAL()), Integer.valueOf(this.ui.getGREEN()), Integer.valueOf(this.ui.getRED()), Integer.valueOf(this.ui.getINDIGO()), Integer.valueOf(this.ui.getPURPLE()), Integer.valueOf(this.ui.getORANGE()), Integer.valueOf(this.ui.getPINK()), Integer.valueOf(this.ui.getGRAY()), Integer.valueOf(this.ui.getBLUE()), Integer.valueOf(this.ui.getTEAL())});
        int ci = 0;
        for (Map.Entry<String, String> entry : Fields.INSTANCE.getGroupTitles().entrySet()) {
            final String g = entry.getKey();
            String gTitle = entry.getValue();
            List<Field> fields = Fields.INSTANCE.forGroup(g);
            int tileColor = ((Number) colors.get(ci % colors.size())).intValue();
            ci++;
            b.addView(this.ui.header(gTitle));
            LinearLayout c = this.ui.card();
            final List modeKeys;
            if (fields.isEmpty()) {
                c0 = c02;
                String[] strArr = new String[i3];
                strArr[0] = "ask";
                strArr[1] = "real";
                i = 2;
                strArr[2] = "block";
                i2 = i3;
                modeKeys = KX.listOf(strArr);
            } else {
                c0 = c02;
                i = 2;
                i2 = 3;
                modeKeys = KX.listOf(new String[]{"ask", "fake", "real", "block"});
            }
            String cur = this.store.mode(g);
            if (Intrinsics.areEqual(cur, "fake") && fields.isEmpty()) {
                cur = "block";
            }
            List colors2 = colors;
            final RowView[] holder = new RowView[1];
            Ios ios3 = this.ui;
            String str2 = (String) icons2.get(g);
            if (str2 == null) {
                str2 = "settings";
            }
            RowView mr = Ios.row$default(ios3, str2, tileColor, "Mode", null, modeLabel(cur), true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$profileTab$mr$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Ios ios4;
                    Store store;
                    String modeLabel;
                    final RowView cv = holder[0];
                    if (cv != null) {
                        ios4 = Panel.this.ui;
                        LinearLayout view = cv.getView();
                        Iterable $this$map$iv = modeKeys;
                        Panel panel = Panel.this;
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String it = (String) item$iv$iv;
                            modeLabel = panel.modeLabel(it);
                            destination$iv$iv.add(new Pair(it, modeLabel));
                        }
                        List arrayList = (List) destination$iv$iv;
                        store = Panel.this.store;
                        String mode = store.mode(g);
                        final Panel panel2 = Panel.this;
                        final String str3 = g;
                        ios4.popupMenu(view, arrayList, mode, new Function1<String, Unit>() { // from class: com.ghost.browser.Panel$profileTab$mr$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(String str4) {
                                invoke2(str4);
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(String id) {
                                Store store2;
                                String modeLabel2;
                                Intrinsics.checkNotNullParameter(id, "id");
                                store2 = Panel.this.store;
                                store2.setMode(str3, id);
                                TextView value = cv.getValue();
                                if (value != null) {
                                    modeLabel2 = Panel.this.modeLabel(id);
                                    value.setText(modeLabel2);
                                }
                            }
                        });
                    }
                }
            }, 64, null);
            holder[0] = mr;
            this.ui.add(c, mr.getView(), 58);
            if (!fields.isEmpty()) {
                final String gTitle2 = gTitle;
                final List<Field> fields2 = fields;
                RowView tg = Ios.row$default(this.ui, null, 0, "Edit values", null, null, true, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$editValues$1
                    @Override // kotlin.jvm.functions.Function0
                    public Unit invoke() {
                        Panel.this.openGroupModal(g, gTitle2, fields2);
                        return Unit.INSTANCE;
                    }
                }, 64, null);
                Ios.add$default(this.ui, c, tg.getView(), 0, 4, null);
            }
            vals = vals2;
            icons = icons2;
            this.ui.addCard(b, c);
            i3 = i2;
            vals2 = vals;
            c02 = c0;
            colors = colors2;
            icons2 = icons;
        }
    }

    final void openGroupModal(String g, String title, List<Field> fields) {
        final SheetHandle h = this.ui.sheetFit(this.act, title, 0.92f);
        final LinkedHashMap<String, EditText> ed = new LinkedHashMap<>();
        final Map vals = Store.get$default(this.store, null, 1, null);
        LinearLayout c = this.ui.card();
        for (Field f : fields) {
            String v = (String) vals.get(f.getKey());
            if (v == null) {
                v = "";
            }
            Ios.add$default(this.ui, c, fieldRow(f.getLabel(), v, ed, f.getKey()), 0, 4, null);
        }
        h.getBody().addView(this.ui.spacer(8));
        this.ui.addCard(h.getBody(), c);
        h.getBody().addView(this.ui.footer("Change the values you want, then tap Save. The page reloads after saving."));
        addPadded(h.getBody(), this.ui.bigButton("Save", this.ui.getBLUE(), -1, new Function0<Unit>() { // from class: com.ghost.browser.Panel$groupSave$1
            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                LinkedHashMap m = new LinkedHashMap(vals);
                for (Map.Entry<String, EditText> e : ed.entrySet()) {
                    m.put(e.getKey(), e.getValue().getText().toString());
                }
                Fields.INSTANCE.sanitize(m);
                Panel.this.store.save(Panel.this.store.getActive(), m);
                Panel.this.act.applyProfile();
                Panel.this.act.getWeb().reload();
                Panel.this.act.toast("Saved");
                h.getClose().invoke();
                Panel.this.render();
                return Unit.INSTANCE;
            }
        }), 24);
        h.getDialog().show();
    }

    final void rulesTab(LinearLayout b) {
        b.addView(this.ui.header("Saved site rules"));
        List<Pair<String, String>> rules = this.store.ruleList();
        if (rules.isEmpty()) {
            b.addView(this.ui.footer("No rules yet. Turn on \"Remember for this site\" when a site asks, and it will appear here."));
            return;
        }
        LinearLayout c = this.ui.card();
        for (Pair<String, String> pair : rules) {
            final String key = pair.component1();
            String dec = pair.component2();
            List parts = KX.split$default((CharSequence) key, new String[]{"|"}, false, 0, 6, (Object) null);
            String origin = (String) (CollectionsKt.getLastIndex(parts) >= 0 ? parts.get(0) : key);
            Object obj = "";
            String str = Fields.INSTANCE.getGroupTitles().get(1 <= CollectionsKt.getLastIndex(parts) ? parts.get(1) : "");
            if (str == null) {
                if (1 <= CollectionsKt.getLastIndex(parts)) {
                    obj = parts.get(1);
                }
                str = (String) obj;
            }
            Intrinsics.checkNotNull(str);
            String g = str;
            RowView r = Ios.row$default(this.ui, null, 0, origin, g + "  -  " + this.act.dLabel(dec), "Delete", false, 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$rulesTab$r$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Store store;
                    store = Panel.this.store;
                    store.deleteRule(key);
                    Panel.this.render();
                }
            }, 64, null);
            TextView value = r.getValue();
            if (value != null) {
                value.setTextColor(this.ui.getRED());
            }
            Ios.add$default(this.ui, c, r.getView(), 0, 4, null);
        }
        this.ui.addCard(b, c);
        addPadded(b, this.ui.bigButton("Clear all rules", 452942418, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.Panel$rulesTab$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Store store;
                store = Panel.this.store;
                store.clearRules();
                Panel.this.render();
            }
        }), 20);
    }

    final void logTab(LinearLayout b) {
        b.addView(this.ui.header("What each site asked (newest first)"));
        List<String> items = GhostLog.INSTANCE.all();
        if (items.isEmpty()) {
            b.addView(this.ui.footer("No requests yet."));
            return;
        }
        LinearLayout c = this.ui.card();
        for (String line : items) {
            TextView t = Ios.text$default(this.ui, line, 12.0f, this.ui.getTEXT(), false, 8, null);
            t.setPadding(this.ui.dp(15), this.ui.dp(10), this.ui.dp(15), this.ui.dp(10));
            Ios.add$default(this.ui, c, t, 0, 4, null);
        }
        this.ui.addCard(b, c);
        addPadded(b, this.ui.bigButton("Share log", this.ui.getBLUE(), -1, new Function0<Unit>() { // from class: com.ghost.browser.Panel$logTab$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                String logText;
                Export export = Export.INSTANCE;
                mainActivity = Panel.this.act;
                logText = Panel.this.logText();
                export.share(mainActivity, "Vaelo log", logText);
            }
        }), 20);
        addPadded(b, this.ui.bigButton("Save to file (Download folder)", 439593205, this.ui.getBLUE(), new Function0<Unit>() { // from class: com.ghost.browser.Panel$logTab$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                String logText;
                Export export = Export.INSTANCE;
                mainActivity = Panel.this.act;
                logText = Panel.this.logText();
                export.save(mainActivity, "vaelo-log", logText);
            }
        }), 10);
        addPadded(b, this.ui.bigButton("Clear log", 452942418, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.Panel$logTab$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                GhostLog.INSTANCE.clear();
                Panel.this.render();
            }
        }), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String logText() {
        return KX.joinToString$default(CollectionsKt.reversed(GhostLog.INSTANCE.all()), "\n\n", null, null, 0, null, null, 62, null);
    }

    final String shortName(String s) {
        if (s.length() <= 28) {
            return s;
        }
        String substring = s.substring(0, 27);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring + "…";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void consistencyDialog() {
        String headText;
        List<String> issues = Consistency.INSTANCE.check(Store.get$default(this.store, null, 1, null));
        boolean ok = issues.isEmpty();
        LinearLayout box = new LinearLayout(this.act);
        box.setOrientation(1);
        box.setGravity(1);
        TextView eyebrow = Ios.text$default(this.ui, "Profile check", 11.0f, this.ui.getLABEL(), false, 8, null);
        eyebrow.setGravity(17);
        eyebrow.setLetterSpacing(0.05f);
        box.addView(eyebrow, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        ImageView icon = ok ? this.ui.badge("check", -13643142, -15486870, 58) : this.ui.badge("warn", -19654, -30208, 58);
        LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(this.ui.dp(58), this.ui.dp(58));
        ilp.gravity = 1;
        ilp.topMargin = this.ui.dp(18);
        ilp.bottomMargin = this.ui.dp(14);
        box.addView(icon, ilp);
        if (ok) {
            headText = "All values are consistent";
        } else {
            headText = issues.size() == 1 ? "1 mismatch found" : issues.size() + " mismatches found";
        }
        Ios ios = this.ui;
        Ios ios2 = this.ui;
        TextView head = ios.text(headText, 16.0f, ok ? ios2.getTEXT() : ios2.getRED(), true);
        head.setGravity(17);
        box.addView(head, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        String subText = ok ? "No mismatches found" : "Sites may be able to detect these";
        Ios ios3 = this.ui;
        Ios ios4 = this.ui;
        TextView sub = Ios.text$default(ios3, subText, 12.5f, ok ? ios4.getGREEN() : ios4.getGRAY(), false, 8, null);
        sub.setGravity(17);
        sub.setPadding(0, this.ui.dp(5), 0, 0);
        box.addView(sub, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        if (!ok) {
            LinearLayout ib = this.ui.infoBox();
            for (String s : issues) {
                ib.addView(this.ui.bullet(s, this.ui.getORANGE()));
            }
            LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
            blp.topMargin = this.ui.dp(16);
            box.addView(ib, blp);
        }
        this.ui.alert(this.act, shortName(this.store.getActive()), null, box, CollectionsKt.listOf(new AlertBtn("OK", 1, new Function0<Unit>() { // from class: com.ghost.browser.Panel$consistencyDialog$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        })), true);
    }

    public final void askDialog(String origin, String group, String detail, final Function2<? super String, ? super Boolean, Unit> done) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(done, "done");
        List<Field> fields = Fields.INSTANCE.forGroup(group);
        Map vals = Store.get$default(this.store, null, 1, null);
        LinearLayout box = new LinearLayout(this.act);
        box.setOrientation(1);
        box.setPadding(this.ui.dp(2), 0, this.ui.dp(2), this.ui.dp(4));
        final Ref.BooleanRef remember = new Ref.BooleanRef();
        final LinkedHashMap<String, EditText> edits = new LinkedHashMap<>();
        if (!fields.isEmpty()) {
            final LinearLayout fbox = new LinearLayout(this.act);
            fbox.setOrientation(1);
            fbox.setVisibility(8);
            for (Field f : fields) {
                String label = f.getLabel();
                String str = (String) vals.get(f.getKey());
                if (str == null) {
                    str = "";
                }
                fbox.addView(fieldRow(label, str, edits, f.getKey()));
            }
            TextView tg = this.ui.medium("Show / edit fake values ›", 13.5f, this.ui.getBLUE());
            tg.setGravity(17);
            tg.setPadding(this.ui.dp(14), this.ui.dp(6), this.ui.dp(14), this.ui.dp(10));
            tg.setOnClickListener(new View.OnClickListener() { // from class: com.ghost.browser.Panel$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Panel.askDialog$lambda$3(fbox, view);
                }
            });
            box.addView(tg, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
            box.addView(fbox);
        }
        LinearLayout rem = this.ui.switchRow(null, 0, "Remember for this site", null, false, new Function1<Boolean, Unit>() { // from class: com.ghost.browser.Panel$askDialog$rem$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean it) {
                remember.element = it;
            }
        });
        rem.setBackground(this.ui.rounded(this.ui.getDark() ? 268435455 : 151658044, 14));
        box.addView(rem, new LinearLayout.LayoutParams(this.MATCH, this.WRAP));
        ArrayList btns = new ArrayList();
        if (!fields.isEmpty()) {
            btns.add(new AlertBtn("Give fake", 1, new Function0<Unit>() { // from class: com.ghost.browser.Panel$askDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Store store;
                    Store store2;
                    Store store3;
                    MainActivity mainActivity;
                    store = Panel.this.store;
                    LinkedHashMap merged = new LinkedHashMap(Store.get$default(store, null, 1, null));
                    for (Map.Entry<String, EditText> entry : edits.entrySet()) {
                        String k = entry.getKey();
                        EditText e = entry.getValue();
                        merged.put(k, e.getText().toString());
                    }
                    Fields.INSTANCE.sanitize(merged);
                    store2 = Panel.this.store;
                    store3 = Panel.this.store;
                    store2.save(store3.getActive(), merged);
                    mainActivity = Panel.this.act;
                    mainActivity.applyProfile();
                    done.invoke("fake", Boolean.valueOf(remember.element));
                }
            }));
            btns.add(new AlertBtn("Give real", 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$askDialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    done.invoke("real", Boolean.valueOf(remember.element));
                }
            }));
        } else {
            btns.add(new AlertBtn("Allow", 1, new Function0<Unit>() { // from class: com.ghost.browser.Panel$askDialog$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    done.invoke("real", Boolean.valueOf(remember.element));
                }
            }));
        }
        btns.add(new AlertBtn("Block", 2, new Function0<Unit>() { // from class: com.ghost.browser.Panel$askDialog$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                done.invoke("block", Boolean.valueOf(remember.element));
            }
        }));
        Ios ios = this.ui;
        MainActivity mainActivity = this.act;
        String str2 = Fields.INSTANCE.getGroupTitles().get(group);
        ios.alert(mainActivity, str2 == null ? group : str2, origin + " is requesting:\n" + detail, box, btns, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askDialog$lambda$3(LinearLayout fbox, View it) {
        Intrinsics.checkNotNullParameter(fbox, "$fbox");
        fbox.setVisibility(fbox.getVisibility() == 8 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void siteModeDialog$choose(Panel this$0, String $origin, Function0<Unit> function0, String choice) {
        String dec;
        if (!Intrinsics.areEqual(choice, "ask")) {
            for (String g : Fields.INSTANCE.getGroupTitles().keySet()) {
                if (Intrinsics.areEqual(choice, "fake")) {
                    Fields fields = Fields.INSTANCE;
                    Intrinsics.checkNotNull(g);
                    if (fields.forGroup(g).isEmpty()) {
                        dec = "block";
                        Store store = this$0.store;
                        Intrinsics.checkNotNull(g);
                        store.setRule($origin, g, dec);
                    }
                }
                dec = choice;
                Store store2 = this$0.store;
                Intrinsics.checkNotNull(g);
                store2.setRule($origin, g, dec);
            }
        }
        this$0.act.markApproved($origin);
        GhostLog.INSTANCE.add(this$0.act.logLine($origin, "Site mode", "before open", this$0.act.dLabel(choice)));
        function0.invoke();
    }

    public final void siteModeDialog(final String origin, final Function0<Unit> then) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(then, "then");
        this.ui.alert(this.act, "New site", origin + "\n\nBefore opening, what should happen to every data request from this site?", null, KX.listOf(new AlertBtn[]{new AlertBtn("Ask for each", 1, new Function0<Unit>() { // from class: com.ghost.browser.Panel$siteModeDialog$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Panel.siteModeDialog$choose(Panel.this, origin, then, "ask");
            }
        }), new AlertBtn("Give fake to all", 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$siteModeDialog$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Panel.siteModeDialog$choose(Panel.this, origin, then, "fake");
            }
        }), new AlertBtn("Give real to all", 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$siteModeDialog$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Panel.siteModeDialog$choose(Panel.this, origin, then, "real");
            }
        }), new AlertBtn("Block everything", 2, new Function0<Unit>() { // from class: com.ghost.browser.Panel$siteModeDialog$4
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Panel.siteModeDialog$choose(Panel.this, origin, then, "block");
            }
        }), new AlertBtn("Cancel", 0, new Function0<Unit>() { // from class: com.ghost.browser.Panel$siteModeDialog$5
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        })}), false);
    }
}
