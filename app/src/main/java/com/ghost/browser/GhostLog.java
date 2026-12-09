package com.ghost.browser;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GhostBridge.kt */
/* loaded from: classes3.dex */
public final class GhostLog {
    public static final GhostLog INSTANCE = new GhostLog();
    private static final ArrayList<String> items = new ArrayList<>();

    private GhostLog() {
    }

    public final synchronized void add(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        items.add(0, line);
        if (items.size() > 300) {
            items.remove(items.size() - 1);
        }
    }

    public final synchronized List<String> all() {
        return new ArrayList(items);
    }

    public final synchronized void clear() {
        items.clear();
    }
}
