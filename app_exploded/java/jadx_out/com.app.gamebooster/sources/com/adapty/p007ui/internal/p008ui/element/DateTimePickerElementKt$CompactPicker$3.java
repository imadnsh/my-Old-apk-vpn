package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0785Lh;
import p000.AbstractC0804Lz;
import p000.AbstractC0868Mz;
import p000.AbstractC10379bz0;
import p000.AbstractC11415iK1;
import p000.AbstractC12937rh0;
import p000.AbstractC13426uh0;
import p000.AbstractC13573vb2;
import p000.AbstractC1655Yz;
import p000.AbstractC1977bq;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C0737Kz;
import p000.C10713e11;
import p000.C1081QC;
import p000.C11578jK1;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C1734aA;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.FB1;
import p000.H02;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1340UB;
import p000.InterfaceC13899xb2;
import p000.InterfaceC1537XB;
import p000.SJ1;
import p000.TJ1;
import p000.Ti2;
import p000.U51;
import p000.U81;
import p000.V31;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DateTimePickerElementKt$CompactPicker$3 extends EI0 implements Function2 {
    final /* synthetic */ long $currentMs;
    final /* synthetic */ Function1 $onChange;
    final /* synthetic */ InterfaceC13899xb2 $state;
    final /* synthetic */ V31 $timeDialogOpen$delegate;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.DateTimePickerElementKt$CompactPicker$3$2 */
    public static final class C22772 extends EI0 implements Function2 {
        final /* synthetic */ long $currentMs;
        final /* synthetic */ Function1 $onChange;
        final /* synthetic */ InterfaceC13899xb2 $state;
        final /* synthetic */ V31 $timeDialogOpen$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22772(InterfaceC13899xb2 interfaceC13899xb2, V31 v31, Function1 function1, long j) {
            super(2);
            this.$state = interfaceC13899xb2;
            this.$timeDialogOpen$delegate = v31;
            this.$onChange = function1;
            this.$currentMs = j;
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
            long j = ((C0737Kz) ((C6548fC) interfaceC1537XB).m29357j(AbstractC0868Mz.f9806a)).f8342p;
            float f = 16;
            SJ1 m6991a = TJ1.m6991a(f);
            C10713e11 c10713e11 = C10713e11.f43760a;
            InterfaceC11202h11 m2909H = H02.m2909H(AbstractC9028Gz0.m2901z(c10713e11, j, m6991a), f);
            InterfaceC13899xb2 interfaceC13899xb2 = this.$state;
            V31 v31 = this.$timeDialogOpen$delegate;
            Function1 function1 = this.$onChange;
            long j2 = this.$currentMs;
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
            int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, m2909H);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(interfaceC1537XB, m10735d, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(interfaceC1537XB, m29361l, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
                AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab3);
            }
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(interfaceC1537XB, m34941E, c0039Ab4);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.m4472g(8), C14046yV0.f61203n, interfaceC1537XB, 6);
            int m33931y2 = AbstractC12937rh0.m33931y(interfaceC1537XB);
            InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(interfaceC1537XB, c10713e11);
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(interfaceC1537XB, m8779a, c0039Ab);
            C90.m1074Z(interfaceC1537XB, m29361l2, c0039Ab2);
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y2))) {
                AbstractC0804Lz.m4602s(m33931y2, c6548fC2, m33931y2, c0039Ab3);
            }
            C90.m1074Z(interfaceC1537XB, m34941E2, c0039Ab4);
            AbstractC13573vb2.m35158g(interfaceC13899xb2, null, null, 0, interfaceC1537XB, 8);
            U81 u81 = AbstractC0785Lh.f8812b;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e11, 1.0f);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(u81, C14046yV0.f61200k, interfaceC1537XB, 6);
            int m33931y3 = AbstractC12937rh0.m33931y(interfaceC1537XB);
            InterfaceC13119sn1 m29361l3 = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(interfaceC1537XB, m9425d);
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(interfaceC1537XB, m30281a, c0039Ab);
            C90.m1074Z(interfaceC1537XB, m29361l3, c0039Ab2);
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y3))) {
                AbstractC0804Lz.m4602s(m33931y3, c6548fC2, m33931y3, c0039Ab3);
            }
            C90.m1074Z(interfaceC1537XB, m34941E3, c0039Ab4);
            boolean m29349f = c6548fC2.m29349f(v31);
            Object m29325L = c6548fC2.m29325L();
            if (m29349f || m29325L == C1472WB.f16785a) {
                m29325L = new DateTimePickerElementKt$CompactPicker$3$2$1$1$1$1$1(v31);
                c6548fC2.m29358j0(m29325L);
            }
            ComposableSingletons$DateTimePickerElementKt composableSingletons$DateTimePickerElementKt = ComposableSingletons$DateTimePickerElementKt.INSTANCE;
            U51.m7247f((InterfaceC13254te0) m29325L, null, false, null, null, null, composableSingletons$DateTimePickerElementKt.m36558getLambda3$adapty_ui_release(), interfaceC1537XB, 805306368, 510);
            U51.m7247f(new DateTimePickerElementKt$CompactPicker$3$2$1$1$1$2(function1, j2, interfaceC13899xb2, v31), null, false, null, null, null, composableSingletons$DateTimePickerElementKt.m36559getLambda4$adapty_ui_release(), interfaceC1537XB, 805306368, 510);
            c6548fC2.m29367p(true);
            c6548fC2.m29367p(true);
            c6548fC2.m29367p(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateTimePickerElementKt$CompactPicker$3(V31 v31, InterfaceC13899xb2 interfaceC13899xb2, Function1 function1, long j) {
        super(2);
        this.$timeDialogOpen$delegate = v31;
        this.$state = interfaceC13899xb2;
        this.$onChange = function1;
        this.$currentMs = j;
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
        V31 v31 = this.$timeDialogOpen$delegate;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC2.m29349f(v31);
        Object m29325L = c6548fC2.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new DateTimePickerElementKt$CompactPicker$3$1$1(v31);
            c6548fC2.m29358j0(m29325L);
        }
        U51.m7243b((InterfaceC13254te0) m29325L, null, FB1.m2147S(c6548fC2, 1702707352, new C22772(this.$state, this.$timeDialogOpen$delegate, this.$onChange, this.$currentMs)), c6548fC2, 384, 2);
    }
}
