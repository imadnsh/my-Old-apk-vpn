package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Qv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1132Qv extends P32 implements Function2 {

    /* renamed from: f */
    public int f12778f;

    /* renamed from: g */
    public /* synthetic */ Object f12779g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC11264hQ1 f12780h;

    /* renamed from: i */
    public final /* synthetic */ Object f12781i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132Qv(InterfaceC11264hQ1 interfaceC11264hQ1, Object obj, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f12780h = interfaceC11264hQ1;
        this.f12781i = obj;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1132Qv c1132Qv = new C1132Qv(this.f12780h, this.f12781i, interfaceC8489yF);
        c1132Qv.f12779g = obj;
        return c1132Qv;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1132Qv) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object m34972o;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f12778f;
        Object obj2 = Ti2.f14964a;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC11264hQ1 interfaceC11264hQ1 = this.f12780h;
                Object obj3 = this.f12781i;
                this.f12778f = 1;
                if (interfaceC11264hQ1.mo30058b(this, obj3) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            m34972o = obj2;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            obj2 = new C0800Lv(C11574jI1.m31478a(m34972o));
        }
        return new C0930Nv(obj2);
    }
}
