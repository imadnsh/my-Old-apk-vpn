package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: v82, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13509v82 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C12694q82 f58868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13509v82(C12694q82 c12694q82, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f58868f = c12694q82;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C13509v82(this.f58868f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C13509v82 c13509v82 = (C13509v82) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c13509v82.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f58868f.m33483f();
        return Ti2.f14964a;
    }
}
