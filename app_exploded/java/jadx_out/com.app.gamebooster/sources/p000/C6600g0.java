package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: g0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6600g0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45328f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC7442j0 f45329g;

    /* renamed from: h */
    public final /* synthetic */ C8959Fr1 f45330h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6600g0(AbstractC7442j0 abstractC7442j0, C8959Fr1 c8959Fr1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45329g = abstractC7442j0;
        this.f45330h = c8959Fr1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C6600g0(this.f45329g, this.f45330h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C6600g0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45328f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC13004s31 interfaceC13004s31 = this.f45329g.f49683c;
            if (interfaceC13004s31 != null) {
                C9013Gr1 c9013Gr1 = new C9013Gr1(this.f45330h);
                this.f45328f = 1;
                if (((C13167t31) interfaceC13004s31).m34549a(c9013Gr1, this) == enumC1281TG) {
                    return enumC1281TG;
                }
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
