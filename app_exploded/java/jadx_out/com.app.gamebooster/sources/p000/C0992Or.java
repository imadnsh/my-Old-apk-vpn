package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Or */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0992Or extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f11172i;

    /* renamed from: j */
    public final /* synthetic */ long f11173j;

    /* renamed from: k */
    public final /* synthetic */ Object f11174k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC8986Ge0 f11175l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0992Or(long j, Object obj, InterfaceC8986Ge0 interfaceC8986Ge0, int i) {
        super(2);
        this.f11172i = i;
        this.f11173j = j;
        this.f11174k = obj;
        this.f11175l = interfaceC8986Ge0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11172i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                    if (c6548fC.m29314A()) {
                        c6548fC.m29330R();
                        break;
                    }
                }
                AbstractC12937rh0.m33911e(this.f11173j, ((C12939rh2) ((C6548fC) interfaceC1537XB).m29357j(AbstractC13102sh2.f57149a)).f56352m, FB1.m2174x0(1327513942, new C1931b7(3, (InterfaceC12947rk1) this.f11174k, (InterfaceC9040He0) this.f11175l), interfaceC1537XB), interfaceC1537XB, 384);
            default:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29314A()) {
                        c6548fC2.m29330R();
                        break;
                    }
                }
                S72.m6647b(this.f11173j, (F92) this.f11174k, (Function2) this.f11175l, interfaceC1537XB2, 0);
        }
        return Ti2.f14964a;
    }
}
