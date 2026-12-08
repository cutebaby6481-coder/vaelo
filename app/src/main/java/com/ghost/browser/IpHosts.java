package com.ghost.browser;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: IpWatch.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/ghost/browser/IpHosts;", "", "()V", "domains", "", "", "matches", "", "host", "path", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IpHosts {
    public static final IpHosts INSTANCE = new IpHosts();
    private static final List<String> domains = CollectionsKt.listOf((Object[]) new String[]{"ipify.org", "ipapi.co", "ipapi.com", "ipapi.is", "ipinfo.io", "ip-api.com", "ifconfig.me", "ifconfig.co", "ifconfig.io", "icanhazip.com", "checkip.amazonaws.com", "myip.com", "ipwho.is", "ipwhois.app", "ipgeolocation.io", "geojs.io", "freegeoip.app", "ipstack.com", "ipdata.co", "db-ip.com", "ident.me", "wtfismyip.com", "ipecho.net", "ip.sb", "whatismyip.com", "whatismyipaddress.com", "ipaddress.com", "extreme-ip-lookup.com", "ipregistry.co", "ip.guide", "dyndns.org", "seeip.org", "jsonip.com", "ipleak.net", "myexternalip.com", "ip.me", "myip.wtf", "ipquery.io", "ip2location.io", "ipbase.com", "abstractapi.com", "browserleaks.com"});

    private IpHosts() {
    }

    public final boolean matches(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        String h = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(h, "toLowerCase(...)");
        for (String d : domains) {
            if (Intrinsics.areEqual(h, d) || StringsKt.endsWith$default(h, "." + d, false, 2, (Object) null)) {
                return true;
            }
        }
        if (Intrinsics.areEqual(h, "httpbin.org") && StringsKt.startsWith$default(path, "/ip", false, 2, (Object) null)) {
            return true;
        }
        return (StringsKt.endsWith$default(h, "cloudflare.com", false, 2, (Object) null) || Intrinsics.areEqual(h, "1.1.1.1")) && StringsKt.contains$default((CharSequence) path, (CharSequence) "/cdn-cgi/trace", false, 2, (Object) null);
    }
}
