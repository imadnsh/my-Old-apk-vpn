package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UL0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f15344f;

    /* renamed from: g */
    public final /* synthetic */ C10251bA2 f15345g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UL0(C10251bA2 c10251bA2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15345g = c10251bA2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new UL0(this.f15345g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UL0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15344f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C7482jd c7482jd = (C7482jd) this.f15345g.f21692b;
            Float f = new Float(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            MY1 m4049x0 = AbstractC0677K8.m4049x0(400.0f, 1, new Float(0.5f));
            this.f15344f = 1;
            if (AbstractC6490eM.m29068j(c7482jd, f, m4049x0, true, null, this, 8) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
