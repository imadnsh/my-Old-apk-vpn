package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: cc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2029cc extends EI0 implements InterfaceC9040He0 {

    /* renamed from: i */
    public final /* synthetic */ C11930lX1 f22635i;

    /* renamed from: j */
    public final /* synthetic */ Object f22636j;

    /* renamed from: k */
    public final /* synthetic */ C7969qc f22637k;

    /* renamed from: l */
    public final /* synthetic */ C8352wB f22638l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2029cc(C11930lX1 c11930lX1, Object obj, C7969qc c7969qc, C8352wB c8352wB) {
        super(3);
        this.f22635i = c11930lX1;
        this.f22636j = obj;
        this.f22637k = c7969qc;
        this.f22638l = c8352wB;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC1107Qc interfaceC1107Qc = (InterfaceC1107Qc) obj;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= (intValue & 8) == 0 ? ((C6548fC) interfaceC1537XB).m29349f(interfaceC1107Qc) : ((C6548fC) interfaceC1537XB).m29353h(interfaceC1107Qc) ? 4 : 2;
        }
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        if (c6548fC.m29327O(intValue & 1, (intValue & 19) != 18)) {
            C11930lX1 c11930lX1 = this.f22635i;
            boolean m29349f = c6548fC.m29349f(c11930lX1);
            Object obj4 = this.f22636j;
            boolean m29353h = m29349f | c6548fC.m29353h(obj4);
            C7969qc c7969qc = this.f22637k;
            boolean m29353h2 = m29353h | c6548fC.m29353h(c7969qc);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29353h2 || m29325L == z81) {
                m29325L = new C1991c3(c11930lX1, obj4, c7969qc, 2);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC9028Gz0.m2877e(interfaceC1107Qc, (Function1) m29325L, c6548fC);
            O31 o31 = c7969qc.f55691c;
            AbstractC10379bz0.m10863o(interfaceC1107Qc, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
            o31.m5141m(obj4, ((C1175Rc) interfaceC1107Qc).f13235a);
            Object m29325L2 = c6548fC.m29325L();
            if (m29325L2 == z81) {
                m29325L2 = new C7481jc();
                c6548fC.m29358j0(m29325L2);
            }
            this.f22638l.invoke((C7481jc) m29325L2, obj4, c6548fC, 0);
        } else {
            c6548fC.m29330R();
        }
        return Ti2.f14964a;
    }
}
