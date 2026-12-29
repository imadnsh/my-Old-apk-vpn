package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Gq2 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ Nq2 f5303f;

    /* renamed from: g */
    public final /* synthetic */ int f5304g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gq2(Nq2 nq2, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f5303f = nq2;
        this.f5304g = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new Gq2(this.f5303f, this.f5304g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Gq2 gq2 = (Gq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        gq2.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        String m2526h = GD0.m2526h(this.f5304g, "Ping ", "ms");
        Nq2 nq2 = this.f5303f;
        nq2.f10484p = m2526h;
        nq2.m5044f();
        return Ti2.f14964a;
    }
}
