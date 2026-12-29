package p000;

import android.content.Context;
import android.content.res.Configuration;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.InterfaceC5463ze;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* renamed from: vb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC13573vb2 {

    /* renamed from: d */
    public static final float f59186d;

    /* renamed from: e */
    public static final float f59187e;

    /* renamed from: i */
    public static final C12349o31 f59191i;

    /* renamed from: j */
    public static final C12349o31 f59192j;

    /* renamed from: k */
    public static final float f59193k;

    /* renamed from: a */
    public static final float f59183a = 101;

    /* renamed from: b */
    public static final float f59184b = 69;

    /* renamed from: c */
    public static final float f59185c = 36;

    /* renamed from: f */
    public static final float f59188f = 74;

    /* renamed from: g */
    public static final float f59189g = 48;

    /* renamed from: h */
    public static final C12349o31 f59190h = AbstractC13474ux0.m35013a(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);

    static {
        float f = 24;
        f59186d = f;
        f59187e = f;
        C12349o31 m35013a = AbstractC13474ux0.m35013a(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        f59191i = m35013a;
        C12349o31 c12349o31 = new C12349o31(m35013a.f53714b);
        int[] iArr = m35013a.f53713a;
        int i = m35013a.f53714b;
        for (int i2 = 0; i2 < i; i2++) {
            c12349o31.m32900a((iArr[i2] % 12) + 12);
        }
        f59192j = c12349o31;
        f59193k = 12;
    }

    /* renamed from: a */
    public static final void m35152a(InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-934561141);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c6548fC.m29349f(interfaceC13899xb2) : c6548fC.m29353h(interfaceC13899xb2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            AbstractC9028Gz0.m2873c(new C11021fv1[]{V82.f16074a.mo1432a(AbstractC13102sh2.m34380a(c6548fC, AbstractC8657Ab2.f359r)), AbstractC1277TC.f14557n.mo1432a(EnumC10270bJ0.f21742a)}, FB1.m2174x0(-477913269, new C1931b7(10, interfaceC13899xb2, c9896Xa2), c6548fC), c6548fC, 56);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C10309bb2(interfaceC13899xb2, c9896Xa2, i, 0);
        }
    }

    /* renamed from: b */
    public static final void m35153b(C0335F7 c0335f7, C9896Xa2 c9896Xa2, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1170157036);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(c0335f7) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29351g(z) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C90.m1079c(c0335f7.f3993a.mo2094c() == 1 ? f59190h : f59191i, AbstractC13426uh0.m34976t(AbstractC1783b.m9433l(AbstractC9028Gz0.m2901z(C10713e11.f43760a, c9896Xa2.f17761a, TJ1.f14627a).then(new C0261Dy(c0335f7, z, c0335f7.f3993a.mo2094c())), AbstractC8657Ab2.f342a), new C6471e3(22, c0335f7, c9896Xa2)), AbstractC0677K8.m4002A0(200, 0, null, 6), null, FB1.m2174x0(-1022006568, new C10962fb2(c9896Xa2, c0335f7, z), c6548fC), c6548fC, 24960);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11125gb2(c0335f7, c9896Xa2, z, i);
        }
    }

    /* renamed from: c */
    public static final void m35154c(InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        boolean z;
        boolean z2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(755539561);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c6548fC.m29349f(interfaceC13899xb2) : c6548fC.m29353h(interfaceC13899xb2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8814d, C14046yV0.f61203n, c6548fC, 6);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            C10713e11 c10713e11 = C10713e11.f43760a;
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
            C90.m1074Z(c6548fC, m8779a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab3);
            }
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            m35152a(interfaceC13899xb2, c9896Xa2, c6548fC, i2 & 126);
            c6548fC.m29337Y(919638492);
            if (interfaceC13899xb2.mo2098g()) {
                z = true;
                z2 = false;
            } else {
                int i3 = i2;
                z2 = false;
                InterfaceC11202h11 m2913L = H02.m2913L(c10713e11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f59193k, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                int hashCode2 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m2913L);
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
                int i4 = i3 << 3;
                m35155d(AbstractC1783b.m9434m(c10713e11, AbstractC8657Ab2.f347f, AbstractC8657Ab2.f346e), interfaceC13899xb2, c9896Xa2, c6548fC, (i4 & 896) | (i4 & 112) | 6);
                z = true;
                c6548fC.m29367p(true);
            }
            c6548fC.m29367p(z2);
            c6548fC.m29367p(z);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C10309bb2(interfaceC13899xb2, c9896Xa2, i, 1);
        }
    }

    /* renamed from: d */
    public static final void m35155d(InterfaceC11202h11 interfaceC11202h11, InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, InterfaceC1537XB interfaceC1537XB, int i) {
        InterfaceC11202h11 interfaceC11202h112;
        int i2;
        C9896Xa2 c9896Xa22;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1261215927);
        if ((i & 6) == 0) {
            interfaceC11202h112 = interfaceC11202h11;
            i2 = (c6548fC.m29349f(interfaceC11202h112) ? 4 : 2) | i;
        } else {
            interfaceC11202h112 = interfaceC11202h11;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? c6548fC.m29349f(interfaceC13899xb2) : c6548fC.m29353h(interfaceC13899xb2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            c9896Xa22 = c9896Xa2;
            i2 |= c6548fC.m29349f(c9896Xa22) ? 256 : 128;
        } else {
            c9896Xa22 = c9896Xa2;
        }
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = C6741i9.f46943k;
                c6548fC.m29358j0(m29325L);
            }
            AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC, AbstractC8657Ab2.f353l);
            AbstractC10379bz0.m10863o(m29776a, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            SJ1 sj1 = (SJ1) m29776a;
            float f = (float) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            m35157f(interfaceC11202h112, interfaceC13899xb2, c9896Xa22, (InterfaceC12255nX0) m29325L, SJ1.m6677a(sj1, null, new C0498HV(f), new C0498HV(f), null, 9), SJ1.m6677a(sj1, new C0498HV(f), null, null, new C0498HV(f), 6), c6548fC, (i2 & 896) | (i2 & 14) | 3072 | (i2 & 112));
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12103mb2(interfaceC11202h11, interfaceC13899xb2, c9896Xa2, i, 0);
        }
    }

    /* renamed from: e */
    public static final void m35156e(C0335F7 c0335f7, InterfaceC11202h11 interfaceC11202h11, C9896Xa2 c9896Xa2, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1432307537);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(c0335f7) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29351g(z) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
        } else {
            c6548fC.m29332T();
            if ((i & 1) != 0 && !c6548fC.m29376y()) {
                c6548fC.m29330R();
            }
            c6548fC.m29368q();
            interfaceC11202h112 = interfaceC11202h11;
            InterfaceC11202h11 m2913L = H02.m2913L(interfaceC11202h112, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f59186d, 7);
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8811a, C14046yV0.f61201l, c6548fC, 48);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m2913L);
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
            int i3 = i2 & 14;
            int i4 = i2 >> 3;
            int i5 = i3 | (i4 & 112);
            m35154c(c0335f7, c9896Xa2, c6548fC, i5);
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC1783b.m9437p(C10713e11.f43760a, f59185c));
            m35153b(c0335f7, c9896Xa2, z, c6548fC, i5 | (i4 & 896));
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12431ob2(c0335f7, interfaceC11202h112, c9896Xa2, z, i, 0);
        }
    }

    /* renamed from: f */
    public static final void m35157f(InterfaceC11202h11 interfaceC11202h11, InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, InterfaceC12255nX0 interfaceC12255nX0, SJ1 sj1, SJ1 sj12, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        SJ1 sj13;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1374241901);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? c6548fC.m29349f(interfaceC13899xb2) : c6548fC.m29353h(interfaceC13899xb2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(interfaceC12255nX0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            sj13 = sj1;
            i2 |= c6548fC.m29349f(sj13) ? 16384 : 8192;
        } else {
            sj13 = sj1;
        }
        if ((196608 & i) == 0) {
            i2 |= c6548fC.m29349f(sj12) ? 131072 : C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i3 = i2;
        if ((74899 & i3) == 74898 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            float f = AbstractC8657Ab2.f348g;
            AX1 ax1 = new AX1(c9896Xa2.f17764d);
            AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC, AbstractC8657Ab2.f353l);
            AbstractC10379bz0.m10863o(m29776a, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            SJ1 sj14 = (SJ1) m29776a;
            String m4019N = AbstractC0677K8.m4019N(c6548fC, 2131952005);
            boolean m29349f = c6548fC.m29349f(m4019N);
            Object m29325L = c6548fC.m29325L();
            Object obj = C1472WB.f16785a;
            if (m29349f || m29325L == obj) {
                m29325L = new C1731a7(m4019N, 10);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC11202h11 m8930i = AbstractC1676ZI.m8930i(NP1.m4973c(NP1.m4973c(interfaceC11202h11, false, (Function1) m29325L), false, new NL1(14)), f, ax1, sj14);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m8930i);
            InterfaceC1340UB.f15274S8.getClass();
            InterfaceC13254te0 interfaceC13254te0 = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(interfaceC13254te0);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC12255nX0, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            boolean z = !interfaceC13899xb2.mo2100i();
            int i4 = i3 & 112;
            boolean z2 = i4 == 32 || ((i3 & 64) != 0 && c6548fC.m29353h(interfaceC13899xb2));
            Object m29325L2 = c6548fC.m29325L();
            if (z2 || m29325L2 == obj) {
                m29325L2 = new C12595pb2(0, interfaceC13899xb2);
                c6548fC.m29358j0(m29325L2);
            }
            int i5 = (i3 << 3) & 7168;
            m35159h(z, sj13, (InterfaceC13254te0) m29325L2, c9896Xa2, AbstractC0211DB.f2504a, c6548fC, ((i3 >> 9) & 112) | 24576 | i5);
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC9028Gz0.m2901z(AbstractC0492HP.m3101E(C10713e11.f43760a, "Spacer").then(new C10862ew2(2.0f)).then(AbstractC1783b.f20567c), c9896Xa2.f17764d, AbstractC6490eM.f44028d));
            boolean mo2100i = interfaceC13899xb2.mo2100i();
            boolean z3 = i4 == 32 || ((i3 & 64) != 0 && c6548fC.m29353h(interfaceC13899xb2));
            Object m29325L3 = c6548fC.m29325L();
            if (z3 || m29325L3 == obj) {
                m29325L3 = new C12595pb2(1, interfaceC13899xb2);
                c6548fC.m29358j0(m29325L3);
            }
            m35159h(mo2100i, sj12, (InterfaceC13254te0) m29325L3, c9896Xa2, AbstractC0211DB.f2505b, c6548fC, ((i3 >> 12) & 112) | 24576 | i5);
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1041Pc(interfaceC11202h11, interfaceC13899xb2, c9896Xa2, interfaceC12255nX0, sj1, sj12, i);
        }
    }

    /* renamed from: g */
    public static final void m35158g(InterfaceC13899xb2 interfaceC13899xb2, InterfaceC11202h11 interfaceC11202h11, C9896Xa2 c9896Xa2, int i, InterfaceC1537XB interfaceC1537XB, int i2) {
        int i3;
        int i4;
        C9896Xa2 c9896Xa22;
        InterfaceC11202h11 interfaceC11202h112;
        C9896Xa2 c9896Xa23;
        InterfaceC11202h11 interfaceC11202h113;
        C9896Xa2 c9896Xa24;
        int i5;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-619286452);
        int i6 = i2 | (c6548fC.m29353h(interfaceC13899xb2) ? 4 : 2) | InterfaceC5463ze.c.f38402d;
        if ((i6 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC11202h113 = interfaceC11202h11;
            c9896Xa24 = c9896Xa2;
            i5 = i;
        } else {
            c6548fC.m29332T();
            if ((i2 & 1) == 0 || c6548fC.m29376y()) {
                C9896Xa2 m3130n = AbstractC0492HP.m3130n(c6548fC);
                Configuration configuration = (Configuration) c6548fC.m29357j(AbstractC1010P8.f11356a);
                i3 = configuration.screenHeightDp < configuration.screenWidthDp ? 0 : 1;
                i4 = i6 & (-8065);
                c9896Xa22 = m3130n;
                interfaceC11202h112 = C10713e11.f43760a;
            } else {
                c6548fC.m29330R();
                interfaceC11202h112 = interfaceC11202h11;
                i3 = i;
                i4 = i6 & (-8065);
                c9896Xa22 = c9896Xa2;
            }
            c6548fC.m29368q();
            Object systemService = ((Context) c6548fC.m29357j(AbstractC1010P8.f11357b)).getSystemService("accessibility");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            Object obj = (AccessibilityManager) systemService;
            boolean m29351g = c6548fC.m29351g(true) | c6548fC.m29351g(true);
            Object m29325L = c6548fC.m29325L();
            Object obj2 = C1472WB.f16785a;
            if (m29351g || m29325L == obj2) {
                m29325L = new FP0();
                c6548fC.m29358j0(m29325L);
            }
            FP0 fp0 = (FP0) m29325L;
            XN0 xn0 = (XN0) c6548fC.m29357j(AQ0.f216a);
            boolean m29349f = c6548fC.m29349f(fp0) | c6548fC.m29353h(obj);
            Object m29325L2 = c6548fC.m29325L();
            if (m29349f || m29325L2 == obj2) {
                m29325L2 = new C6471e3(0, fp0, obj);
                c6548fC.m29358j0(m29325L2);
            }
            Function1 function1 = (Function1) m29325L2;
            boolean m29349f2 = c6548fC.m29349f(fp0) | c6548fC.m29353h(obj);
            Object m29325L3 = c6548fC.m29325L();
            if (m29349f2 || m29325L3 == obj2) {
                m29325L3 = new C6539f3(0, fp0, obj);
                c6548fC.m29358j0(m29325L3);
            }
            AbstractC14007yB2.m36031h(xn0, function1, (InterfaceC13254te0) m29325L3, c6548fC, 0);
            boolean z = (i4 & 14) == 4 || c6548fC.m29349f(interfaceC13899xb2);
            Object m29325L4 = c6548fC.m29325L();
            if (z || m29325L4 == obj2) {
                m29325L4 = new C0335F7(interfaceC13899xb2);
                c6548fC.m29358j0(m29325L4);
            }
            C0335F7 c0335f7 = (C0335F7) m29325L4;
            if (i3 == 1) {
                c6548fC.m29337Y(-337235422);
                c9896Xa23 = c9896Xa22;
                m35162k(c0335f7, interfaceC11202h112, c9896Xa23, !((Boolean) fp0.getValue()).booleanValue(), c6548fC, 48);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(-337036960);
                c9896Xa23 = c9896Xa22;
                m35156e(c0335f7, interfaceC11202h112, c9896Xa23, !((Boolean) fp0.getValue()).booleanValue(), c6548fC, 48);
                c6548fC.m29367p(false);
            }
            interfaceC11202h113 = interfaceC11202h112;
            c9896Xa24 = c9896Xa23;
            i5 = i3;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12103mb2(interfaceC13899xb2, interfaceC11202h113, c9896Xa24, i5, i2);
        }
    }

    /* renamed from: h */
    public static final void m35159h(boolean z, SJ1 sj1, InterfaceC13254te0 interfaceC13254te0, C9896Xa2 c9896Xa2, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        SJ1 sj12;
        InterfaceC13254te0 interfaceC13254te02;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1937408098);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29351g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            sj12 = sj1;
            i2 |= c6548fC.m29349f(sj12) ? 32 : 16;
        } else {
            sj12 = sj1;
        }
        if ((i & 384) == 0) {
            interfaceC13254te02 = interfaceC13254te0;
            i2 |= c6548fC.m29353h(interfaceC13254te02) ? 256 : 128;
        } else {
            interfaceC13254te02 = interfaceC13254te0;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            long j = z ? c9896Xa2.f17769i : c9896Xa2.f17770j;
            long j2 = z ? c9896Xa2.f17767g : c9896Xa2.f17768h;
            InterfaceC11202h11 then = new C10862ew2(z ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : 1.0f).then(AbstractC1783b.f20567c);
            boolean z2 = (i2 & 14) == 4;
            Object m29325L = c6548fC.m29325L();
            if (z2 || m29325L == C1472WB.f16785a) {
                m29325L = new C12921rb2(z);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC11202h11 m4973c = NP1.m4973c(then, false, (Function1) m29325L);
            float f = 0;
            U51.m7247f(interfaceC13254te02, m4973c, false, sj12, AbstractC0796Lr.m4556b(j2, j, c6548fC, 12), new C13273tk1(f, f, f, f), c8352wB, c6548fC, ((i2 >> 6) & 14) | 12582912 | ((i2 << 6) & 7168) | ((i2 << 15) & 1879048192), 356);
            c6548fC = c6548fC;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C13084sb2(z, sj1, interfaceC13254te0, c9896Xa2, c8352wB, i);
        }
    }

    /* renamed from: i */
    public static final void m35160i(InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        boolean z;
        boolean z2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(2054675515);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c6548fC.m29349f(interfaceC13899xb2) : c6548fC.m29353h(interfaceC13899xb2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8814d, C14046yV0.f61200k, c6548fC, 6);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            C10713e11 c10713e11 = C10713e11.f43760a;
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
            C90.m1074Z(c6548fC, m30281a, c0039Ab);
            C0039Ab c0039Ab2 = C1276TB.f14536e;
            C90.m1074Z(c6548fC, m29361l, c0039Ab2);
            C0039Ab c0039Ab3 = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab3);
            }
            C0039Ab c0039Ab4 = C1276TB.f14535d;
            C90.m1074Z(c6548fC, m34941E, c0039Ab4);
            m35152a(interfaceC13899xb2, c9896Xa2, c6548fC, i2 & 126);
            c6548fC.m29337Y(-709485014);
            if (interfaceC13899xb2.mo2098g()) {
                z = true;
                z2 = false;
            } else {
                int i3 = i2;
                z2 = false;
                InterfaceC11202h11 m2913L = H02.m2913L(c10713e11, f59193k, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                int hashCode2 = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l2 = c6548fC.m29361l();
                InterfaceC11202h11 m34941E2 = AbstractC13426uh0.m34941E(c6548fC, m2913L);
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
                int i4 = i3 << 3;
                m35161j(AbstractC1783b.m9434m(c10713e11, AbstractC8657Ab2.f350i, AbstractC8657Ab2.f349h), interfaceC13899xb2, c9896Xa2, c6548fC, (i4 & 896) | (i4 & 112) | 6);
                z = true;
                c6548fC.m29367p(true);
            }
            c6548fC.m29367p(z2);
            c6548fC.m29367p(z);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C10309bb2(interfaceC13899xb2, c9896Xa2, i, 2);
        }
    }

    /* renamed from: j */
    public static final void m35161j(InterfaceC11202h11 interfaceC11202h11, InterfaceC13899xb2 interfaceC13899xb2, C9896Xa2 c9896Xa2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C9896Xa2 c9896Xa22;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1898918107);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? c6548fC.m29349f(interfaceC13899xb2) : c6548fC.m29353h(interfaceC13899xb2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            c9896Xa22 = c9896Xa2;
            i2 |= c6548fC.m29349f(c9896Xa22) ? 256 : 128;
        } else {
            c9896Xa22 = c9896Xa2;
        }
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            Object m29325L = c6548fC.m29325L();
            if (m29325L == C1472WB.f16785a) {
                m29325L = C6741i9.f46944l;
                c6548fC.m29358j0(m29325L);
            }
            AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC, AbstractC8657Ab2.f353l);
            AbstractC10379bz0.m10863o(m29776a, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            SJ1 sj1 = (SJ1) m29776a;
            SJ1 m29777b = AbstractC11107gT1.m29777b(sj1);
            float f = (float) FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            m35157f(interfaceC11202h11, interfaceC13899xb2, c9896Xa22, (InterfaceC12255nX0) m29325L, m29777b, SJ1.m6677a(sj1, new C0498HV(f), new C0498HV(f), null, null, 12), c6548fC, (i2 & 14) | 3072 | (i2 & 112) | (i2 & 896));
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12103mb2(interfaceC11202h11, interfaceC13899xb2, c9896Xa2, i, 2);
        }
    }

    /* renamed from: k */
    public static final void m35162k(C0335F7 c0335f7, InterfaceC11202h11 interfaceC11202h11, C9896Xa2 c9896Xa2, boolean z, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1249591487);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29353h(c0335f7) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(interfaceC11202h11) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29349f(c9896Xa2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c6548fC.m29351g(z) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            c6548fC.m29332T();
            if ((i & 1) != 0 && !c6548fC.m29376y()) {
                c6548fC.m29330R();
            }
            c6548fC.m29368q();
            InterfaceC11202h11 m4973c = NP1.m4973c(interfaceC11202h11, false, C9267Lj1.f8841F);
            C1734aA m8779a = AbstractC1655Yz.m8779a(AbstractC0785Lh.f8813c, C14046yV0.f61204o, c6548fC, 48);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m4973c);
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
            int i3 = i2 & 14;
            int i4 = i2 >> 3;
            int i5 = i3 | (i4 & 112);
            m35160i(c0335f7, c9896Xa2, c6548fC, i5);
            float f = f59185c;
            C10713e11 c10713e11 = C10713e11.f43760a;
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC1783b.m9426e(c10713e11, f));
            m35153b(c0335f7, c9896Xa2, z, c6548fC, (i4 & 896) | i5);
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC1783b.m9426e(c10713e11, f59186d));
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12431ob2(c0335f7, interfaceC11202h11, c9896Xa2, z, i, 1);
        }
    }

    /* renamed from: l */
    public static final void m35163l(InterfaceC11202h11 interfaceC11202h11, float f, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1548175696);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29343c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            boolean z = (i2 & 112) == 32;
            Object m29325L = c6548fC.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                m29325L = new C10004Za2(f);
                c6548fC.m29358j0(m29325L);
            }
            InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L;
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            int i3 = (((((i2 << 3) & 112) | ((i2 >> 6) & 14)) << 6) & 896) | 6;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, interfaceC12255nX0, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC.f44762S || !AbstractC10379bz0.m10859k(c6548fC.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            c8352wB.invoke(c6548fC, Integer.valueOf((i3 >> 6) & 14));
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C10146ab2(interfaceC11202h11, f, c8352wB, i);
        }
    }

    /* renamed from: m */
    public static final void m35164m(InterfaceC11202h11 interfaceC11202h11, C0335F7 c0335f7, int i, boolean z, InterfaceC1537XB interfaceC1537XB, int i2) {
        int i3;
        boolean z2;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-206784607);
        if ((i2 & 6) == 0) {
            i3 = (c6548fC2.m29349f(interfaceC11202h11) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= c6548fC2.m29353h(c0335f7) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= c6548fC2.m29345d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            z2 = z;
            i3 |= c6548fC2.m29351g(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i3 & 1171) == 1170 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            c6548fC = c6548fC2;
        } else {
            float f = AbstractC8657Ab2.f342a;
            F92 m34380a = AbstractC13102sh2.m34380a(c6548fC2, 1);
            float mo1656f0 = ((InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h)).mo1656f0(f59188f);
            Object m29325L = c6548fC2.m29325L();
            Object obj = C1472WB.f16785a;
            if (m29325L == obj) {
                m29325L = AbstractC11621je0.m31648I(new C13089sd1(0L));
                c6548fC2.m29358j0(m29325L);
            }
            V31 v31 = (V31) m29325L;
            Object m29325L2 = c6548fC2.m29325L();
            if (m29325L2 == obj) {
                m29325L2 = AbstractC11621je0.m31648I(new C14125yx0(0L));
                c6548fC2.m29358j0(m29325L2);
            }
            V31 v312 = (V31) m29325L2;
            Object m29325L3 = c6548fC2.m29325L();
            if (m29325L3 == obj) {
                Object c1341uc = new C1341UC(AbstractC9028Gz0.m2850H(c6548fC2));
                c6548fC2.m29358j0(c1341uc);
                m29325L3 = c1341uc;
            }
            InterfaceC1218SG interfaceC1218SG = ((C1341UC) m29325L3).f15276a;
            InterfaceC13899xb2 interfaceC13899xb2 = c0335f7.f3993a;
            String m35170s = m35170s(interfaceC13899xb2.mo2094c(), interfaceC13899xb2.mo2098g(), i, c6548fC2);
            String m29652a = AbstractC6592ft.m29652a(i, 7);
            boolean m10859k = interfaceC13899xb2.mo2094c() == 1 ? AbstractC10379bz0.m10859k(AbstractC6592ft.m29652a(interfaceC13899xb2.mo2097f(), 7), m29652a) : AbstractC10379bz0.m10859k(AbstractC6592ft.m29652a(interfaceC13899xb2.mo2099h(), 7), m29652a);
            C0250Dn c0250Dn = C14046yV0.f61195f;
            D02 d02 = AbstractC9726Tx0.f15097a;
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(interfaceC11202h11.then(C13810x01.f60064a), f59189g);
            Object m29325L4 = c6548fC2.m29325L();
            if (m29325L4 == obj) {
                m29325L4 = new C6471e3(21, v312, v31);
                c6548fC2.m29358j0(m29325L4);
            }
            InterfaceC11202h11 m3477b0 = IK1.m3477b0(R81.m6216N(m9433l, (Function1) m29325L4), true, null);
            boolean m29353h = c6548fC2.m29353h(interfaceC1218SG) | c6548fC2.m29353h(c0335f7) | c6548fC2.m29343c(mo1656f0) | ((i3 & 7168) == 2048) | c6548fC2.m29351g(m10859k);
            Object m29325L5 = c6548fC2.m29325L();
            if (m29353h || m29325L5 == obj) {
                Object c11614jb2 = new C11614jb2(m10859k, interfaceC1218SG, c0335f7, mo1656f0, z2, v31, v312);
                c6548fC2.m29358j0(c11614jb2);
                m29325L5 = c11614jb2;
            }
            InterfaceC11202h11 m4973c = NP1.m4973c(m3477b0, true, (Function1) m29325L5);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
            int hashCode = Long.hashCode(c6548fC2.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m4973c);
            InterfaceC1340UB.f15274S8.getClass();
            InterfaceC13254te0 interfaceC13254te0 = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(interfaceC13254te0);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
            C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
                AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
            }
            C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
            boolean m29349f = c6548fC2.m29349f(m35170s);
            Object m29325L6 = c6548fC2.m29325L();
            if (m29349f || m29325L6 == obj) {
                m29325L6 = new C1731a7(m35170s, 9);
                c6548fC2.m29358j0(m29325L6);
            }
            V82.m7584b(m29652a, NP1.m4972b(C10713e11.f43760a, (Function1) m29325L6), 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m34380a, c6548fC2, 0, 0, 65532);
            c6548fC = c6548fC2;
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11777kb2(interfaceC11202h11, c0335f7, i, z, i2);
        }
    }

    /* renamed from: n */
    public static final void m35165n(InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(2100674302);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && c6548fC.m29314A()) {
            c6548fC.m29330R();
        } else {
            F92 m2119a = F92.m2119a((F92) c6548fC.m29357j(V82.f16074a), 0L, 0L, null, null, 0L, null, 0L, null, new C12892rO0(C12402oO0.f53963b, 17, 0), 15695871);
            InterfaceC11202h11 m4972b = NP1.m4972b(interfaceC11202h11, C9267Lj1.f8840E);
            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61195f);
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m4972b);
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
            V82.m7584b(":", null, AbstractC0868Mz.m4876c(c6548fC, AbstractC9194Ka2.f8059a), 0L, null, 0L, null, null, 0L, 0, false, 0, 0, m2119a, c6548fC, 6, 0, 65530);
            c6548fC = c6548fC;
            c6548fC.m29367p(true);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C11940lb2(interfaceC11202h11, i);
        }
    }

    /* renamed from: o */
    public static final void m35166o(InterfaceC11202h11 interfaceC11202h11, int i, InterfaceC13899xb2 interfaceC13899xb2, int i2, C9896Xa2 c9896Xa2, InterfaceC1537XB interfaceC1537XB, int i3) {
        int i4;
        int i5;
        C6548fC c6548fC;
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-1148055889);
        if ((i3 & 6) == 0) {
            i4 = (c6548fC2.m29349f(interfaceC11202h11) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 = i;
            i4 |= c6548fC2.m29345d(i5) ? 32 : 16;
        } else {
            i5 = i;
        }
        if ((i3 & 384) == 0) {
            i4 |= (i3 & 512) == 0 ? c6548fC2.m29349f(interfaceC13899xb2) : c6548fC2.m29353h(interfaceC13899xb2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= c6548fC2.m29345d(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= c6548fC2.m29349f(c9896Xa2) ? 16384 : 8192;
        }
        if ((i4 & 9363) == 9362 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            c6548fC = c6548fC2;
        } else {
            boolean z = interfaceC13899xb2.mo2094c() == i2;
            String m4019N = AbstractC0677K8.m4019N(c6548fC2, i2 == 0 ? 2131951998 : 2131952002);
            long j = z ? c9896Xa2.f17771k : c9896Xa2.f17772l;
            long j2 = z ? c9896Xa2.f17773m : c9896Xa2.f17774n;
            boolean m29349f = c6548fC2.m29349f(m4019N);
            Object m29325L = c6548fC2.m29325L();
            Object obj = C1472WB.f16785a;
            if (m29349f || m29325L == obj) {
                m29325L = new C1731a7(m4019N, 11);
                c6548fC2.m29358j0(m29325L);
            }
            InterfaceC11202h11 m4973c = NP1.m4973c(interfaceC11202h11, true, (Function1) m29325L);
            AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC2, AbstractC8657Ab2.f358q);
            boolean z2 = ((i4 & 7168) == 2048) | ((i4 & 896) == 256 || ((i4 & 512) != 0 && c6548fC2.m29353h(interfaceC13899xb2)));
            Object m29325L2 = c6548fC2.m29325L();
            if (z2 || m29325L2 == obj) {
                m29325L2 = new C0350FL(i2, interfaceC13899xb2);
                c6548fC2.m29358j0(m29325L2);
            }
            c6548fC = c6548fC2;
            G32.m2478b(z, (InterfaceC13254te0) m29325L2, m4973c, false, m29776a, j, 0L, null, FB1.m2174x0(-1477282471, new C12758qb2(i2, interfaceC13899xb2, i5, j2), c6548fC2), c6548fC, 0, 1992);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C12478or0(interfaceC11202h11, i, interfaceC13899xb2, i2, c9896Xa2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m35167p(p000.C0335F7 r12, float r13, float r14, float r15, boolean r16, long r17, p000.AbstractC0017AF r19) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13573vb2.m35167p(F7, float, float, float, boolean, long, AF):java.lang.Object");
    }

    /* renamed from: q */
    public static final long m35168q(C0335F7 c0335f7) {
        float f = 2;
        float f2 = AbstractC8657Ab2.f344c / f;
        InterfaceC13899xb2 interfaceC13899xb2 = c0335f7.f3993a;
        float cos = ((float) Math.cos(((Number) c0335f7.f3996d.m4754d()).floatValue())) * ((((interfaceC13899xb2.mo2098g() && interfaceC13899xb2.mo2100i() && interfaceC13899xb2.mo2094c() == 0) ? f59184b : f59183a) - f2) + f2);
        float f3 = AbstractC8657Ab2.f342a / f;
        return (Float.floatToRawIntBits(cos + f3) << 32) | (Float.floatToRawIntBits((r2 * ((float) Math.sin(((Number) c0335f7.f3996d.m4754d()).floatValue()))) + f3) & 4294967295L);
    }

    /* renamed from: r */
    public static final void m35169r(InterfaceC13899xb2 interfaceC13899xb2, float f, float f2, float f3, long j) {
        if (interfaceC13899xb2.mo2094c() == 0 && interfaceC13899xb2.mo2098g()) {
            interfaceC13899xb2.mo2092a(((float) Math.hypot((double) (((float) ((int) (j >> 32))) - f), (double) (((float) ((int) (j & 4294967295L))) - f2))) < f3);
        }
    }

    /* renamed from: s */
    public static final String m35170s(int i, boolean z, int i2, InterfaceC1537XB interfaceC1537XB) {
        int i3 = i == 1 ? 2131952003 : z ? 2131951997 : 2131951999;
        Object[] objArr = {Integer.valueOf(i2)};
        String m4019N = AbstractC0677K8.m4019N(interfaceC1537XB, i3);
        Locale locale = ((Configuration) ((C6548fC) interfaceC1537XB).m29357j(AbstractC1010P8.f11356a)).getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        Object[] copyOf = Arrays.copyOf(objArr, 1);
        return String.format(locale, m4019N, Arrays.copyOf(copyOf, copyOf.length));
    }

    /* renamed from: t */
    public static final C14223zb2 m35171t(int i, int i2, C6548fC c6548fC) {
        Object[] objArr = new Object[0];
        PH1 ph1 = new PH1(C14061yb2.f61289j, C9267Lj1.f8842G);
        boolean m29345d = c6548fC.m29345d(i) | c6548fC.m29345d(i2);
        Object m29325L = c6548fC.m29325L();
        if (m29345d || m29325L == C1472WB.f16785a) {
            m29325L = new C13410ub2(i, i2);
            c6548fC.m29358j0(m29325L);
        }
        return (C14223zb2) C90.m1072X(objArr, ph1, (InterfaceC13254te0) m29325L, c6548fC, 0, 4);
    }
}
