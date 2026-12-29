package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O72 extends EI0 implements InterfaceC9040He0 {

    /* renamed from: i */
    public final /* synthetic */ InterfaceC10548d02 f10679i;

    /* renamed from: j */
    public final /* synthetic */ long f10680j;

    /* renamed from: k */
    public final /* synthetic */ F92 f10681k;

    /* renamed from: l */
    public final /* synthetic */ Function2 f10682l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O72(Zd2 zd2, long j, F92 f92, Function2 function2) {
        super(3);
        this.f10679i = zd2;
        this.f10680j = j;
        this.f10681k = f92;
        this.f10682l = function2;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) obj;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= ((C6548fC) interfaceC1537XB).m29349f(interfaceC11202h11) ? 4 : 2;
        }
        if ((intValue & 19) == 18) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC10548d02 interfaceC10548d02 = this.f10679i;
        boolean m29349f = c6548fC2.m29349f(interfaceC10548d02);
        Object m29325L = c6548fC2.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new C0019AH(interfaceC10548d02, 1);
            c6548fC2.m29358j0(m29325L);
        }
        InterfaceC11202h11 m1307W = Cg2.m1307W(interfaceC11202h11, (Function1) m29325L);
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m1307W);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
        C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
        S72.m6647b(this.f10680j, this.f10681k, this.f10682l, c6548fC2, 0);
        c6548fC2.m29367p(true);
        return Ti2.f14964a;
    }
}
