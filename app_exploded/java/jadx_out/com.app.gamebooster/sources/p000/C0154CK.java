package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: CK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0154CK extends P32 implements Function1 {

    /* renamed from: f */
    public int f1787f;

    /* renamed from: g */
    public final /* synthetic */ C9076Hw0 f1788g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0154CK(C9076Hw0 c9076Hw0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f1788g = c9076Hw0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0154CK(this.f1788g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0154CK) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f1787f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC13999y90 data = ((InterfaceC1284TJ) this.f1788g.f6091c).getData();
        this.f1787f = 1;
        Object m1051C = C90.m1051C(data, this);
        return m1051C == enumC1281TG ? enumC1281TG : m1051C;
    }
}
