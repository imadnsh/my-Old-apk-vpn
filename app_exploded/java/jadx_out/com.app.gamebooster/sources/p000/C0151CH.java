package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: CH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0151CH extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f1763i;

    /* renamed from: j */
    public final /* synthetic */ Object f1764j;

    /* renamed from: k */
    public final /* synthetic */ Object f1765k;

    /* renamed from: l */
    public final /* synthetic */ Object f1766l;

    /* renamed from: m */
    public final /* synthetic */ Object f1767m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0151CH(C0737Kz c0737Kz, C10944fT1 c10944fT1, C12939rh2 c12939rh2, C8352wB c8352wB, int i) {
        super(2);
        this.f1763i = 2;
        this.f1764j = c0737Kz;
        this.f1765k = c10944fT1;
        this.f1766l = c12939rh2;
        this.f1767m = c8352wB;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object m28847c;
        switch (this.f1763i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    C10645de2 c10645de2 = (C10645de2) this.f1764j;
                    C1963bc c1963bc = new C1963bc((C11952lf2) this.f1765k, 1);
                    C12278nf2 c12278nf2 = AbstractC13100sh0.f57139b;
                    boolean m28851g = c10645de2.m28851g();
                    Z81 z81 = C1472WB.f16785a;
                    if (m28851g) {
                        c6548fC.m29337Y(1666827533);
                        c6548fC.m29367p(false);
                        m28847c = c10645de2.m28847c();
                    } else {
                        c6548fC.m29337Y(1666573488);
                        boolean m29349f = c6548fC.m29349f(c10645de2);
                        m28847c = c6548fC.m29325L();
                        if (m29349f || m28847c == z81) {
                            OW1 m29041J = AbstractC6490eM.m29041J();
                            Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
                            OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
                            try {
                                Object m28847c2 = c10645de2.m28847c();
                                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                                c6548fC.m29358j0(m28847c2);
                                m28847c = m28847c2;
                            } catch (Throwable th) {
                                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                                throw th;
                            }
                        }
                        c6548fC.m29367p(false);
                    }
                    c6548fC.m29337Y(1378811975);
                    Object obj3 = this.f1766l;
                    boolean m10859k = AbstractC10379bz0.m10859k(m28847c, obj3);
                    float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    float f2 = m10859k ? 1.0f : 0.0f;
                    c6548fC.m29367p(false);
                    Float valueOf = Float.valueOf(f2);
                    boolean m29349f2 = c6548fC.m29349f(c10645de2);
                    Object m29325L = c6548fC.m29325L();
                    if (m29349f2 || m29325L == z81) {
                        m29325L = AbstractC11621je0.m31691t(new C0085BH(c10645de2, 0));
                        c6548fC.m29358j0(m29325L);
                    }
                    Object value = ((InterfaceC10548d02) m29325L).getValue();
                    c6548fC.m29337Y(1378811975);
                    if (AbstractC10379bz0.m10859k(value, obj3)) {
                        f = 1.0f;
                    }
                    c6548fC.m29367p(false);
                    Float valueOf2 = Float.valueOf(f);
                    boolean m29349f3 = c6548fC.m29349f(c10645de2);
                    Object m29325L2 = c6548fC.m29325L();
                    if (m29349f3 || m29325L2 == z81) {
                        m29325L2 = AbstractC11621je0.m31691t(new C0085BH(c10645de2, 1));
                        c6548fC.m29358j0(m29325L2);
                    }
                    Zd2 m29499c = AbstractC10971fe2.m29499c(c10645de2, valueOf, valueOf2, (InterfaceC10896f80) c1963bc.invoke(((InterfaceC10548d02) m29325L2).getValue(), c6548fC, 0), c12278nf2, c6548fC, 0);
                    boolean m29349f4 = c6548fC.m29349f(m29499c);
                    Object m29325L3 = c6548fC.m29325L();
                    if (m29349f4 || m29325L3 == z81) {
                        m29325L3 = new C0019AH(m29499c, 0);
                        c6548fC.m29358j0(m29325L3);
                    }
                    InterfaceC11202h11 m1307W = Cg2.m1307W(C10713e11.f43760a, (Function1) m29325L3);
                    C8352wB c8352wB = (C8352wB) this.f1767m;
                    InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61191b);
                    int hashCode = Long.hashCode(c6548fC.f44763T);
                    InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                    InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m1307W);
                    InterfaceC1340UB.f15274S8.getClass();
                    C1081QC c1081qc = C1276TB.f14533b;
                    c6548fC.m29344c0();
                    if (c6548fC.f44762S) {
                        c6548fC.m29359k(c1081qc);
                    } else {
                        c6548fC.m29364m0();
                    }
                    C90.m1074Z(c6548fC, m10735d, C1276TB.f14537f);
                    C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
                    C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
                    C90.m1070V(c6548fC, C1276TB.f14539h);
                    C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
                    c8352wB.invoke(obj3, c6548fC, 0);
                    c6548fC.m29367p(true);
                } else {
                    c6548fC.m29330R();
                }
                return Ti2.f14964a;
            case 1:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Number) obj2).intValue();
                InterfaceC1023PL interfaceC1023PL = (InterfaceC1023PL) this.f1764j;
                if ((intValue2 & 3) == 2) {
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29314A()) {
                        c6548fC2.m29330R();
                        return Ti2.f14964a;
                    }
                }
                C1090QL c1090ql = (C1090QL) interfaceC1023PL;
                Long m6003b = c1090ql.m6003b();
                C1090QL c1090ql2 = (C1090QL) interfaceC1023PL;
                long j = ((C7498jt) c1090ql2.f12412d.getValue()).f50450e;
                int m6002a = c1090ql.m6002a();
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                boolean m29349f5 = c6548fC3.m29349f(interfaceC1023PL);
                Object m29325L4 = c6548fC3.m29325L();
                Z81 z812 = C1472WB.f16785a;
                if (m29349f5 || m29325L4 == z812) {
                    m29325L4 = new C6489eL(interfaceC1023PL, 1);
                    c6548fC3.m29358j0(m29325L4);
                }
                Function1 function1 = (Function1) m29325L4;
                boolean m29349f6 = c6548fC3.m29349f(interfaceC1023PL);
                Object m29325L5 = c6548fC3.m29325L();
                if (m29349f6 || m29325L5 == z812) {
                    m29325L5 = new C6489eL(interfaceC1023PL, 2);
                    c6548fC3.m29358j0(m29325L5);
                }
                AbstractC0892NL.m4942k(m6003b, j, m6002a, function1, (Function1) m29325L5, (AbstractC6657gt) this.f1765k, c1090ql2.f12409a, (C1946bL) this.f1766l, (InterfaceC11588jP1) c1090ql2.f12411c.getValue(), (C1285TK) this.f1767m, c6548fC3, 0);
                return Ti2.f14964a;
            default:
                ((Number) obj2).intValue();
                UW0.m7321a((C0737Kz) this.f1764j, (C10944fT1) this.f1765k, (C12939rh2) this.f1766l, (C8352wB) this.f1767m, (InterfaceC1537XB) obj, Cg2.m1345r0(3073));
                return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0151CH(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        super(2);
        this.f1763i = i;
        this.f1764j = obj;
        this.f1765k = obj2;
        this.f1766l = obj3;
        this.f1767m = obj4;
    }
}
