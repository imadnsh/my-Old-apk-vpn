package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: g9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6610g9 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f45400i;

    /* renamed from: j */
    public final /* synthetic */ V31 f45401j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6610g9(V31 v31, int i) {
        super(2);
        this.f45400i = i;
        this.f45401j = v31;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45400i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    Object m29325L = c6548fC.m29325L();
                    if (m29325L == C1472WB.f16785a) {
                        m29325L = C6734i3.f46805o;
                        c6548fC.m29358j0(m29325L);
                    }
                    U51.m7248g(NP1.m4973c(C10713e11.f43760a, false, (Function1) m29325L), (Function2) this.f45401j.getValue(), c6548fC, 0);
                } else {
                    c6548fC.m29330R();
                }
                break;
            default:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29314A()) {
                        c6548fC2.m29330R();
                        break;
                    }
                }
                V31 v31 = this.f45401j;
                if (!AbstractC13814x12.m35599K0((CharSequence) v31.getValue())) {
                    V82.m7584b((String) v31.getValue(), null, 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, interfaceC1537XB2, 0, 0, 131070);
                }
        }
        return Ti2.f14964a;
    }
}
