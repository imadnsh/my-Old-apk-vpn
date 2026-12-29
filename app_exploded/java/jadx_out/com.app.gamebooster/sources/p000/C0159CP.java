package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: CP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0159CP extends P32 implements Function2 {

    /* renamed from: f */
    public int f1852f;

    /* renamed from: g */
    public /* synthetic */ Object f1853g;

    /* renamed from: h */
    public final /* synthetic */ C0354FP f1854h;

    /* renamed from: i */
    public final /* synthetic */ Function2 f1855i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0159CP(C0354FP c0354fp, Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f1854h = c0354fp;
        this.f1855i = function2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0159CP c0159cp = new C0159CP(this.f1854h, this.f1855i, interfaceC8489yF);
        c0159cp.f1853g = obj;
        return c0159cp;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0159CP) create((FN1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C9433Ol1 c9433Ol1 = this.f1854h.f4204d;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f1852f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                FN1 fn1 = (FN1) this.f1853g;
                c9433Ol1.setValue(Boolean.TRUE);
                Function2 function2 = this.f1855i;
                this.f1852f = 1;
                if (function2.invoke(fn1, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            c9433Ol1.setValue(Boolean.FALSE);
            return Ti2.f14964a;
        } catch (Throwable th) {
            c9433Ol1.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
