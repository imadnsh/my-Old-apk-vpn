package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: tF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8159tF {

    /* renamed from: a */
    public static final C7726nF f57627a;

    static {
        KO1 ko1 = KO1.f7891a;
        C1602YC c1602yc = AbstractC8514ya.f61241a;
        KO1 ko12 = KO1.f7891a;
        KO1 ko13 = KO1.f7891a;
        long j = C8604zz.f62150c;
        long j2 = C8604zz.f62149b;
        f57627a = new C7726nF(j, j2, j2, C8604zz.m36408b(0.38f, j2), C8604zz.m36408b(0.38f, j2));
    }

    /* renamed from: a */
    public static final void m34623a(C7726nF c7726nF, InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-527864079);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(c7726nF) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 256 : 128;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            InterfaceC11202h11 m34957V = AbstractC13426uh0.m34957V(H02.m2911J(AbstractC11188gw2.m29905h0(AbstractC9028Gz0.m2901z(IK1.m3498w0(interfaceC11202h11, AbstractC7877pF.f54667d, TJ1.m6991a(AbstractC7877pF.f54668e)), c7726nF.f53072a, AbstractC6490eM.f44028d), EnumC9836Vy0.f16599b), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC7877pF.f54672i, 1), AbstractC13426uh0.m34950N(c6548fC), 14);
            int i3 = (i2 << 3) & 7168;
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61203n, c6548fC, 0);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m34957V);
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
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c8352wB.invoke(C6415dA.f43183a, c6548fC, Integer.valueOf(((i3 >> 6) & 112) | 6));
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(c7726nF, interfaceC11202h11, c8352wB, i, 4);
        }
    }

    /* renamed from: b */
    public static final void m34624b(InterfaceC11202h11 interfaceC11202h11, C7726nF c7726nF, Function1 function1, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        int i4;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (c6548fC.m29349f(c7726nF) ? 32 : 16);
        }
        int i7 = i4 | (c6548fC.m29353h(function1) ? 256 : 128);
        if (c6548fC.m29327O(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                interfaceC11202h11 = C10713e11.f43760a;
            }
            if (i6 != 0) {
                c7726nF = f57627a;
            }
            m34623a(c7726nF, interfaceC11202h11, FB1.m2174x0(-250345048, new C7946qF(0, function1, c7726nF), c6548fC), c6548fC, ((i7 << 3) & 112) | ((i7 >> 3) & 14) | 384);
        } else {
            c6548fC.m29330R();
        }
        InterfaceC11202h11 interfaceC11202h112 = interfaceC11202h11;
        C7726nF c7726nF2 = c7726nF;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(interfaceC11202h112, c7726nF2, function1, i, i2);
        }
    }

    /* renamed from: c */
    public static final void m34625c(final String str, final boolean z, final C7726nF c7726nF, final InterfaceC11202h11 interfaceC11202h11, final InterfaceC9040He0 interfaceC9040He0, final InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, final int i) {
        int i2;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-2001167027);
        if ((i & 6) == 0) {
            i2 = (c6548fC2.m29349f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC2.m29351g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC2.m29349f(c7726nF) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC2.m29349f(interfaceC11202h11) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC2.m29353h(interfaceC9040He0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC2.m29353h(interfaceC13254te0) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i3 = i2;
        if (c6548fC2.m29327O(i3 & 1, (74899 & i3) != 74898)) {
            C0184Cn c0184Cn = AbstractC7877pF.f54669f;
            V81 v81 = AbstractC0785Lh.f8811a;
            float f = AbstractC7877pF.f54671h;
            C0648Jh m4472g = AbstractC0785Lh.m4472g(f);
            boolean z2 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object m29325L = c6548fC2.m29325L();
            if (z2 || m29325L == C1472WB.f16785a) {
                m29325L = new C8012rF(z, interfaceC13254te0, 0);
                c6548fC2.m29358j0(m29325L);
            }
            InterfaceC11202h11 m9425d = AbstractC1783b.m9425d(AbstractC13019s81.m34117r(interfaceC11202h11, z, str, null, (InterfaceC13254te0) m29325L, 12), 1.0f);
            float f2 = AbstractC7877pF.f54664a;
            float f3 = AbstractC7877pF.f54665b;
            float f4 = AbstractC7877pF.f54666c;
            InterfaceC11202h11 m2911J = H02.m2911J(AbstractC1783b.m9435n(m9425d, f2, f4, f3, f4), f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(m4472g, c0184Cn, c6548fC2, 54);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m2911J);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C0039Ab c0039Ab = C1276TB.f14537f;
            C90.m1074Z(c6548fC2, m30281a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC2, m29361l, c0039Ab2);
            Integer valueOf = Integer.valueOf(hashCode);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            C90.m1064P(c6548fC2, valueOf, c0039Ab3);
            C6734i3 c6734i3 = C1276TB.f14539h;
            C90.m1070V(c6548fC2, c6734i3);
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC2, m34941E, c0039Ab4);
            if (interfaceC9040He0 == null) {
                c6548fC2.m29337Y(-1597947094);
                c6548fC2.m29367p(false);
            } else {
                c6548fC2.m29337Y(-1597947093);
                float f5 = AbstractC7877pF.f54673j;
                InterfaceC11202h11 m9431j = AbstractC1783b.m9431j(C10713e11.f43760a, f5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5, f5, 2);
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                int hashCode2 = Long.hashCode(c6548fC2.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC2.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC2, m9431j);
                c6548fC2.m29344c0();
                if (c6548fC2.f44762S) {
                    c6548fC2.m29359k(c1081qc);
                } else {
                    c6548fC2.m29364m0();
                }
                C90.m1074Z(c6548fC2, m10735d, c0039Ab);
                C90.m1074Z(c6548fC2, m29361l2, c0039Ab2);
                AbstractC8323vk.m35207r(hashCode2, c6548fC2, c0039Ab3, c6548fC2, c6734i3);
                C90.m1074Z(c6548fC2, m34941E2, c0039Ab4);
                interfaceC9040He0.invoke(new C8604zz(z ? c7726nF.f53074c : c7726nF.f53076e), c6548fC2, 0);
                c6548fC2.m29367p(true);
                c6548fC2.m29367p(false);
            }
            F92 f92 = new F92(z ? c7726nF.f53073b : c7726nF.f53075d, AbstractC7877pF.f54676m, AbstractC7877pF.f54677n, null, AbstractC7877pF.f54679p, AbstractC7877pF.f54670g, AbstractC7877pF.f54678o, 16613240);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                AbstractC12819qw0.m33730a("invalid weight; must be greater than zero");
            }
            Uv2.m7496c(str, new C10762eK0(1.0f, true), f92, null, 0, false, 1, 0, null, c6548fC2, (i3 & 14) | 1572864, 952);
            c6548fC = c6548fC2;
            c6548fC.m29367p(true);
        } else {
            c6548fC = c6548fC2;
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: sF
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC8159tF.m34625c(str, z, c7726nF, interfaceC11202h11, interfaceC9040He0, interfaceC13254te0, (InterfaceC1537XB) obj, Cg2.m1345r0(i | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }
}
