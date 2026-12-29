package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class KK0 {

    /* renamed from: a */
    public static final C13699wK0 f7862a;

    static {
        JK0 jk0 = new JK0(0);
        EnumC8937Fg1 enumC8937Fg1 = EnumC8937Fg1.f4454a;
        f7862a = new C13699wK0(null, 0, false, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, jk0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, AbstractC1676ZI.m8923b(C12505p00.f54523a), AbstractC8978Ga2.m2686b(), 0, new SB0(4), new SB0(5), C12994s00.f56619a, 0, 0, 0, enumC8937Fg1, 0, 0);
    }

    /* renamed from: a */
    public static final HK0 m4108a(int i, InterfaceC1537XB interfaceC1537XB, int i2) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        PH1 ph1 = HK0.f5630w;
        boolean m29345d = ((C6548fC) interfaceC1537XB).m29345d(i) | ((C6548fC) interfaceC1537XB).m29345d(0);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        if (m29345d || m29325L == C1472WB.f16785a) {
            m29325L = new IK0(i, 0);
            c6548fC.m29358j0(m29325L);
        }
        return (HK0) C90.m1071W(objArr, ph1, (InterfaceC13254te0) m29325L, c6548fC, 0);
    }
}
