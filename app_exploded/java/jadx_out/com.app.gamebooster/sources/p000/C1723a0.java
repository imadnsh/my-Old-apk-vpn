package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1723a0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f19746f;

    /* renamed from: g */
    public final /* synthetic */ C8959Fr1 f19747g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC13004s31 f19748h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1723a0(InterfaceC8489yF interfaceC8489yF, InterfaceC13004s31 interfaceC13004s31, C8959Fr1 c8959Fr1) {
        super(2, interfaceC8489yF);
        this.f19747g = c8959Fr1;
        this.f19748h = interfaceC13004s31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1723a0(interfaceC8489yF, this.f19748h, this.f19747g);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1723a0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f19746f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C9013Gr1 c9013Gr1 = new C9013Gr1(this.f19747g);
            this.f19746f = 1;
            if (((C13167t31) this.f19748h).m34549a(c9013Gr1, this) == enumC1281TG) {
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
