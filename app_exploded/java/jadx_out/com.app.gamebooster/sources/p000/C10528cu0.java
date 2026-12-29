package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: cu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10528cu0 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C9502Pt0 f42877f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10528cu0(C9502Pt0 c9502Pt0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f42877f = c9502Pt0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C10528cu0(this.f42877f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C10528cu0 c10528cu0 = (C10528cu0) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c10528cu0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        ((C9500Ps0) this.f42877f.f11978o).m5720a();
        return Ti2.f14964a;
    }
}
