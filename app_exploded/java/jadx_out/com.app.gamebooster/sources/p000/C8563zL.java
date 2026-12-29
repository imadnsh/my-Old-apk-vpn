package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: zL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8563zL extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ InterfaceC13254te0 f61782i;

    /* renamed from: j */
    public final /* synthetic */ boolean f61783j;

    /* renamed from: k */
    public final /* synthetic */ String f61784k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC13254te0 f61785l;

    /* renamed from: m */
    public final /* synthetic */ boolean f61786m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC13254te0 f61787n;

    /* renamed from: o */
    public final /* synthetic */ boolean f61788o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8563zL(InterfaceC13254te0 interfaceC13254te0, boolean z, String str, InterfaceC13254te0 interfaceC13254te02, boolean z2, InterfaceC13254te0 interfaceC13254te03, boolean z3) {
        super(2);
        this.f61782i = interfaceC13254te0;
        this.f61783j = z;
        this.f61784k = str;
        this.f61785l = interfaceC13254te02;
        this.f61786m = z2;
        this.f61787n = interfaceC13254te03;
        this.f61788o = z3;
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
        AbstractC0892NL.m4945n(this.f61782i, this.f61783j, null, FB1.m2174x0(1377272806, new C0891NK(this.f61784k, 1), interfaceC1537XB), interfaceC1537XB, 3072);
        if (!this.f61783j) {
            C11578jK1 m30281a = AbstractC11415iK1.m30281a(AbstractC0785Lh.f8811a, C14046yV0.f61200k, interfaceC1537XB, 0);
            int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, C10713e11.f43760a);
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC2.m29344c0();
            if (c6548fC2.f44762S) {
                c6548fC2.m29359k(c1081qc);
            } else {
                c6548fC2.m29364m0();
            }
            C90.m1074Z(interfaceC1537XB, m30281a, C1276TB.f14537f);
            C90.m1074Z(interfaceC1537XB, m29361l, C1276TB.f14536e);
            C0039Ab c0039Ab = C1276TB.f14538g;
            if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(m33931y))) {
                AbstractC0804Lz.m4602s(m33931y, c6548fC2, m33931y, c0039Ab);
            }
            C90.m1074Z(interfaceC1537XB, m34941E, C1276TB.f14535d);
            AbstractC11188gw2.m29894c(this.f61785l, null, this.f61786m, null, AbstractC0013AB.f100c, interfaceC1537XB, 196608, 26);
            AbstractC11188gw2.m29894c(this.f61787n, null, this.f61788o, null, AbstractC0013AB.f101d, interfaceC1537XB, 196608, 26);
            c6548fC2.m29367p(true);
        }
        return Ti2.f14964a;
    }
}
