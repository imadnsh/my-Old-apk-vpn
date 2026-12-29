package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: LN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0763LN extends P32 implements Function2 {

    /* renamed from: f */
    public int f8655f;

    /* renamed from: g */
    public final /* synthetic */ C0830MN f8656g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0763LN(C0830MN c0830mn, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8656g = c0830mn;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0763LN(this.f8656g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0763LN) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8655f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return Ti2.f14964a;
        }
        AbstractC13426uh0.m34954S(obj);
        WE1 we1 = new WE1();
        WE1 we12 = new WE1();
        WE1 we13 = new WE1();
        C0830MN c0830mn = this.f8656g;
        C12577pT1 c12577pT1 = ((C13167t31) c0830mn.f9301a).f57524a;
        C0061Av c0061Av = new C0061Av(we1, we12, we13, c0830mn, 4);
        this.f8655f = 1;
        c12577pT1.collect(c0061Av, this);
        return enumC1281TG;
    }
}
