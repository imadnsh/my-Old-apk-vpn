package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: cb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10472cb2 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ C0335F7 f22633i;

    /* renamed from: j */
    public final /* synthetic */ boolean f22634j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10472cb2(C0335F7 c0335f7, boolean z) {
        super(2);
        this.f22633i = c0335f7;
        this.f22634j = z;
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
        int i = AbstractC13573vb2.f59192j.f53714b;
        for (int i2 = 0; i2 < i; i2++) {
            int m32902c = AbstractC13573vb2.f59192j.m32902c(i2);
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            boolean m29345d = c6548fC2.m29345d(i2);
            Object m29325L = c6548fC2.m29325L();
            if (m29345d || m29325L == C1472WB.f16785a) {
                m29325L = new C8151t8(i2, 9);
                c6548fC2.m29358j0(m29325L);
            }
            AbstractC13573vb2.m35164m(NP1.m4973c(C10713e11.f43760a, false, (Function1) m29325L), this.f22633i, m32902c, this.f22634j, c6548fC2, 0);
        }
        return Ti2.f14964a;
    }
}
