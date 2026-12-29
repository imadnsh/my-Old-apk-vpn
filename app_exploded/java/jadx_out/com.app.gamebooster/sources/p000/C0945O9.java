package p000;

import android.view.View;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: O9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0945O9 extends P32 implements Function2 {

    /* renamed from: f */
    public int f10687f;

    /* renamed from: g */
    public /* synthetic */ Object f10688g;

    /* renamed from: h */
    public final /* synthetic */ C7818oa f10689h;

    /* renamed from: i */
    public final /* synthetic */ Function1 f10690i;

    /* renamed from: j */
    public final /* synthetic */ C1078Q9 f10691j;

    /* renamed from: k */
    public final /* synthetic */ XM0 f10692k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0945O9(C7818oa c7818oa, Function1 function1, C1078Q9 c1078q9, XM0 xm0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f10689h = c7818oa;
        this.f10690i = function1;
        this.f10691j = c1078q9;
        this.f10692k = xm0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0945O9 c0945o9 = new C0945O9(this.f10689h, this.f10690i, this.f10691j, this.f10692k, interfaceC8489yF);
        c0945o9.f10688g = obj;
        return c0945o9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C0945O9) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f10687f;
        C1078Q9 c1078q9 = this.f10691j;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                throw new KotlinNothingValueException();
            }
            AbstractC13426uh0.m34954S(obj);
            InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f10688g;
            C10115aN0 c10115aN0 = AbstractC10278bN0.f21769a;
            C7818oa c7818oa = this.f10689h;
            View view = c7818oa.f54060a;
            c10115aN0.getClass();
            C9076Hw0 c9076Hw0 = new C9076Hw0(view);
            C10931fN0 c10931fN0 = new C10931fN0(c7818oa.f54060a, new C0879N9(this.f10692k), c9076Hw0);
            if (P12.f11317a) {
                AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C0815M9(c1078q9, c9076Hw0, null), 3);
            }
            Function1 function1 = this.f10690i;
            if (function1 != null) {
                function1.invoke(c10931fN0);
            }
            c1078q9.f12278c = c10931fN0;
            this.f10687f = 1;
            c7818oa.m33016a(c10931fN0, this);
            return enumC1281TG;
        } catch (Throwable th) {
            c1078q9.f12278c = null;
            throw th;
        }
    }
}
