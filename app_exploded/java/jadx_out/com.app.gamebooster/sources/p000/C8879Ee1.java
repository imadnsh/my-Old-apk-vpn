package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Ee1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8879Ee1 extends P32 implements Function1 {
    public C8879Ee1(InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C8879Ee1(interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C8879Ee1 c8879Ee1 = new C8879Ee1((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c8879Ee1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        return Ti2.f14964a;
    }
}
