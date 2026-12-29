package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: h82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11224h82 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C12694q82 f46126f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11224h82(C12694q82 c12694q82, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f46126f = c12694q82;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C11224h82(this.f46126f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C11224h82 c11224h82 = (C11224h82) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c11224h82.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f46126f.f55334B = false;
        return Ti2.f14964a;
    }
}
