package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: T */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1264T extends P32 implements Function2 {

    /* renamed from: f */
    public int f14299f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13004s31 f14300g;

    /* renamed from: h */
    public final /* synthetic */ C11479il0 f14301h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1264T(InterfaceC13004s31 interfaceC13004s31, C11479il0 c11479il0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f14300g = interfaceC13004s31;
        this.f14301h = c11479il0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1264T(this.f14300g, this.f14301h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1264T) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f14299f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f14299f = 1;
            if (((C13167t31) this.f14300g).m34549a(this.f14301h, this) == enumC1281TG) {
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
