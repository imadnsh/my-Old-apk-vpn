package p000;

/* renamed from: iK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC11415iK1 {

    /* renamed from: a */
    public static final C11578jK1 f47065a = new C11578jK1(AbstractC0785Lh.f8811a, C14046yV0.f61200k);

    /* renamed from: a */
    public static final C11578jK1 m30281a(InterfaceC0573Ih interfaceC0573Ih, InterfaceC7718n7 interfaceC7718n7, InterfaceC1537XB interfaceC1537XB, int i) {
        if (AbstractC10379bz0.m10859k(interfaceC0573Ih, AbstractC0785Lh.f8811a) && AbstractC10379bz0.m10859k(interfaceC7718n7, C14046yV0.f61200k)) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            c6548fC.m29337Y(-1073830487);
            c6548fC.m29367p(false);
            return f47065a;
        }
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29337Y(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && c6548fC2.m29349f(interfaceC0573Ih)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !c6548fC2.m29349f(interfaceC7718n7)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object m29325L = c6548fC2.m29325L();
        if (z3 || m29325L == C1472WB.f16785a) {
            m29325L = new C11578jK1(interfaceC0573Ih, interfaceC7718n7);
            c6548fC2.m29358j0(m29325L);
        }
        C11578jK1 c11578jK1 = (C11578jK1) m29325L;
        c6548fC2.m29367p(false);
        return c11578jK1;
    }
}
