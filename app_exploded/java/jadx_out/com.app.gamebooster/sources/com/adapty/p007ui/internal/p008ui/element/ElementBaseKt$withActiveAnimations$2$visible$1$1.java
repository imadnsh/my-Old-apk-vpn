package com.adapty.p007ui.internal.p008ui.element;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.EI0;
import p000.InterfaceC10548d02;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ElementBaseKt$withActiveAnimations$2$visible$1$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ InterfaceC10548d02 $alpha;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ElementBaseKt$withActiveAnimations$2$visible$1$1(InterfaceC10548d02 interfaceC10548d02) {
        super(0);
        this.$alpha = interfaceC10548d02;
    }

    @Override // p000.InterfaceC13254te0
    public final Boolean invoke() {
        return Boolean.valueOf(((Number) this.$alpha.getValue()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
