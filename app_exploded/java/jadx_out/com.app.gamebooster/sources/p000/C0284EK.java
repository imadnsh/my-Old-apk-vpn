package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: EK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0284EK extends P32 implements Function1 {

    /* renamed from: f */
    public int f3286f;

    /* renamed from: g */
    public final /* synthetic */ C9076Hw0 f3287g;

    /* renamed from: h */
    public final /* synthetic */ C10037Zq1 f3288h;

    /* renamed from: i */
    public final /* synthetic */ C10037Zq1 f3289i;

    /* renamed from: j */
    public final /* synthetic */ C10037Zq1 f3290j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0284EK(C9076Hw0 c9076Hw0, C10037Zq1 c10037Zq1, C10037Zq1 c10037Zq12, C10037Zq1 c10037Zq13, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f3287g = c9076Hw0;
        this.f3288h = c10037Zq1;
        this.f3289i = c10037Zq12;
        this.f3290j = c10037Zq13;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0284EK(this.f3287g, this.f3288h, this.f3289i, this.f3290j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0284EK) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3286f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1284TJ interfaceC1284TJ = (InterfaceC1284TJ) this.f3287g.f6091c;
        C0221DK c0221dk = new C0221DK(this.f3288h, this.f3289i, this.f3290j, null);
        this.f3286f = 1;
        Object mo142a = interfaceC1284TJ.mo142a(new C10683dr1(c0221dk, null), this);
        return mo142a == enumC1281TG ? enumC1281TG : mo142a;
    }
}
