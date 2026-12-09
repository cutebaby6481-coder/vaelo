package com.ghost.browser;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevTools.kt */
/* loaded from: classes3.dex */
public final class ConsoleLog {
    public static final ConsoleLog INSTANCE = new ConsoleLog();
    private static final ArrayList<ConLine> items = new ArrayList<>();

    private ConsoleLog() {
    }

    public final synchronized void add(String level, String text) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(text, "text");
        items.add(0, new ConLine(level, text));
        if (items.size() > 300) {
            items.remove(items.size() - 1);
        }
    }

    public final synchronized List<ConLine> all() {
        return new ArrayList(items);
    }

    public final synchronized void clear() {
        items.clear();
    }
}
