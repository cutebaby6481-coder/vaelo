package com.ghost.browser;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevTools.kt */
/* loaded from: classes3.dex */
public final class NetEntry {
    private final boolean blocked;
    private final Map<String, String> headers;
    private final boolean main;
    private final String method;
    private final String tag;
    private final long time;
    private final String url;

    public NetEntry(long time, String method, String url, boolean main, String tag, boolean blocked, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.time = time;
        this.method = method;
        this.url = url;
        this.main = main;
        this.tag = tag;
        this.blocked = blocked;
        this.headers = headers;
    }

    public final long getTime() {
        return this.time;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getMain() {
        return this.main;
    }

    public final String getTag() {
        return this.tag;
    }

    public final boolean getBlocked() {
        return this.blocked;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }
}
