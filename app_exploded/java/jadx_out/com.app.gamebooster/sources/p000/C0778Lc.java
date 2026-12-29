package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Lc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0778Lc extends P32 implements Function2 {

    /* renamed from: f */
    public int f8784f;

    /* renamed from: g */
    public /* synthetic */ Object f8785g;

    /* renamed from: h */
    public final /* synthetic */ C10645de2 f8786h;

    /* renamed from: i */
    public final /* synthetic */ V31 f8787i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0778Lc(C10645de2 c10645de2, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8786h = c10645de2;
        this.f8787i = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0778Lc c0778Lc = new C0778Lc(this.f8786h, this.f8787i, interfaceC8489yF);
        c0778Lc.f8785g = obj;
        return c0778Lc;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0778Lc) create((C13297ts1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8784f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13297ts1 c13297ts1 = (C13297ts1) this.f8785g;
            C10645de2 c10645de2 = this.f8786h;
            C6556fK m31659T = AbstractC11621je0.m31659T(new C7684ma(c10645de2, 2));
            C0714Kc c0714Kc = new C0714Kc(c13297ts1, c10645de2, this.f8787i, 0);
            this.f8784f = 1;
            if (m31659T.collect(c0714Kc, this) == enumC1281TG) {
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
