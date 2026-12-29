package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Eq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0317Eq extends P32 implements Function2 {

    /* renamed from: f */
    public int f3749f;

    /* renamed from: g */
    public final /* synthetic */ C0453Gq f3750g;

    /* renamed from: h */
    public final /* synthetic */ C8058rl f3751h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0317Eq(C0453Gq c0453Gq, C8058rl c8058rl, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3750g = c0453Gq;
        this.f3751h = c8058rl;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0317Eq(this.f3750g, this.f3751h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0317Eq) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3749f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f3749f = 1;
            if (AbstractC13100sh0.m34368p(this.f3750g, this.f3751h, this) == enumC1281TG) {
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
