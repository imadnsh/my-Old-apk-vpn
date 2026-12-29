package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: aL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1745aL {

    /* renamed from: a */
    public static final C13273tk1 f19958a;

    /* renamed from: b */
    public static final float f19959b;

    /* renamed from: c */
    public static final float f19960c = 12;

    static {
        float f = 8;
        f19958a = H02.m2932d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, f, 3);
        f19959b = f;
    }

    /* renamed from: a */
    public static final void m9238a(InterfaceC13254te0 interfaceC13254te0, C8352wB c8352wB, InterfaceC11202h11 interfaceC11202h11, Function2 function2, AS1 as1, float f, C1285TK c1285tk, C0164CT c0164ct, C8352wB c8352wB2, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C0164CT c0164ct2;
        InterfaceC11202h11 interfaceC11202h112;
        AS1 as12;
        float f2;
        C1285TK c1285tk2;
        InterfaceC11202h11 m9439r;
        C0164CT c0164ct3;
        InterfaceC11202h11 interfaceC11202h113;
        C1285TK c1285tk3;
        AS1 as13;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-36517340);
        int i3 = i | (c6548fC.m29353h(interfaceC13254te0) ? 4 : 2) | 13312384;
        if ((38347923 & i3) == 38347922 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            interfaceC11202h113 = interfaceC11202h11;
            as13 = as1;
            f2 = f;
            c1285tk3 = c1285tk;
            c0164ct3 = c0164ct;
        } else {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                C1546XK c1546xk = C1546XK.f17601a;
                AS1 m29776a = AbstractC11107gT1.m29776a(c6548fC, AbstractC0957OL.f10833i);
                float f3 = C1546XK.f17603c;
                C1546XK c1546xk2 = C1546XK.f17601a;
                C1285TK m8190c = C1546XK.m8190c(c6548fC);
                i2 = i3 & (-3727361);
                c0164ct2 = new C0164CT(3);
                interfaceC11202h112 = C10713e11.f43760a;
                as12 = m29776a;
                f2 = f3;
                c1285tk2 = m8190c;
            } else {
                c6548fC.m29330R();
                i2 = i3 & (-3727361);
                interfaceC11202h112 = interfaceC11202h11;
                as12 = as1;
                f2 = f;
                c1285tk2 = c1285tk;
                c0164ct2 = c0164ct;
            }
            c6548fC.m29368q();
            m9439r = AbstractC1783b.m9439r(interfaceC11202h112, C14046yV0.f61201l, false);
            AbstractC6411d7.m28729d(interfaceC13254te0, m9439r, c0164ct2, FB1.m2174x0(-10625622, new C1611YK(as12, c1285tk2, f2, c8352wB2, function2, c8352wB), c6548fC), c6548fC, (i2 & 14) | 3456);
            c0164ct3 = c0164ct2;
            interfaceC11202h113 = interfaceC11202h112;
            c1285tk3 = c1285tk2;
            as13 = as12;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1678ZK(interfaceC13254te0, c8352wB, interfaceC11202h113, function2, as13, f2, c1285tk3, c0164ct3, c8352wB2, i);
        }
    }
}
