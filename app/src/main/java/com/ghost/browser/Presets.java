package com.ghost.browser;

import androidx.core.view.PointerIconCompat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Presets.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001$B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\\\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0002J<\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J,\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002JD\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bRE\u0010\f\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e0\rj\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011RE\u0010\u0012\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e0\rj\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011RE\u0010\u0014\u001a6\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e0\rj\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006%"}, d2 = {"Lcom/ghost/browser/Presets;", "", "()V", "ADRENO", "", "ARM", "CHROME", "countries", "", "Lcom/ghost/browser/Presets$Country;", "getCountries", "()Ljava/util/List;", "extra", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "getExtra", "()Ljava/util/LinkedHashMap;", "laptops", "getLaptops", "phones", "getPhones", "droid", "model", "ver", "w", "", "h", "dpr", "cores", "mem", "gpuV", "gpuR", "ios", "mac", "win", "Country", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Presets {
    private static final String CHROME = "141.0.0.0";
    public static final Presets INSTANCE = new Presets();
    private static final String ADRENO = "Qualcomm";
    private static final String ARM = "ARM";
    private static final LinkedHashMap<String, Map<String, String>> phones = MapsKt.linkedMapOf(TuplesKt.to("Apple iPhone 18 Pro Max", INSTANCE.ios("iPhone 18 Pro Max", "27.0", 440, 956, "3")), TuplesKt.to("Samsung Galaxy Z Fold 8 Ultra", INSTANCE.droid("SM-F978B", "17", 760, 960, "2.4", 8, 16, ADRENO, "Adreno (TM) 840")), TuplesKt.to("Samsung Galaxy S26 Ultra", INSTANCE.droid("SM-S948B", "17", 412, 915, "3.5", 8, 12, ADRENO, "Adreno (TM) 840")), TuplesKt.to("Apple iPhone 18 Pro", INSTANCE.ios("iPhone 18 Pro", "27.0", 402, 874, "3")), TuplesKt.to("Apple iPhone Duo", INSTANCE.ios("iPhone Duo", "27.0", 760, PointerIconCompat.TYPE_ALIAS, "3")), TuplesKt.to("Google Pixel 11 Pro", INSTANCE.droid("Pixel 11 Pro", "17", 412, 915, "2.625", 8, 16, ARM, "Mali-G720-Immortalis MC10")), TuplesKt.to("Vivo X300 Pro", INSTANCE.droid("V2501", "16", 412, 915, "3.5", 8, 16, ARM, "Mali-G925-Immortalis MC12")), TuplesKt.to("Honor Robot Phone", INSTANCE.droid("ROB-AN00", "16", 412, 915, "3", 8, 16, ADRENO, "Adreno (TM) 830")), TuplesKt.to("Xiaomi 17 Ultra", INSTANCE.droid("2509FPN0BC", "16", 440, 956, "3.25", 8, 16, ADRENO, "Adreno (TM) 840")), TuplesKt.to("OPPO Find X9 Pro", INSTANCE.droid("CPH2759", "16", 412, 915, "3.5", 8, 16, ARM, "Mali-G925-Immortalis MC12")), TuplesKt.to("OnePlus 15", INSTANCE.droid("CPH2749", "16", 412, 915, "3.5", 8, 16, ADRENO, "Adreno (TM) 840")), TuplesKt.to("Google Pixel 11 Pro XL", INSTANCE.droid("Pixel 11 Pro XL", "17", 448, 998, "2.625", 8, 16, ARM, "Mali-G720-Immortalis MC10")), TuplesKt.to("Motorola Razr Fold", INSTANCE.droid("XT2601-1", "16", 720, 900, "2.4", 8, 12, ADRENO, "Adreno (TM) 825")), TuplesKt.to("ASUS ROG Phone 9 Pro", INSTANCE.droid("ASUS_AI2501", "15", 393, 873, "2.75", 8, 16, ADRENO, "Adreno (TM) 830")), TuplesKt.to("iQOO 15", INSTANCE.droid("V2504A", "16", 412, 915, "3.5", 8, 16, ADRENO, "Adreno (TM) 840")), TuplesKt.to("Huawei Mate XT Ultimate Design", INSTANCE.droid("GRL-AL10", "12", 700, 900, "2.5", 8, 12, "Huawei", "Maleoon 910")), TuplesKt.to("Samsung Galaxy Z Flip 8", INSTANCE.droid("SM-F776B", "17", 412, 984, "2.625", 8, 12, ADRENO, "Adreno (TM) 830")), TuplesKt.to("Sony Xperia 1 VII", INSTANCE.droid("XQ-FS44", "16", 411, 960, "2.6", 8, 12, ADRENO, "Adreno (TM) 830")), TuplesKt.to("Vertu Metavertu 2", INSTANCE.droid("MetaVertu-2", "14", 412, 915, "2.6", 8, 12, ARM, "Mali-G715-Immortalis MC11")), TuplesKt.to("Vertu Ironflip", INSTANCE.droid("Ironflip", "14", 412, 915, "2.6", 8, 12, ARM, "Mali-G715-Immortalis MC11")));
    private static final LinkedHashMap<String, Map<String, String>> laptops = MapsKt.linkedMapOf(TuplesKt.to("Apple MacBook Pro 16", INSTANCE.mac(1728, 1117, 16)), TuplesKt.to("Apple MacBook Air 15", INSTANCE.mac(1512, 982, 10)), TuplesKt.to("Apple iMac 24", INSTANCE.mac(2048, 1152, 10)), TuplesKt.to("Dell XPS 17", INSTANCE.win(1920, 1200, "1", 20, "Google Inc. (NVIDIA)", "ANGLE (NVIDIA, NVIDIA GeForce RTX 4070 Laptop GPU Direct3D11 vs_5_0 ps_5_0, D3D11)")), TuplesKt.to("Dell XPS 15", INSTANCE.win(1920, 1080, "1", 16, "Google Inc. (Intel)", "ANGLE (Intel, Intel(R) Arc(TM) Graphics Direct3D11 vs_5_0 ps_5_0, D3D11)")), TuplesKt.to("HP Spectre x360", INSTANCE.win(1920, 1280, "1", 12, "Google Inc. (Intel)", "ANGLE (Intel, Intel(R) Iris(R) Xe Graphics Direct3D11 vs_5_0 ps_5_0, D3D11)")), TuplesKt.to("Lenovo ThinkPad X1 Carbon", INSTANCE.win(1920, 1200, "1", 12, "Google Inc. (Intel)", "ANGLE (Intel, Intel(R) Iris(R) Xe Graphics Direct3D11 vs_5_0 ps_5_0, D3D11)")), TuplesKt.to("ASUS ROG Zephyrus G16", INSTANCE.win(2560, 1600, "1", 16, "Google Inc. (NVIDIA)", "ANGLE (NVIDIA, NVIDIA GeForce RTX 4080 Laptop GPU Direct3D11 vs_5_0 ps_5_0, D3D11)")), TuplesKt.to("Razer Blade 16", INSTANCE.win(2560, 1600, "1", 24, "Google Inc. (NVIDIA)", "ANGLE (NVIDIA, NVIDIA GeForce RTX 4090 Laptop GPU Direct3D11 vs_5_0 ps_5_0, D3D11)")), TuplesKt.to("Microsoft Surface Laptop Studio 2", INSTANCE.win(2400, 1600, "1", 20, "Google Inc. (NVIDIA)", "ANGLE (NVIDIA, NVIDIA GeForce RTX 4060 Laptop GPU Direct3D11 vs_5_0 ps_5_0, D3D11)")));
    private static final LinkedHashMap<String, Map<String, String>> extra = MapsKt.linkedMapOf(TuplesKt.to("Samsung Galaxy S24 Ultra", INSTANCE.droid("SM-S928B", "15", 384, 824, "3.75", 8, 12, ADRENO, "Adreno (TM) 750")), TuplesKt.to("Samsung Galaxy S23", INSTANCE.droid("SM-S911B", "15", 360, 780, "3", 8, 8, ADRENO, "Adreno (TM) 740")), TuplesKt.to("Samsung Galaxy A55 5G", INSTANCE.droid("SM-A556B", "15", 360, 800, "3", 8, 8, ARM, "Mali-G68 MC4")), TuplesKt.to("Google Pixel 9 Pro", INSTANCE.droid("Pixel 9 Pro", "15", 412, 915, "2.625", 8, 16, ARM, "Mali-G715-Immortalis MC10")), TuplesKt.to("Google Pixel 8", INSTANCE.droid("Pixel 8", "15", 412, 915, "2.625", 8, 8, ARM, "Mali-G715-Immortalis MC10")), TuplesKt.to("Xiaomi 14", INSTANCE.droid("23127PN0CG", "15", 393, 873, "3.5", 8, 12, ADRENO, "Adreno (TM) 750")), TuplesKt.to("Redmi Note 13 Pro", INSTANCE.droid("23117RA68G", "14", 393, 873, "2.75", 8, 8, ADRENO, "Adreno (TM) 710")), TuplesKt.to("OnePlus 12", INSTANCE.droid("CPH2573", "15", 412, 919, "3.5", 8, 16, ADRENO, "Adreno (TM) 750")), TuplesKt.to("Realme GT 6", INSTANCE.droid("RMX3851", "14", 393, 873, "3", 8, 12, ADRENO, "Adreno (TM) 735")), TuplesKt.to("Nothing Phone (2a)", INSTANCE.droid("A142", "14", 412, 915, "2.6", 8, 8, ARM, "Mali-G610 MC4")), TuplesKt.to("Vivo V30", INSTANCE.droid("V2318", "14", 392, 872, "3", 8, 8, ADRENO, "Adreno (TM) 720")), TuplesKt.to("Tecno Camon 30", INSTANCE.droid("CL6", "14", 393, 873, "2.75", 8, 8, ARM, "Mali-G610 MC4")), TuplesKt.to("Infinix Note 40 Pro", INSTANCE.droid("X6850", "14", 393, 873, "2.75", 8, 8, ARM, "Mali-G610 MC4")), TuplesKt.to("Motorola Edge 50 Pro", INSTANCE.droid("XT2403-2", "14", 402, 896, "2.6", 8, 12, ADRENO, "Adreno (TM) 720")), TuplesKt.to("Apple iPhone 16 Pro Max", INSTANCE.ios("iPhone 16 Pro Max", "26.0", 440, 956, "3")), TuplesKt.to("Apple iPhone 16", INSTANCE.ios("iPhone 16", "26.0", 393, 852, "3")), TuplesKt.to("Apple iPhone 15 Pro", INSTANCE.ios("iPhone 15 Pro", "26.0", 393, 852, "3")), TuplesKt.to("Apple iPhone SE", INSTANCE.ios("iPhone SE", "26.0", 375, 667, "2")), TuplesKt.to("Samsung Galaxy Tab S10 Ultra", INSTANCE.droid("SM-X926B", "15", 800, 1280, "2", 8, 12, ARM, "Mali-G720-Immortalis MC12")), TuplesKt.to("Lenovo Legion Pro 7", INSTANCE.win(2560, 1600, "1", 24, "Google Inc. (NVIDIA)", "ANGLE (NVIDIA, NVIDIA GeForce RTX 4080 Laptop GPU Direct3D11 vs_5_0 ps_5_0, D3D11)")));
    private static final List<Country> countries = CollectionsKt.listOf((Object[]) new Country[]{new Country("Bangladesh", "Asia/Dhaka", "bn-BD", "bn-BD,bn,en", "23.8103", "90.4125"), new Country("United States (New York)", "America/New_York", "en-US", "en-US,en", "40.7128", "-74.0060"), new Country("United Kingdom", "Europe/London", "en-GB", "en-GB,en", "51.5072", "-0.1276"), new Country("United Arab Emirates", "Asia/Dubai", "ar-AE", "ar-AE,ar,en", "25.2048", "55.2708"), new Country("India", "Asia/Kolkata", "en-IN", "en-IN,hi,en", "28.6139", "77.2090"), new Country("Japan", "Asia/Tokyo", "ja-JP", "ja-JP,ja,en", "35.6762", "139.6503"), new Country("Germany", "Europe/Berlin", "de-DE", "de-DE,de,en", "52.5200", "13.4050"), new Country("Australia", "Australia/Sydney", "en-AU", "en-AU,en", "-33.8688", "151.2093"), new Country("Brazil", "America/Sao_Paulo", "pt-BR", "pt-BR,pt,en", "-23.5505", "-46.6333"), new Country("Singapore", "Asia/Singapore", "en-SG", "en-SG,en", "1.3521", "103.8198")});

    private Presets() {
    }

    private final Map<String, String> droid(String model, String ver, int w, int h, String dpr, int cores, int mem, String gpuV, String gpuR) {
        return MapsKt.mapOf(TuplesKt.to("family", "android"), TuplesKt.to("ua", "Mozilla/5.0 (Linux; Android " + ver + "; " + model + ") AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Mobile Safari/537.36"), TuplesKt.to("model", model), TuplesKt.to("androidVersion", ver), TuplesKt.to("platform", "Linux armv8l"), TuplesKt.to("vendor", "Google Inc."), TuplesKt.to("cores", String.valueOf(cores)), TuplesKt.to("memory", String.valueOf(mem)), TuplesKt.to("touch", "5"), TuplesKt.to("screenW", String.valueOf(w)), TuplesKt.to("screenH", String.valueOf(h)), TuplesKt.to("dpr", dpr), TuplesKt.to("depth", "24"), TuplesKt.to("gpuVendor", gpuV), TuplesKt.to("gpuRenderer", gpuR));
    }

    private final Map<String, String> ios(String model, String ver, int w, int h, String dpr) {
        return MapsKt.mapOf(TuplesKt.to("family", "ios"), TuplesKt.to("ua", "Mozilla/5.0 (iPhone; CPU iPhone OS 18_7 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/" + ver + " Mobile/15E148 Safari/604.1"), TuplesKt.to("model", model), TuplesKt.to("androidVersion", ver), TuplesKt.to("platform", "iPhone"), TuplesKt.to("vendor", "Apple Computer, Inc."), TuplesKt.to("cores", "6"), TuplesKt.to("memory", "8"), TuplesKt.to("touch", "5"), TuplesKt.to("screenW", String.valueOf(w)), TuplesKt.to("screenH", String.valueOf(h)), TuplesKt.to("dpr", dpr), TuplesKt.to("depth", "24"), TuplesKt.to("gpuVendor", "Apple Inc."), TuplesKt.to("gpuRenderer", "Apple GPU"));
    }

    private final Map<String, String> win(int w, int h, String dpr, int cores, String gpuV, String gpuR) {
        return MapsKt.mapOf(TuplesKt.to("family", "windows"), TuplesKt.to("ua", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/141.0.0.0 Safari/537.36"), TuplesKt.to("model", ""), TuplesKt.to("androidVersion", "15"), TuplesKt.to("platform", "Win32"), TuplesKt.to("vendor", "Google Inc."), TuplesKt.to("cores", String.valueOf(cores)), TuplesKt.to("memory", "8"), TuplesKt.to("touch", "0"), TuplesKt.to("screenW", String.valueOf(w)), TuplesKt.to("screenH", String.valueOf(h)), TuplesKt.to("dpr", dpr), TuplesKt.to("depth", "24"), TuplesKt.to("gpuVendor", gpuV), TuplesKt.to("gpuRenderer", gpuR));
    }

    private final Map<String, String> mac(int w, int h, int cores) {
        return MapsKt.mapOf(TuplesKt.to("family", "mac"), TuplesKt.to("ua", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/18.6 Safari/605.1.15"), TuplesKt.to("model", ""), TuplesKt.to("androidVersion", "15.6"), TuplesKt.to("platform", "MacIntel"), TuplesKt.to("vendor", "Apple Computer, Inc."), TuplesKt.to("cores", String.valueOf(cores)), TuplesKt.to("memory", "8"), TuplesKt.to("touch", "0"), TuplesKt.to("screenW", String.valueOf(w)), TuplesKt.to("screenH", String.valueOf(h)), TuplesKt.to("dpr", "2"), TuplesKt.to("depth", "24"), TuplesKt.to("gpuVendor", "Apple Inc."), TuplesKt.to("gpuRenderer", "Apple GPU"));
    }

    public final LinkedHashMap<String, Map<String, String>> getPhones() {
        return phones;
    }

    public final LinkedHashMap<String, Map<String, String>> getLaptops() {
        return laptops;
    }

    public final LinkedHashMap<String, Map<String, String>> getExtra() {
        return extra;
    }

    /* compiled from: Presets.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/ghost/browser/Presets$Country;", "", "name", "", "tz", "lang", "langs", "lat", "lon", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLang", "()Ljava/lang/String;", "getLangs", "getLat", "getLon", "getName", "getTz", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Country {
        private final String lang;
        private final String langs;
        private final String lat;
        private final String lon;
        private final String name;
        private final String tz;

        public Country(String name, String tz, String lang, String langs, String lat, String lon) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(tz, "tz");
            Intrinsics.checkNotNullParameter(lang, "lang");
            Intrinsics.checkNotNullParameter(langs, "langs");
            Intrinsics.checkNotNullParameter(lat, "lat");
            Intrinsics.checkNotNullParameter(lon, "lon");
            this.name = name;
            this.tz = tz;
            this.lang = lang;
            this.langs = langs;
            this.lat = lat;
            this.lon = lon;
        }

        public final String getLang() {
            return this.lang;
        }

        public final String getLangs() {
            return this.langs;
        }

        public final String getName() {
            return this.name;
        }

        public final String getTz() {
            return this.tz;
        }

        public final String getLat() {
            return this.lat;
        }

        public final String getLon() {
            return this.lon;
        }
    }

    public final List<Country> getCountries() {
        return countries;
    }
}
