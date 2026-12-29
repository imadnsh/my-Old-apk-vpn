package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: Ns1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC9393Ns1 {

    /* renamed from: a */
    public static final float f10498a;

    /* renamed from: b */
    public static final float f10499b;

    /* renamed from: c */
    public static final C1154RH f10500c;

    static {
        float f = 10;
        f10498a = f;
        H02.m2911J(NP1.m4973c(C90.m1067S(C10713e11.f43760a, C6669h3.f46001m), true, C9267Lj1.f8856t), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, 1);
        f10499b = AbstractC9447Os1.f11182b - (AbstractC9447Os1.f11181a * 2);
        new C1154RH(0.2f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.8f, 1.0f);
        new C1154RH(0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1.0f);
        new C1154RH(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.65f, 1.0f);
        new C1154RH(0.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.45f, 1.0f);
        f10500c = new C1154RH(0.4f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.2f, 1.0f);
    }

    /* renamed from: a */
    public static final void m5051a(InterfaceC11202h11 interfaceC11202h11, long j, float f, long j2, int i, InterfaceC1537XB interfaceC1537XB, int i2) {
        int i3;
        float f2;
        long j3;
        int i4;
        C6548fC c6548fC;
        InterfaceC11202h11 interfaceC11202h112;
        long j4;
        int i5;
        long j5;
        float f3;
        int i6;
        Float valueOf = Float.valueOf(290.0f);
        Float valueOf2 = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29340a0(-115871647);
        int i7 = i2 | (c6548fC2.m29347e(j) ? 32 : 16) | 25984;
        if ((i7 & 9363) == 9362 && c6548fC2.m29314A()) {
            c6548fC2.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
            f3 = f;
            j5 = j2;
            i6 = i;
            c6548fC = c6548fC2;
        } else {
            c6548fC2.m29332T();
            if ((i2 & 1) == 0 || c6548fC2.m29376y()) {
                i3 = i7 & (-7169);
                f2 = AbstractC9231Ks1.f8245a;
                j3 = C8604zz.f62153f;
                i4 = AbstractC9231Ks1.f8246b;
            } else {
                c6548fC2.m29330R();
                i3 = i7 & (-7169);
                f2 = f;
                j3 = j2;
                i4 = i;
            }
            c6548fC2.m29368q();
            F12 f12 = new F12(((InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h)).mo1656f0(f2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i4, 0, 26);
            int i8 = i4;
            Object m29325L = c6548fC2.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = new C11183gv0();
                c6548fC2.m29358j0(m29325L);
            }
            C11183gv0 c11183gv0 = (C11183gv0) m29325L;
            c11183gv0.m29864a(c6548fC2, 0);
            C12278nf2 c12278nf2 = AbstractC13100sh0.f57140c;
            C0496HT c0496ht = AbstractC1037PY.f11648b;
            C10694dv0 m2899x = AbstractC9028Gz0.m2899x(c11183gv0, 0, 5, c12278nf2, AbstractC0677K8.m4020Q(AbstractC0677K8.m4002A0(6660, 0, c0496ht, 2)), c6548fC2, 33208, 16);
            c6548fC = c6548fC2;
            C10694dv0 m2898w = AbstractC9028Gz0.m2898w(c11183gv0, 286.0f, AbstractC0677K8.m4020Q(AbstractC0677K8.m4002A0(1332, 0, c0496ht, 2)), c6548fC);
            C6454dm c6454dm = new C6454dm(9);
            c6454dm.f43601b = 1332;
            VG0 m28900q = c6454dm.m28900q(valueOf2, 0);
            C1154RH c1154rh = f10500c;
            m28900q.f16173b = c1154rh;
            c6454dm.m28900q(valueOf, 666);
            C10694dv0 m2898w2 = AbstractC9028Gz0.m2898w(c11183gv0, 290.0f, AbstractC0677K8.m4020Q(new WG0(c6454dm)), c6548fC);
            int i9 = i3;
            C6454dm c6454dm2 = new C6454dm(9);
            c6454dm2.f43601b = 1332;
            c6454dm2.m28900q(valueOf2, 666).f16173b = c1154rh;
            c6454dm2.m28900q(valueOf, c6454dm2.f43601b);
            C10694dv0 m2898w3 = AbstractC9028Gz0.m2898w(c11183gv0, 290.0f, AbstractC0677K8.m4020Q(new WG0(c6454dm2)), c6548fC);
            interfaceC11202h112 = interfaceC11202h11;
            InterfaceC11202h11 m9433l = AbstractC1783b.m9433l(NP1.m4973c(interfaceC11202h112, true, new SB0(22)), f10499b);
            boolean m29347e = c6548fC.m29347e(j3) | c6548fC.m29353h(f12) | c6548fC.m29349f(m2899x) | c6548fC.m29349f(m2898w2) | c6548fC.m29349f(m2898w3) | c6548fC.m29349f(m2898w) | ((((i9 & 112) ^ 48) > 32 && c6548fC.m29347e(j)) || (i9 & 48) == 32);
            Object m29325L2 = c6548fC.m29325L();
            if (m29347e || m29325L2 == z81) {
                j4 = j3;
                i5 = 0;
                C9285Ls1 c9285Ls1 = new C9285Ls1(j4, f12, m2899x, m2898w2, m2898w3, m2898w, f2, j);
                c6548fC.m29358j0(c9285Ls1);
                m29325L2 = c9285Ls1;
            } else {
                j4 = j3;
                i5 = 0;
            }
            AbstractC1609YI.m8518a((Function1) m29325L2, m9433l, c6548fC, i5);
            j5 = j4;
            f3 = f2;
            i6 = i8;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C9339Ms1(interfaceC11202h112, j, f3, j5, i6, i2);
        }
    }

    /* renamed from: b */
    public static final void m5052b(InterfaceC0562IW interfaceC0562IW, float f, float f2, long j, F12 f12) {
        float f3 = 2;
        float f4 = f12.f3919a / f3;
        float m33005d = C12417oV1.m33005d(interfaceC0562IW.mo3592b()) - (f3 * f4);
        interfaceC0562IW.mo3599s(j, f, f2, false, AbstractC12937rh0.m33910d(f4, f4), AbstractC14007yB2.m36032i(m33005d, m33005d), f12);
    }
}
