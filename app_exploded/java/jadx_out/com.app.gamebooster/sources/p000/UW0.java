package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class UW0 {
    static {
        new PM0(C1081QC.f12305M);
    }

    /* renamed from: a */
    public static final void m7321a(C0737Kz c0737Kz, C10944fT1 c10944fT1, C12939rh2 c12939rh2, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        C10944fT1 c10944fT12;
        C12939rh2 c12939rh22;
        C8352wB c8352wB2;
        C10944fT1 c10944fT13;
        C12939rh2 c12939rh23;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-2127166334);
        if (((i | (c6548fC.m29349f(c0737Kz) ? 4 : 2) | 144) & 1171) == 1170 && c6548fC.m29314A()) {
            c6548fC.m29330R();
            c10944fT13 = c10944fT1;
            c12939rh23 = c12939rh2;
            c8352wB2 = c8352wB;
        } else {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                c10944fT12 = (C10944fT1) c6548fC.m29357j(AbstractC11107gT1.f45614a);
                c12939rh22 = (C12939rh2) c6548fC.m29357j(AbstractC13102sh2.f57149a);
            } else {
                c6548fC.m29330R();
                c10944fT12 = c10944fT1;
                c12939rh22 = c12939rh2;
            }
            c6548fC.m29368q();
            InterfaceC9072Hu0 m31480a = AbstractC11576jJ1.m31480a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c6548fC, 0, 7);
            long j = c0737Kz.f8327a;
            boolean m29347e = c6548fC.m29347e(j);
            Object m29325L = c6548fC.m29325L();
            if (m29347e || m29325L == C1472WB.f16785a) {
                m29325L = new C14163z92(j, C8604zz.m36408b(0.4f, j));
                c6548fC.m29358j0(m29325L);
            }
            c8352wB2 = c8352wB;
            AbstractC9028Gz0.m2873c(new C11021fv1[]{AbstractC0868Mz.f9806a.mo1432a(c0737Kz), AbstractC9180Ju0.f7500a.mo1432a(m31480a), AbstractC12393oJ1.f53910a.mo1432a(C0946OA.f10703b), AbstractC11107gT1.f45614a.mo1432a(c10944fT12), A92.f88a.mo1432a((C14163z92) m29325L), AbstractC13102sh2.f57149a.mo1432a(c12939rh22)}, FB1.m2174x0(-1066563262, new C1931b7(8, c12939rh22, c8352wB2), c6548fC), c6548fC, 56);
            c10944fT13 = c10944fT12;
            c12939rh23 = c12939rh22;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0151CH(c0737Kz, c10944fT13, c12939rh23, c8352wB2, i);
        }
    }
}
