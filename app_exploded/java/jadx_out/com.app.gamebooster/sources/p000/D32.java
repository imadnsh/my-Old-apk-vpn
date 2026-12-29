package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D32 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ InterfaceC11202h11 f2405i;

    /* renamed from: j */
    public final /* synthetic */ AS1 f2406j;

    /* renamed from: k */
    public final /* synthetic */ long f2407k;

    /* renamed from: l */
    public final /* synthetic */ float f2408l;

    /* renamed from: m */
    public final /* synthetic */ float f2409m;

    /* renamed from: n */
    public final /* synthetic */ C8352wB f2410n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D32(InterfaceC11202h11 interfaceC11202h11, AS1 as1, long j, float f, float f2, C8352wB c8352wB) {
        super(2);
        this.f2405i = interfaceC11202h11;
        this.f2406j = as1;
        this.f2407k = j;
        this.f2408l = f;
        this.f2409m = f2;
        this.f2410n = c8352wB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        int intValue = ((Number) obj2).intValue() & 3;
        Ti2 ti2 = Ti2.f14964a;
        if (intValue == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return ti2;
            }
        }
        long m2480d = G32.m2480d(this.f2407k, this.f2408l, interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC11202h11 m4973c = NP1.m4973c(G32.m2479c(this.f2405i, this.f2406j, m2480d, null, ((InterfaceC2015cR) c6548fC2.m29357j(AbstractC1277TC.f14551h)).mo1656f0(this.f2409m)), false, C9267Lj1.f8861y);
        C32 c32 = new C32(2, null);
        C9279Lp1 c9279Lp1 = S32.f13612a;
        InterfaceC11202h11 then = m4973c.then(new Q32(ti2, null, new R32(c32), 6));
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, then);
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
        this.f2410n.invoke(c6548fC2, 0);
        c6548fC2.m29367p(true);
        return ti2;
    }
}
