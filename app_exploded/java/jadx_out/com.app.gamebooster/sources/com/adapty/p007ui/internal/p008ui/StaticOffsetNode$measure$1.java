package com.adapty.p007ui.internal.p008ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.AbstractC10674do1;
import p000.AbstractC10837eo1;
import p000.EI0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Ldo1;", "LTi2;", "invoke", "(Ldo1;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StaticOffsetNode$measure$1 extends EI0 implements Function1 {
    final /* synthetic */ int $offsetXPx;
    final /* synthetic */ int $offsetYPx;
    final /* synthetic */ AbstractC10837eo1 $placeable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticOffsetNode$measure$1(AbstractC10837eo1 abstractC10837eo1, int i, int i2) {
        super(1);
        this.$placeable = abstractC10837eo1;
        this.$offsetXPx = i;
        this.$offsetYPx = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((AbstractC10674do1) obj);
        return Ti2.f14964a;
    }

    public final void invoke(AbstractC10674do1 abstractC10674do1) {
        AbstractC10379bz0.m10865q(abstractC10674do1, "$this$layout");
        AbstractC10674do1.m28913q(abstractC10674do1, this.$placeable, this.$offsetXPx, this.$offsetYPx);
    }
}
