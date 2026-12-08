package com.ghost.browser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: Profile.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\nJ \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R-\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/ghost/browser/Fields;", "", "()V", "all", "", "Lcom/ghost/browser/Field;", "getAll", "()Ljava/util/List;", "groupTitles", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "getGroupTitles", "()Ljava/util/LinkedHashMap;", "forGroup", "group", "sanitize", "m", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Fields {
    public static final Fields INSTANCE = new Fields();
    private static final LinkedHashMap<String, String> groupTitles = MapsKt.linkedMapOf(TuplesKt.to("device", "Device & Browser"), TuplesKt.to("screen", "Screen"), TuplesKt.to("locale", "Language & Timezone"), TuplesKt.to("location", "Location (GPS)"), TuplesKt.to("network", "Network"), TuplesKt.to("fingerprint", "Fingerprint"), TuplesKt.to("battery", "Battery"), TuplesKt.to("webrtc", "WebRTC"), TuplesKt.to("sensors", "Motion Sensors"), TuplesKt.to("clipboard", "Clipboard"), TuplesKt.to("media", "Camera / Mic"));
    private static final List<Field> all = CollectionsKt.listOf((Object[]) new Field[]{new Field("ua", "User-Agent", "device", "Mozilla/5.0 (Linux; Android 14; SM-S921B) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Mobile Safari/537.36"), new Field("family", "OS family (android / ios / windows / mac)", "device", "android"), new Field("model", "Device model", "device", "SM-S921B"), new Field("androidVersion", "OS version", "device", "14"), new Field("platform", "Platform", "device", "Linux armv8l"), new Field("vendor", "Vendor", "device", "Google Inc."), new Field("cores", "CPU cores", "device", "8"), new Field("memory", "RAM (GB)", "device", "8"), new Field("touch", "Max touch points", "device", "5"), new Field("dnt", "Do Not Track (1 / 0 / empty)", "device", "1"), new Field("screenW", "Screen width", "screen", "412"), new Field("screenH", "Screen height", "screen", "915"), new Field("dpr", "Pixel ratio", "screen", "2.625"), new Field("depth", "Color depth", "screen", "24"), new Field("lang", "Language", "locale", "en-SG"), new Field("langs", "Languages (comma-separated)", "locale", "en-SG,en"), new Field("tz", "Timezone (IANA)", "locale", "Asia/Singapore"), new Field("tzOffset", "Timezone offset in minutes (Singapore = -480)", "locale", "-480"), new Field("lat", "Latitude", "location", "1.3521"), new Field("lon", "Longitude", "location", "103.8198"), new Field("acc", "Accuracy (meters)", "location", "20"), new Field("netType", "Network type (4g/3g/2g)", "network", "4g"), new Field("downlink", "Downlink (Mbps)", "network", "10"), new Field("rtt", "RTT (ms)", "network", "50"), new Field("gpuVendor", "GPU vendor", "fingerprint", "Qualcomm"), new Field("gpuRenderer", "GPU renderer", "fingerprint", "Adreno (TM) 750"), new Field("canvasNoise", "Canvas noise seed (any number)", "fingerprint", "7"), new Field("battery", "Battery level (0 to 1)", "battery", "0.87")});

    private Fields() {
    }

    public final LinkedHashMap<String, String> getGroupTitles() {
        return groupTitles;
    }

    public final List<Field> getAll() {
        return all;
    }

    public final List<Field> forGroup(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        Iterable $this$filter$iv = all;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Field it = (Field) element$iv$iv;
            if (Intrinsics.areEqual(it.getGroup(), group)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    public final List<String> sanitize(Map<String, String> m) {
        Intrinsics.checkNotNullParameter(m, "m");
        ArrayList notes = new ArrayList();
        String str = m.get("netType");
        if (str == null) {
            str = "";
        }
        String nt = StringsKt.trim((CharSequence) str).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(nt, "toLowerCase(...)");
        if (CollectionsKt.listOf((Object[]) new String[]{"slow-2g", "2g", "3g", "4g"}).contains(nt)) {
            m.put("netType", nt);
        } else {
            m.put("netType", "4g");
            notes.add("Network type '" + nt + "' is invalid (slow-2g/2g/3g/4g), set to 4g");
        }
        String str2 = m.get("tz");
        String tz = StringsKt.trim((CharSequence) (str2 != null ? str2 : "")).toString();
        String[] availableIDs = TimeZone.getAvailableIDs();
        Intrinsics.checkNotNullExpressionValue(availableIDs, "getAvailableIDs(...)");
        if (ArraysKt.contains(availableIDs, tz)) {
            m.put("tz", tz);
            int off = (-TimeZone.getTimeZone(tz).getOffset(System.currentTimeMillis())) / 60000;
            if (!Intrinsics.areEqual(m.get("tzOffset"), String.valueOf(off))) {
                m.put("tzOffset", String.valueOf(off));
                notes.add("Offset set to " + off + " for the timezone");
            }
        } else {
            notes.add("Timezone '" + tz + "' is invalid. Use for example America/New_York");
        }
        return notes;
    }
}
