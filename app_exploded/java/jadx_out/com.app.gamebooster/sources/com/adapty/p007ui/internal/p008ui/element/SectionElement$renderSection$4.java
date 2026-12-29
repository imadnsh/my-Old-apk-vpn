package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.Cg2;
import p000.EI0;
import p000.InterfaceC1537XB;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SectionElement$renderSection$4 extends EI0 implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ InterfaceC9040He0 $renderChild;
    final /* synthetic */ SectionElement $tmp2_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionElement$renderSection$4(SectionElement sectionElement, InterfaceC9040He0 interfaceC9040He0, int i) {
        super(2);
        this.$tmp2_rcvr = sectionElement;
        this.$renderChild = interfaceC9040He0;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        this.$tmp2_rcvr.renderSection(this.$renderChild, interfaceC1537XB, Cg2.m1345r0(this.$$changed | 1));
    }
}
