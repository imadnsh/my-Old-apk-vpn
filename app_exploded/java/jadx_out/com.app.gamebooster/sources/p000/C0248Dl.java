package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Dl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0248Dl extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f2877f;

    /* renamed from: g */
    public final /* synthetic */ C8590zl f2878g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0248Dl(C8590zl c8590zl, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2878g = c8590zl;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0248Dl c0248Dl = new C0248Dl(this.f2878g, interfaceC8489yF);
        c0248Dl.f2877f = obj;
        return c0248Dl;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0248Dl c0248Dl = (C0248Dl) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c0248Dl.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f2877f;
        PS0.m5634a("OSBackground sync, calling initWithContext", null);
        Ii2 ii2 = AbstractC0624JU.f7177b;
        C8590zl c8590zl = this.f2878g;
        c8590zl.f62013f = AbstractC13263th0.m34687G(interfaceC1218SG, ii2, null, new C0182Cl(c8590zl, null), 2);
        return Ti2.f14964a;
    }
}
