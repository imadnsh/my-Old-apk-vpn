package p000;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.compose.p003ui.draw.AbstractC1789a;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: WP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1486WP {

    /* renamed from: a */
    public static final C8687Aq1 f16934a;

    static {
        f16934a = new C8687Aq1((14 & 1) == 0, KO1.f7891a, true);
    }

    /* renamed from: a */
    public static final void m7934a(InterfaceC12691q72 interfaceC12691q72, C10242b72 c10242b72, InterfaceC1537XB interfaceC1537XB, int i) {
        Context context;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1904307118);
        int i2 = (c6548fC.m29349f(interfaceC12691q72) ? 4 : 2) | i | (c6548fC.m29353h(c10242b72) ? 32 : 16);
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                c6548fC.m29337Y(-1009482584);
                context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
                c6548fC.m29367p(false);
            } else {
                c6548fC.m29337Y(-1009433480);
                c6548fC.m29367p(false);
                context = null;
            }
            boolean m29353h = c6548fC.m29353h(c10242b72) | ((i2 & 14) == 4) | c6548fC.m29353h(context);
            Object m29325L = c6548fC.m29325L();
            if (m29353h || m29325L == C1472WB.f16785a) {
                m29325L = new C0567Ib(c10242b72, context, interfaceC12691q72, 5);
                c6548fC.m29358j0(m29325L);
            }
            AbstractC8159tF.m34624b(null, null, (Function1) m29325L, c6548fC, 0, 3);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C6719hq(interfaceC12691q72, c10242b72, i, 5);
        }
    }

    /* renamed from: b */
    public static final void m7935b(final int i, final long j, InterfaceC1537XB interfaceC1537XB, final int i2) {
        final int i3;
        int i4;
        ND1 m29369r;
        Function2 function2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (c6548fC.m29345d(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= c6548fC.m29347e(j) ? 32 : 16;
        }
        if (c6548fC.m29327O(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) c6548fC.m29357j(AbstractC1010P8.f11357b);
            boolean m29349f = ((i4 & 14) == 4) | c6548fC.m29349f(context);
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (m29349f || m29325L == z81) {
                m29325L = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                c6548fC.m29358j0(m29325L);
            }
            int intValue = ((Number) m29325L).intValue();
            if (intValue == -1) {
                m29369r = c6548fC.m29369r();
                if (m29369r != null) {
                    final int i5 = 0;
                    function2 = new Function2() { // from class: UP
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    AbstractC1486WP.m7935b(i3, j, interfaceC1537XB2, Cg2.m1345r0(i2 | 1));
                                    break;
                                default:
                                    AbstractC1486WP.m7935b(i3, j, interfaceC1537XB2, Cg2.m1345r0(i2 | 1));
                                    break;
                            }
                            return Ti2.f14964a;
                        }
                    };
                    m29369r.f9985d = function2;
                }
                return;
            }
            AbstractC11317hl1 m8497F = AbstractC1609YI.m8497F(intValue, c6548fC, 0);
            boolean z = (i4 & 112) == 32;
            Object m29325L2 = c6548fC.m29325L();
            if (z || m29325L2 == z81) {
                m29325L2 = j == 16 ? null : new C1054Po(j, 5);
                c6548fC.m29358j0(m29325L2);
            }
            AbstractC1977bq.m10732a(AbstractC1789a.m9451a(AbstractC1783b.m9433l(C10713e11.f43760a, AbstractC7877pF.f54673j), m8497F, null, C1739aF.f19907b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (AbstractC0262Dz) m29325L2, 22), c6548fC, 0);
        } else {
            c6548fC.m29330R();
        }
        m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            final int i6 = 1;
            function2 = new Function2() { // from class: UP
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i62 = i6;
                    InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj;
                    ((Integer) obj2).getClass();
                    switch (i62) {
                        case 0:
                            AbstractC1486WP.m7935b(i, j, interfaceC1537XB2, Cg2.m1345r0(i2 | 1));
                            break;
                        default:
                            AbstractC1486WP.m7935b(i, j, interfaceC1537XB2, Cg2.m1345r0(i2 | 1));
                            break;
                    }
                    return Ti2.f14964a;
                }
            };
            m29369r.f9985d = function2;
        }
    }

    /* renamed from: c */
    public static final void m7936c(InterfaceC12691q72 interfaceC12691q72, InterfaceC10405c72 interfaceC10405c72, InterfaceC13254te0 interfaceC13254te0, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? c6548fC.m29349f(interfaceC12691q72) : c6548fC.m29353h(interfaceC12691q72) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? c6548fC.m29349f(interfaceC10405c72) : c6548fC.m29353h(interfaceC10405c72) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c6548fC.m29353h(interfaceC13254te0) ? 256 : 128;
        }
        boolean z = false;
        if (c6548fC.m29327O(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && c6548fC.m29349f(interfaceC10405c72));
            Object m29325L = c6548fC.m29325L();
            Z81 z81 = C1472WB.f16785a;
            if (z2 || m29325L == z81) {
                m29325L = new C12906rV0(new K71(new C1401V9(10, interfaceC10405c72, interfaceC13254te0), 10));
                c6548fC.m29358j0(m29325L);
            }
            C12906rV0 c12906rV0 = (C12906rV0) m29325L;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && c6548fC.m29353h(interfaceC12691q72))) {
                z = true;
            }
            Object m29325L2 = c6548fC.m29325L();
            if (z || m29325L2 == z81) {
                m29325L2 = new C6552fG(interfaceC12691q72, 3);
                c6548fC.m29358j0(m29325L2);
            }
            AbstractC8514ya.m36159a(c12906rV0, (InterfaceC13254te0) m29325L2, f16934a, FB1.m2174x0(1315155414, new C6719hq(6, interfaceC10405c72, interfaceC12691q72), c6548fC), c6548fC, 3456, 0);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C0712Ka(interfaceC12691q72, interfaceC10405c72, interfaceC13254te0, i, 5);
        }
    }

    /* renamed from: d */
    public static final void m7937d(InterfaceC11202h11 interfaceC11202h11, C8352wB c8352wB, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(1392105195);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29353h(c8352wB) ? 32 : 16;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 19) != 18)) {
            AbstractC10369bv2.m10780b(interfaceC11202h11, AbstractC12362o72.f53768a, c8352wB, c6548fC, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1694Za(interfaceC11202h11, c8352wB, i, 2);
        }
    }
}
