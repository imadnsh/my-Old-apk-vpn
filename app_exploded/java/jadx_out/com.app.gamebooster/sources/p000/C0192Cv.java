package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Cv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0192Cv extends P32 implements Function2 {

    /* renamed from: f */
    public int f2295f;

    /* renamed from: g */
    public /* synthetic */ Object f2296g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC0258Dv f2297h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0192Cv(AbstractC0258Dv abstractC0258Dv, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2297h = abstractC0258Dv;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0192Cv c0192Cv = new C0192Cv(this.f2297h, interfaceC8489yF);
        c0192Cv.f2296g = obj;
        return c0192Cv;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0192Cv) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f2295f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            A90 a90 = (A90) this.f2296g;
            this.f2295f = 1;
            if (this.f2297h.mo1672i(a90, this) == enumC1281TG) {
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
