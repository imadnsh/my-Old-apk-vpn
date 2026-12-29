package p000;

import java.time.Instant;
import kotlin.jvm.functions.Function1;

/* renamed from: rL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8018rL extends EI0 implements InterfaceC9094Ie0 {

    /* renamed from: i */
    public final /* synthetic */ AbstractC6657gt f56070i;

    /* renamed from: j */
    public final /* synthetic */ C7498jt f56071j;

    /* renamed from: k */
    public final /* synthetic */ Function1 f56072k;

    /* renamed from: l */
    public final /* synthetic */ C6525et f56073l;

    /* renamed from: m */
    public final /* synthetic */ Long f56074m;

    /* renamed from: n */
    public final /* synthetic */ C1946bL f56075n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC11588jP1 f56076o;

    /* renamed from: p */
    public final /* synthetic */ C1285TK f56077p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8018rL(AbstractC6657gt abstractC6657gt, C7498jt c7498jt, Function1 function1, C6525et c6525et, Long l, C1946bL c1946bL, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk) {
        super(4);
        this.f56070i = abstractC6657gt;
        this.f56071j = c7498jt;
        this.f56072k = function1;
        this.f56073l = c6525et;
        this.f56074m = l;
        this.f56075n = c1946bL;
        this.f56076o = interfaceC11588jP1;
        this.f56077p = c1285tk;
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        OK0 ok0 = (OK0) obj;
        int intValue = ((Number) obj2).intValue();
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (((C6548fC) interfaceC1537XB).m29349f(ok0) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= ((C6548fC) interfaceC1537XB).m29345d(intValue) ? 32 : 16;
        }
        if ((i & 147) == 146) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        C6722ht c6722ht = (C6722ht) this.f56070i;
        c6722ht.getClass();
        C7498jt c7498jt = this.f56071j;
        if (intValue > 0) {
            c7498jt = c6722ht.m30135d(Instant.ofEpochMilli(c7498jt.f50450e).atZone(C6722ht.f46639d).toLocalDate().plusMonths(intValue));
        }
        C7498jt c7498jt2 = c7498jt;
        C9703Tl1 c9703Tl1 = new C9703Tl1(((PK0) ok0).f11484a);
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
        int m33931y = AbstractC12937rh0.m33931y(interfaceC1537XB);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(interfaceC1537XB, c9703Tl1);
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
        AbstractC0892NL.m4938g(c7498jt2, this.f56072k, this.f56073l.f44447d, this.f56074m, this.f56075n, this.f56076o, this.f56077p, interfaceC1537XB, 221184);
        c6548fC2.m29367p(true);
        return Ti2.f14964a;
    }
}
