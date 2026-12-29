package com.adapty.p007ui.internal.p008ui.element;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC11415iK1;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.C0039Ab;
import p000.C0432GV;
import p000.C1081QC;
import p000.C11578jK1;
import p000.C12067mK1;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.EnumC9836Vy0;
import p000.FB1;
import p000.InterfaceC0573Ih;
import p000.InterfaceC11202h11;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.Ti2;
import p000.V81;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LegacyRowElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ LegacyRowElement this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegacyRowElement$toComposable$1(LegacyRowElement legacyRowElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = legacyRowElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC0573Ih interfaceC0573Ih;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        Float spacing = this.this$0.getSpacing();
        C0432GV c0432gv = spacing != null ? new C0432GV(spacing.floatValue()) : null;
        if (c0432gv != null) {
            V81 v81 = AbstractC0785Lh.f8811a;
            interfaceC0573Ih = AbstractC0785Lh.m4472g(c0432gv.f5027a);
        } else {
            interfaceC0573Ih = AbstractC0785Lh.f8811a;
        }
        InterfaceC11202h11 interfaceC11202h11 = this.$modifier;
        EnumC9836Vy0 enumC9836Vy0 = EnumC9836Vy0.f16598a;
        InterfaceC11202h11 m29874G = AbstractC11188gw2.m29874G(interfaceC11202h11);
        LegacyRowElement legacyRowElement = this.this$0;
        Function1 function1 = this.$dispatch;
        C11578jK1 m30281a = AbstractC11415iK1.m30281a(interfaceC0573Ih, C14046yV0.f61200k, interfaceC1537XB, 0);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, m29874G);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, m30281a, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        for (GridItem gridItem : legacyRowElement.getItems$adapty_ui_release()) {
            ElementBaseKt.withActiveAnimations(gridItem, function1, FB1.m2147S(interfaceC1537XB, 2078580873, new LegacyRowElement$toComposable$1$1$1$1(gridItem, C12067mK1.f52348a, function1, 6)), interfaceC1537XB, 384);
        }
        c6548fC2.m29367p(true);
    }
}
