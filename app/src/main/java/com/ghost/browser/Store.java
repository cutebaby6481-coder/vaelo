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
/* loaded from: classes3.dex */
public final class Store {
    final String STARTER;
    final SharedPreferences sp;

    public Store(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.sp = ctx.getSharedPreferences("ghost", 0);
        this.STARTER = "Apple iPhone 18 Pro Max";
        if (!this.sp.contains("profiles")) {
            JSONObject o = new JSONObject();
            KX.put(o, "Default", defaults());
            this.sp.edit().putString("profiles", o.toString()).putString("active", "Default").apply();
        }
        if (!this.sp.getBoolean("seeded_v2", false)) {
            JSONObject all = profiles();
            for (Map.Entry<String, Map<String, String>> entry : Presets.INSTANCE.getPhones().entrySet()) {
                String name = entry.getKey();
                Map<String, String> ov = entry.getValue();
                JSONObject j = defaults();
                for (Map.Entry<String, String> entry2 : ov.entrySet()) {
                    String k = entry2.getKey();
                    String v = entry2.getValue();
                    KX.put(j, k, v);
                }
                KX.put(all, name, j);
            }
            this.sp.edit().putString("profiles", all.toString()).putBoolean("seeded_v2", true).apply();
        }
        if (!this.sp.getBoolean("seeded_laptops_v1", false)) {
            JSONObject all2 = profiles();
            for (Map.Entry<String, Map<String, String>> entry3 : Presets.INSTANCE.getLaptops().entrySet()) {
                String name2 = entry3.getKey();
                Map<String, String> ov2 = entry3.getValue();
                JSONObject j2 = defaults();
                for (Map.Entry<String, String> entry4 : ov2.entrySet()) {
                    String k2 = entry4.getKey();
                    String v2 = entry4.getValue();
                    KX.put(j2, k2, v2);
                }
                KX.put(all2, name2, j2);
            }
            this.sp.edit().putString("profiles", all2.toString()).putBoolean("seeded_laptops_v1", true).apply();
        }
        if (!this.sp.getBoolean("seeded_extra_v1", false)) {
            JSONObject all3 = profiles();
            for (Map.Entry<String, Map<String, String>> entry5 : Presets.INSTANCE.getExtra().entrySet()) {
                String name3 = entry5.getKey();
                Map<String, String> ov3 = entry5.getValue();
                JSONObject j3 = defaults();
                for (Map.Entry<String, String> entry6 : ov3.entrySet()) {
                    String k3 = entry6.getKey();
                    String v3 = entry6.getValue();
                    KX.put(j3, k3, v3);
                }
                KX.put(all3, name3, j3);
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
                KX.put(p, "tz", "Asia/Singapore");
                KX.put(p, "tzOffset", "-480");
                KX.put(p, "lang", "en-SG");
                KX.put(p, "langs", "en-SG,en");
                KX.put(p, "lat", "1.3521");
                KX.put(p, "lon", "103.8198");
                KX.put(all4, n, p);
            }
        }
        e.putString("profiles", all4.toString());
        if (names.contains(this.STARTER)) {
            e.putString("active", this.STARTER);
        }
        e.putBoolean("seeded_defaults_v6", true);
        e.apply();
    }

    final JSONObject defaults() {
        JSONObject j = new JSONObject();
        for (Field f : Fields.INSTANCE.getAll()) {
            KX.put(j, f.getKey(), f.getDef());
        }
        return j;
    }

    final JSONObject profiles() {
        String string = this.sp.getString("profiles", "{}");
        return KX.json(string != null ? string : "{}");
    }

    public final List<String> names() {
        Iterator<String> keys = profiles().keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        return SequencesKt.toList(SequencesKt.asSequence(keys));
    }

    public final String getActive() {
        String string = this.sp.getString("active", "Default");
        return string == null ? "Default" : string;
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
            KX.put(j, k, v);
        }
        KX.put(all, name, j);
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

    public final boolean getKbOn() {
        return this.sp.getBoolean("kb_on", true);
    }

    public final void setKbOn(boolean v) {
        this.sp.edit().putBoolean("kb_on", v).apply();
    }

    public final boolean getKbSound() {
        return this.sp.getBoolean("kb_sound", true);
    }

    public final void setKbSound(boolean v) {
        this.sp.edit().putBoolean("kb_sound", v).apply();
    }

    public final boolean getKbVib() {
        return this.sp.getBoolean("kb_vib", true);
    }

    public final void setKbVib(boolean v) {
        this.sp.edit().putBoolean("kb_vib", v).apply();
    }

    public final String getKbLang() {
        String v = this.sp.getString("kb_lang", "en");
        return v == null ? "en" : v;
    }

    public final void setKbLang(String v) {
        this.sp.edit().putString("kb_lang", v).apply();
    }

    public final boolean getAskedAllFiles() {
        return this.sp.getBoolean("asked_all_files", false);
    }

    public final void setAskedAllFiles(boolean v) {
        this.sp.edit().putBoolean("asked_all_files", v).apply();
    }

    public final boolean getAskedNotif() {
        return this.sp.getBoolean("asked_notif", false);
    }

    public final void setAskedNotif(boolean v) {
        this.sp.edit().putBoolean("asked_notif", v).apply();
    }

    public final boolean getLiteMode() {
        return this.sp.getBoolean("lite_mode", false);
    }

    public final void setLiteMode(boolean v) {
        this.sp.edit().putBoolean("lite_mode", v).apply();
    }

    public final boolean getPhoneFont() {
        return this.sp.getBoolean("phone_font", false);
    }

    public final void setPhoneFont(boolean v) {
        this.sp.edit().putBoolean("phone_font", v).apply();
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

    final JSONObject rules() {
        String string = this.sp.getString("rules", "{}");
        return KX.json(string != null ? string : "{}");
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
        KX.put(r, origin + "|" + group, decision);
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
        while (keys.hasNext()) {
            String it = keys.next();
            Intrinsics.checkNotNull(it);
            if (KX.startsWith$default(it, origin + "|", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final List<Pair<String, String>> ruleList() {
        JSONObject r = rules();
        Iterator<String> keys = r.keys();
        List<Pair<String, String>> out = new java.util.ArrayList<>();
        while (keys.hasNext()) {
            String k = keys.next();
            out.add(new Pair<>(k, r.optString(k)));
        }
        return out;
    }
}
