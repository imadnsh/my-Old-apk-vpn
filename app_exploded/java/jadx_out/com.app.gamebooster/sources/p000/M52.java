package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M52 extends P32 implements Function2 {

    /* renamed from: f */
    public int f9166f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9040He0 f9167g;

    /* renamed from: h */
    public final /* synthetic */ C8851Dr1 f9168h;

    /* renamed from: i */
    public final /* synthetic */ C9765Up1 f9169i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M52(InterfaceC9040He0 interfaceC9040He0, C8851Dr1 c8851Dr1, C9765Up1 c9765Up1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9167g = interfaceC9040He0;
        this.f9168h = c8851Dr1;
        this.f9169i = c9765Up1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new M52(this.f9167g, this.f9168h, this.f9169i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((M52) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f9166f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13089sd1 c13089sd1 = new C13089sd1(this.f9169i.f15746c);
            this.f9166f = 1;
            if (this.f9167g.invoke(this.f9168h, c13089sd1, this) == enumC1281TG) {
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
