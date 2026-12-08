package com.ghost.browser;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.webkit.Profile;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: Profile.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006J\b\u0010>\u001a\u00020?H\u0002J\u000e\u0010@\u001a\u00020;2\u0006\u0010A\u001a\u00020\u0006J\u000e\u0010B\u001a\u00020;2\u0006\u0010C\u001a\u00020\u0006J\u001c\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060E2\b\b\u0002\u0010A\u001a\u00020\u0006J\u000e\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\u0006J\u000e\u0010H\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006J\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00060JJ\b\u0010K\u001a\u00020?H\u0002J\u0018\u0010L\u001a\u0004\u0018\u00010\u00062\u0006\u0010G\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0006J\u0018\u0010M\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060N0JJ\b\u0010O\u001a\u00020?H\u0002J\"\u0010P\u001a\u00020;2\u0006\u0010A\u001a\u00020\u00062\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060EJ\u0016\u0010R\u001a\u00020;2\u0006\u0010=\u001a\u00020\u00062\u0006\u0010S\u001a\u00020\u0006J\u001e\u0010T\u001a\u00020;2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R$\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R$\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R$\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R$\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R$\u0010\"\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R$\u0010%\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\fR$\u0010(\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R$\u0010+\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R\u0016\u0010.\u001a\n 0*\u0004\u0018\u00010/0/X\u0082\u0004¢\u0006\u0002\n\u0000R$\u00102\u001a\u0002012\u0006\u0010\u0007\u001a\u0002018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012¨\u0006V"}, d2 = {"Lcom/ghost/browser/Store;", "", "ctx", "Landroid/content/Context;", "(Landroid/content/Context;)V", "STARTER", "", "v", "active", "getActive", "()Ljava/lang/String;", "setActive", "(Ljava/lang/String;)V", "", "adBlock", "getAdBlock", "()Z", "setAdBlock", "(Z)V", "appLock", "getAppLock", "setAppLock", "blockImages", "getBlockImages", "setBlockImages", "clearOnExit", "getClearOnExit", "setClearOnExit", "ipAlert", "getIpAlert", "setIpAlert", "ipBlock", "getIpBlock", "setIpBlock", "preAsk", "getPreAsk", "setPreAsk", "proxy", "getProxy", "setProxy", "randomNoise", "getRandomNoise", "setRandomNoise", "screenSecure", "getScreenSecure", "setScreenSecure", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "", "textZoom", "getTextZoom", "()I", "setTextZoom", "(I)V", "workerPatch", "getWorkerPatch", "setWorkerPatch", "clearRules", "", "defaultMode", "group", "defaults", "Lorg/json/JSONObject;", "delete", "name", "deleteRule", "key", "get", "", "hasRules", "origin", "mode", "names", "", "profiles", "rule", "ruleList", "Lkotlin/Pair;", "rules", "save", "values", "setMode", "m", "setRule", "decision", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Store {
    private final String STARTER;
    private final SharedPreferences sp;

    public Store(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.sp = ctx.getSharedPreferences("ghost", 0);
        this.STARTER = "Apple iPhone 18 Pro Max";
        if (!this.sp.contains("profiles")) {
            JSONObject o = new JSONObject();
            o.put(Profile.DEFAULT_PROFILE_NAME, defaults());
            this.sp.edit().putString("profiles", o.toString()).putString("active", Profile.DEFAULT_PROFILE_NAME).apply();
        }
        if (!this.sp.getBoolean("seeded_v2", false)) {
            JSONObject all = profiles();
            for (Map.Entry<String, Map<String, String>> entry : Presets.INSTANCE.getPhones().entrySet()) {
                String name = entry.getKey();
                Map ov = entry.getValue();
                JSONObject j = defaults();
                for (Map.Entry<String, String> entry2 : ov.entrySet()) {
                    String k = entry2.getKey();
                    String v = entry2.getValue();
                    j.put(k, v);
                }
                all.put(name, j);
            }
            this.sp.edit().putString("profiles", all.toString()).putBoolean("seeded_v2", true).apply();
        }
        if (!this.sp.getBoolean("seeded_laptops_v1", false)) {
            JSONObject all2 = profiles();
            for (Map.Entry<String, Map<String, String>> entry3 : Presets.INSTANCE.getLaptops().entrySet()) {
                String name2 = entry3.getKey();
                Map ov2 = entry3.getValue();
                JSONObject j2 = defaults();
                for (Map.Entry<String, String> entry4 : ov2.entrySet()) {
                    String k2 = entry4.getKey();
                    String v2 = entry4.getValue();
                    j2.put(k2, v2);
                }
                all2.put(name2, j2);
            }
            this.sp.edit().putString("profiles", all2.toString()).putBoolean("seeded_laptops_v1", true).apply();
        }
        if (!this.sp.getBoolean("seeded_extra_v1", false)) {
            JSONObject all3 = profiles();
            for (Map.Entry<String, Map<String, String>> entry5 : Presets.INSTANCE.getExtra().entrySet()) {
                String name3 = entry5.getKey();
                Map ov3 = entry5.getValue();
                JSONObject j3 = defaults();
                for (Map.Entry<String, String> entry6 : ov3.entrySet()) {
                    String k3 = entry6.getKey();
                    String v3 = entry6.getValue();
                    j3.put(k3, v3);
                }
                all3.put(name3, j3);
            }
            this.sp.edit().putString("profiles", all3.toString()).putBoolean("seeded_extra_v1", true).apply();
        }
        if (this.sp.getBoolean("seeded_defaults_v6", false)) {
            return;
        }
        SharedPreferences.Editor e = this.sp.edit();
        e.putBoolean("ip_block", true);
        e.putBoolean("random_noise", true);
        for (String g : Fields.INSTANCE.getGroupTitles().keySet()) {
            Intrinsics.checkNotNull(g);
            e.putString("mode_" + g, defaultMode(g));
        }
        JSONObject all4 = profiles();
        Iterator<String> keys = all4.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        List<String> names = SequencesKt.toList(SequencesKt.asSequence(keys));
        for (String n : names) {
            JSONObject p = all4.optJSONObject(n);
            if (p != null && Intrinsics.areEqual(p.optString("tz", ""), "Asia/Dhaka")) {
                p.put("tz", "Asia/Singapore");
                p.put("tzOffset", "-480");
                p.put("lang", "en-SG");
                p.put("langs", "en-SG,en");
                p.put("lat", "1.3521");
                p.put("lon", "103.8198");
                all4.put(n, p);
            }
        }
        e.putString("profiles", all4.toString());
        if (names.contains(this.STARTER)) {
            e.putString("active", this.STARTER);
        }
        e.putBoolean("seeded_defaults_v6", true);
        e.apply();
    }

    private final JSONObject defaults() {
        JSONObject j = new JSONObject();
        for (Field f : Fields.INSTANCE.getAll()) {
            j.put(f.getKey(), f.getDef());
        }
        return j;
    }

    private final JSONObject profiles() {
        String string = this.sp.getString("profiles", "{}");
        return new JSONObject(string != null ? string : "{}");
    }

    public final List<String> names() {
        Iterator<String> keys = profiles().keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        return SequencesKt.toList(SequencesKt.asSequence(keys));
    }

    public final String getActive() {
        String string = this.sp.getString("active", Profile.DEFAULT_PROFILE_NAME);
        return string == null ? Profile.DEFAULT_PROFILE_NAME : string;
    }

    public final void setActive(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.sp.edit().putString("active", v).apply();
    }

    public static /* synthetic */ Map get$default(Store store, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = store.getActive();
        }
        return store.get(str);
    }

    public final Map<String, String> get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        JSONObject p = profiles().optJSONObject(name);
        if (p == null) {
            p = defaults();
        }
        LinkedHashMap out = new LinkedHashMap();
        for (Field f : Fields.INSTANCE.getAll()) {
            String key = f.getKey();
            String optString = p.optString(f.getKey(), f.getDef());
            Intrinsics.checkNotNullExpressionValue(optString, "optString(...)");
            out.put(key, optString);
        }
        return out;
    }

    public final void save(String name, Map<String, String> values) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        JSONObject all = profiles();
        JSONObject j = new JSONObject();
        for (Map.Entry<String, String> entry : values.entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            j.put(k, v);
        }
        all.put(name, j);
        this.sp.edit().putString("profiles", all.toString()).apply();
    }

    public final void delete(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List list = names();
        if (list.size() <= 1) {
            return;
        }
        JSONObject all = profiles();
        all.remove(name);
        this.sp.edit().putString("profiles", all.toString()).apply();
        if (Intrinsics.areEqual(getActive(), name)) {
            setActive((String) CollectionsKt.first((List) names()));
        }
    }

    public final boolean getWorkerPatch() {
        return this.sp.getBoolean("worker_patch", true);
    }

    public final void setWorkerPatch(boolean v) {
        this.sp.edit().putBoolean("worker_patch", v).apply();
    }

    public final boolean getIpAlert() {
        return this.sp.getBoolean("ip_alert", true);
    }

    public final void setIpAlert(boolean v) {
        this.sp.edit().putBoolean("ip_alert", v).apply();
    }

    public final boolean getAdBlock() {
        return this.sp.getBoolean("ad_block", true);
    }

    public final void setAdBlock(boolean v) {
        this.sp.edit().putBoolean("ad_block", v).apply();
    }

    public final boolean getIpBlock() {
        return this.sp.getBoolean("ip_block", true);
    }

    public final void setIpBlock(boolean v) {
        this.sp.edit().putBoolean("ip_block", v).apply();
    }

    public final boolean getScreenSecure() {
        return this.sp.getBoolean("screen_secure", false);
    }

    public final void setScreenSecure(boolean v) {
        this.sp.edit().putBoolean("screen_secure", v).apply();
    }

    public final boolean getAppLock() {
        return this.sp.getBoolean("app_lock", false);
    }

    public final void setAppLock(boolean v) {
        this.sp.edit().putBoolean("app_lock", v).apply();
    }

    public final boolean getClearOnExit() {
        return this.sp.getBoolean("clear_exit", false);
    }

    public final void setClearOnExit(boolean v) {
        this.sp.edit().putBoolean("clear_exit", v).apply();
    }

    public final boolean getBlockImages() {
        return this.sp.getBoolean("block_images", false);
    }

    public final void setBlockImages(boolean v) {
        this.sp.edit().putBoolean("block_images", v).apply();
    }

    public final boolean getRandomNoise() {
        return this.sp.getBoolean("random_noise", true);
    }

    public final void setRandomNoise(boolean v) {
        this.sp.edit().putBoolean("random_noise", v).apply();
    }

    public final int getTextZoom() {
        return this.sp.getInt("text_zoom", 100);
    }

    public final void setTextZoom(int v) {
        this.sp.edit().putInt("text_zoom", v).apply();
    }

    public final String getProxy() {
        String string = this.sp.getString("proxy", "");
        return string == null ? "" : string;
    }

    public final void setProxy(String v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.sp.edit().putString("proxy", v).apply();
    }

    public final boolean getPreAsk() {
        return this.sp.getBoolean("pre_ask", false);
    }

    public final void setPreAsk(boolean v) {
        this.sp.edit().putBoolean("pre_ask", v).apply();
    }

    public final String defaultMode(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        return Intrinsics.areEqual(group, "media") ? "ask" : Fields.INSTANCE.forGroup(group).isEmpty() ? "block" : "fake";
    }

    public final String mode(String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        String string = this.sp.getString("mode_" + group, defaultMode(group));
        return string == null ? defaultMode(group) : string;
    }

    public final void setMode(String group, String m) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(m, "m");
        this.sp.edit().putString("mode_" + group, m).apply();
    }

    private final JSONObject rules() {
        String string = this.sp.getString("rules", "{}");
        return new JSONObject(string != null ? string : "{}");
    }

    public final String rule(String origin, String group) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(group, "group");
        String v = rules().optString(origin + "|" + group, "");
        Intrinsics.checkNotNull(v);
        if (v.length() == 0) {
            return null;
        }
        return v;
    }

    public final void setRule(String origin, String group, String decision) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(decision, "decision");
        JSONObject r = rules();
        r.put(origin + "|" + group, decision);
        this.sp.edit().putString("rules", r.toString()).apply();
    }

    public final void deleteRule(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject r = rules();
        r.remove(key);
        this.sp.edit().putString("rules", r.toString()).apply();
    }

    public final void clearRules() {
        this.sp.edit().putString("rules", "{}").apply();
    }

    public final boolean hasRules(String origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Iterator<String> keys = rules().keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        Sequence $this$any$iv = SequencesKt.asSequence(keys);
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            Intrinsics.checkNotNull(it);
            if (StringsKt.startsWith$default(it, origin + "|", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final List<Pair<String, String>> ruleList() {
        final JSONObject r = rules();
        Iterator<String> keys = r.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.asSequence(keys), new Function1<String, Pair<? extends String, ? extends String>>() { // from class: com.ghost.browser.Store$ruleList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Pair<String, String> invoke(String it) {
                return TuplesKt.to(it, r.optString(it));
            }
        }));
    }
}
