package com.ghost.browser;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: Blocker.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u000bJ\u0006\u0010\u001a\u001a\u00020\rR\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/ghost/browser/Blocker;", "", "()V", "builtin", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "cosmeticJs", "loaded", "publicSuffix", "starting", "", "total", "", "hit", "set", "", "h", "init", "", "ctx", "Landroid/content/Context;", "matches", "host", "path", "ready", "size", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Blocker {
    public static final String cosmeticJs = "(function(){try{if(document.getElementById('__ghost_ads'))return;var s=document.createElement('style');s.id='__ghost_ads';s.textContent='ins.adsbygoogle,.adsbygoogle,[data-ad-client],[data-ad-slot],[id^=\"google_ads_\"],[id^=\"div-gpt-ad\"],[id^=\"gpt-ad\"],[id^=\"taboola-\"],[id^=\"carbonads\"],[id^=\"ad-slot\"],[id^=\"banner-ad\"],#ad-container,#ads-container,.ad-banner,.ad-container,.ad-wrapper,.ad-slot,.ad-unit,.ad-placeholder,.ad-placement,.advertisement,.advert-container,.sponsored-ad,.sponsor-box,.promoted-content,.trc_rbox_container,.trc_related_container,.OUTBRAIN,.ob-widget,.ob-smartfeed-wrapper,[aria-label=\"Advertisement\"],[aria-label=\"Ads\"],[aria-label=\"advertisement\"],iframe[src*=\"doubleclick.net\"],iframe[src*=\"googlesyndication.com\"],iframe[src*=\"googleadservices.com\"],iframe[src*=\"adnxs.com\"],iframe[src*=\"taboola.com\"],iframe[src*=\"outbrain.com\"],iframe[src*=\"criteo\"],iframe[src*=\"amazon-adsystem.com\"],iframe[src*=\"rubiconproject.com\"],iframe[src*=\"pubmatic.com\"],iframe[src*=\"adsrvr.org\"],iframe[src*=\"media.net\"],iframe[src*=\"mgid.com\"],iframe[src*=\"revcontent.com\"]{display:none!important;height:0!important;min-height:0!important}';(document.head||document.documentElement).appendChild(s)}catch(e){}})()";
    private static volatile HashSet<String> loaded;
    private static volatile boolean starting;
    private static volatile int total;
    public static final Blocker INSTANCE = new Blocker();
    private static final HashSet<String> builtin = SetsKt.hashSetOf("doubleclick.net", "googlesyndication.com", "googleadservices.com", "adservice.google.com", "2mdn.net", "adnxs.com", "adsrvr.org", "criteo.com", "criteo.net", "taboola.com", "outbrain.com", "moatads.com", "amazon-adsystem.com", "rubiconproject.com", "pubmatic.com", "openx.net", "casalemedia.com", "smartadserver.com", "adform.net", "yieldmo.com", "teads.tv", "mgid.com", "revcontent.com", "popads.net", "popcash.net", "propellerads.com", "exoclick.com", "juicyads.com", "trafficjunky.com", "highperformanceformat.com", "adcolony.com", "applovin.com", "unityads.unity3d.com", "ads.tiktok.com", "ads-twitter.com", "ads.linkedin.com", "ads.yahoo.com", "ads.pinterest.com", "advertising.com", "adition.com", "bidswitch.net", "contextweb.com", "lijit.com", "sharethrough.com", "triplelift.com", "google-analytics.com", "analytics.google.com", "scorecardresearch.com", "quantserve.com", "hotjar.com", "mixpanel.com", "fullstory.com", "clarity.ms", "mouseflow.com", "crazyegg.com", "analytics.tiktok.com", "bat.bing.com", "segment.io", "amplitude.com", "branch.io", "adjust.com", "appsflyer.com", "newrelic.com", "nr-data.net", "chartbeat.net", "inmobi.com", "smaato.net", "mopub.com", "chartboost.com", "vungle.com", "media.net", "serving-sys.com", "2o7.net", "demdex.net", "omtrdc.net", "everesttech.net", "flurry.com", "kochava.com", "tapjoy.com", "startappservice.com", "supersonicads.com", "zedo.com", "adtech.de", "adsafeprotected.com", "doubleverify.com", "quantcast.com", "bluekai.com", "krxd.net", "agkn.com", "rlcdn.com", "crwdcntrl.net", "exelator.com", "mathtag.com", "turn.com", "eyeota.net", "tribalfusion.com", "yieldlab.net", "gumgum.com", "sovrn.com", "33across.com", "districtm.io", "indexww.com", "ad-delivery.net", "adsco.re", "adtelligent.com", "onetag-sys.com", "sonobi.com");
    private static final HashSet<String> publicSuffix = SetsKt.hashSetOf("co.uk", "org.uk", "me.uk", "ac.uk", "gov.uk", "com.au", "net.au", "org.au", "com.br", "com.cn", "net.cn", "org.cn", "co.jp", "or.jp", "ne.jp", "co.kr", "co.in", "net.in", "org.in", "com.mx", "com.tr", "com.sg", "com.my", "co.id", "com.ng", "com.pk", "com.bd", "co.nz", "com.tw", "co.za", "com.ua", "com.ar", "com.co", "com.pe", "com.ph", "com.vn", "com.hk", "com.sa", "com.eg", "co.th", "com.pl", "com.es", "com.pt", "com.ru", "co.il", "com.ve", "com.ec", "com.uy");

    private Blocker() {
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (starting || loaded != null) {
            return;
        }
        starting = true;
        final Context app = ctx.getApplicationContext();
        new Thread(new Runnable() { // from class: com.ghost.browser.Blocker$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Blocker.init$lambda$1(app);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1(Context $app) {
        HashSet<String> hashSet;
        try {
            hashSet = new HashSet<>(96000);
            InputStream open = $app.getAssets().open("blocklist.txt");
            Intrinsics.checkNotNullExpressionValue(open, "open(...)");
            Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader r = bufferedReader;
                for (String line = r.readLine(); line != null; line = r.readLine()) {
                    String d = StringsKt.trim((CharSequence) line).toString();
                    if (d.length() > 3 && d.charAt(0) != '#' && StringsKt.indexOf$default((CharSequence) d, '.', 0, false, 6, (Object) null) > 0) {
                        String lowerCase = d.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        hashSet.add(lowerCase);
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
                hashSet.addAll(builtin);
            } finally {
            }
        } catch (Throwable th) {
            hashSet = new HashSet<>(builtin);
        }
        total = hashSet.size();
        loaded = hashSet;
        starting = false;
    }

    public final int size() {
        return total > 0 ? total : builtin.size();
    }

    public final boolean ready() {
        return loaded != null;
    }

    private final boolean hit(Set<String> set, String h) {
        if (set.contains(h)) {
            return true;
        }
        int i = StringsKt.indexOf$default((CharSequence) h, '.', 0, false, 6, (Object) null);
        while (i >= 0 && i < h.length() - 1) {
            String p = h.substring(i + 1);
            Intrinsics.checkNotNullExpressionValue(p, "substring(...)");
            if (StringsKt.indexOf$default((CharSequence) p, '.', 0, false, 6, (Object) null) < 0) {
                return false;
            }
            if (!publicSuffix.contains(p) && set.contains(p)) {
                return true;
            }
            i = StringsKt.indexOf$default((CharSequence) h, '.', i + 1, false, 4, (Object) null);
        }
        return false;
    }

    public final boolean matches(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        String h = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(h, "toLowerCase(...)");
        if (h.length() == 0) {
            return false;
        }
        if (hit(builtin, h)) {
            return true;
        }
        HashSet set = loaded;
        if (set != null && hit(set, h)) {
            return true;
        }
        if (StringsKt.endsWith$default(h, "facebook.com", false, 2, (Object) null) && (Intrinsics.areEqual(path, "/tr") || StringsKt.startsWith$default(path, "/tr/", false, 2, (Object) null))) {
            return true;
        }
        if (Intrinsics.areEqual(h, "connect.facebook.net") && StringsKt.contains$default((CharSequence) path, (CharSequence) "fbevents", false, 2, (Object) null)) {
            return true;
        }
        return Intrinsics.areEqual(h, "www.googletagmanager.com") && (StringsKt.startsWith$default(path, "/gtm.js", false, 2, (Object) null) || StringsKt.startsWith$default(path, "/gtag/js", false, 2, (Object) null));
    }
}
