package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ob0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12429ob0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f54078f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13004s31 f54079g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC9618Rx0 f54080h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC1167RU f54081i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12429ob0(InterfaceC13004s31 interfaceC13004s31, InterfaceC9618Rx0 interfaceC9618Rx0, InterfaceC1167RU interfaceC1167RU, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f54079g = interfaceC13004s31;
        this.f54080h = interfaceC9618Rx0;
        this.f54081i = interfaceC1167RU;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12429ob0(this.f54079g, this.f54080h, this.f54081i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12429ob0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f54078f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f54078f = 1;
            if (((C13167t31) this.f54079g).m34549a(this.f54080h, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        InterfaceC1167RU interfaceC1167RU = this.f54081i;
        if (interfaceC1167RU != null) {
            interfaceC1167RU.dispose();
        }
        return Ti2.f14964a;
    }
}
