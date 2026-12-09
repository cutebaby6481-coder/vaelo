package com.ghost.browser;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Ios.kt */
/* loaded from: classes3.dex */
public final class AlertBtn {
    public static final int BOLD = 1;
    public static final int DESTRUCTIVE = 2;
    public static final int NORMAL = 0;
    private final Function0<Unit> action;
    private final int kind;
    private final String label;

    public AlertBtn(String label, int kind, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(action, "action");
        this.label = label;
        this.kind = kind;
        this.action = action;
    }

    public final Function0<Unit> getAction() {
        return this.action;
    }

    public final int getKind() {
        return this.kind;
    }

    public final String getLabel() {
        return this.label;
    }
}
