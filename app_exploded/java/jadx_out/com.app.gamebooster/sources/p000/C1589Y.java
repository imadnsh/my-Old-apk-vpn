package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Y */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C1589Y extends P32 implements Function2 {

    /* renamed from: f */
    public int f18177f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13004s31 f18178g;

    /* renamed from: h */
    public final /* synthetic */ C8905Er1 f18179h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC1167RU f18180i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1589Y(InterfaceC13004s31 interfaceC13004s31, C8905Er1 c8905Er1, InterfaceC1167RU interfaceC1167RU, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f18178g = interfaceC13004s31;
        this.f18179h = c8905Er1;
        this.f18180i = interfaceC1167RU;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1589Y(this.f18178g, this.f18179h, this.f18180i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1589Y) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f18177f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f18177f = 1;
            if (((C13167t31) this.f18178g).m34549a(this.f18179h, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        InterfaceC1167RU interfaceC1167RU = this.f18180i;
        if (interfaceC1167RU != null) {
            interfaceC1167RU.dispose();
        }
        return Ti2.f14964a;
    }
}
