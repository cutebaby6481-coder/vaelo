package com.ghost.browser;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevTools.kt */
/* loaded from: classes3.dex */
public final class NetLog {
    public static final NetLog INSTANCE = new NetLog();
    private static final ArrayList<NetEntry> items = new ArrayList<>();

    private NetLog() {
    }

    public final synchronized void add(NetEntry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        items.add(0, e);
        if (items.size() > 500) {
            items.remove(items.size() - 1);
        }
    }

    public final synchronized List<NetEntry> all() {
        return new ArrayList(items);
    }

    public final synchronized void clear() {
        items.clear();
    }
}
