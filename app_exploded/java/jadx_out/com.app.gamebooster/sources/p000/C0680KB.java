package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: KB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0680KB extends P32 implements Function2 {

    /* renamed from: f */
    public int f7725f;

    /* renamed from: g */
    public final /* synthetic */ ScrollCaptureCallbackC0947OB f7726g;

    /* renamed from: h */
    public final /* synthetic */ Runnable f7727h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0680KB(ScrollCaptureCallbackC0947OB scrollCaptureCallbackC0947OB, Runnable runnable, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7726g = scrollCaptureCallbackC0947OB;
        this.f7727h = runnable;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0680KB(this.f7726g, this.f7727h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0680KB) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f7725f;
        Ti2 ti2 = Ti2.f14964a;
        ScrollCaptureCallbackC0947OB scrollCaptureCallbackC0947OB = this.f7726g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C9970Yk0 c9970Yk0 = scrollCaptureCallbackC0947OB.f10720f;
            this.f7725f = 1;
            Object m8673b = c9970Yk0.m8673b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - c9970Yk0.f18802b, this);
            if (m8673b != enumC1281TG) {
                m8673b = ti2;
            }
            if (m8673b == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        ((C9433Ol1) scrollCaptureCallbackC0947OB.f10717c.f58126a).setValue(Boolean.FALSE);
        this.f7727h.run();
        return ti2;
    }
}
