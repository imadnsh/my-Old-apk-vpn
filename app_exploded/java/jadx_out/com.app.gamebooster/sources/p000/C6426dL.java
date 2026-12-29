package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: dL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6426dL extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f43310i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC1023PL f43311j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6426dL(InterfaceC1023PL interfaceC1023PL, int i) {
        super(2);
        this.f43310i = i;
        this.f43311j = interfaceC1023PL;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f43310i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        break;
                    }
                }
                C1546XK.f17601a.m8192b(H02.m2908G(C10713e11.f43760a, AbstractC0892NL.f10073e), interfaceC1537XB, ((C1090QL) this.f43311j).m6002a(), 432);
            default:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29314A()) {
                        c6548fC2.m29330R();
                        break;
                    }
                }
                InterfaceC11202h11 m2908G = H02.m2908G(C10713e11.f43760a, AbstractC0892NL.f10072d);
                InterfaceC1023PL interfaceC1023PL = this.f43311j;
                int m6002a = ((C1090QL) interfaceC1023PL).m6002a();
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                boolean m29349f = c6548fC3.m29349f(interfaceC1023PL);
                Object m29325L = c6548fC3.m29325L();
                if (m29349f || m29325L == C1472WB.f16785a) {
                    m29325L = new C6489eL(interfaceC1023PL, 0);
                    c6548fC3.m29358j0(m29325L);
                }
                AbstractC0892NL.m4936e(m2908G, m6002a, (Function1) m29325L, c6548fC3, 6);
                break;
        }
        return Ti2.f14964a;
    }
}
