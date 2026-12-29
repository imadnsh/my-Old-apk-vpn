package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: bJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10271bJ1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f21745f;

    /* renamed from: g */
    public /* synthetic */ Object f21746g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC9672Sx0 f21747h;

    /* renamed from: i */
    public final /* synthetic */ C0237Da f21748i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10271bJ1(InterfaceC9672Sx0 interfaceC9672Sx0, C0237Da c0237Da, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21747h = interfaceC9672Sx0;
        this.f21748i = c0237Da;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10271bJ1 c10271bJ1 = new C10271bJ1(this.f21747h, this.f21748i, interfaceC8489yF);
        c10271bJ1.f21746g = obj;
        return c10271bJ1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10271bJ1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f21745f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f21746g;
        C12577pT1 c12577pT1 = ((C13167t31) this.f21747h).f57524a;
        Q90 q90 = new Q90(7, this.f21748i, interfaceC1218SG);
        this.f21745f = 1;
        c12577pT1.collect(q90, this);
        return enumC1281TG;
    }
}
