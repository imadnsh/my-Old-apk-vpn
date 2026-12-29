package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: c0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1988c0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f22204f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13004s31 f22205g;

    /* renamed from: h */
    public final /* synthetic */ C8959Fr1 f22206h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1988c0(InterfaceC8489yF interfaceC8489yF, InterfaceC13004s31 interfaceC13004s31, C8959Fr1 c8959Fr1) {
        super(2, interfaceC8489yF);
        this.f22205g = interfaceC13004s31;
        this.f22206h = c8959Fr1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C1988c0(interfaceC8489yF, this.f22205g, this.f22206h);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1988c0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f22204f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f22204f = 1;
            if (((C13167t31) this.f22205g).m34549a(this.f22206h, this) == enumC1281TG) {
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
