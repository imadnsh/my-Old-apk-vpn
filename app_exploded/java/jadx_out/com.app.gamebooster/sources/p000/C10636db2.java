package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: db2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10636db2 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ C12349o31 f43460i;

    /* renamed from: j */
    public final /* synthetic */ C0335F7 f43461j;

    /* renamed from: k */
    public final /* synthetic */ boolean f43462k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10636db2(C12349o31 c12349o31, C0335F7 c0335f7, boolean z) {
        super(2);
        this.f43460i = c12349o31;
        this.f43461j = c0335f7;
        this.f43462k = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10713e11 c10713e11;
        C0335F7 c0335f7;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29337Y(1547046870);
        C12349o31 c12349o31 = this.f43460i;
        int i = c12349o31.f53714b;
        int i2 = 0;
        while (true) {
            c10713e11 = C10713e11.f43760a;
            c0335f7 = this.f43461j;
            if (i2 >= i) {
                break;
            }
            int m32902c = (!c0335f7.f3993a.mo2098g() || c0335f7.f3993a.mo2094c() == 1) ? c12349o31.m32902c(i2) : c12349o31.m32902c(i2) % 12;
            boolean m29345d = c6548fC2.m29345d(i2);
            Object m29325L = c6548fC2.m29325L();
            if (m29345d || m29325L == C1472WB.f16785a) {
                m29325L = new C8151t8(i2, 8);
                c6548fC2.m29358j0(m29325L);
            }
            AbstractC13573vb2.m35164m(NP1.m4973c(c10713e11, false, (Function1) m29325L), c0335f7, m32902c, this.f43462k, c6548fC2, 0);
            i2++;
        }
        c6548fC2.m29367p(false);
        if (c0335f7.f3993a.mo2094c() == 0 && c0335f7.f3993a.mo2098g()) {
            AbstractC13573vb2.m35163l(AbstractC9028Gz0.m2901z(AbstractC1783b.m9433l(AbstractC0492HP.m3101E(c10713e11, EnumC11086gJ0.f45506b), AbstractC8657Ab2.f342a), C8604zz.f62153f, TJ1.f14627a), AbstractC13573vb2.f59184b, FB1.m2174x0(-205464413, new C10472cb2(c0335f7, this.f43462k), c6548fC2), c6548fC2, 432);
        }
        return Ti2.f14964a;
    }
}
