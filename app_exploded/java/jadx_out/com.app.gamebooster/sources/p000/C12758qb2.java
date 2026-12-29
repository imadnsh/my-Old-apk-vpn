package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: qb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12758qb2 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f55685i;

    /* renamed from: j */
    public final /* synthetic */ InterfaceC13899xb2 f55686j;

    /* renamed from: k */
    public final /* synthetic */ int f55687k;

    /* renamed from: l */
    public final /* synthetic */ long f55688l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12758qb2(int i, InterfaceC13899xb2 interfaceC13899xb2, int i2, long j) {
        super(2);
        this.f55685i = i;
        this.f55686j = interfaceC13899xb2;
        this.f55687k = i2;
        this.f55688l = j;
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
        boolean mo2098g = this.f55686j.mo2098g();
        int i = this.f55685i;
        int i2 = this.f55687k;
        String m35170s = AbstractC13573vb2.m35170s(i, mo2098g, i2, interfaceC1537XB);
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61195f);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        C10713e11 c10713e11 = C10713e11.f43760a;
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, c10713e11);
        InterfaceC1340UB.f15274S8.getClass();
        C1081QC c1081qc = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(c1081qc);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(interfaceC1537XB, m10735d, C1276TB.f14537f);
        C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
            AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
        }
        C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
        boolean m29349f = c6548fC2.m29349f(m35170s);
        Object m29325L = c6548fC2.m29325L();
        if (m29349f || m29325L == C1472WB.f16785a) {
            m29325L = new C1731a7(m35170s, 12);
            c6548fC2.m29358j0(m29325L);
        }
        V82.m7584b(AbstractC6592ft.m29652a(i2, 6), NP1.m4973c(c10713e11, false, (Function1) m29325L), this.f55688l, 0L, null, 0L, null, null, 0L, 0, false, 0, 0, null, interfaceC1537XB, 0, 0, 131064);
        c6548fC2.m29367p(true);
        return Ti2.f14964a;
    }
}
