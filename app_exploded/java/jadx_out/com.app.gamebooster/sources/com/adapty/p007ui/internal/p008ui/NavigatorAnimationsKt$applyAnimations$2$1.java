package com.adapty.p007ui.internal.p008ui;

import com.adapty.p007ui.internal.p008ui.attributes.DpOffset;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C14125yx0;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC2015cR;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NavigatorAnimationsKt$applyAnimations$2$1 extends EI0 implements Function1 {
    final /* synthetic */ InterfaceC10548d02 $offset;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigatorAnimationsKt$applyAnimations$2$1(InterfaceC10548d02 interfaceC10548d02) {
        super(1);
        this.$offset = interfaceC10548d02;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Object invoke(Object obj) {
        return new C14125yx0(m36518invokeBjo55l4((InterfaceC2015cR) obj));
    }

    /* renamed from: invoke-Bjo55l4, reason: not valid java name */
    public final long m36518invokeBjo55l4(InterfaceC2015cR interfaceC2015cR) {
        AbstractC10379bz0.m10865q(interfaceC2015cR, "$this$offset");
        return (interfaceC2015cR.mo1649G(((DpOffset) this.$offset.getValue()).getX()) << 32) | (interfaceC2015cR.mo1649G(((DpOffset) this.$offset.getValue()).getY()) & 4294967295L);
    }
}
