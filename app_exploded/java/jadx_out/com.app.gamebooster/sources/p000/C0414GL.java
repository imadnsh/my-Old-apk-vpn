package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;

/* renamed from: GL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0414GL extends EI0 implements InterfaceC9094Ie0 {

    /* renamed from: i */
    public final /* synthetic */ C8754Bx0 f4892i;

    /* renamed from: j */
    public final /* synthetic */ HK0 f4893j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC1218SG f4894k;

    /* renamed from: l */
    public final /* synthetic */ String f4895l;

    /* renamed from: m */
    public final /* synthetic */ String f4896m;

    /* renamed from: n */
    public final /* synthetic */ int f4897n;

    /* renamed from: o */
    public final /* synthetic */ int f4898o;

    /* renamed from: p */
    public final /* synthetic */ Function1 f4899p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC11588jP1 f4900q;

    /* renamed from: r */
    public final /* synthetic */ C1285TK f4901r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0414GL(C8754Bx0 c8754Bx0, HK0 hk0, InterfaceC1218SG interfaceC1218SG, String str, String str2, int i, int i2, Function1 function1, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk) {
        super(4);
        this.f4892i = c8754Bx0;
        this.f4893j = hk0;
        this.f4894k = interfaceC1218SG;
        this.f4895l = str;
        this.f4896m = str2;
        this.f4897n = i;
        this.f4898o = i2;
        this.f4899p = function1;
        this.f4900q = interfaceC11588jP1;
        this.f4901r = c1285tk;
    }

    @Override // p000.InterfaceC9094Ie0
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj2).intValue();
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 48) == 0) {
            intValue2 |= ((C6548fC) interfaceC1537XB).m29345d(intValue) ? 32 : 16;
        }
        if ((intValue2 & 145) == 144) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        int i = intValue + this.f4892i.f62137a;
        String m29652a = AbstractC6592ft.m29652a(i, 7);
        InterfaceC11202h11 m9430i = AbstractC1783b.m9430i(C10713e11.f43760a, AbstractC0957OL.f10832h, AbstractC0957OL.f10831g);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        boolean m29349f = c6548fC2.m29349f(this.f4893j);
        boolean z = (intValue2 & 112) == 32;
        InterfaceC1218SG interfaceC1218SG = this.f4894k;
        boolean m29353h = z | m29349f | c6548fC2.m29353h(interfaceC1218SG) | c6548fC2.m29349f(this.f4895l) | c6548fC2.m29349f(this.f4896m);
        Object m29325L = c6548fC2.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29353h || m29325L == z81) {
            C0285EL c0285el = new C0285EL(this.f4893j, intValue, interfaceC1218SG, this.f4895l, this.f4896m);
            c6548fC2.m29358j0(c0285el);
            m29325L = c0285el;
        }
        InterfaceC11202h11 m4973c = NP1.m4973c(m9430i, false, (Function1) m29325L);
        boolean z2 = i == this.f4897n;
        boolean z3 = i == this.f4898o;
        Function1 function1 = this.f4899p;
        boolean m29349f2 = c6548fC2.m29349f(function1) | c6548fC2.m29345d(i);
        Object m29325L2 = c6548fC2.m29325L();
        if (m29349f2 || m29325L2 == z81) {
            m29325L2 = new C0350FL(function1, i);
            c6548fC2.m29358j0(m29325L2);
        }
        AbstractC0892NL.m4943l(m4973c, z2, z3, (InterfaceC13254te0) m29325L2, this.f4900q.isSelectableYear(i), String.format(AbstractC0677K8.m4019N(c6548fC2, 2131951967), Arrays.copyOf(new Object[]{m29652a}, 1)), this.f4901r, FB1.m2174x0(882189459, new C0891NK(m29652a, 2), c6548fC2), c6548fC2, 12582912);
        return Ti2.f14964a;
    }
}
