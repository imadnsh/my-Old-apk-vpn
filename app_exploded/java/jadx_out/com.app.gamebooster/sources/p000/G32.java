package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class G32 {

    /* renamed from: a */
    public static final C1602YC f4762a = new C1602YC(C11972lm1.f51803p);

    /* renamed from: a */
    public static final void m2477a(InterfaceC11202h11 interfaceC11202h11, AS1 as1, long j, float f, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        long m4874a = AbstractC0868Mz.m4874a(j, interfaceC1537XB);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        C1602YC c1602yc = f4762a;
        float f2 = ((C0432GV) c6548fC.m29357j(c1602yc)).f5027a + f;
        AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC0544IE.f6244a.mo1432a(new C8604zz(m4874a)), c1602yc.mo1432a(new C0432GV(f2))}, FB1.m2174x0(-70914509, new D32(interfaceC11202h11, as1, j, f2, 0, c8352wB), c6548fC), c6548fC, 56);
    }

    /* renamed from: b */
    public static final void m2478b(boolean z, InterfaceC13254te0 interfaceC13254te0, InterfaceC11202h11 interfaceC11202h11, boolean z2, AS1 as1, long j, long j2, C0381Fp c0381Fp, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        boolean z3 = (i2 & 8) != 0 ? true : z2;
        long m4874a = (i2 & 64) != 0 ? AbstractC0868Mz.m4874a(j, interfaceC1537XB) : j2;
        float f = 0;
        float f2 = 0;
        C0381Fp c0381Fp2 = (i2 & 512) != 0 ? null : c0381Fp;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        C1602YC c1602yc = f4762a;
        float f3 = ((C0432GV) c6548fC.m29357j(c1602yc)).f5027a + f;
        AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC0544IE.f6244a.mo1432a(new C8604zz(m4874a)), c1602yc.mo1432a(new C0432GV(f3))}, FB1.m2174x0(-1164547968, new F32(interfaceC11202h11, as1, j, f3, c0381Fp2, z, z3, interfaceC13254te0, f2, c8352wB), c6548fC), c6548fC, 56);
    }

    /* renamed from: c */
    public static final InterfaceC11202h11 m2479c(InterfaceC11202h11 interfaceC11202h11, AS1 as1, long j, C0381Fp c0381Fp, float f) {
        InterfaceC11202h11 interfaceC11202h112 = C10713e11.f43760a;
        InterfaceC11202h11 then = interfaceC11202h11.then(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Cg2.m1308X(interfaceC11202h112, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0L, as1, 124895) : interfaceC11202h112);
        if (c0381Fp != null) {
            interfaceC11202h112 = AbstractC1676ZI.m8930i(interfaceC11202h112, c0381Fp.f4534a, c0381Fp.f4535b, as1);
        }
        return R81.m6242s(AbstractC9028Gz0.m2901z(then.then(interfaceC11202h112), j, as1), as1);
    }

    /* renamed from: d */
    public static final long m2480d(long j, float f, InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        C0737Kz c0737Kz = (C0737Kz) c6548fC.m29357j(AbstractC0868Mz.f9806a);
        boolean booleanValue = ((Boolean) c6548fC.m29357j(AbstractC0868Mz.f9807b)).booleanValue();
        long j2 = c0737Kz.f8342p;
        return (C8604zz.m36409c(j, j2) && booleanValue) ? C0432GV.m2636b(f, (float) 0) ? j2 : AbstractC14007yB2.m36036m(C8604zz.m36408b(((((float) Math.log(f + 1)) * 4.5f) + 2.0f) / 100.0f, c0737Kz.f8346t), j2) : j;
    }
}
