package com.ghost.browser;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* compiled from: Blocker.kt */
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
