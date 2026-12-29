package p000;

import android.graphics.Bitmap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: bb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C1962bb implements Function2 {

    /* renamed from: a */
    public final /* synthetic */ int f21870a;

    /* renamed from: b */
    public final /* synthetic */ Object f21871b;

    /* renamed from: c */
    public final /* synthetic */ Object f21872c;

    /* renamed from: d */
    public final /* synthetic */ Object f21873d;

    public /* synthetic */ C1962bb(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f21870a = i2;
        this.f21871b = obj;
        this.f21873d = obj2;
        this.f21872c = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21870a) {
            case 0:
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) this.f21871b;
                V31 v31 = (V31) this.f21873d;
                C8352wB c8352wB = (C8352wB) this.f21872c;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
                int intValue = ((Integer) obj2).intValue();
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                if (c6548fC.m29327O(intValue & 1, (intValue & 3) != 2)) {
                    Object m29325L = c6548fC.m29325L();
                    if (m29325L == C1472WB.f16785a) {
                        m29325L = new C2026cb(v31, 0);
                        c6548fC.m29358j0(m29325L);
                    }
                    InterfaceC11202h11 m6216N = R81.m6216N(interfaceC11202h11, (Function1) m29325L);
                    InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(true, C14046yV0.f61191b);
                    int hashCode = Long.hashCode(c6548fC.f44763T);
                    InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                    InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, m6216N);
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
                    c8352wB.invoke(c6548fC, 0);
                    c6548fC.m29367p(true);
                } else {
                    c6548fC.m29330R();
                }
                return Ti2.f14964a;
            case 1:
                ((Integer) obj2).getClass();
                Cg2.m1313b((InterfaceC11202h11) this.f21871b, (C12694q82) this.f21873d, (C8352wB) this.f21872c, (InterfaceC1537XB) obj, Cg2.m1345r0(385));
                break;
            case 2:
                ((Integer) obj2).getClass();
                AbstractC8016rJ.m33796g((Js2) this.f21871b, (C8668Ah0) this.f21873d, (Bitmap) this.f21872c, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                R81.m6227c((String) this.f21871b, (String) this.f21873d, (InterfaceC13254te0) this.f21872c, (InterfaceC1537XB) obj, Cg2.m1345r0(1));
                break;
            default:
                VE1 ve1 = (VE1) this.f21871b;
                C11912lO1 c11912lO1 = (C11912lO1) this.f21873d;
                C11423iO1 c11423iO1 = (C11423iO1) this.f21872c;
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                long m32209h = c11912lO1.m32209h(c11912lO1.m32205d(floatValue - ve1.f16160a));
                C11912lO1 c11912lO12 = c11423iO1.f47097a;
                ve1.f16160a += c11912lO1.m32205d(c11912lO1.m32208g(c11912lO12.m32204c(c11912lO12.f51547k, m32209h, 1)));
                break;
        }
        return Ti2.f14964a;
    }

    public /* synthetic */ C1962bb(Object obj, Object obj2, Object obj3, int i) {
        this.f21870a = i;
        this.f21871b = obj;
        this.f21873d = obj2;
        this.f21872c = obj3;
    }
}
