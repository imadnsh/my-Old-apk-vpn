package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: NL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0892NL {

    /* renamed from: a */
    public static final float f10069a = 48;

    /* renamed from: b */
    public static final float f10070b = 56;

    /* renamed from: c */
    public static final float f10071c;

    /* renamed from: d */
    public static final C13273tk1 f10072d;

    /* renamed from: e */
    public static final C13273tk1 f10073e;

    /* renamed from: f */
    public static final C13273tk1 f10074f;

    /* renamed from: g */
    public static final float f10075g;

    static {
        float f = 12;
        f10071c = f;
        f10072d = H02.m2932d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f, 3);
        float f2 = 24;
        float f3 = 16;
        f10073e = H02.m2932d(f2, f3, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8);
        f10074f = H02.m2932d(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f, 2);
        f10075g = f3;
    }

    /* renamed from: a */
    public static final void m4932a(InterfaceC11202h11 interfaceC11202h11, Function2 function2, Function2 function22, Function2 function23, C1285TK c1285tk, F92 f92, float f, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        Function2 function24;
        Function2 function25;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(1507356255);
        if ((i & 6) == 0) {
            i2 = (c6548fC2.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC2.m29353h(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function24 = function22;
            i2 |= c6548fC2.m29353h(function24) ? 256 : 128;
        } else {
            function24 = function22;
        }
        if ((i & 3072) == 0) {
            function25 = function23;
            i2 |= c6548fC2.m29353h(function25) ? 2048 : 1024;
        } else {
            function25 = function23;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC2.m29349f(c1285tk) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC2.m29349f(f92) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC2.m29343c(f) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c6548fC2.m29353h(c8352wB) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if ((i3 & 4793491) == 4793490 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            c6548fC = c6548fC2;
        } else {
            InterfaceC11202h11 m2901z = AbstractC9028Gz0.m2901z(NP1.m4973c(AbstractC1783b.m9436o(interfaceC11202h11, AbstractC0957OL.f10826b, 14), false, C6734i3.f46799M), c1285tk.f14628a, AbstractC6490eM.f44028d);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61203n, c6548fC2, 0);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m2901z);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m8779a, C1276TB.f14537f);
            C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
            m4934c(function2, c1285tk.f14629b, c1285tk.f14630c, f, FB1.m2174x0(-229007058, new C8559zH(function24, function25, function2, c1285tk, f92), c6548fC2), c6548fC2, (i3 & 112) | 196614 | (57344 & (i3 >> 6)));
            c6548fC = c6548fC2;
            c8352wB.invoke(c6548fC, Integer.valueOf(14 & (i3 >> 21)));
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C2009cL(interfaceC11202h11, function2, function22, function23, c1285tk, f92, f, c8352wB, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x003e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4933b(p000.InterfaceC1023PL r19, p000.InterfaceC11202h11 r20, p000.C1946bL r21, kotlin.jvm.functions.Function2 r22, kotlin.jvm.functions.Function2 r23, boolean r24, p000.C1285TK r25, p000.InterfaceC1537XB r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0892NL.m4933b(PL, h11, bL, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, TK, XB, int, int):void");
    }

    /* renamed from: c */
    public static final void m4934c(Function2 function2, long j, long j2, float f, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-996037719);
        int i3 = i & 6;
        C10713e11 c10713e11 = C10713e11.f43760a;
        if (i3 == 0) {
            i2 = (c6548fC.m29349f(c10713e11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29347e(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29347e(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29343c(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i2) == 74898 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            InterfaceC11202h11 then = AbstractC1783b.m9425d(c10713e11, 1.0f).then(function2 != null ? AbstractC1783b.m9423b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, 1) : c10713e11);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8816f, C14046yV0.f61203n, c6548fC, 6);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, then);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m8779a, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c6548fC.m29337Y(594325590);
            if (function2 != null) {
                AbstractC12937rh0.m33911e(j, AbstractC13102sh2.m34380a(c6548fC, AbstractC0957OL.f10844t), FB1.m2174x0(1936268514, new C1143R6(function2, 3), c6548fC), c6548fC, ((i2 >> 6) & 14) | 384);
            }
            c6548fC.m29367p(false);
            AbstractC9028Gz0.m2871b(AbstractC0544IE.f6244a.mo1432a(new C8604zz(j2)), c8352wB, c6548fC, ((i2 >> 12) & 112) | 8);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7669mL(function2, j, j2, f, c8352wB, i);
        }
    }

    /* renamed from: d */
    public static final void m4935d(boolean z, InterfaceC13254te0 interfaceC13254te0, boolean z2, boolean z3, boolean z4, String str, C1285TK c1285tk, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        long j;
        InterfaceC10548d02 m31653N;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1434777861);
        int i2 = i | (c6548fC.m29351g(z) ? 32 : 16) | (c6548fC.m29353h(interfaceC13254te0) ? 256 : 128) | (c6548fC.m29351g(z2) ? 2048 : 1024) | (c6548fC.m29351g(z3) ? 16384 : 8192) | (c6548fC.m29351g(z4) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6548fC.m29351g(false) ? 1048576 : 524288) | (c6548fC.m29349f(str) ? 8388608 : 4194304) | (c6548fC.m29349f(c1285tk) ? 67108864 : 33554432);
        if ((306783379 & i2) == 306783378 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            boolean z5 = (29360128 & i2) == 8388608;
            Object m29325L = c6548fC.m29325L();
            if (z5 || m29325L == C1472WB.f16785a) {
                m29325L = new C1731a7(str, 3);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC11202h11 m4973c = NP1.m4973c(C10713e11.f43760a, true, (Function1) m29325L);
            AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC, AbstractC0957OL.f10834j);
            int i3 = i2 >> 3;
            if (z) {
                j = z3 ? c1285tk.f14645r : c1285tk.f14646s;
            } else {
                c1285tk.getClass();
                j = C8604zz.f62153f;
            }
            C0381Fp c0381Fp = null;
            if (z2) {
                c6548fC.m29337Y(-217363149);
                m31653N = AbstractC11111gV1.m29778a(j, AbstractC0677K8.m4002A0(100, 0, null, 6), c6548fC, 0);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(-217247953);
                m31653N = AbstractC11621je0.m31653N(new C8604zz(j), c6548fC);
                c6548fC.m29367p(false);
            }
            long j2 = ((C8604zz) m31653N.getValue()).f62156a;
            long j3 = c1285tk.f14642o;
            if (z && z3) {
                j3 = c1285tk.f14643p;
            } else if (z && !z3) {
                j3 = c1285tk.f14644q;
            } else if (z4) {
                j3 = c1285tk.f14647t;
            } else if (z3) {
                j3 = c1285tk.f14641n;
            }
            c6548fC.m29337Y(-828241443);
            InterfaceC10548d02 m29778a = AbstractC11111gV1.m29778a(j3, AbstractC0677K8.m4002A0(100, 0, null, 6), c6548fC, 0);
            c6548fC.m29367p(false);
            long j4 = ((C8604zz) m29778a.getValue()).f62156a;
            if (z4 && !z) {
                c0381Fp = new C0381Fp(AbstractC0957OL.f10829e, new AX1(c1285tk.f14648u));
            }
            G32.m2478b(z, interfaceC13254te0, m4973c, z3, m29776a, j2, j4, c0381Fp, FB1.m2174x0(-2031780827, new C7732nL(c8352wB, 0), c6548fC), c6548fC, i3 & 7294, 1408);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7799oL(z, interfaceC13254te0, z2, z3, z4, str, c1285tk, c8352wB, i);
        }
    }

    /* renamed from: e */
    public static final void m4936e(InterfaceC11202h11 interfaceC11202h11, int i, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i2) {
        boolean z;
        InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1393846115);
        int i3 = (c6548fC.m29345d(i) ? 32 : 16) | i2 | (c6548fC.m29353h(function1) ? 256 : 128);
        if ((i3 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
        } else {
            Z81 z81 = C1472WB.f16785a;
            if (i == 0) {
                c6548fC.m29337Y(-411219388);
                z = (i3 & 896) == 256;
                Object m29325L = c6548fC.m29325L();
                if (z || m29325L == z81) {
                    m29325L = new C7883pL(function1, 0);
                    c6548fC.m29358j0(m29325L);
                }
                interfaceC11202h112 = interfaceC11202h11;
                AbstractC11188gw2.m29894c((InterfaceC13254te0) m29325L, interfaceC11202h112, false, null, AbstractC0013AB.f98a, c6548fC, 196656, 28);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(-410937381);
                z = (i3 & 896) == 256;
                Object m29325L2 = c6548fC.m29325L();
                if (z || m29325L2 == z81) {
                    m29325L2 = new C7883pL(function1, 1);
                    c6548fC.m29358j0(m29325L2);
                }
                interfaceC11202h112 = interfaceC11202h11;
                AbstractC11188gw2.m29894c((InterfaceC13254te0) m29325L2, interfaceC11202h112, false, null, AbstractC0013AB.f99b, c6548fC, 196656, 28);
                c6548fC.m29367p(false);
            }
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1412VK(interfaceC11202h112, i, function1, i2);
        }
    }

    /* renamed from: f */
    public static final void m4937f(C13866xM0 c13866xM0, Long l, Function1 function1, Function1 function12, AbstractC6657gt abstractC6657gt, C8754Bx0 c8754Bx0, C1946bL c1946bL, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        Long l2;
        Object c8230uL;
        C13866xM0 c13866xM02 = c13866xM0;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1994757941);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(c13866xM02) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            l2 = l;
            i2 |= c6548fC.m29349f(l2) ? 32 : 16;
        } else {
            l2 = l;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29353h(function12) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29353h(abstractC6657gt) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29353h(c8754Bx0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? c6548fC.m29349f(c1946bL) : c6548fC.m29353h(c1946bL) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11588jP1) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= c6548fC.m29349f(c1285tk) ? 67108864 : 33554432;
        }
        if ((38347923 & i2) == 38347922 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C6525et mo29857b = abstractC6657gt.mo29857b();
            boolean m29349f = c6548fC.m29349f(c8754Bx0);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29349f || m29325L == z81) {
                m29325L = ((C6722ht) abstractC6657gt).m30135d(LocalDate.of(c8754Bx0.f62137a, 1, 1));
                c6548fC.m29358j0(m29325L);
            }
            int i3 = i2;
            V82.m7583a(AbstractC13102sh2.m34380a(c6548fC, AbstractC0957OL.f10835k), FB1.m2174x0(1504086906, new C8165tL(c13866xM02, c8754Bx0, abstractC6657gt, (C7498jt) m29325L, function1, mo29857b, l2, c1946bL, interfaceC11588jP1, c1285tk), c6548fC), c6548fC, 48);
            boolean m29353h = ((i3 & 14) == 4) | ((i3 & 7168) == 2048) | c6548fC.m29353h(abstractC6657gt) | c6548fC.m29353h(c8754Bx0);
            Object m29325L2 = c6548fC.m29325L();
            if (m29353h || m29325L2 == z81) {
                c13866xM02 = c13866xM0;
                c8230uL = new C8230uL(c13866xM02, function12, abstractC6657gt, c8754Bx0, null);
                c6548fC.m29358j0(c8230uL);
            } else {
                c8230uL = m29325L2;
                c13866xM02 = c13866xM0;
            }
            AbstractC9028Gz0.m2883h(c6548fC, c13866xM02, (Function2) c8230uL);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8296vL(c13866xM02, l, function1, function12, abstractC6657gt, c8754Bx0, c1946bL, interfaceC11588jP1, c1285tk, i);
        }
    }

    /* renamed from: g */
    public static final void m4938g(C7498jt c7498jt, Function1 function1, long j, Long l, C1946bL c1946bL, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC;
        C6548fC c6548fC2;
        int i2;
        int i3;
        Locale locale;
        C10713e11 c10713e11;
        float f;
        Function1 function12 = function1;
        C1946bL c1946bL2 = c1946bL;
        C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
        c6548fC3.m29340a0(-1912870997);
        C1285TK c1285tk2 = c1285tk;
        int i4 = i | (c6548fC3.m29349f(c7498jt) ? 4 : 2) | (c6548fC3.m29353h(function12) ? 32 : 16) | (c6548fC3.m29347e(j) ? 256 : 128) | (c6548fC3.m29349f(l) ? 2048 : 1024) | (c6548fC3.m29349f(c1946bL2) ? 1048576 : 524288) | (c6548fC3.m29349f(interfaceC11588jP1) ? 8388608 : 4194304) | (c6548fC3.m29349f(c1285tk2) ? 67108864 : 33554432);
        if ((i4 & 38347923) == 38347922 && c6548fC3.m29314A()) {
            c6548fC3.m29330R();
            c6548fC = c6548fC3;
        } else {
            c6548fC3.m29337Y(1821433443);
            c6548fC3.m29367p(false);
            Locale m10798t = AbstractC10369bv2.m10798t(c6548fC3);
            float f2 = f10069a;
            C10713e11 c10713e112 = C10713e11.f43760a;
            InterfaceC11202h11 then = AbstractC1783b.m9429h(c10713e112, 6 * f2).then(c10713e112);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8815e, C14046yV0.f61203n, c6548fC3, 6);
            int hashCode = Long.hashCode(c6548fC3.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC3.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC3, then);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC3.m29344c0();
            if (c6548fC3.f44762S) {
                c6548fC3.m29359k(c1081qc);
            } else {
                c6548fC3.m29364m0();
            }
            C90.m1074Z(c6548fC3, m8779a, C1276TB.f14537f);
            C90.m1074Z(c6548fC3, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC3, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC3, m34941E, C1276TB.f14535d);
            c6548fC3.m29337Y(-647461340);
            int i5 = 0;
            int i6 = 0;
            while (i6 < 6) {
                InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(c10713e112, 1.0f);
                C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8815e, C14046yV0.f61201l, c6548fC3, 54);
                int i7 = i5;
                int i8 = i6;
                int hashCode2 = Long.hashCode(c6548fC3.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC3.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC3, m9425d);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc2 = C1276TB.f14533b;
                c6548fC3.m29344c0();
                if (c6548fC3.f44762S) {
                    c6548fC3.m29359k(c1081qc2);
                } else {
                    c6548fC3.m29364m0();
                }
                C90.m1074Z(c6548fC3, m30281a, C1276TB.f14537f);
                C90.m1074Z(c6548fC3, m29361l2, C1276TB.f14536e);
                C0039Ab c0039Ab2 = C1276TB.f14538g;
                if (c6548fC3.f44762S || !AbstractC10379bz0.m10859k(c6548fC3.m29325L(), Integer.valueOf(hashCode2))) {
                    AbstractC0804Lz.m4602s(hashCode2, c6548fC3, hashCode2, c0039Ab2);
                }
                C90.m1074Z(c6548fC3, m34941E2, C1276TB.f14535d);
                c6548fC3.m29337Y(-88395975);
                int i9 = i7;
                int i10 = 0;
                while (i10 < 7) {
                    int i11 = c7498jt.f50449d;
                    if (i9 < i11 || i9 >= i11 + c7498jt.f50448c) {
                        c6548fC2 = c6548fC3;
                        i2 = i9;
                        i3 = i10;
                        locale = m10798t;
                        c10713e11 = c10713e112;
                        f = f2;
                        c6548fC2.m29337Y(1554856342);
                        AbstractC9028Gz0.m2892q(c6548fC2, AbstractC1783b.m9430i(c10713e11, f, f));
                        c6548fC2.m29367p(false);
                    } else {
                        c6548fC3.m29337Y(1555370911);
                        int i12 = i9 - c7498jt.f50449d;
                        i2 = i9;
                        i3 = i10;
                        long j2 = (i12 * 86400000) + c7498jt.f50450e;
                        boolean z = j2 == j;
                        boolean z2 = l != null && j2 == l.longValue();
                        c6548fC3.m29337Y(-88360892);
                        c6548fC3.m29367p(false);
                        StringBuilder sb = new StringBuilder();
                        boolean z3 = z2;
                        c6548fC3.m29337Y(-647730741);
                        c6548fC3.m29367p(false);
                        c6548fC3.m29337Y(-647717033);
                        if (z) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append(AbstractC0677K8.m4019N(c6548fC3, 2131951978));
                        }
                        c6548fC3.m29367p(false);
                        String sb2 = sb.length() == 0 ? null : sb.toString();
                        C10713e11 c10713e113 = c10713e112;
                        String m10638a = c1946bL2.m10638a(Long.valueOf(j2), m10798t, true);
                        if (m10638a == null) {
                            m10638a = "";
                        }
                        boolean m29347e = ((i4 & 112) == 32) | c6548fC3.m29347e(j2);
                        Object m29325L = c6548fC3.m29325L();
                        locale = m10798t;
                        Z81 z81 = C1472WB.f16785a;
                        if (m29347e || m29325L == z81) {
                            m29325L = new C8362wL(function12, j2);
                            c6548fC3.m29358j0(m29325L);
                        }
                        InterfaceC13254te0 interfaceC13254te0 = (InterfaceC13254te0) m29325L;
                        boolean m29347e2 = ((i4 & 29360128) == 8388608) | c6548fC3.m29347e(j2);
                        Object m29325L2 = c6548fC3.m29325L();
                        if (m29347e2 || m29325L2 == z81) {
                            m29325L2 = Boolean.valueOf(interfaceC11588jP1.isSelectableYear(c7498jt.f50446a) && interfaceC11588jP1.isSelectableDate(j2));
                            c6548fC3.m29358j0(m29325L2);
                        }
                        boolean booleanValue = ((Boolean) m29325L2).booleanValue();
                        if (sb2 != null) {
                            m10638a = AbstractC8323vk.m35212w(sb2, ", ", m10638a);
                        }
                        f = f2;
                        C6548fC c6548fC4 = c6548fC3;
                        c10713e11 = c10713e113;
                        m4935d(z3, interfaceC13254te0, z3, booleanValue, z, m10638a, c1285tk2, FB1.m2174x0(-2095706591, new C8431xL(i12), c6548fC3), c6548fC4, (i4 & 234881024) | 805306374);
                        c6548fC2 = c6548fC4;
                        c6548fC2.m29367p(false);
                    }
                    c1946bL2 = c1946bL;
                    c1285tk2 = c1285tk;
                    c10713e112 = c10713e11;
                    f2 = f;
                    c6548fC3 = c6548fC2;
                    i9 = i2 + 1;
                    i10 = i3 + 1;
                    m10798t = locale;
                    function12 = function1;
                }
                C6548fC c6548fC5 = c6548fC3;
                c6548fC5.m29367p(false);
                c6548fC5.m29367p(true);
                i6 = i8 + 1;
                c1946bL2 = c1946bL;
                c1285tk2 = c1285tk;
                c6548fC3 = c6548fC5;
                i5 = i9;
                function12 = function1;
            }
            c6548fC = c6548fC3;
            c6548fC.m29367p(false);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8495yL(c7498jt, function1, j, l, c1946bL, interfaceC11588jP1, c1285tk, i);
        }
    }

    /* renamed from: h */
    public static final void m4939h(InterfaceC11202h11 interfaceC11202h11, boolean z, boolean z2, boolean z3, String str, InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, InterfaceC13254te0 interfaceC13254te03, C1285TK c1285tk, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        InterfaceC13254te0 interfaceC13254te04;
        InterfaceC13254te0 interfaceC13254te05;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-773929258);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29351g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29351g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29351g(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29349f(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29353h(interfaceC13254te0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            interfaceC13254te04 = interfaceC13254te02;
            i2 |= c6548fC.m29353h(interfaceC13254te04) ? 1048576 : 524288;
        } else {
            interfaceC13254te04 = interfaceC13254te02;
        }
        if ((12582912 & i) == 0) {
            interfaceC13254te05 = interfaceC13254te03;
            i2 |= c6548fC.m29353h(interfaceC13254te05) ? 8388608 : 4194304;
        } else {
            interfaceC13254te05 = interfaceC13254te03;
        }
        if ((100663296 & i) == 0) {
            i2 |= c6548fC.m29349f(c1285tk) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            InterfaceC11202h11 m9429h = AbstractC1783b.m9429h(AbstractC1783b.m9425d(interfaceC11202h11, 1.0f), f10070b);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(z3 ? AbstractC0785Lh.f8811a : AbstractC0785Lh.f8816f, C14046yV0.f61201l, c6548fC, 48);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9429h);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            AbstractC9028Gz0.m2871b(AbstractC0544IE.f6244a.mo1432a(new C8604zz(c1285tk.f14633f)), FB1.m2174x0(-962805198, new C8563zL(interfaceC13254te05, z3, str, interfaceC13254te04, z2, interfaceC13254te0, z), c6548fC), c6548fC, 56);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0023AL(interfaceC11202h11, z, z2, z3, str, interfaceC13254te0, interfaceC13254te02, interfaceC13254te03, c1285tk, i);
        }
    }

    /* renamed from: i */
    public static final void m4940i(C1285TK c1285tk, AbstractC6657gt abstractC6657gt, InterfaceC1537XB interfaceC1537XB, int i) {
        C1285TK c1285tk2 = c1285tk;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1849465391);
        int i2 = (i & 6) == 0 ? (c6548fC.m29349f(c1285tk2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(abstractC6657gt) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C6722ht c6722ht = (C6722ht) abstractC6657gt;
            int i3 = c6722ht.f46640b;
            ArrayList arrayList = c6722ht.f46641c;
            ArrayList arrayList2 = new ArrayList();
            boolean z = true;
            int i4 = i3 - 1;
            int size = arrayList.size();
            for (int i5 = i4; i5 < size; i5++) {
                arrayList2.add(arrayList.get(i5));
            }
            boolean z2 = false;
            for (int i6 = 0; i6 < i4; i6++) {
                arrayList2.add(arrayList.get(i6));
            }
            F92 m34380a = AbstractC13102sh2.m34380a(c6548fC, AbstractC0957OL.f10849y);
            float f = f10069a;
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(AbstractC1783b.m9423b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, 1), 1.0f);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8815e, C14046yV0.f61201l, c6548fC, 54);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m9425d);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m30281a, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c6548fC.m29337Y(396197267);
            int size2 = arrayList2.size();
            int i7 = 0;
            while (i7 < size2) {
                Pair pair = (Pair) arrayList2.get(i7);
                boolean m29349f = c6548fC.m29349f(pair);
                Object m29325L = c6548fC.m29325L();
                if (m29349f || m29325L == C1472WB.f16785a) {
                    m29325L = new C8150t7(pair, 17);
                    c6548fC.m29358j0(m29325L);
                }
                C10713e11 c10713e11 = C10713e11.f43760a;
                InterfaceC11202h11 m9434m = AbstractC1783b.m9434m(NP1.m4972b(c10713e11, (Function1) m29325L), f, f);
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(z2, C14046yV0.f61195f);
                int hashCode2 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m9434m);
                InterfaceC1340UB.f15274S8.getClass();
                C1081QC c1081qc2 = C1276TB.f14533b;
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc2);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
                C90.m1074Z(c6548fC, m29361l2, C1276TB.f14536e);
                C0039Ab c0039Ab2 = C1276TB.f14538g;
                if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode2))) {
                    AbstractC0804Lz.m4602s(hashCode2, c6548fC, hashCode2, c0039Ab2);
                }
                C90.m1074Z(c6548fC, m34941E2, C1276TB.f14535d);
                C6548fC c6548fC2 = c6548fC;
                V82.m7584b((String) pair.f51158b, AbstractC1783b.m9441t(c10713e11, 3), c1285tk2.f14631d, 0L, null, 0L, null, new J62(3), 0L, 0, false, 0, 0, m34380a, c6548fC2, 48, 0, 65016);
                c6548fC = c6548fC2;
                c6548fC.m29367p(true);
                i7++;
                z2 = false;
                z = true;
                size2 = size2;
                f = f;
                arrayList2 = arrayList2;
                c1285tk2 = c1285tk;
            }
            c6548fC.m29367p(z2);
            c6548fC.m29367p(z);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1412VK(c1285tk, abstractC6657gt, i, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x019f, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(r12.m29325L(), java.lang.Integer.valueOf(r4)) == false) goto L98;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m4941j(java.lang.Long r28, long r29, kotlin.jvm.functions.Function1 r31, kotlin.jvm.functions.Function1 r32, p000.AbstractC6657gt r33, p000.C8754Bx0 r34, p000.C1946bL r35, p000.InterfaceC11588jP1 r36, p000.C1285TK r37, p000.InterfaceC1537XB r38, int r39) {
        /*
            Method dump skipped, instructions count: 929
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0892NL.m4941j(java.lang.Long, long, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, gt, Bx0, bL, jP1, TK, XB, int):void");
    }

    /* renamed from: k */
    public static final void m4942k(Long l, long j, int i, Function1 function1, Function1 function12, AbstractC6657gt abstractC6657gt, C8754Bx0 c8754Bx0, C1946bL c1946bL, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk, InterfaceC1537XB interfaceC1537XB, int i2) {
        int i3;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-895379221);
        if ((i2 & 6) == 0) {
            i3 = (c6548fC2.m29349f(l) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c6548fC2.m29347e(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c6548fC2.m29345d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= c6548fC2.m29353h(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= c6548fC2.m29353h(function12) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= c6548fC2.m29353h(abstractC6657gt) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= c6548fC2.m29353h(c8754Bx0) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= (16777216 & i2) == 0 ? c6548fC2.m29349f(c1946bL) : c6548fC2.m29353h(c1946bL) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= c6548fC2.m29349f(interfaceC11588jP1) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= c6548fC2.m29349f(c1285tk) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((306783379 & i3) == 306783378 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            c6548fC = c6548fC2;
        } else {
            int i4 = -((InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h)).mo1649G(48);
            C0770LU c0770lu = new C0770LU(i);
            int i5 = i3;
            InterfaceC11202h11 m4973c = NP1.m4973c(C10713e11.f43760a, false, C7952qL.f55465l);
            boolean m29345d = c6548fC2.m29345d(i4);
            Object m29325L = c6548fC2.m29325L();
            if (m29345d || m29325L == C1472WB.f16785a) {
                m29325L = new C8151t8(i4, 4);
                c6548fC2.m29358j0(m29325L);
            }
            c6548fC = c6548fC2;
            AbstractC6575fc.m29490b(c0770lu, m4973c, (Function1) m29325L, null, "DatePickerDisplayModeAnimation", null, FB1.m2174x0(-459778869, new C0089BL(l, j, function1, function12, abstractC6657gt, c8754Bx0, c1946bL, interfaceC11588jP1, c1285tk), c6548fC2), c6548fC, ((i5 >> 6) & 14) | 1597440, 40);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0155CL(l, j, i, function1, function12, abstractC6657gt, c8754Bx0, c1946bL, interfaceC11588jP1, c1285tk, i2);
        }
    }

    /* renamed from: l */
    public static final void m4943l(InterfaceC11202h11 interfaceC11202h11, boolean z, boolean z2, InterfaceC13254te0 interfaceC13254te0, boolean z3, String str, C1285TK c1285tk, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        InterfaceC13254te0 interfaceC13254te02;
        InterfaceC11202h11 interfaceC11202h112;
        long j;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(238547184);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29351g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29351g(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            interfaceC13254te02 = interfaceC13254te0;
            i2 |= c6548fC.m29353h(interfaceC13254te02) ? 2048 : 1024;
        } else {
            interfaceC13254te02 = interfaceC13254te0;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29351g(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29349f(str) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC.m29349f(c1285tk) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 8388608 : 4194304;
        }
        if ((4793491 & i2) == 4793490 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            boolean z4 = ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (z4 || m29325L == z81) {
                m29325L = (!z2 || z) ? null : new C0381Fp(AbstractC0957OL.f10829e, new AX1(c1285tk.f14648u));
                c6548fC.m29358j0(m29325L);
            }
            C0381Fp c0381Fp = (C0381Fp) m29325L;
            boolean z5 = (458752 & i2) == 131072;
            Object m29325L2 = c6548fC.m29325L();
            if (z5 || m29325L2 == z81) {
                m29325L2 = new C1731a7(str, 5);
                c6548fC.m29358j0(m29325L2);
            }
            InterfaceC11202h11 m4973c = NP1.m4973c(interfaceC11202h11, true, (Function1) m29325L2);
            AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC, AbstractC0957OL.f10823C);
            int i3 = i2 >> 3;
            int i4 = i3 & 14;
            if (!z) {
                interfaceC11202h112 = m4973c;
                c1285tk.getClass();
                j = C8604zz.f62153f;
            } else if (z3) {
                interfaceC11202h112 = m4973c;
                j = c1285tk.f14639l;
            } else {
                interfaceC11202h112 = m4973c;
                j = c1285tk.f14640m;
            }
            G32.m2478b(z, interfaceC13254te02, interfaceC11202h112, z3, m29776a, ((C8604zz) AbstractC11111gV1.m29778a(j, AbstractC0677K8.m4002A0(100, 0, null, 6), c6548fC, 0).getValue()).f62156a, ((C8604zz) AbstractC11111gV1.m29778a((z && z3) ? c1285tk.f14637j : (!z || z3) ? z2 ? c1285tk.f14636i : z3 ? c1285tk.f14634g : c1285tk.f14635h : c1285tk.f14638k, AbstractC0677K8.m4002A0(100, 0, null, 6), c6548fC, 0).getValue()).f62156a, c0381Fp, FB1.m2174x0(-1573188346, new C7732nL(c8352wB, 1), c6548fC), c6548fC, ((i2 >> 6) & 112) | i4 | (i3 & 7168), 1408);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0222DL(interfaceC11202h11, z, z2, interfaceC13254te0, z3, str, c1285tk, c8352wB, i);
        }
    }

    /* renamed from: m */
    public static final void m4944m(InterfaceC11202h11 interfaceC11202h11, long j, Function1 function1, InterfaceC11588jP1 interfaceC11588jP1, AbstractC6657gt abstractC6657gt, C8754Bx0 c8754Bx0, C1285TK c1285tk, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 interfaceC11202h112;
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1286899812);
        if ((i & 6) == 0) {
            interfaceC11202h112 = interfaceC11202h11;
            i2 = (c6548fC.m29349f(interfaceC11202h112) ? 4 : 2) | i;
        } else {
            interfaceC11202h112 = interfaceC11202h11;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29347e(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11588jP1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29353h(abstractC6657gt) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29353h(c8754Bx0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= c6548fC.m29349f(c1285tk) ? 1048576 : 524288;
        }
        if ((i2 & 599187) == 599186 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            V82.m7583a(AbstractC13102sh2.m34380a(c6548fC, AbstractC0957OL.f10850z), FB1.m2174x0(1301915789, new C8495yL(abstractC6657gt, j, c8754Bx0, c1285tk, interfaceC11202h112, function1, interfaceC11588jP1), c6548fC), c6548fC, 48);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0551IL(interfaceC11202h11, j, function1, interfaceC11588jP1, abstractC6657gt, c8754Bx0, c1285tk, i);
        }
    }

    /* renamed from: n */
    public static final void m4945n(InterfaceC13254te0 interfaceC13254te0, boolean z, InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(409654418);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(interfaceC13254te0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29351g(z) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= c6548fC.m29353h(c8352wB) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
        } else {
            SJ1 sj1 = TJ1.f14627a;
            C13273tk1 c13273tk1 = AbstractC0796Lr.f8978a;
            C10713e11 c10713e11 = C10713e11.f43760a;
            U51.m7247f(interfaceC13254te0, c10713e11, false, sj1, AbstractC0796Lr.m4556b(0L, ((C8604zz) c6548fC.m29357j(AbstractC0544IE.f6244a)).f62156a, c6548fC, 13), null, FB1.m2174x0(1899012021, new C0615JL(c8352wB, z), c6548fC), c6548fC, (i3 & 14) | 807075840 | ((i3 >> 3) & 112), 388);
            c6548fC = c6548fC;
            interfaceC11202h112 = c10713e11;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12431ob2(interfaceC13254te0, z, interfaceC11202h112, c8352wB, i);
        }
    }

    /* renamed from: o */
    public static final C1090QL m4946o(Long l, InterfaceC11588jP1 interfaceC11588jP1, C6548fC c6548fC, int i, int i2) {
        C8754Bx0 c8754Bx0 = C1546XK.f17602b;
        Locale m10798t = AbstractC10369bv2.m10798t(c6548fC);
        Object[] objArr = new Object[0];
        PH1 m34688H = AbstractC13263th0.m34688H(C0039Ab.f319M, new C6471e3(13, interfaceC11588jP1, m10798t));
        boolean m29353h = ((((i & 14) ^ 6) > 4 && c6548fC.m29349f(l)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && c6548fC.m29349f(l)) || (i & 48) == 32) | c6548fC.m29353h(c8754Bx0) | ((((i & 7168) ^ 3072) > 2048 && c6548fC.m29345d(0)) || (i & 3072) == 2048) | ((((57344 & i) ^ 24576) > 16384 && c6548fC.m29349f(interfaceC11588jP1)) || (i & 24576) == 16384) | c6548fC.m29353h(m10798t);
        Object m29325L = c6548fC.m29325L();
        if (m29353h || m29325L == C1472WB.f16785a) {
            Object c0172Cb = new C0172Cb(l, l, c8754Bx0, 0, interfaceC11588jP1, m10798t);
            c6548fC.m29358j0(c0172Cb);
            m29325L = c0172Cb;
        }
        C1090QL c1090ql = (C1090QL) C90.m1072X(objArr, m34688H, (InterfaceC13254te0) m29325L, c6548fC, 0, 4);
        c1090ql.f12411c.setValue(interfaceC11588jP1);
        return c1090ql;
    }
}
