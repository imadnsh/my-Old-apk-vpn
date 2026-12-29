package p000;

import java.util.List;
import kotlin.Pair;

/* renamed from: Ad */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0041Ad {

    /* renamed from: a */
    public static final Pair f368a;

    static {
        C12994s00 c12994s00 = C12994s00.f56619a;
        f368a = new Pair(c12994s00, c12994s00);
    }

    /* renamed from: a */
    public static final void m235a(C8380wd c8380wd, List list, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1794596951);
        int i2 = (i & 6) == 0 ? (c6548fC.m29349f(c8380wd) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(list) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C8315vd c8315vd = (C8315vd) list.get(i3);
                InterfaceC9040He0 interfaceC9040He0 = (InterfaceC9040He0) c8315vd.f59219a;
                int i4 = c8315vd.f59220b;
                int i5 = c8315vd.f59221c;
                Object m29325L = c6548fC.m29325L();
                if (m29325L == C1472WB.f16785a) {
                    m29325L = C6741i9.f46936d;
                    c6548fC.m29358j0(m29325L);
                }
                InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) m29325L;
                int hashCode = Long.hashCode(c6548fC.f44763T);
                InterfaceC13119sn1 m29361l = c6548fC.m29361l();
                InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, C10713e11.f43760a);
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
                interfaceC9040He0.invoke(c8380wd.subSequence(i4, i5).f59823b, c6548fC, 0);
                c6548fC.m29367p(true);
            }
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8517yd(c8380wd, list, i, 0);
        }
    }
}
