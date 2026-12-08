package com.ghost.browser;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* compiled from: Blocker.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/ghost/browser/Stats;", "", "()V", "ads", "Ljava/util/concurrent/atomic/AtomicInteger;", "getAds", "()Ljava/util/concurrent/atomic/AtomicInteger;", "ip", "getIp", "req", "getReq", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Stats {
    public static final Stats INSTANCE = new Stats();
    private static final AtomicInteger req = new AtomicInteger(0);
    private static final AtomicInteger ads = new AtomicInteger(0);
    private static final AtomicInteger ip = new AtomicInteger(0);

    private Stats() {
    }

    public final AtomicInteger getReq() {
        return req;
    }

    public final AtomicInteger getAds() {
        return ads;
    }

    public final AtomicInteger getIp() {
        return ip;
    }
}
