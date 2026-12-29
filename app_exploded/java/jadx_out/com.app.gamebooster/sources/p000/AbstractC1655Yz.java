package p000;

/* renamed from: Yz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1655Yz {

    /* renamed from: a */
    public static final C1734aA f18945a = new C1734aA(AbstractC0785Lh.f8813c, C14046yV0.f61203n);

    /* renamed from: a */
    public static final C1734aA m8779a(InterfaceC0719Kh interfaceC0719Kh, InterfaceC7587l7 interfaceC7587l7, InterfaceC1537XB interfaceC1537XB, int i) {
        if (AbstractC10379bz0.m10859k(interfaceC0719Kh, AbstractC0785Lh.f8813c) && AbstractC10379bz0.m10859k(interfaceC7587l7, C14046yV0.f61203n)) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29337Y(-1446604504);
            c6548fC.m29367p(false);
            return f18945a;
        }
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29337Y(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && c6548fC2.m29349f(interfaceC0719Kh)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !c6548fC2.m29349f(interfaceC7587l7)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object m29325L = c6548fC2.m29325L();
        if (z3 || m29325L == C1472WB.f16785a) {
            m29325L = new C1734aA(interfaceC0719Kh, interfaceC7587l7);
            c6548fC2.m29358j0(m29325L);
        }
        C1734aA c1734aA = (C1734aA) m29325L;
        c6548fC2.m29367p(false);
        return c1734aA;
    }
}
