package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: D7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0207D7 extends P32 implements Function1 {

    /* renamed from: f */
    public int f2439f;

    /* renamed from: g */
    public final /* synthetic */ C0335F7 f2440g;

    /* renamed from: h */
    public final /* synthetic */ float f2441h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0207D7(C0335F7 c0335f7, float f, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f2440g = c0335f7;
        this.f2441h = f;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0207D7(this.f2440g, this.f2441h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0207D7) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f2439f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        C0844Mb c0844Mb = this.f2440g.f3996d;
        Float f = new Float(this.f2441h);
        MY1 m4049x0 = AbstractC0677K8.m4049x0(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 7, null);
        this.f2439f = 1;
        Object m4753c = C0844Mb.m4753c(c0844Mb, f, m4049x0, this);
        return m4753c == enumC1281TG ? enumC1281TG : m4753c;
    }
}
