package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: b9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1933b9 {

    /* renamed from: a */
    public static final float f21677a;

    /* renamed from: b */
    public static final float f21678b;

    static {
        float f = 25;
        f21677a = f;
        f21678b = (f * 2.0f) / 2.4142137f;
    }

    /* renamed from: a */
    public static final void m10588a(InterfaceC13741wd1 interfaceC13741wd1, InterfaceC11202h11 interfaceC11202h11, final long j, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1776202187);
        int i3 = (c6548fC.m29349f(interfaceC13741wd1) ? 4 : 2) | i | (c6548fC.m29349f(interfaceC11202h11) ? 32 : 16) | 128;
        if (c6548fC.m29327O(i3 & 1, (i3 & 147) != 146)) {
            c6548fC.m29332T();
            if ((i & 1) == 0 || c6548fC.m29376y()) {
                i2 = i3 & (-897);
                j = 9205357640488583168L;
            } else {
                c6548fC.m29330R();
                i2 = i3 & (-897);
            }
            c6548fC.m29368q();
            int i4 = i2 & 14;
            boolean z = i4 == 4;
            Object m29325L = c6548fC.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                m29325L = new C7507k0(interfaceC13741wd1, 8);
                c6548fC.m29358j0(m29325L);
            }
            final InterfaceC11202h11 m4973c = NP1.m4973c(interfaceC11202h11, false, (Function1) m29325L);
            Cg2.m1315c(interfaceC13741wd1, C14046yV0.f61192c, FB1.m2174x0(-1653527038, new Function2() { // from class: W8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    int intValue = ((Integer) obj2).intValue();
                    C6548fC c6548fC2 = (C6548fC) interfaceC1537XB2;
                    if (c6548fC2.m29327O(intValue & 1, (intValue & 3) != 2)) {
                        long j2 = j;
                        InterfaceC11202h11 interfaceC11202h112 = m4973c;
                        if (j2 != 9205357640488583168L) {
                            c6548fC2.m29337Y(-1244013944);
                            InterfaceC11202h11 m9431j = AbstractC1783b.m9431j(interfaceC11202h112, C0625JV.m3802b(j2), C0625JV.m3801a(j2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12);
                            InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, C14046yV0.f61192c);
                            int hashCode = Long.hashCode(c6548fC2.f44763T);
                            InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
                            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m9431j);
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
                            C90.m1064P(c6548fC2, Integer.valueOf(hashCode), C1276TB.f14538g);
                            C90.m1070V(c6548fC2, C1276TB.f14539h);
                            C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
                            AbstractC1933b9.m10589b(null, c6548fC2, 0, 1);
                            c6548fC2.m29367p(true);
                            c6548fC2.m29367p(false);
                        } else {
                            c6548fC2.m29337Y(-1243644858);
                            AbstractC1933b9.m10589b(interfaceC11202h112, c6548fC2, 0, 0);
                            c6548fC2.m29367p(false);
                        }
                    } else {
                        c6548fC2.m29330R();
                    }
                    return Ti2.f14964a;
                }
            }, c6548fC), c6548fC, i4 | 432);
        } else {
            c6548fC.m29330R();
        }
        long j2 = j;
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1534X8(interfaceC13741wd1, interfaceC11202h11, j2, i);
        }
    }

    /* renamed from: b */
    public static final void m10589b(InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        int i3;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        }
        if (c6548fC.m29327O(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                interfaceC11202h11 = C10713e11.f43760a;
            }
            AbstractC9028Gz0.m2892q(c6548fC, AbstractC13426uh0.m34970m(AbstractC1783b.m9434m(interfaceC11202h11, f21678b, f21677a), new C1665Z8(0)));
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1598Y8(interfaceC11202h11, i, i2);
        }
    }
}
