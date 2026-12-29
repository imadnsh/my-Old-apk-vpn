package com.adapty.p007ui.internal.p008ui;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.BI1;
import p000.EI0;
import p000.InterfaceC13592vi0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"Lvi0;", "LTi2;", "invoke", "(Lvi0;)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ModifierKt$borderWithCrossFade$1 extends EI0 implements Function1 {
    final /* synthetic */ CrossFadeGradientBrush $brush;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifierKt$borderWithCrossFade$1(CrossFadeGradientBrush crossFadeGradientBrush) {
        super(1);
        this.$brush = crossFadeGradientBrush;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC13592vi0) obj);
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC13592vi0 interfaceC13592vi0) {
        AbstractC10379bz0.m10865q(interfaceC13592vi0, "$this$graphicsLayer");
        ((BI1) interfaceC13592vi0).m497c(1.0f - this.$brush.getProgress());
    }
}
