package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Gy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0461Gy extends P32 implements Function2 {

    /* renamed from: f */
    public int f5381f;

    /* renamed from: g */
    public /* synthetic */ Object f5382g;

    /* renamed from: h */
    public final /* synthetic */ C0803Ly f5383h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0461Gy(C0803Ly c0803Ly, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f5383h = c0803Ly;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0461Gy c0461Gy = new C0461Gy(this.f5383h, interfaceC8489yF);
        c0461Gy.f5382g = obj;
        return c0461Gy;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0461Gy) create((InterfaceC9981Yp1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f5381f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC9981Yp1 interfaceC9981Yp1 = (InterfaceC9981Yp1) this.f5382g;
            C0803Ly c0803Ly = this.f5383h;
            C7684ma c7684ma = new C7684ma(c0803Ly, 5);
            C7711n0 c7711n0 = new C7711n0(c0803Ly, 3);
            this.f5381f = 1;
            if (AbstractC6633gW.m29782d(interfaceC9981Yp1, c7684ma, c7711n0, this, 5) == enumC1281TG) {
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
