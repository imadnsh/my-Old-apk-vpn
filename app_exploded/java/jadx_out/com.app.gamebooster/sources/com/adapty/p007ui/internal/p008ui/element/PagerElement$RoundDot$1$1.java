package com.adapty.p007ui.internal.p008ui.element;

import com.adapty.p007ui.internal.p008ui.attributes.ComposeFill;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C12417oV1;
import p000.C8604zz;
import p000.EI0;
import p000.G70;
import p000.InterfaceC0562IW;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PagerElement$RoundDot$1$1 extends EI0 implements Function1 {
    final /* synthetic */ ComposeFill $fill;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerElement$RoundDot$1$1(ComposeFill composeFill) {
        super(1);
        this.$fill = composeFill;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((InterfaceC0562IW) obj);
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC0562IW interfaceC0562IW) {
        AbstractC10379bz0.m10865q(interfaceC0562IW, "$this$Canvas");
        ComposeFill composeFill = this.$fill;
        if (composeFill instanceof ComposeFill.Color) {
            InterfaceC0562IW.m3584g(interfaceC0562IW, ((ComposeFill.Color) composeFill).getColor(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, 0, 126);
        } else if (composeFill instanceof ComposeFill.Gradient) {
            interfaceC0562IW.mo3587H(((ComposeFill.Gradient) composeFill).getShader(), C12417oV1.m33004c(interfaceC0562IW.mo3592b()) / 2.0f, interfaceC0562IW.mo3595k0(), G70.f4784a);
        } else {
            InterfaceC0562IW.m3584g(interfaceC0562IW, C8604zz.f62154g, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, 0, 126);
        }
    }
}
