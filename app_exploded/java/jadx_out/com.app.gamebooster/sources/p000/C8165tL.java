package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: tL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8165tL extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ C13866xM0 f57664i;

    /* renamed from: j */
    public final /* synthetic */ C8754Bx0 f57665j;

    /* renamed from: k */
    public final /* synthetic */ AbstractC6657gt f57666k;

    /* renamed from: l */
    public final /* synthetic */ C7498jt f57667l;

    /* renamed from: m */
    public final /* synthetic */ Function1 f57668m;

    /* renamed from: n */
    public final /* synthetic */ C6525et f57669n;

    /* renamed from: o */
    public final /* synthetic */ Long f57670o;

    /* renamed from: p */
    public final /* synthetic */ C1946bL f57671p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC11588jP1 f57672q;

    /* renamed from: r */
    public final /* synthetic */ C1285TK f57673r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8165tL(C13866xM0 c13866xM0, C8754Bx0 c8754Bx0, AbstractC6657gt abstractC6657gt, C7498jt c7498jt, Function1 function1, C6525et c6525et, Long l, C1946bL c1946bL, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk) {
        super(2);
        this.f57664i = c13866xM0;
        this.f57665j = c8754Bx0;
        this.f57666k = abstractC6657gt;
        this.f57667l = c7498jt;
        this.f57668m = function1;
        this.f57669n = c6525et;
        this.f57670o = l;
        this.f57671p = c1946bL;
        this.f57672q = interfaceC11588jP1;
        this.f57673r = c1285tk;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        InterfaceC11202h11 m4973c = NP1.m4973c(C10713e11.f43760a, false, C7952qL.f55463j);
        C1546XK c1546xk = C1546XK.f17601a;
        C7529kM c7529kM = new C7529kM(new C7897pY(2));
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC2.m29349f(c7529kM);
        C13866xM0 c13866xM0 = this.f57664i;
        boolean m29349f2 = m29349f | c6548fC2.m29349f(c13866xM0);
        Object m29325L = c6548fC2.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29349f2 || m29325L == z81) {
            C1481WK c1481wk = new C1481WK(new C13051sM0(c13866xM0, C8364wN.f59689l));
            MY1 m4049x0 = AbstractC0677K8.m4049x0(400.0f, 5, null);
            float f = KW1.f8015a;
            GW1 gw1 = new GW1(c1481wk, c7529kM, m4049x0);
            c6548fC2.m29358j0(gw1);
            m29325L = gw1;
        }
        GW1 gw12 = (GW1) m29325L;
        boolean m29353h = c6548fC2.m29353h(this.f57665j) | c6548fC2.m29353h(this.f57666k) | c6548fC2.m29349f(this.f57667l) | c6548fC2.m29349f(this.f57668m);
        C6525et c6525et = this.f57669n;
        boolean m29349f3 = m29353h | c6548fC2.m29349f(c6525et) | c6548fC2.m29349f(this.f57670o) | c6548fC2.m29353h(this.f57671p) | c6548fC2.m29349f(this.f57672q) | c6548fC2.m29349f(this.f57673r);
        Object m29325L2 = c6548fC2.m29325L();
        if (m29349f3 || m29325L2 == z81) {
            C8095sL c8095sL = new C8095sL(this.f57665j, this.f57666k, this.f57667l, this.f57668m, c6525et, this.f57670o, this.f57671p, this.f57672q, this.f57673r);
            c6548fC2.m29358j0(c8095sL);
            m29325L2 = c8095sL;
        }
        AbstractC9028Gz0.m2888m(m4973c, c13866xM0, null, null, null, gw12, false, (Function1) m29325L2, c6548fC2, 0);
        return Ti2.f14964a;
    }
}
