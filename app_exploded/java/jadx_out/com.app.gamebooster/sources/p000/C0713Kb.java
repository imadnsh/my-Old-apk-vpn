package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Kb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0713Kb extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C0844Mb f8060f;

    /* renamed from: g */
    public final /* synthetic */ Object f8061g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0713Kb(C0844Mb c0844Mb, Object obj, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f8060f = c0844Mb;
        this.f8061g = obj;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0713Kb(this.f8060f, this.f8061g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C0713Kb c0713Kb = (C0713Kb) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c0713Kb.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C0844Mb c0844Mb = this.f8060f;
        C0844Mb.m4752b(c0844Mb);
        Object m4751a = C0844Mb.m4751a(c0844Mb, this.f8061g);
        c0844Mb.f9412c.f50150b.setValue(m4751a);
        c0844Mb.f9414e.setValue(m4751a);
        return Ti2.f14964a;
    }
}
