package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Hi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0511Hi extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C0374Fi f5940f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0511Hi(C0374Fi c0374Fi, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f5940f = c0374Fi;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0511Hi(this.f5940f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0511Hi c0511Hi = (C0511Hi) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c0511Hi.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f5940f.invoke();
        return Ti2.f14964a;
    }
}
