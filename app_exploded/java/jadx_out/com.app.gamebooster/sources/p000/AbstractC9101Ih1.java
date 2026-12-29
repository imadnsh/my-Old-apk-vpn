package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Ih1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC9101Ih1 {

    /* renamed from: a */
    public static final float f6536a = 4;

    /* renamed from: b */
    public static final long f6537b;

    static {
        C10485cg0 c10485cg0 = Mg2.f9500a;
        long j = Mg2.f9522l;
        AbstractC14007yB2.m36035l(j);
        f6537b = AbstractC14007yB2.m36013Q(M92.m4649c(j) / 2, 1095216660480L & j);
    }

    /* renamed from: a */
    public static final void m3649a(B82 b82, Function1 function1, InterfaceC11202h11 interfaceC11202h11, boolean z, F92 f92, Function2 function2, Function2 function22, Function2 function23, boolean z2, Pp2 pp2, DG0 dg0, C10591dG0 c10591dG0, boolean z3, int i, int i2, AS1 as1, F72 f72, InterfaceC1537XB interfaceC1537XB, int i3) {
        int i4;
        int i5;
        AS1 m29776a;
        C10591dG0 c10591dG02;
        F92 f922;
        boolean z4;
        int i6;
        C6548fC c6548fC;
        boolean z5;
        C10591dG0 c10591dG03;
        int i7;
        AS1 as12;
        F92 f923;
        int i8;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1570442800);
        if ((i3 & 6) == 0) {
            i4 = (c6548fC2.m29349f(b82) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= c6548fC2.m29353h(function1) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= c6548fC2.m29349f(interfaceC11202h11) ? 256 : 128;
        }
        int i9 = i4 | 27648;
        if ((196608 & i3) == 0) {
            i9 = 93184 | i4;
        }
        if ((1572864 & i3) == 0) {
            i9 |= c6548fC2.m29353h(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i3) == 0) {
            i9 |= c6548fC2.m29353h(function22) ? 8388608 : 4194304;
        }
        int i10 = i9 | 905969664;
        int i11 = (c6548fC2.m29351g(z2) ? (char) 2048 : (char) 1024) | 438 | (c6548fC2.m29349f(pp2) ? 16384 : 8192) | 840433664;
        int i12 = (c6548fC2.m29349f(f72) ? (char) 256 : (char) 128) | 22;
        if ((i10 & 306783379) == 306783378 && (306783379 & i11) == 306783378 && (i12 & 147) == 146 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            z5 = z;
            f923 = f92;
            c10591dG03 = c10591dG0;
            i8 = i;
            i7 = i2;
            as12 = as1;
            c6548fC = c6548fC2;
        } else {
            c6548fC2.m29332T();
            if ((i3 & 1) == 0 || c6548fC2.m29376y()) {
                F92 f924 = (F92) c6548fC2.m29357j(V82.f16074a);
                int i13 = z3 ? 1 : Integer.MAX_VALUE;
                C8723Bh1 c8723Bh1 = C8723Bh1.f1211a;
                i5 = 1;
                m29776a = AbstractC11107gT1.m29776a(c6548fC2, 3);
                c10591dG02 = C10591dG0.f43265g;
                f922 = f924;
                z4 = true;
                i6 = i13;
            } else {
                c6548fC2.m29330R();
                z4 = z;
                f922 = f92;
                c10591dG02 = c10591dG0;
                i6 = i;
                i5 = i2;
                m29776a = as1;
            }
            c6548fC2.m29368q();
            c6548fC2.m29337Y(30368324);
            Object m29325L = c6548fC2.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = AbstractC8323vk.m35193d(c6548fC2);
            }
            InterfaceC13004s31 interfaceC13004s31 = (InterfaceC13004s31) m29325L;
            c6548fC2.m29367p(false);
            c6548fC2.m29337Y(30374434);
            long m2121b = f922.m2121b();
            if (m2121b == 16) {
                m2121b = !z4 ? f72.f4017c : z2 ? f72.f4018d : ((Boolean) AbstractC13100sh0.m34375x(interfaceC13004s31, c6548fC2, 0).getValue()).booleanValue() ? f72.f4015a : f72.f4016b;
            }
            long j = m2121b;
            c6548fC2.m29367p(false);
            F92 m2123d = f922.m2123d(new F92(j, 0L, null, null, 0L, 0, 0L, 16777214));
            InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h);
            C11021fv1 mo1432a = A92.f88a.mo1432a(f72.f4025k);
            C8885Eh1 c8885Eh1 = new C8885Eh1(interfaceC11202h11, function2, interfaceC2015cR, z2, f72, b82, function1, z4, m2123d, dg0, c10591dG02, z3, i6, i5, pp2, interfaceC13004s31, function22, function23, m29776a);
            c6548fC = c6548fC2;
            AbstractC9028Gz0.m2871b(mo1432a, FB1.m2174x0(1830921872, c8885Eh1, c6548fC), c6548fC, 56);
            z5 = z4;
            c10591dG03 = c10591dG02;
            i7 = i5;
            as12 = m29776a;
            f923 = f922;
            i8 = i6;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8939Fh1(b82, function1, interfaceC11202h11, z5, f923, function2, function22, function23, z2, pp2, dg0, c10591dG03, z3, i8, i7, as12, f72, i3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* renamed from: b */
    public static final void m3650b(Function2 function2, InterfaceC9040He0 interfaceC9040He0, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z, float f, Function1 function1, C8352wB c8352wB, Function2 function27, InterfaceC12947rk1 interfaceC12947rk1, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        int i4;
        InterfaceC12947rk1 interfaceC12947rk12;
        C0250Dn c0250Dn;
        Function2 function28;
        Function2 function29;
        C0250Dn c0250Dn2;
        Function2 function210;
        float f2;
        InterfaceC11202h11 m9439r;
        Function2 function211;
        float f3;
        Function2 function212;
        boolean z2;
        InterfaceC11202h11 m9439r2;
        InterfaceC11202h11 m9439r3;
        InterfaceC11202h11 m9439r4;
        InterfaceC11202h11 m9439r5;
        Function2 function213;
        Function2 function214;
        Function2 function215;
        C0250Dn c0250Dn3 = C14046yV0.f61195f;
        C0250Dn c0250Dn4 = C14046yV0.f61191b;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1408290209);
        int i5 = i & 6;
        C10713e11 c10713e11 = C10713e11.f43760a;
        if (i5 == 0) {
            i3 = i | (c6548fC.m29349f(c10713e11) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c6548fC.m29353h(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= c6548fC.m29353h(interfaceC9040He0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= c6548fC.m29353h(function22) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= c6548fC.m29353h(function23) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= c6548fC.m29353h(function24) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i3 |= c6548fC.m29353h(function25) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= c6548fC.m29353h(function26) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= c6548fC.m29351g(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= c6548fC.m29343c(f) ? C1848C.BUFFER_FLAG_LAST_SAMPLE : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (c6548fC.m29353h(function1) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= c6548fC.m29353h(function27) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            interfaceC12947rk12 = interfaceC12947rk1;
            i4 |= c6548fC.m29349f(interfaceC12947rk12) ? 2048 : 1024;
        } else {
            interfaceC12947rk12 = interfaceC12947rk1;
        }
        int i6 = i4;
        if ((i3 & 306783379) == 306783378 && (i6 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            function215 = function22;
            function213 = function27;
            function214 = function2;
            f3 = f;
        } else {
            boolean z3 = ((i6 & 14) == 4) | ((i3 & 234881024) == 67108864) | ((i3 & 1879048192) == 536870912) | ((i6 & 7168) == 2048);
            Object m29325L = c6548fC.m29325L();
            if (z3 || m29325L == C1472WB.f16785a) {
                m29325L = new C9209Kh1(function1, z, f, interfaceC12947rk12);
                c6548fC.m29358j0(m29325L);
            }
            C9209Kh1 c9209Kh1 = (C9209Kh1) m29325L;
            EnumC10270bJ0 enumC10270bJ0 = (EnumC10270bJ0) c6548fC.m29357j(AbstractC1277TC.f14557n);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, c10713e11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC, c9209Kh1, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab3);
            }
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            c8352wB.invoke(c6548fC, Integer.valueOf((i6 >> 3) & 14));
            c6548fC.m29337Y(250370369);
            if (function23 != null) {
                InterfaceC11202h11 then = AbstractC0492HP.m3101E(c10713e11, "Leading").then(S72.f13679i);
                c0250Dn = c0250Dn3;
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
                int hashCode2 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, then);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d, c0039Ab);
                C90.m1074Z(c6548fC, m29361l2, c0039Ab2);
                if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode2))) {
                    AbstractC0804Lz.m4602s(hashCode2, c6548fC, hashCode2, c0039Ab3);
                }
                C90.m1074Z(c6548fC, m34941E2, c0039Ab4);
                function23.invoke(c6548fC, Integer.valueOf((i3 >> 12) & 14));
                c6548fC.m29367p(true);
            } else {
                c0250Dn = c0250Dn3;
            }
            ?? r10 = 0;
            c6548fC.m29367p(false);
            c6548fC.m29337Y(250379492);
            if (function24 != null) {
                InterfaceC11202h11 then2 = AbstractC0492HP.m3101E(c10713e11, "Trailing").then(S72.f13679i);
                InterfaceC12255nX0 m10735d2 = AbstractC1977bq.m10735d(false, c0250Dn);
                int hashCode3 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l3 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E3 = AbstractC13426uh0.m34941E(c6548fC, then2);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d2, c0039Ab);
                C90.m1074Z(c6548fC, m29361l3, c0039Ab2);
                if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode3))) {
                    AbstractC0804Lz.m4602s(hashCode3, c6548fC, hashCode3, c0039Ab3);
                }
                C90.m1074Z(c6548fC, m34941E3, c0039Ab4);
                Function2 function216 = function24;
                function216.invoke(c6548fC, Integer.valueOf((i3 >> 15) & 14));
                c6548fC.m29367p(true);
                r10 = 0;
                function28 = function216;
            } else {
                function28 = function24;
            }
            c6548fC.m29367p(r10);
            float m2938j = H02.m2938j(interfaceC12947rk12, enumC10270bJ0);
            float m2937i = H02.m2937i(interfaceC12947rk12, enumC10270bJ0);
            if (function23 != null) {
                m2938j -= S72.f13673c;
                float f4 = (float) r10;
                if (m2938j < f4) {
                    m2938j = f4;
                }
            }
            float f5 = m2938j;
            if (function28 != null) {
                m2937i -= S72.f13673c;
                float f6 = (float) r10;
                if (m2937i < f6) {
                    m2937i = f6;
                }
            }
            c6548fC.m29337Y(250410106);
            if (function25 != null) {
                m9439r5 = AbstractC1783b.m9439r(AbstractC1783b.m9428g(AbstractC0492HP.m3101E(c10713e11, "Prefix"), S72.f13676f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), C14046yV0.f61201l, false);
                InterfaceC11202h11 m2913L = H02.m2913L(m9439r5, f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, S72.f13675e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10);
                c0250Dn2 = c0250Dn4;
                InterfaceC12255nX0 m10735d3 = AbstractC1977bq.m10735d(false, c0250Dn2);
                int hashCode4 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l4 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E4 = AbstractC13426uh0.m34941E(c6548fC, m2913L);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d3, c0039Ab);
                C90.m1074Z(c6548fC, m29361l4, c0039Ab2);
                if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode4))) {
                    AbstractC0804Lz.m4602s(hashCode4, c6548fC, hashCode4, c0039Ab3);
                }
                C90.m1074Z(c6548fC, m34941E4, c0039Ab4);
                Function2 function217 = function25;
                function217.invoke(c6548fC, Integer.valueOf((i3 >> 18) & 14));
                c6548fC.m29367p(true);
                function29 = function217;
            } else {
                function29 = function25;
                c0250Dn2 = c0250Dn4;
            }
            c6548fC.m29367p(false);
            c6548fC.m29337Y(250422072);
            if (function26 != null) {
                m9439r4 = AbstractC1783b.m9439r(AbstractC1783b.m9428g(AbstractC0492HP.m3101E(c10713e11, "Suffix"), S72.f13676f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), C14046yV0.f61201l, false);
                f2 = m2937i;
                InterfaceC11202h11 m2913L2 = H02.m2913L(m9439r4, S72.f13675e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10);
                InterfaceC12255nX0 m10735d4 = AbstractC1977bq.m10735d(false, c0250Dn2);
                int hashCode5 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l5 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E5 = AbstractC13426uh0.m34941E(c6548fC, m2913L2);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d4, c0039Ab);
                C90.m1074Z(c6548fC, m29361l5, c0039Ab2);
                if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode5))) {
                    AbstractC0804Lz.m4602s(hashCode5, c6548fC, hashCode5, c0039Ab3);
                }
                C90.m1074Z(c6548fC, m34941E5, c0039Ab4);
                Function2 function218 = function26;
                function218.invoke(c6548fC, Integer.valueOf((i3 >> 21) & 14));
                c6548fC.m29367p(true);
                function210 = function218;
            } else {
                function210 = function26;
                f2 = m2937i;
            }
            c6548fC.m29367p(false);
            float f7 = S72.f13676f;
            m9439r = AbstractC1783b.m9439r(AbstractC1783b.m9428g(c10713e11, f7, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), C14046yV0.f61201l, false);
            InterfaceC11202h11 m2913L3 = H02.m2913L(m9439r, function29 == null ? f5 : 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, function210 == null ? f2 : 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10);
            c6548fC.m29337Y(250444361);
            if (interfaceC9040He0 != null) {
                interfaceC9040He0.invoke(AbstractC0492HP.m3101E(c10713e11, "Hint").then(m2913L3), c6548fC, Integer.valueOf((i3 >> 3) & 112));
            }
            c6548fC.m29367p(false);
            InterfaceC11202h11 then3 = AbstractC0492HP.m3101E(c10713e11, "TextField").then(m2913L3);
            InterfaceC12255nX0 m10735d5 = AbstractC1977bq.m10735d(true, c0250Dn2);
            int hashCode6 = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l6 = c6548fC.m29361l();
            InterfaceC11202h11 m34941E6 = AbstractC13426uh0.m34941E(c6548fC, then3);
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, m10735d5, c0039Ab);
            C90.m1074Z(c6548fC, m29361l6, c0039Ab2);
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode6))) {
                AbstractC0804Lz.m4602s(hashCode6, c6548fC, hashCode6, c0039Ab3);
            }
            C90.m1074Z(c6548fC, m34941E6, c0039Ab4);
            Function2 function219 = function2;
            function219.invoke(c6548fC, Integer.valueOf((i3 >> 3) & 14));
            c6548fC.m29367p(true);
            c6548fC.m29337Y(250455481);
            if (function22 != null) {
                f3 = f;
                m9439r3 = AbstractC1783b.m9439r(AbstractC1783b.m9428g(c10713e11, AbstractC6490eM.m29056a0(f7, S72.f13677g, f3), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), C14046yV0.f61201l, false);
                InterfaceC11202h11 m3101E = AbstractC0492HP.m3101E(m9439r3, "Label");
                InterfaceC12255nX0 m10735d6 = AbstractC1977bq.m10735d(false, c0250Dn2);
                int hashCode7 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l7 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E7 = AbstractC13426uh0.m34941E(c6548fC, m3101E);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d6, c0039Ab);
                C90.m1074Z(c6548fC, m29361l7, c0039Ab2);
                if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode7))) {
                    AbstractC0804Lz.m4602s(hashCode7, c6548fC, hashCode7, c0039Ab3);
                }
                C90.m1074Z(c6548fC, m34941E7, c0039Ab4);
                Function2 function220 = function22;
                function220.invoke(c6548fC, Integer.valueOf((i3 >> 9) & 14));
                c6548fC.m29367p(true);
                function211 = function220;
            } else {
                function211 = function22;
                f3 = f;
            }
            boolean z4 = false;
            c6548fC.m29367p(false);
            c6548fC.m29337Y(250473414);
            if (function27 != null) {
                m9439r2 = AbstractC1783b.m9439r(AbstractC1783b.m9428g(AbstractC0492HP.m3101E(c10713e11, "Supporting"), S72.f13678h, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), C14046yV0.f61201l, false);
                InterfaceC11202h11 m2908G = H02.m2908G(m9439r2, TA1.m6956p());
                InterfaceC12255nX0 m10735d7 = AbstractC1977bq.m10735d(false, c0250Dn2);
                int hashCode8 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l8 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E8 = AbstractC13426uh0.m34941E(c6548fC, m2908G);
                c6548fC.m29344c0();
                if (c6548fC.f44762S) {
                    c6548fC.m29359k(c1081qc);
                } else {
                    c6548fC.m29364m0();
                }
                C90.m1074Z(c6548fC, m10735d7, c0039Ab);
                C90.m1074Z(c6548fC, m29361l8, c0039Ab2);
                if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode8))) {
                    AbstractC0804Lz.m4602s(hashCode8, c6548fC, hashCode8, c0039Ab3);
                }
                C90.m1074Z(c6548fC, m34941E8, c0039Ab4);
                Function2 function221 = function27;
                function221.invoke(c6548fC, Integer.valueOf((i6 >> 6) & 14));
                z2 = true;
                c6548fC.m29367p(true);
                z4 = false;
                function212 = function221;
            } else {
                function212 = function27;
                z2 = true;
            }
            c6548fC.m29367p(z4);
            c6548fC.m29367p(z2);
            function215 = function211;
            function214 = function219;
            function213 = function212;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8993Gh1(function214, interfaceC9040He0, function215, function23, function24, function25, function26, z, f3, function1, c8352wB, function213, interfaceC12947rk12, i, i2);
        }
    }

    /* renamed from: c */
    public static final int m3651c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, long j, float f2, InterfaceC12947rk1 interfaceC12947rk1) {
        int m3103G = AbstractC0492HP.m3103G(i5, i7, i3, i4, AbstractC6490eM.m29057b0(f, i6, 0));
        C13273tk1 c13273tk1 = (C13273tk1) interfaceC12947rk1;
        float f3 = c13273tk1.f57962b * f2;
        return Math.max(C7945qE.m33514i(j), Math.max(i, Math.max(i2, C10987fk0.m29576l0(AbstractC6490eM.m29056a0(f3, Math.max(f3, i6 / 2.0f), f) + m3103G + (c13273tk1.f57964d * f2)))) + i8);
    }

    /* renamed from: d */
    public static final int m3652d(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, float f2, InterfaceC12947rk1 interfaceC12947rk1) {
        int i8 = i3 + i4;
        int max = Math.max(i5 + i8, Math.max(i7 + i8, AbstractC6490eM.m29057b0(f, i6, 0))) + i + i2;
        EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
        C13273tk1 c13273tk1 = (C13273tk1) interfaceC12947rk1;
        return Math.max(max, Math.max(C10987fk0.m29576l0((i6 + ((c13273tk1.m34738b(enumC10270bJ0) + c13273tk1.m34737a(enumC10270bJ0)) * f2)) * f), C7945qE.m33515j(j)));
    }

    /* renamed from: e */
    public static final int m3653e(boolean z, int i, int i2, AbstractC10837eo1 abstractC10837eo1, AbstractC10837eo1 abstractC10837eo12) {
        if (z) {
            i2 = Math.round((1 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) * ((i - abstractC10837eo12.f44410b) / 2.0f));
        }
        float f = S72.f13672b;
        return Math.max(i2, (abstractC10837eo1 != null ? abstractC10837eo1.f44410b : 0) / 2);
    }
}
