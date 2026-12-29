package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: hc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11290hc1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f46403f;

    /* renamed from: g */
    public final /* synthetic */ C11127gc1 f46404g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11290hc1(C11127gc1 c11127gc1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f46404g = c11127gc1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11290hc1(this.f46404g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C11290hc1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f46403f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC9490Pn0 interfaceC9490Pn0 = this.f46404g.f45693e;
        this.f46403f = 1;
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        Object m34711c0 = AbstractC13263th0.m34711c0(ExecutorC0554IO.f6345b, new C9790Vb1((C12920rb1) interfaceC9490Pn0, null), this);
        if (m34711c0 != enumC1281TG) {
            m34711c0 = ti2;
        }
        return m34711c0 == enumC1281TG ? enumC1281TG : ti2;
    }
}
