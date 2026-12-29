package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC0677K8;
import p000.AbstractC10379bz0;
import p000.AbstractC11527j10;
import p000.AbstractC6575fc;
import p000.C12342o10;
import p000.C6551fF;
import p000.EI0;
import p000.InterfaceC0905NY;
import p000.InterfaceC7546kc;
import p000.P30;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SectionElement$renderSection$2$1 extends EI0 implements Function1 {
    final /* synthetic */ Integer $duration;
    final /* synthetic */ InterfaceC0905NY $easing;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionElement$renderSection$2$1(Integer num, InterfaceC0905NY interfaceC0905NY) {
        super(1);
        this.$duration = num;
        this.$easing = interfaceC0905NY;
    }

    @Override // kotlin.jvm.functions.Function1
    public final C6551fF invoke(InterfaceC7546kc interfaceC7546kc) {
        AbstractC10379bz0.m10865q(interfaceC7546kc, "$this$AnimatedContent");
        C12342o10 m31408d = AbstractC11527j10.m31408d(AbstractC0677K8.m4002A0(this.$duration.intValue(), 0, this.$easing, 2), 2);
        P30 m31409e = AbstractC11527j10.m31409e(AbstractC0677K8.m4002A0(this.$duration.intValue(), 0, this.$easing, 2), 2);
        int i = AbstractC6575fc.f45070b;
        return new C6551fF(m31408d, m31409e);
    }
}
