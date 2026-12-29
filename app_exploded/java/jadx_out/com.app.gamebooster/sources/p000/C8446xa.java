package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: xa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8446xa extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f60443i;

    /* renamed from: j */
    public final /* synthetic */ C13943xq1 f60444j;

    /* renamed from: k */
    public final /* synthetic */ V31 f60445k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8446xa(C13943xq1 c13943xq1, V31 v31, int i) {
        super(2);
        this.f60443i = i;
        this.f60444j = c13943xq1;
        this.f60445k = v31;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f60443i;
        Ti2 ti2 = Ti2.f14964a;
        V31 v31 = this.f60445k;
        C13943xq1 c13943xq1 = this.f60444j;
        int i2 = 0;
        switch (i) {
            case 0:
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Number) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (!c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    c6548fC.m29330R();
                    break;
                } else {
                    Object m29325L = c6548fC.m29325L();
                    Z81 z81 = C1472WB.f16785a;
                    if (m29325L == z81) {
                        m29325L = C6734i3.f46808r;
                        c6548fC.m29358j0(m29325L);
                    }
                    InterfaceC11202h11 m4973c = NP1.m4973c(C10713e11.f43760a, false, (Function1) m29325L);
                    boolean m29353h = c6548fC.m29353h(c13943xq1);
                    Object m29325L2 = c6548fC.m29325L();
                    if (m29353h || m29325L2 == z81) {
                        m29325L2 = new C8245ua(c13943xq1, 1);
                        c6548fC.m29358j0(m29325L2);
                    }
                    InterfaceC11202h11 m34366n = AbstractC13100sh0.m34366n(FB1.m2165o0(m4973c, (Function1) m29325L2), c13943xq1.getCanCalculatePosition() ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    C1602YC c1602yc = AbstractC8514ya.f61241a;
                    Function2 function2 = (Function2) v31.getValue();
                    Object m29325L3 = c6548fC.m29325L();
                    if (m29325L3 == z81) {
                        m29325L3 = C6741i9.f46935c;
                        c6548fC.m29358j0(m29325L3);
                    }
                    InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L3;
                    int hashCode = Long.hashCode(c6548fC.f44763T);
                    InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                    InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m34366n);
                    InterfaceC1340UB.f15274S8.getClass();
                    C1081QC c1081qc = C1276TB.f14533b;
                    c6548fC.m29344c0();
                    if (c6548fC.f44762S) {
                        c6548fC.m29359k(c1081qc);
                    } else {
                        c6548fC.m29364m0();
                    }
                    C90.m1074Z(c6548fC, interfaceC12255nX0, C1276TB.f14537f);
                    C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
                    C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
                    C90.m1070V(c6548fC, C1276TB.f14539h);
                    C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
                    function2.invoke(c6548fC, 0);
                    c6548fC.m29367p(true);
                    break;
                }
            default:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                int intValue2 = ((Number) obj2).intValue();
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                if (!c6548fC2.m29327O(intValue2 & 1, (intValue2 & 3) != 2)) {
                    c6548fC2.m29330R();
                    break;
                } else {
                    AbstractC9028Gz0.m2871b(AbstractC8514ya.f61242b.mo1432a(Boolean.TRUE), FB1.m2174x0(1022273628, new C8446xa(c13943xq1, v31, i2), c6548fC2), c6548fC2, 56);
                    break;
                }
        }
        return ti2;
    }
}
