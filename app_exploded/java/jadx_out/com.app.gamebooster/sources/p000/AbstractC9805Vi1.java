package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Vi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC9805Vi1 {

    /* renamed from: a */
    public static final long f16450a = AbstractC14007yB2.m36029f(2989107754L);

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: a */
    public static final void m7729a(p000.InterfaceC11202h11 r39, p000.C13596vj1 r40, p000.EnumC12289nj1 r41, int r42, float r43, java.lang.String r44, float r45, boolean r46, p000.InterfaceC1537XB r47, int r48, int r49) {
        /*
            Method dump skipped, instructions count: 1269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC9805Vi1.m7729a(h11, vj1, nj1, int, float, java.lang.String, float, boolean, XB, int, int):void");
    }

    /* renamed from: b */
    public static final void m7730b(final String str, final F92 f92, final float f, InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, final int i) {
        int i2;
        F92 f922;
        final InterfaceC11202h11 interfaceC11202h112;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(271895122);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            f922 = f92;
            i2 |= c6548fC.m29349f(f922) ? 32 : 16;
        } else {
            f922 = f92;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29343c(f) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (c6548fC.m29327O(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = (i3 & 896) == 256;
            Object m29325L = c6548fC.m29325L();
            if (z || m29325L == C1472WB.f16785a) {
                m29325L = new C11859l30(f, 4);
                c6548fC.m29358j0(m29325L);
            }
            interfaceC11202h112 = C10713e11.f43760a;
            InterfaceC11202h11 m1307W = Cg2.m1307W(interfaceC11202h112, (Function1) m29325L);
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
            int i4 = i3 & 14;
            V82.m7584b(str, null, 0L, 0L, null, 0L, null, null, 0L, 2, false, 1, 0, F92.m2119a(f922, f16450a, 0L, null, null, 0L, new F12(4.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0, 30), 0L, null, null, 16760830), c6548fC, i4, 3120, 55294);
            V82.m7584b(str, null, 0L, 0L, null, 0L, null, null, 0L, 2, false, 1, 0, F92.m2119a(f92, AbstractC11370i30.f46824g, 0L, null, null, 0L, null, 0L, null, null, 16777214), c6548fC, i4, 3120, 55294);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
            interfaceC11202h112 = interfaceC11202h11;
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new Function2() { // from class: Si1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC9805Vi1.m7730b(str, f92, f, interfaceC11202h112, (InterfaceC1537XB) obj, Cg2.m1345r0(i | 1));
                    return Ti2.f14964a;
                }
            };
        }
    }
}
