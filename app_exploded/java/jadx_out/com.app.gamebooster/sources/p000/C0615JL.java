package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* renamed from: JL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0615JL extends EI0 implements InterfaceC9040He0 {

    /* renamed from: i */
    public final /* synthetic */ C8352wB f7055i;

    /* renamed from: j */
    public final /* synthetic */ boolean f7056j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0615JL(C8352wB c8352wB, boolean z) {
        super(3);
        this.f7055i = c8352wB;
        this.f7056j = z;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String m4019N;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
        if ((((Number) obj3).intValue() & 17) == 16) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        this.f7055i.invoke(interfaceC1537XB, 0);
        float f = AbstractC0796Lr.f8981d;
        C10713e11 c10713e11 = C10713e11.f43760a;
        AbstractC9028Gz0.m2892q(interfaceC1537XB, AbstractC1783b.m9433l(c10713e11, f));
        C9714Tr0 c9714Tr0 = AbstractC10075a61.f19815g;
        if (c9714Tr0 == null) {
            C9660Sr0 c9660Sr0 = new C9660Sr0("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i = AbstractC11647jm2.f50361a;
            AX1 ax1 = new AX1(C8604zz.f62149b);
            ArrayList arrayList = new ArrayList(32);
            arrayList.add(new C13768wm1(7.0f, 10.0f));
            arrayList.add(new C8841Dm1(5.0f, 5.0f));
            arrayList.add(new C8841Dm1(5.0f, -5.0f));
            arrayList.add(C13116sm1.f57209c);
            C9660Sr0.m6796a(c9660Sr0, arrayList, ax1);
            c9714Tr0 = c9660Sr0.m6797b();
            AbstractC10075a61.f19815g = c9714Tr0;
        }
        boolean z = this.f7056j;
        if (z) {
            C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
            c6548fC2.m29337Y(-1360040181);
            m4019N = AbstractC0677K8.m4019N(interfaceC1537XB, 2131951972);
            c6548fC2.m29367p(false);
        } else {
            C6548fC c6548fC3 = (C6548fC) interfaceC1537XB;
            c6548fC3.m29337Y(-1359945910);
            m4019N = AbstractC0677K8.m4019N(interfaceC1537XB, 2131951976);
            c6548fC3.m29367p(false);
        }
        AbstractC13453uq0.m34995a(c9714Tr0, m4019N, AbstractC12586pY0.m33262E(c10713e11, z ? 180.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), 0L, interfaceC1537XB, 0, 8);
        return Ti2.f14964a;
    }
}
