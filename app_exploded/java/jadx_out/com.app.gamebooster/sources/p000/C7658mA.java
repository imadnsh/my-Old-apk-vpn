package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: mA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7658mA extends P32 implements Function2 {

    /* renamed from: f */
    public int f52159f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC13999y90 f52160g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC0481HG f52161h;

    /* renamed from: i */
    public final /* synthetic */ Object f52162i;

    /* renamed from: j */
    public final /* synthetic */ C13786ws1 f52163j;

    /* renamed from: k */
    public final /* synthetic */ A90 f52164k;

    /* renamed from: l */
    public final /* synthetic */ P32 f52165l;

    /* renamed from: m */
    public final /* synthetic */ C10089aB0 f52166m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7658mA(InterfaceC13999y90 interfaceC13999y90, InterfaceC0481HG interfaceC0481HG, Object obj, C13786ws1 c13786ws1, A90 a90, InterfaceC9040He0 interfaceC9040He0, C10089aB0 c10089aB0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f52160g = interfaceC13999y90;
        this.f52161h = interfaceC0481HG;
        this.f52162i = obj;
        this.f52163j = c13786ws1;
        this.f52164k = a90;
        this.f52165l = (P32) interfaceC9040He0;
        this.f52166m = c10089aB0;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7658mA(this.f52160g, this.f52161h, this.f52162i, this.f52163j, this.f52164k, this.f52165l, this.f52166m, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7658mA) create((Ti2) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f52159f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C7590lA c7590lA = new C7590lA(this.f52161h, this.f52162i, this.f52163j, this.f52164k, this.f52165l, this.f52166m);
            this.f52159f = 1;
            if (this.f52160g.collect(c7590lA, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
