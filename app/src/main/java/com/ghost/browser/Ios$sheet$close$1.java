package com.ghost.browser;

import android.app.Dialog;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: Ios.kt */
/* loaded from: classes3.dex */
final class Ios$sheet$close$1 extends Lambda<Unit> implements Function0<Unit> {
    final /* synthetic */ Ref.BooleanRef $closing;
    final /* synthetic */ Dialog $d;
    final /* synthetic */ LinearLayout $panel;
    final /* synthetic */ int $sheetH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Ios$sheet$close$1(Ref.BooleanRef booleanRef, LinearLayout linearLayout, int i, Dialog dialog) {
        super(0);
        this.$closing = booleanRef;
        this.$panel = linearLayout;
        this.$sheetH = i;
        this.$d = dialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        if (!this.$closing.element) {
            this.$closing.element = true;
            ViewPropertyAnimator duration = this.$panel.animate().translationY(this.$sheetH).setDuration(200L);
            final Dialog dialog = this.$d;
            duration.withEndAction(new Runnable() { // from class: com.ghost.browser.Ios$sheet$close$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Ios$sheet$close$1.invoke$lambda$0(dialog);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(Dialog d) {
        Intrinsics.checkNotNullParameter(d, "$d");
        try {
            d.dismiss();
        } catch (Exception e) {
        }
    }
}
