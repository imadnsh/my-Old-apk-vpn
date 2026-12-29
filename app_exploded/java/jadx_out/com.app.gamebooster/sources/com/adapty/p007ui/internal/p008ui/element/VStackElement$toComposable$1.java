package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC1655Yz;
import p000.C0039Ab;
import p000.C10713e11;
import p000.C1081QC;
import p000.C1276TB;
import p000.C1734aA;
import p000.C6415dA;
import p000.C6548fC;
import p000.C7560kq;
import p000.C7945qE;
import p000.C90;
import p000.EI0;
import p000.InterfaceC0719Kh;
import p000.InterfaceC11202h11;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7495jq;
import p000.InterfaceC7587l7;
import p000.InterfaceC9040He0;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class VStackElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ VStackElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.VStackElement$toComposable$1$1 */
    public static final class C23071 extends EI0 implements InterfaceC9040He0 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ InterfaceC7587l7 $horizontalAlignment;
        final /* synthetic */ InterfaceC0719Kh $verticalArrangement;
        final /* synthetic */ VStackElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23071(InterfaceC0719Kh interfaceC0719Kh, InterfaceC7587l7 interfaceC7587l7, VStackElement vStackElement, Function1 function1) {
            super(3);
            this.$verticalArrangement = interfaceC0719Kh;
            this.$horizontalAlignment = interfaceC7587l7;
            this.this$0 = vStackElement;
            this.$dispatch = function1;
        }

        @Override // p000.InterfaceC9040He0
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((InterfaceC7495jq) obj, (InterfaceC1537XB) obj2, ((Number) obj3).intValue());
            return Ti2.f14964a;
        }

        public final void invoke(InterfaceC7495jq interfaceC7495jq, InterfaceC1537XB interfaceC1537XB, int i) {
            AbstractC10379bz0.m10865q(interfaceC7495jq, "$this$BoxWithConstraints");
            if ((i & 14) == 0) {
                i |= ((C6548fC) interfaceC1537XB).m29349f(interfaceC7495jq) ? 4 : 2;
            }
            if ((i & 91) == 18) {
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29314A()) {
                    c6548fC.m29330R();
                    return;
                }
            }
            boolean z = C7945qE.m33512g(((C7560kq) interfaceC7495jq).f51178b) != Integer.MAX_VALUE;
            InterfaceC0719Kh interfaceC0719Kh = this.$verticalArrangement;
            InterfaceC7587l7 interfaceC7587l7 = this.$horizontalAlignment;
            VStackElement vStackElement = this.this$0;
            Function1 function1 = this.$dispatch;
            C1734aA m8779a = AbstractC1655Yz.m8779a(interfaceC0719Kh, interfaceC7587l7, interfaceC1537XB, 0);
            int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, C10713e11.f43760a);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(interfaceC1537XB, m8779a, C1276TB.f14537f);
            C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
                AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
            }
            C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
            vStackElement.renderContent(C6415dA.f43183a, function1, z, interfaceC1537XB, 6);
            c6548fC2.m29367p(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VStackElement$toComposable$1(VStackElement vStackElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = vStackElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(p000.InterfaceC1537XB r18, int r19) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.p008ui.element.VStackElement$toComposable$1.invoke(XB, int):void");
    }
}
