package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Fv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0387Fv extends P32 implements Function2 {

    /* renamed from: f */
    public int f4638f;

    /* renamed from: g */
    public final /* synthetic */ C0587Iv f4639g;

    /* renamed from: h */
    public final /* synthetic */ A90 f4640h;

    /* renamed from: i */
    public final /* synthetic */ Object f4641i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0387Fv(C0587Iv c0587Iv, A90 a90, Object obj, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4639g = c0587Iv;
        this.f4640h = a90;
        this.f4641i = obj;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0387Fv(this.f4639g, this.f4640h, this.f4641i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0387Fv) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4638f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            ?? r4 = this.f4639g.f6690e;
            this.f4638f = 1;
            if (r4.invoke(this.f4640h, this.f4641i, this) == enumC1281TG) {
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
