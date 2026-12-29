package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: iL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6753iL extends P32 implements Function2 {

    /* renamed from: f */
    public int f47066f;

    /* renamed from: g */
    public final /* synthetic */ C13866xM0 f47067g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6753iL(C13866xM0 c13866xM0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f47067g = c13866xM0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C6753iL(this.f47067g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6753iL) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f47066f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C13866xM0 c13866xM0 = this.f47067g;
                int m4510h = c13866xM0.f60304e.f61775b.m4510h() - 1;
                this.f47066f = 1;
                if (C13866xM0.m35740f(c13866xM0, m4510h, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (IllegalArgumentException unused) {
        }
        return Ti2.f14964a;
    }
}
