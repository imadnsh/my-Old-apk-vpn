package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: NK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0891NK extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f10061i;

    /* renamed from: j */
    public final /* synthetic */ String f10062j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0891NK(String str, int i) {
        super(2);
        this.f10061i = i;
        this.f10062j = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f10061i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        break;
                    }
                }
                V82.m7584b(this.f10062j, NP1.m4972b(C10713e11.f43760a, C6734i3.f46798L), 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, interfaceC1537XB, 0, 0, 131068);
            case 1:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29314A()) {
                        c6548fC2.m29330R();
                        break;
                    }
                }
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                String str = this.f10062j;
                boolean m29349f = c6548fC3.m29349f(str);
                Object m29325L = c6548fC3.m29325L();
                if (m29349f || m29325L == C1472WB.f16785a) {
                    m29325L = new C1731a7(str, 4);
                    c6548fC3.m29358j0(m29325L);
                }
                V82.m7584b(str, NP1.m4973c(C10713e11.f43760a, false, (Function1) m29325L), 0L, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, c6548fC3, 0, 0, 131068);
                break;
            default:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC4 = (C6548fC) interfaceC1537XB3;
                    if (c6548fC4.m29314A()) {
                        c6548fC4.m29330R();
                        break;
                    }
                }
                V82.m7584b(this.f10062j, NP1.m4972b(C10713e11.f43760a, C7952qL.f55469p), 0L, 0L, null, 0L, null, new J62(3), 0L, 0, false, 0, 0, null, interfaceC1537XB3, 0, 0, 130556);
        }
        return Ti2.f14964a;
    }
}
