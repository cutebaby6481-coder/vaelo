package com.ghost.browser;

import android.util.Base64;
import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Downloads.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0007J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/ghost/browser/GhostDl;", "", "act", "Lcom/ghost/browser/MainActivity;", "(Lcom/ghost/browser/MainActivity;)V", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "expect", "fail", "", "id", NotificationCompat.CATEGORY_MESSAGE, "save", "name", "mime", "b64", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
