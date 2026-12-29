package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Hv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0524Hv extends P32 implements Function2 {

    /* renamed from: f */
    public int f6082f;

    /* renamed from: g */
    public /* synthetic */ Object f6083g;

    /* renamed from: h */
    public final /* synthetic */ C0587Iv f6084h;

    /* renamed from: i */
    public final /* synthetic */ A90 f6085i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0524Hv(C0587Iv c0587Iv, A90 a90, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6084h = c0587Iv;
        this.f6085i = a90;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0524Hv c0524Hv = new C0524Hv(this.f6084h, this.f6085i, interfaceC8489yF);
        c0524Hv.f6083g = obj;
        return c0524Hv;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0524Hv) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f6082f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f6083g;
            YE1 ye1 = new YE1();
            C0587Iv c0587Iv = this.f6084h;
            InterfaceC13999y90 interfaceC13999y90 = c0587Iv.f3011d;
            C0061Av c0061Av = new C0061Av(ye1, interfaceC1218SG, c0587Iv, this.f6085i, 1);
            this.f6082f = 1;
            if (interfaceC13999y90.collect(c0061Av, this) == enumC1281TG) {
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
