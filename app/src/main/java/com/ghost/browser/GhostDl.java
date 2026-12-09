package com.ghost.browser;

import android.util.Base64;
import android.webkit.JavascriptInterface;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Downloads.kt */
/* loaded from: classes3.dex */
public final class GhostDl {
    private final MainActivity act;
    private final ConcurrentHashMap<String, Boolean> pending;

    public GhostDl(MainActivity act) {
        Intrinsics.checkNotNullParameter(act, "act");
        this.act = act;
        this.pending = new ConcurrentHashMap<>();
    }

    public final String expect() {
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        this.pending.put(id, true);
        return id;
    }

    @JavascriptInterface
    public final void save(String id, String name, String mime, String b64) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mime, "mime");
        Intrinsics.checkNotNullParameter(b64, "b64");
        if (this.pending.remove(id) == null) {
            return;
        }
        try {
            byte[] data = Base64.decode(b64, 0);
            Downloads downloads = Downloads.INSTANCE;
            MainActivity mainActivity = this.act;
            Intrinsics.checkNotNull(data);
            String where = downloads.saveBytes(mainActivity, name, mime, data);
            this.act.toast(where != null ? "Downloaded: " + where : "Could not save the file");
        } catch (Exception e) {
            this.act.toast("Download failed: could not read data");
        }
    }

    @JavascriptInterface
    public final void fail(String id, String msg) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.pending.remove(id) == null) {
            return;
        }
        this.act.toast("Download failed: " + msg);
    }
}
