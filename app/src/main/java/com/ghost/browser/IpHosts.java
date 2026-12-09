package com.ghost.browser;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: IpWatch.kt */
/* loaded from: classes3.dex */
public final class IpHosts {
    public static final IpHosts INSTANCE = new IpHosts();
    private static final List<String> domains = KX.listOf(new String[]{"ipify.org", "ipapi.co", "ipapi.com", "ipapi.is", "ipinfo.io", "ip-api.com", "ifconfig.me", "ifconfig.co", "ifconfig.io", "icanhazip.com", "checkip.amazonaws.com", "myip.com", "ipwho.is", "ipwhois.app", "ipgeolocation.io", "geojs.io", "freegeoip.app", "ipstack.com", "ipdata.co", "db-ip.com", "ident.me", "wtfismyip.com", "ipecho.net", "ip.sb", "whatismyip.com", "whatismyipaddress.com", "ipaddress.com", "extreme-ip-lookup.com", "ipregistry.co", "ip.guide", "dyndns.org", "seeip.org", "jsonip.com", "ipleak.net", "myexternalip.com", "ip.me", "myip.wtf", "ipquery.io", "ip2location.io", "ipbase.com", "abstractapi.com", "browserleaks.com"});

    private IpHosts() {
    }

    public final boolean matches(String host, String path) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(path, "path");
        String h = host.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(h, "toLowerCase(...)");
        for (String d : domains) {
            if (Intrinsics.areEqual(h, d) || KX.endsWith$default(h, "." + d, false, 2, (Object) null)) {
                return true;
            }
        }
        if (Intrinsics.areEqual(h, "httpbin.org") && KX.startsWith$default(path, "/ip", false, 2, (Object) null)) {
            return true;
        }
        return (KX.endsWith$default(h, "cloudflare.com", false, 2, (Object) null) || Intrinsics.areEqual(h, "1.1.1.1")) && KX.contains$default((CharSequence) path, (CharSequence) "/cdn-cgi/trace", false, 2, (Object) null);
    }
}
