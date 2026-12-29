package com.adapty.p007ui.internal.p008ui;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.adapty.p007ui.internal.p008ui.element.ElementBaseKt;
import com.adapty.p007ui.internal.p008ui.element.UIElement;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C6548fC;
import p000.C7560kq;
import p000.C90;
import p000.EI0;
import p000.HN1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7495jq;
import p000.TA1;
import p000.Ti2;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1 extends EI0 implements Function2 {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ UIElement $footer;
    final /* synthetic */ HN1 $footerScrollState;
    final /* synthetic */ InterfaceC11202h11 $footerSizeProbe;
    final /* synthetic */ InterfaceC7495jq $this_BoxWithConstraints;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenLayoutsKt$renderHeroLayoutScreen$3$3$1(InterfaceC7495jq interfaceC7495jq, HN1 hn1, UIElement uIElement, Function1 function1, InterfaceC11202h11 interfaceC11202h11, int i) {
        super(2);
        this.$this_BoxWithConstraints = interfaceC7495jq;
        this.$footerScrollState = hn1;
        this.$footer = uIElement;
        this.$dispatch = function1;
        this.$footerSizeProbe = interfaceC11202h11;
        this.$$dirty = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        C0250Dn c0250Dn = C14046yV0.f61192c;
        InterfaceC7495jq interfaceC7495jq = this.$this_BoxWithConstraints;
        C0250Dn c0250Dn2 = C14046yV0.f61198i;
        ((C7560kq) interfaceC7495jq).getClass();
        InterfaceC11202h11 m34957V = AbstractC13426uh0.m34957V(AbstractC1783b.m9424c(TA1.f14520b.m6959e(c0250Dn2), 1.0f), this.$footerScrollState, 14);
        UIElement uIElement = this.$footer;
        Function1 function1 = this.$dispatch;
        InterfaceC11202h11 interfaceC11202h11 = this.$footerSizeProbe;
        int i2 = this.$$dirty;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, m34957V);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, m10735d, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        ElementBaseKt.render(uIElement, function1, ModifierKt.fillWithBaseParams(interfaceC11202h11, uIElement, interfaceC1537XB, 0), interfaceC1537XB, i2 & 112);
        c6548fC2.m29367p(true);
    }
}
