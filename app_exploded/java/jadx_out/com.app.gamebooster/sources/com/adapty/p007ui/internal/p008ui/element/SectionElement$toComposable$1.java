package com.adapty.p007ui.internal.p008ui.element;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.C0039Ab;
import p000.C1081QC;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SectionElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ SectionElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SectionElement$toComposable$1(InterfaceC11202h11 interfaceC11202h11, SectionElement sectionElement, Function1 function1) {
        super(2);
        this.$modifier = interfaceC11202h11;
        this.this$0 = sectionElement;
        this.$dispatch = function1;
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
        InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
        SectionElement sectionElement = this.this$0;
        Function1 function1 = this.$dispatch;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, interfaceC11202h11);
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
        sectionElement.renderSection(FB1.m2147S(interfaceC1537XB, -82882751, new SectionElement$toComposable$1$1$1(sectionElement, function1)), interfaceC1537XB, 6);
        c6548fC2.m29367p(true);
    }
}
