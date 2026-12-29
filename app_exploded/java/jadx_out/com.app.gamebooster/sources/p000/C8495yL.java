package p000;

import java.time.LocalDate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: yL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8495yL extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f61036i = 1;

    /* renamed from: j */
    public final /* synthetic */ long f61037j;

    /* renamed from: k */
    public final /* synthetic */ C1285TK f61038k;

    /* renamed from: l */
    public final /* synthetic */ Function1 f61039l;

    /* renamed from: m */
    public final /* synthetic */ InterfaceC11588jP1 f61040m;

    /* renamed from: n */
    public final /* synthetic */ Object f61041n;

    /* renamed from: o */
    public final /* synthetic */ Object f61042o;

    /* renamed from: p */
    public final /* synthetic */ Object f61043p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8495yL(AbstractC6657gt abstractC6657gt, long j, C8754Bx0 c8754Bx0, C1285TK c1285tk, InterfaceC11202h11 interfaceC11202h11, Function1 function1, InterfaceC11588jP1 interfaceC11588jP1) {
        super(2);
        this.f61041n = abstractC6657gt;
        this.f61037j = j;
        this.f61042o = c8754Bx0;
        this.f61038k = c1285tk;
        this.f61043p = interfaceC11202h11;
        this.f61039l = function1;
        this.f61040m = interfaceC11588jP1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        HK0 hk0;
        switch (this.f61036i) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC0892NL.m4938g((C7498jt) this.f61041n, this.f61039l, this.f61037j, (Long) this.f61042o, (C1946bL) this.f61043p, this.f61040m, this.f61038k, (InterfaceC1537XB) obj, Cg2.m1345r0(221185));
                break;
            default:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C8754Bx0 c8754Bx0 = (C8754Bx0) this.f61042o;
                AbstractC6657gt abstractC6657gt = (AbstractC6657gt) this.f61041n;
                if ((intValue & 3) == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        break;
                    }
                }
                C6525et mo29857b = abstractC6657gt.mo29857b();
                int i = ((C6722ht) abstractC6657gt).m30135d(LocalDate.of(mo29857b.f44444a, mo29857b.f44445b, 1)).f50446a;
                int i2 = abstractC6657gt.mo29856a(this.f61037j).f50446a;
                HK0 m4108a = KK0.m4108a(Math.max(0, (i2 - c8754Bx0.f62137a) - 3), interfaceC1537XB, 2);
                C1285TK c1285tk = this.f61038k;
                long j = c1285tk.f14628a;
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                Object m29325L = c6548fC2.m29325L();
                Z81 z81 = C1472WB.f16785a;
                if (m29325L == z81) {
                    C1341UC c1341uc = new C1341UC(AbstractC9028Gz0.m2850H(c6548fC2));
                    c6548fC2.m29358j0(c1341uc);
                    m29325L = c1341uc;
                }
                InterfaceC1218SG interfaceC1218SG = ((C1341UC) m29325L).f15276a;
                String m4019N = AbstractC0677K8.m4019N(c6548fC2, 2131951969);
                String m4019N2 = AbstractC0677K8.m4019N(c6548fC2, 2131951970);
                C8940Fi0 c8940Fi0 = new C8940Fi0();
                InterfaceC11202h11 m4973c = NP1.m4973c(AbstractC9028Gz0.m2901z((InterfaceC11202h11) this.f61043p, j, AbstractC6490eM.f44028d), false, C7952qL.f55468o);
                C0510Hh c0510Hh = AbstractC0785Lh.f8815e;
                C0648Jh m4472g = AbstractC0785Lh.m4472g(AbstractC0892NL.f10075g);
                boolean m29349f = c6548fC2.m29349f(c1285tk) | c6548fC2.m29353h(c8754Bx0) | c6548fC2.m29349f(m4108a) | c6548fC2.m29353h(interfaceC1218SG) | c6548fC2.m29349f(m4019N) | c6548fC2.m29349f(m4019N2) | c6548fC2.m29345d(i2) | c6548fC2.m29345d(i) | c6548fC2.m29349f(this.f61039l) | c6548fC2.m29349f(this.f61040m);
                C8754Bx0 c8754Bx02 = (C8754Bx0) this.f61042o;
                Object m29325L2 = c6548fC2.m29325L();
                if (m29349f || m29325L2 == z81) {
                    C0488HL c0488hl = new C0488HL(c8754Bx02, m4108a, interfaceC1218SG, m4019N, m4019N2, i2, i, this.f61039l, this.f61040m, this.f61038k);
                    hk0 = m4108a;
                    c6548fC2.m29358j0(c0488hl);
                    m29325L2 = c0488hl;
                } else {
                    hk0 = m4108a;
                }
                QF0.m5971c(c8940Fi0, m4973c, hk0, null, m4472g, c0510Hh, null, false, (Function1) m29325L2, c6548fC2, 1769472);
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8495yL(C7498jt c7498jt, Function1 function1, long j, Long l, C1946bL c1946bL, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk, int i) {
        super(2);
        this.f61041n = c7498jt;
        this.f61039l = function1;
        this.f61037j = j;
        this.f61042o = l;
        this.f61043p = c1946bL;
        this.f61040m = interfaceC11588jP1;
        this.f61038k = c1285tk;
    }
}
