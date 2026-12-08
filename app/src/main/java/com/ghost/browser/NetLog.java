package com.ghost.browser;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevTools.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\u0006\u0010\f\u001a\u00020\bR\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/ghost/browser/NetLog;", "", "()V", "items", "Ljava/util/ArrayList;", "Lcom/ghost/browser/NetEntry;", "Lkotlin/collections/ArrayList;", "add", "", "e", "all", "", "clear", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
