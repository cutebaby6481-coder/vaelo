package com.ghost.browser;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevTools.kt */
/* loaded from: classes3.dex */
public final class ConLine {
    private final String level;
    private final String text;

    public ConLine(String level, String text) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(text, "text");
        this.level = level;
        this.text = text;
    }

    public final String getLevel() {
        return this.level;
    }

    public final String getText() {
        return this.text;
    }
}
