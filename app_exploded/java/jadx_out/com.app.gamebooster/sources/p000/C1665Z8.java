package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.ironsource.mediationsdk.C5179s;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: Z8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1665Z8 implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f19030a;

    public /* synthetic */ C1665Z8(int i) {
        this.f19030a = i;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Ti2 m22976a;
        switch (this.f19030a) {
            case 0:
                InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) obj;
                ((Integer) obj3).getClass();
                C6548fC c6548fC = (C6548fC) ((InterfaceC1537XB) obj2);
                c6548fC.m29337Y(-2126899193);
                long j = ((C14163z92) c6548fC.m29357j(A92.f88a)).f61698a;
                boolean m29347e = c6548fC.m29347e(j);
                Object m29325L = c6548fC.m29325L();
                if (m29347e || m29325L == C1472WB.f16785a) {
                    m29325L = new C1733a9(j, 0);
                    c6548fC.m29358j0(m29325L);
                }
                InterfaceC11202h11 then = interfaceC11202h11.then(AbstractC13426uh0.m34975s(C10713e11.f43760a, (Function1) m29325L));
                c6548fC.m29367p(false);
                return then;
            case 1:
                C7726nF c7726nF = (C7726nF) obj;
                InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
                int intValue = ((Integer) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= ((C6548fC) interfaceC1537XB).m29349f(c7726nF) ? 4 : 2;
                }
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                if (c6548fC2.m29327O(intValue & 1, (intValue & 19) != 18)) {
                    AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(AbstractC1783b.m9426e(AbstractC1783b.m9425d(H02.m2911J(C10713e11.f43760a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, AbstractC7877pF.f54675l, 1), 1.0f), AbstractC7877pF.f54674k), c7726nF.f53074c, AbstractC6490eM.f44028d), c6548fC2, 0);
                } else {
                    c6548fC2.m29330R();
                }
                return Ti2.f14964a;
            case 2:
                InterfaceC1537XB interfaceC1537XB2 = (InterfaceC1537XB) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                AbstractC10379bz0.m10865q((C10297bW1) obj, "it");
                C6548fC c6548fC3 = (C6548fC) interfaceC1537XB2;
                if (c6548fC3.m29327O(intValue2 & 1, (intValue2 & 17) != 16)) {
                    AbstractC1977bq.m10732a(AbstractC9028Gz0.m2901z(AbstractC1783b.m9433l(C10713e11.f43760a, 18), AbstractC11370i30.f46824g, TJ1.f14627a), c6548fC3, 0);
                } else {
                    c6548fC3.m29330R();
                }
                return Ti2.f14964a;
            default:
                m22976a = C5179s.m22976a((EnumC12072mN0) obj, (Integer) obj2, (String) obj3);
                return m22976a;
        }
    }
}
