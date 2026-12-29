package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Ey */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0325Ey extends P32 implements Function2 {

    /* renamed from: f */
    public int f3872f;

    /* renamed from: g */
    public final /* synthetic */ C0803Ly f3873g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0325Ey(C0803Ly c0803Ly, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3873g = c0803Ly;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0325Ey(this.f3873g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0325Ey) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3872f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C0803Ly c0803Ly = this.f3873g;
        if (c0803Ly.f9053d) {
            c0803Ly.f9052c.mo2093b(1);
        }
        C0335F7 c0335f7 = c0803Ly.f9052c;
        this.f3872f = 1;
        float m2101j = c0335f7.m2101j(c0335f7.f3993a.mo2094c() == 0 ? c0335f7.f3994b : c0335f7.f3995c);
        C11048g41 c11048g41 = c0335f7.f3997e;
        Z31 z31 = Z31.f18972c;
        C0207D7 c0207d7 = new C0207D7(c0335f7, m2101j, null);
        c11048g41.getClass();
        Object m8934m = AbstractC1676ZI.m8934m(new C10559d41(z31, c11048g41, c0207d7, null), this);
        if (m8934m != enumC1281TG) {
            m8934m = ti2;
        }
        return m8934m == enumC1281TG ? enumC1281TG : ti2;
    }
}
