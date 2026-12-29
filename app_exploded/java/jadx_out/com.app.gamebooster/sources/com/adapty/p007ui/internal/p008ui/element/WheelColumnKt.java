package com.adapty.p007ui.internal.p008ui.element;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.input.pointer.PointerInputEventHandler;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AS1;
import p000.AbstractC0677K8;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC1277TC;
import p000.AbstractC13426uh0;
import p000.AbstractC14007yB2;
import p000.AbstractC14028yM0;
import p000.AbstractC1977bq;
import p000.AbstractC9028Gz0;
import p000.AbstractC9087Ib0;
import p000.C0039Ab;
import p000.C10713e11;
import p000.C1081QC;
import p000.C10987fk0;
import p000.C1276TB;
import p000.C13051sM0;
import p000.C13506v72;
import p000.C13866xM0;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C7529kM;
import p000.C8364wN;
import p000.C8604zz;
import p000.C90;
import p000.DY1;
import p000.EnumC1281TG;
import p000.GW1;
import p000.H02;
import p000.InterfaceC10083a90;
import p000.InterfaceC10548d02;
import p000.InterfaceC11202h11;
import p000.InterfaceC1218SG;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC2015cR;
import p000.InterfaceC8489yF;
import p000.InterfaceC9981Yp1;
import p000.KW1;
import p000.LW1;
import p000.ND1;
import p000.R81;
import p000.S32;
import p000.TA1;
import p000.TJ1;
import p000.Ti2;
import p000.U51;
import p000.Uv2;
import p000.V31;
import p000.Z81;

