package p000;

import android.view.ViewConfiguration;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class DY1 {

    /* renamed from: a */
    public static final float f2725a = ViewConfiguration.getScrollFriction();

    /* renamed from: a */
    public static final C7529kM m1525a(InterfaceC1537XB interfaceC1537XB) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        InterfaceC2015cR interfaceC2015cR = (InterfaceC2015cR) c6548fC.m29357j(AbstractC1277TC.f14551h);
        boolean m29343c = c6548fC.m29343c(interfaceC2015cR.getDensity());
        Object m29325L = c6548fC.m29325L();
        if (m29343c || m29325L == C1472WB.f16785a) {
            m29325L = new C7529kM(new CY1(interfaceC2015cR));
            c6548fC.m29358j0(m29325L);
        }
        return (C7529kM) m29325L;
    }
}
