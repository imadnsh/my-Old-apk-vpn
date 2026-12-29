package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Mr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0860Mr extends P32 implements Function2 {

    /* renamed from: f */
    public int f9687f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC9672Sx0 f9688g;

    /* renamed from: h */
    public final /* synthetic */ C11930lX1 f9689h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0860Mr(InterfaceC9672Sx0 interfaceC9672Sx0, C11930lX1 c11930lX1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9688g = interfaceC9672Sx0;
        this.f9689h = c11930lX1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0860Mr(this.f9688g, this.f9689h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0860Mr) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f9687f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        C12577pT1 c12577pT1 = ((C13167t31) this.f9688g).f57524a;
        C0748L9 c0748l9 = new C0748L9(this.f9689h, 1);
        this.f9687f = 1;
        c12577pT1.collect(c0748l9, this);
        return enumC1281TG;
    }
}