@Metadata(m32049d1 = {"\u0000`\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a½\u0001\u0010\u001e\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010\"\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b'\u0010(\"\u0014\u0010)\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006+"}, m32050d2 = {"", "", "labels", "", "selectedIndex", "Lkotlin/Function1;", "LTi2;", "onSelectedIndexChange", "Lh11;", "modifier", "", "enabled", "", "itemHeightDp", "visibleItems", "Lzz;", "textColor", "selectedTextColor", "backgroundColor", "Lv72;", "textDecoration", "indicatorColor", "LAS1;", "indicatorShape", "LIb0;", "fontFamily", "LM92;", "fontSize", "WheelColumn-VED5Zb4", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lh11;ZFIJJLzz;Lv72;JLAS1;LIb0;JLXB;III)V", "WheelColumn", "start", "stop", "fraction", "lerpFloat", "(FFF)F", "LxM0;", "listState", "La90;", "rememberPickerFlingBehavior", "(LxM0;LXB;I)La90;", "PickerMaxFlingVelocity", "F", "adapty-ui_release"}, m32051k = 2, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WheelColumnKt {
    private static final float PickerMaxFlingVelocity = 30000.0f;

    /* renamed from: WheelColumn-VED5Zb4, reason: not valid java name */
    public static final void m36603WheelColumnVED5Zb4(List<String> list, int i, Function1 function1, InterfaceC11202h11 interfaceC11202h11, boolean z, float f, int i2, long j, long j2, C8604zz c8604zz, C13506v72 c13506v72, long j3, AS1 as1, AbstractC9087Ib0 abstractC9087Ib0, long j4, InterfaceC1537XB interfaceC1537XB, int i3, int i4, int i5) {
        AS1 as12;
        int i6;
        int i7;
        InterfaceC11202h11 interfaceC11202h112;
        long j5;
        boolean z2;
        int i8;
        int i9;
        final C13866xM0 c13866xM0;
        final V31 v31;
        AbstractC10379bz0.m10865q(list, "labels");
        AbstractC10379bz0.m10865q(function1, "onSelectedIndexChange");
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1631260967);
        int i10 = i5 & 8;
        C10713e11 c10713e11 = C10713e11.f43760a;
        InterfaceC11202h11 interfaceC11202h113 = i10 != 0 ? c10713e11 : interfaceC11202h11;
        boolean z3 = (i5 & 16) != 0 ? true : z;
        float f2 = (i5 & 32) != 0 ? 40.0f : f;
        int i11 = (i5 & 64) != 0 ? 5 : i2;
        long m36602getTextColor0d7_KjU = (i5 & 128) != 0 ? WheelColumnDefaults.INSTANCE.m36602getTextColor0d7_KjU() : j;
        long m36601getSelectedTextColor0d7_KjU = (i5 & 256) != 0 ? WheelColumnDefaults.INSTANCE.m36601getSelectedTextColor0d7_KjU() : j2;
        C8604zz c8604zz2 = (i5 & 512) != 0 ? null : c8604zz;
        C13506v72 c13506v722 = (i5 & 1024) != 0 ? null : c13506v72;
        long m36600getIndicatorColor0d7_KjU = (i5 & 2048) != 0 ? WheelColumnDefaults.INSTANCE.m36600getIndicatorColor0d7_KjU() : j3;
        if ((i5 & 4096) != 0) {
            as12 = TJ1.m6991a(8.0f);
            i6 = i4 & (-897);
        } else {
            as12 = as1;
            i6 = i4;
        }
        AbstractC9087Ib0 abstractC9087Ib02 = (i5 & 8192) != 0 ? null : abstractC9087Ib0;
        if ((i5 & 16384) != 0) {
            i7 = i6;
            interfaceC11202h112 = interfaceC11202h113;
            j5 = AbstractC14007yB2.m36013Q(16.0f, 4294967296L);
        } else {
            i7 = i6;
            interfaceC11202h112 = interfaceC11202h113;
            j5 = j4;
        }
        if (list.isEmpty()) {
            ND1 m29369r = c6548fC.m29369r();
            if (m29369r == null) {
                return;
            }
            m29369r.f9985d = new WheelColumnKt$WheelColumn$1(list, i, function1, interfaceC11202h112, z3, f2, i11, m36602getTextColor0d7_KjU, m36601getSelectedTextColor0d7_KjU, c8604zz2, c13506v722, m36600getIndicatorColor0d7_KjU, as12, abstractC9087Ib02, j5, i3, i4, i5);
            return;
        }
        boolean z4 = z3;
        float f3 = f2;
        InterfaceC11202h11 interfaceC11202h114 = interfaceC11202h112;
        long j6 = j5;
        AS1 as13 = as12;
        int i12 = i11;
        long j7 = m36602getTextColor0d7_KjU;
        C8604zz c8604zz3 = c8604zz2;
        long j8 = m36600getIndicatorColor0d7_KjU;
        long j9 = m36601getSelectedTextColor0d7_KjU;
        C13506v72 c13506v723 = c13506v722;
        if (i12 % 2 == 0) {
            z2 = z4;
            i8 = i12 + 1;
            i9 = i12;
        } else {
            z2 = z4;
            i8 = i12;
            i9 = i8;
        }
        if (i8 < 1) {
            i8 = 1;
        }
        int i13 = i8 / 2;
        int m29587r = C10987fk0.m29587r(i, 0, Uv2.m7475H(list));
        C13866xM0 m36080a = AbstractC14028yM0.m36080a(m29587r, c6548fC, 2);
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = AbstractC9028Gz0.m2850H(c6548fC);
            c6548fC.m29358j0(m29325L);
        }
        final InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) m29325L;
        float f4 = i8 * f3;
        float mo1656f0 = ((InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h)).mo1656f0(f3);
        boolean m29349f = c6548fC.m29349f(m36080a) | c6548fC.m29349f(Float.valueOf(mo1656f0));
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f || m29325L2 == z81) {
            m29325L2 = AbstractC11621je0.m31691t(new WheelColumnKt$WheelColumn$centeredIndex$2$1(mo1656f0, m36080a));
            c6548fC.m29358j0(m29325L2);
        }
        final InterfaceC10548d02 interfaceC10548d02 = (InterfaceC10548d02) m29325L2;
        V31 m31653N = AbstractC11621je0.m31653N(function1, c6548fC);
        V31 m31653N2 = AbstractC11621je0.m31653N(Integer.valueOf(m29587r), c6548fC);
        V31 m31653N3 = AbstractC11621je0.m31653N(Integer.valueOf(Uv2.m7475H(list)), c6548fC);
        Object[] objArr = {interfaceC10548d02, m36080a, m31653N3, m31653N2, m31653N};
        boolean z5 = false;
        for (int i14 = 0; i14 < 5; i14++) {
            z5 |= c6548fC.m29349f(objArr[i14]);
        }
        Object m29325L3 = c6548fC.m29325L();
        if (z5 || m29325L3 == z81) {
            m29325L3 = new WheelColumnKt$WheelColumn$2$1(m36080a, interfaceC10548d02, m31653N3, m31653N2, m31653N, null);
            c13866xM0 = m36080a;
            v31 = m31653N3;
            c6548fC.m29358j0(m29325L3);
        } else {
            c13866xM0 = m36080a;
            v31 = m31653N3;
        }
        AbstractC9028Gz0.m2883h(c6548fC, c13866xM0, (Function2) m29325L3);
        Integer valueOf = Integer.valueOf(m29587r);
        boolean m29349f2 = c6548fC.m29349f(c13866xM0) | c6548fC.m29349f(interfaceC10548d02) | c6548fC.m29349f(Integer.valueOf(m29587r));
        Object m29325L4 = c6548fC.m29325L();
        if (m29349f2 || m29325L4 == z81) {
            m29325L4 = new WheelColumnKt$WheelColumn$3$1(c13866xM0, m29587r, interfaceC10548d02, null);
            c6548fC.m29358j0(m29325L4);
        }
        AbstractC9028Gz0.m2883h(c6548fC, valueOf, (Function2) m29325L4);
        InterfaceC11202h11 m6243t = R81.m6243t(AbstractC1783b.m9426e(interfaceC11202h114, f4));
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
        int hashCode = Long.hashCode(c6548fC.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m6243t);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC.m29344c0();
        if (c6548fC.f44762S) {
            c6548fC.m29359k(c1081qc);
        } else {
            c6548fC.m29364m0();
        }
        C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
        C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
        AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(AbstractC1783b.m9425d(AbstractC1783b.m9426e(TA1.f14520b.m6959e(C14046yV0.f61195f), f3), 1.0f), j8, as13), c6548fC, 0);
        boolean z6 = z2;
        AbstractC9028Gz0.m2886k(AbstractC1783b.f20567c.then(!z2 ? c10713e11 : S32.m6632a(c10713e11, c13866xM0, new PointerInputEventHandler() { // from class: com.adapty.ui.internal.ui.element.WheelColumnKt$WheelColumn$4$1
            @Override // androidx.compose.p003ui.input.pointer.PointerInputEventHandler
            public final Object invoke(InterfaceC9981Yp1 interfaceC9981Yp1, InterfaceC8489yF interfaceC8489yF) {
                Object m7255n = U51.m7255n(interfaceC9981Yp1, new WheelColumnKt$WheelColumn$4$1$invoke$2(C13866xM0.this, interfaceC1218SG, v31, interfaceC10548d02, null), interfaceC8489yF);
                return m7255n == EnumC1281TG.f14601a ? m7255n : Ti2.f14964a;
            }
        })), c13866xM0, H02.m2928b(f3 * i13, 1), null, null, rememberPickerFlingBehavior(c13866xM0, c6548fC, 0), z6, null, new WheelColumnKt$WheelColumn$4$2(list, c13866xM0, mo1656f0, i13, f3, c8604zz3, j9, j7, j6, abstractC9087Ib02, c13506v723, i7), c6548fC, (i3 << 9) & 29360128);
        c6548fC.m29367p(true);
        ND1 m29369r2 = c6548fC.m29369r();
        if (m29369r2 == null) {
            return;
        }
        m29369r2.f9985d = new WheelColumnKt$WheelColumn$5(list, i, function1, interfaceC11202h114, z6, f3, i9, j7, j9, c8604zz3, c13506v723, j8, as13, abstractC9087Ib02, j6, i3, i4, i5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int WheelColumn_VED5Zb4$lambda$3(InterfaceC10548d02 interfaceC10548d02) {
        return ((Number) interfaceC10548d02.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float lerpFloat(float f, float f2, float f3) {
        return AbstractC0804Lz.m4586c(f2, f, f3, f);
    }

    private static final InterfaceC10083a90 rememberPickerFlingBehavior(C13866xM0 c13866xM0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29338Z(1205594012);
        C8364wN c8364wN = C8364wN.f59689l;
        boolean z = (((i & 14) ^ 6) > 4 && c6548fC.m29349f(c13866xM0)) || (i & 6) == 4;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (z || m29325L == z81) {
            m29325L = new C13051sM0(c13866xM0, c8364wN);
            c6548fC.m29358j0(m29325L);
        }
        LW1 lw1 = (LW1) m29325L;
        float f = KW1.f8015a;
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
        C7529kM m1525a = DY1.m1525a(c6548fC);
        boolean m29349f = c6548fC.m29349f(interfaceC2015cR) | c6548fC.m29349f(lw1) | c6548fC.m29349f(m1525a);
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f || m29325L2 == z81) {
            m29325L2 = new GW1(lw1, m1525a, AbstractC0677K8.m4049x0(400.0f, 5, null));
            c6548fC.m29358j0(m29325L2);
        }
        GW1 gw1 = (GW1) m29325L2;
        boolean m29349f2 = c6548fC.m29349f(gw1);
        Object m29325L3 = c6548fC.m29325L();
        if (m29349f2 || m29325L3 == z81) {
            m29325L3 = new WheelColumnKt$rememberPickerFlingBehavior$1$1(gw1);
            c6548fC.m29358j0(m29325L3);
        }
        WheelColumnKt$rememberPickerFlingBehavior$1$1 wheelColumnKt$rememberPickerFlingBehavior$1$1 = (WheelColumnKt$rememberPickerFlingBehavior$1$1) m29325L3;
        c6548fC.m29367p(false);
        return wheelColumnKt$rememberPickerFlingBehavior$1$1;
    }
}
