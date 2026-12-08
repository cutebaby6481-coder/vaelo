package com.ghost.browser;

import com.ghost.browser.Presets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Consistency.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ghost/browser/Consistency;", "", "()V", "check", "", "", "m", "", "d", "", "s", "(Ljava/lang/String;)Ljava/lang/Double;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Consistency {
    public static final Consistency INSTANCE = new Consistency();

    private Consistency() {
    }

    private final Double d(String s) {
        String obj;
        if (s == null || (obj = StringsKt.trim((CharSequence) s).toString()) == null) {
            return null;
        }
        return StringsKt.toDoubleOrNull(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0291  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<String> check(Map<String, String> m) {
        boolean desktop;
        Object obj;
        Double la;
        Intrinsics.checkNotNullParameter(m, "m");
        ArrayList out = new ArrayList();
        String ua = m.get("ua");
        if (ua == null) {
            ua = "";
        }
        String str = m.get("family");
        if (str == null) {
            str = "android";
        }
        String family = StringsKt.trim((CharSequence) str).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(family, "toLowerCase(...)");
        String platform = m.get("platform");
        if (platform == null) {
            platform = "";
        }
        String vendor = m.get("vendor");
        if (vendor == null) {
            vendor = "";
        }
        String gpuV = m.get("gpuVendor");
        if (gpuV == null) {
            gpuV = "";
        }
        String model = m.get("model");
        if (model == null) {
            model = "";
        }
        String ver = m.get("androidVersion");
        if (ver == null) {
            ver = "";
        }
        boolean desktop2 = Intrinsics.areEqual(family, "windows") || Intrinsics.areEqual(family, "mac");
        String str2 = "";
        switch (family.hashCode()) {
            case 104461:
                desktop = desktop2;
                if (family.equals("ios")) {
                    if (!StringsKt.contains$default((CharSequence) ua, (CharSequence) "iPhone", false, 2, (Object) null)) {
                        out.add("OS family is ios, but the User-Agent has no 'iPhone'");
                    }
                    if (!Intrinsics.areEqual(platform, "iPhone")) {
                        out.add("iOS should use platform 'iPhone' (now: " + platform + ")");
                    }
                    if (!StringsKt.contains$default((CharSequence) vendor, (CharSequence) "Apple", false, 2, (Object) null)) {
                        out.add("iOS should use vendor 'Apple Computer, Inc.'");
                    }
                    if (!StringsKt.contains$default((CharSequence) gpuV, (CharSequence) "Apple", false, 2, (Object) null)) {
                        out.add("iOS should use GPU vendor 'Apple Inc.' (now: " + gpuV + ")");
                        break;
                    }
                }
                if (!StringsKt.contains$default((CharSequence) ua, (CharSequence) "Android", false, 2, (Object) null)) {
                    out.add("OS family is android, but the User-Agent has no 'Android'");
                }
                if (StringsKt.contains$default((CharSequence) ua, (CharSequence) "iPhone", false, 2, (Object) null)) {
                    out.add("Android profile has 'iPhone' in the User-Agent");
                }
                if (!StringsKt.startsWith$default(platform, "Linux", false, 2, (Object) null)) {
                    out.add("Android should use platform 'Linux ...' (now: " + platform + ")");
                }
                if (StringsKt.contains$default((CharSequence) gpuV, (CharSequence) "Apple", false, 2, (Object) null)) {
                    out.add("An Android phone should not use an Apple GPU vendor");
                }
                if ((!StringsKt.isBlank(model)) && !StringsKt.contains$default((CharSequence) ua, (CharSequence) model, false, 2, (Object) null)) {
                    out.add("Model '" + model + "' is not present in the User-Agent");
                }
                if ((!StringsKt.isBlank(ver)) && !StringsKt.contains$default((CharSequence) ua, (CharSequence) ("Android " + ver), false, 2, (Object) null)) {
                    out.add("Android version " + ver + ", but the User-Agent shows a different version");
                    break;
                }
                break;
            case 107855:
                desktop = desktop2;
                if (family.equals("mac")) {
                    if (!StringsKt.contains$default((CharSequence) ua, (CharSequence) "Macintosh", false, 2, (Object) null)) {
                        out.add("OS family is mac, but the User-Agent has no 'Macintosh'");
                    }
                    if (!Intrinsics.areEqual(platform, "MacIntel")) {
                        out.add("macOS should use platform 'MacIntel' (now: " + platform + ")");
                    }
                    if (!StringsKt.contains$default((CharSequence) vendor, (CharSequence) "Apple", false, 2, (Object) null)) {
                        out.add("macOS should use vendor 'Apple Computer, Inc.'");
                    }
                    if (!StringsKt.contains$default((CharSequence) gpuV, (CharSequence) "Apple", false, 2, (Object) null)) {
                        out.add("macOS should use GPU vendor 'Apple Inc.' (now: " + gpuV + ")");
                    }
                    break;
                }
                if (!StringsKt.contains$default((CharSequence) ua, (CharSequence) "Android", false, 2, (Object) null)) {
                }
                if (StringsKt.contains$default((CharSequence) ua, (CharSequence) "iPhone", false, 2, (Object) null)) {
                }
                if (!StringsKt.startsWith$default(platform, "Linux", false, 2, (Object) null)) {
                }
                if (StringsKt.contains$default((CharSequence) gpuV, (CharSequence) "Apple", false, 2, (Object) null)) {
                }
                if (!StringsKt.isBlank(model)) {
                    out.add("Model '" + model + "' is not present in the User-Agent");
                    break;
                }
                if (!StringsKt.isBlank(ver)) {
                    out.add("Android version " + ver + ", but the User-Agent shows a different version");
                    break;
                }
                break;
            case 1349493379:
                if (family.equals("windows")) {
                    desktop = desktop2;
                    if (!StringsKt.contains$default((CharSequence) ua, (CharSequence) "Windows", false, 2, (Object) null)) {
                        out.add("OS family is windows, but the User-Agent has no 'Windows'");
                    }
                    if (!Intrinsics.areEqual(platform, "Win32")) {
                        out.add("Windows should use platform 'Win32' (now: " + platform + ")");
                    }
                    if (StringsKt.contains$default((CharSequence) gpuV, (CharSequence) "Apple", false, 2, (Object) null)) {
                        out.add("A Windows PC should not use an Apple GPU vendor");
                    }
                    break;
                } else {
                    desktop = desktop2;
                    if (!StringsKt.contains$default((CharSequence) ua, (CharSequence) "Android", false, 2, (Object) null)) {
                    }
                    if (StringsKt.contains$default((CharSequence) ua, (CharSequence) "iPhone", false, 2, (Object) null)) {
                    }
                    if (!StringsKt.startsWith$default(platform, "Linux", false, 2, (Object) null)) {
                    }
                    if (StringsKt.contains$default((CharSequence) gpuV, (CharSequence) "Apple", false, 2, (Object) null)) {
                    }
                    if (!StringsKt.isBlank(model)) {
                    }
                    if (!StringsKt.isBlank(ver)) {
                    }
                }
                break;
            default:
                desktop = desktop2;
                if (!StringsKt.contains$default((CharSequence) ua, (CharSequence) "Android", false, 2, (Object) null)) {
                }
                if (StringsKt.contains$default((CharSequence) ua, (CharSequence) "iPhone", false, 2, (Object) null)) {
                }
                if (!StringsKt.startsWith$default(platform, "Linux", false, 2, (Object) null)) {
                }
                if (StringsKt.contains$default((CharSequence) gpuV, (CharSequence) "Apple", false, 2, (Object) null)) {
                }
                if (!StringsKt.isBlank(model)) {
                }
                if (!StringsKt.isBlank(ver)) {
                }
                break;
        }
        Double w = d(m.get("screenW"));
        Double h = d(m.get("screenH"));
        Double dpr = d(m.get("dpr"));
        if (w == null || h == null) {
            out.add("Screen size is not a number");
        } else if (!desktop && w.doubleValue() > h.doubleValue()) {
            out.add("Screen width (" + w + ") is larger than height (" + h + ") - phones are usually portrait");
        }
        if (dpr == null) {
            out.add("Pixel ratio is not a number");
        } else if (dpr.doubleValue() < 1.0d || dpr.doubleValue() > 4.5d) {
            out.add("Pixel ratio " + dpr + " is unusual (usually 1 to 4.5)");
        }
        String tz = m.get("tz");
        if (tz == null) {
            tz = str2;
        }
        String lang = m.get("lang");
        if (lang == null) {
            lang = str2;
        }
        String str3 = m.get("langs");
        if (str3 == null) {
            str3 = str2;
        }
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) str3, new String[]{","}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
            $this$map$iv = $this$map$iv;
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Iterable $this$filter$iv2 = $this$filter$iv;
            String it2 = (String) element$iv$iv;
            if (it2.length() > 0) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        List langs = (List) destination$iv$iv2;
        if ((!langs.isEmpty()) && !Intrinsics.areEqual(langs.get(0), lang)) {
            out.add("Language (" + lang + ") and the first of Languages (" + langs.get(0) + ") do not match");
        }
        Iterable $this$firstOrNull$iv = Presets.INSTANCE.getCountries();
        Iterator it3 = $this$firstOrNull$iv.iterator();
        while (true) {
            if (it3.hasNext()) {
                Object element$iv = it3.next();
                Presets.Country it4 = (Presets.Country) element$iv;
                List langs2 = langs;
                if (Intrinsics.areEqual(it4.getTz(), tz)) {
                    obj = element$iv;
                } else {
                    langs = langs2;
                }
            } else {
                obj = null;
            }
        }
        Presets.Country country = (Presets.Country) obj;
        if (country != null) {
            String region = StringsKt.substringAfter(lang, '-', str2);
            String want = StringsKt.substringAfter(country.getLang(), '-', str2);
            if (region.length() > 0) {
                if ((want.length() > 0) && !Intrinsics.areEqual(region, want)) {
                    str2 = str2;
                    out.add("Timezone is for " + country.getName() + ", but language is " + lang + " (usually " + country.getLang() + ")");
                    la = d(m.get("lat"));
                    Double lo = d(m.get("lon"));
                    Double cla = d(country.getLat());
                    Double clo = d(country.getLon());
                    if (la == null && lo != null && cla != null && clo != null) {
                        if (Math.abs(la.doubleValue() - cla.doubleValue()) > 6.0d || Math.abs(lo.doubleValue() - clo.doubleValue()) > 8.0d) {
                            out.add("GPS location is far from the timezone country (" + country.getName() + ")");
                        }
                    }
                }
            }
            str2 = str2;
            la = d(m.get("lat"));
            Double lo2 = d(m.get("lon"));
            Double cla2 = d(country.getLat());
            Double clo2 = d(country.getLon());
            if (la == null) {
            }
        } else if (!StringsKt.isBlank(tz)) {
            out.add("This timezone (" + tz + ") is not in the preset country list - check language and GPS yourself");
        }
        String str4 = m.get("netType");
        if (str4 == null) {
            str4 = str2;
        }
        String nt = StringsKt.trim((CharSequence) str4).toString();
        Double dl = d(m.get("downlink"));
        Double rtt = d(m.get("rtt"));
        if (dl != null) {
            if ((Intrinsics.areEqual(nt, "2g") || Intrinsics.areEqual(nt, "slow-2g")) && dl.doubleValue() > 0.5d) {
                out.add("Network " + nt + ", but downlink " + dl + " Mbps - too high");
            }
            if (Intrinsics.areEqual(nt, "3g") && dl.doubleValue() > 3.0d) {
                out.add("Network 3g, but downlink " + dl + " Mbps - high");
            }
            if (Intrinsics.areEqual(nt, "4g") && dl.doubleValue() < 1.0d) {
                out.add("Network 4g, but downlink " + dl + " Mbps - low");
            }
        }
        if (rtt != null && Intrinsics.areEqual(nt, "4g") && rtt.doubleValue() > 300.0d) {
            out.add("On 4g, RTT " + rtt + " ms is very high");
        }
        Double cores = d(m.get("cores"));
        double maxCores = desktop ? 128.0d : 16.0d;
        if (cores != null && (cores.doubleValue() < 2.0d || cores.doubleValue() > maxCores)) {
            out.add("CPU cores " + cores + " is unusual");
        }
        Double mem = d(m.get("memory"));
        double maxMem = desktop ? 128.0d : 24.0d;
        if (mem != null && (mem.doubleValue() < 1.0d || mem.doubleValue() > maxMem)) {
            out.add("RAM " + mem + " GB is unusual");
        }
        Double bat = d(m.get("battery"));
        if (bat != null && (bat.doubleValue() < 0.0d || bat.doubleValue() > 1.0d)) {
            out.add("Battery must be between 0 and 1");
        }
        return out;
    }
}
