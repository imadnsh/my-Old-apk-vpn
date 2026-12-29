package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.InterfaceC6770ic;
import p000.InterfaceC9040He0;
import p000.InterfaceC9094Ie0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SectionElement$renderSection$3 extends EI0 implements InterfaceC9094Ie0 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ InterfaceC9040He0 $renderChild;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionElement$renderSection$3(InterfaceC9040He0 interfaceC9040He0, int i) {
        super(4);
        this.$renderChild = interfaceC9040He0;
        this.$$dirty = i;
    }

    @Override // p000.InterfaceC9094Ie0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((InterfaceC6770ic) obj, ((Number) obj2).intValue(), (InterfaceC1537XB) obj3, ((Number) obj4).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC6770ic interfaceC6770ic, int i, InterfaceC1537XB interfaceC1537XB, int i2) {
        AbstractC10379bz0.m10865q(interfaceC6770ic, "$this$AnimatedContent");
        this.$renderChild.invoke(Integer.valueOf(i), interfaceC1537XB, Integer.valueOf(((i2 >> 3) & 14) | ((this.$$dirty << 3) & 112)));
    }
}
