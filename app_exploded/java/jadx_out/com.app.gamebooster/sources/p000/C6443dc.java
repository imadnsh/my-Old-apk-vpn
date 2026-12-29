package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: dc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6443dc extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ C10645de2 f43463i;

    /* renamed from: j */
    public final /* synthetic */ Object f43464j;

    /* renamed from: k */
    public final /* synthetic */ Function1 f43465k;

    /* renamed from: l */
    public final /* synthetic */ C7969qc f43466l;

    /* renamed from: m */
    public final /* synthetic */ C11930lX1 f43467m;

    /* renamed from: n */
    public final /* synthetic */ C8352wB f43468n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6443dc(C10645de2 c10645de2, Object obj, Function1 function1, C7969qc c7969qc, C11930lX1 c11930lX1, C8352wB c8352wB) {
        super(2);
        this.f43463i = c10645de2;
        this.f43464j = obj;
        this.f43465k = function1;
        this.f43466l = c7969qc;
        this.f43467m = c11930lX1;
        this.f43468n = c8352wB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        int intValue = ((Number) obj2).intValue();
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
            Object m29325L = c6548fC.m29325L();
            Function1 function1 = this.f43465k;
            C7969qc c7969qc = this.f43466l;
            Z81 z81 = C1472WB.f16785a;
            if (m29325L == z81) {
                m29325L = (C6551fF) function1.invoke(c7969qc);
                c6548fC.m29358j0(m29325L);
            }
            C6551fF c6551fF = (C6551fF) m29325L;
            C10645de2 c10645de2 = this.f43463i;
            Xd2 m28850f = c10645de2.m28850f();
            C9433Ol1 c9433Ol1 = c10645de2.f43504d;
            Object mo8230a = m28850f.mo8230a();
            Object obj3 = this.f43464j;
            boolean m29351g = c6548fC.m29351g(AbstractC10379bz0.m10859k(mo8230a, obj3));
            Object m29325L2 = c6548fC.m29325L();
            if (m29351g || m29325L2 == z81) {
                m29325L2 = AbstractC10379bz0.m10859k(c10645de2.m28850f().mo8230a(), obj3) ? P30.f11320b : ((C6551fF) function1.invoke(c7969qc)).f44839b;
                c6548fC.m29358j0(m29325L2);
            }
            P30 p30 = (P30) m29325L2;
            Object m29325L3 = c6548fC.m29325L();
            if (m29325L3 == z81) {
                m29325L3 = new C7620lc(AbstractC10379bz0.m10859k(obj3, c9433Ol1.getValue()));
                c6548fC.m29358j0(m29325L3);
            }
            C7620lc c7620lc = (C7620lc) m29325L3;
            C12342o10 c12342o10 = c6551fF.f44838a;
            boolean m29353h = c6548fC.m29353h(c6551fF);
            Object m29325L4 = c6548fC.m29325L();
            if (m29353h || m29325L4 == z81) {
                m29325L4 = new C1963bc(c6551fF, 0);
                c6548fC.m29358j0(m29325L4);
            }
            InterfaceC11202h11 m1067S = C90.m1067S(C10713e11.f43760a, (InterfaceC9040He0) m29325L4);
            c7620lc.f51663a.setValue(Boolean.valueOf(AbstractC10379bz0.m10859k(obj3, c9433Ol1.getValue())));
            InterfaceC11202h11 then = m1067S.then(c7620lc);
            boolean m29353h2 = c6548fC.m29353h(obj3);
            Object m29325L5 = c6548fC.m29325L();
            if (m29353h2 || m29325L5 == z81) {
                m29325L5 = new C8150t7(obj3, 7);
                c6548fC.m29358j0(m29325L5);
            }
            Function1 function12 = (Function1) m29325L5;
            boolean m29349f = c6548fC.m29349f(p30);
            Object m29325L6 = c6548fC.m29325L();
            if (m29349f || m29325L6 == z81) {
                m29325L6 = new C7711n0(p30, 2);
                c6548fC.m29358j0(m29325L6);
            }
            AbstractC13100sh0.m34349a(c10645de2, function12, then, c12342o10, p30, (Function2) m29325L6, FB1.m2174x0(-143346359, new C2029cc(this.f43467m, obj3, c7969qc, this.f43468n), c6548fC), c6548fC, 12582912);
        } else {
            c6548fC.m29330R();
        }
        return Ti2.f14964a;
    }
}
