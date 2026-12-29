package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: X6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1532X6 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f17406i;

    /* renamed from: j */
    public final /* synthetic */ Function2 f17407j;

    /* renamed from: k */
    public final /* synthetic */ C8352wB f17408k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1532X6(Function2 function2, C8352wB c8352wB, int i) {
        super(2);
        this.f17406i = i;
        this.f17407j = function2;
        this.f17408k = c8352wB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f17406i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        break;
                    }
                }
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                c6548fC2.m29337Y(1497073862);
                Function2 function2 = this.f17407j;
                if (function2 != null) {
                    function2.invoke(c6548fC2, 0);
                }
                c6548fC2.m29367p(false);
                this.f17408k.invoke(c6548fC2, 0);
            case 1:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC3.m29314A()) {
                        c6548fC3.m29330R();
                        break;
                    }
                }
                AbstractC6411d7.m28727b(AbstractC6411d7.f43094c, AbstractC6411d7.f43095d, FB1.m2174x0(1887135077, new C1532X6(this.f17407j, this.f17408k, 0), interfaceC1537XB2), interfaceC1537XB2, 438);
            case 2:
                InterfaceC1537XB interfaceC1537XB3 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC4 = (C6548fC) interfaceC1537XB3;
                    if (c6548fC4.m29314A()) {
                        c6548fC4.m29330R();
                        break;
                    }
                }
                C6548fC c6548fC5 = (C6548fC) interfaceC1537XB3;
                c6548fC5.m29337Y(-779485335);
                Function2 function22 = this.f17407j;
                if (function22 != null) {
                    function22.invoke(c6548fC5, 0);
                }
                c6548fC5.m29367p(false);
                this.f17408k.invoke(c6548fC5, 0);
            default:
                InterfaceC1537XB interfaceC1537XB4 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC6 = (C6548fC) interfaceC1537XB4;
                    if (c6548fC6.m29314A()) {
                        c6548fC6.m29330R();
                        break;
                    }
                }
                AbstractC6411d7.m28727b(AbstractC1745aL.f19959b, AbstractC1745aL.f19960c, FB1.m2174x0(1241707635, new C1532X6(this.f17407j, this.f17408k, 2), interfaceC1537XB4), interfaceC1537XB4, 438);
        }
        return Ti2.f14964a;
    }
}
