package p000;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function2;

/* renamed from: na */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7747na extends P32 implements Function2 {

    /* renamed from: f */
    public int f53312f;

    /* renamed from: g */
    public /* synthetic */ Object f53313g;

    /* renamed from: h */
    public final /* synthetic */ C7818oa f53314h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7747na(C7818oa c7818oa, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53314h = c7818oa;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C7747na c7747na = new C7747na(this.f53314h, interfaceC8489yF);
        c7747na.f53313g = obj;
        return c7747na;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C7747na) create((C9130Iw0) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53312f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C9130Iw0 c9130Iw0 = (C9130Iw0) this.f53313g;
            this.f53313g = c9130Iw0;
            this.f53312f = 1;
            C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(this));
            c7770nu.m32863t();
            C7818oa c7818oa = this.f53314h;
            O82 o82 = c7818oa.f54061b;
            InterfaceC9763Uo1 interfaceC9763Uo1 = o82.f10685a;
            interfaceC9763Uo1.mo5916b();
            o82.f10686b.set(new R82(o82, interfaceC9763Uo1));
            c7770nu.m32865v(new C6471e3(4, c9130Iw0, c7818oa));
            if (c7770nu.m32862s() == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        throw new KotlinNothingValueException();
    }
}
