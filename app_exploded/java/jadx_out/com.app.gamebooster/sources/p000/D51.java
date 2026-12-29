package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D51 extends P32 implements Function2 {

    /* renamed from: f */
    public int f2421f;

    /* renamed from: g */
    public final /* synthetic */ F51 f2422g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D51(F51 f51, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2422g = f51;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new D51(this.f2422g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((D51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f2421f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        C51 c51 = new C51(this.f2422g, null);
        this.f2421f = 1;
        Object m1100m0 = C90.m1100m0(10000L, c51, this);
        return m1100m0 == enumC1281TG ? enumC1281TG : m1100m0;
    }
}
