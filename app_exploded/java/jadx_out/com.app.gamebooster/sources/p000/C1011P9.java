package p000;

import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: P9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1011P9 extends P32 implements Function2 {

    /* renamed from: f */
    public int f11367f;

    /* renamed from: g */
    public /* synthetic */ Object f11368g;

    /* renamed from: h */
    public final /* synthetic */ Function1 f11369h;

    /* renamed from: i */
    public final /* synthetic */ C1078Q9 f11370i;

    /* renamed from: j */
    public final /* synthetic */ XM0 f11371j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1011P9(Function1 function1, C1078Q9 c1078q9, XM0 xm0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f11369h = function1;
        this.f11370i = c1078q9;
        this.f11371j = xm0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1011P9 c1011p9 = new C1011P9(this.f11369h, this.f11370i, this.f11371j, interfaceC8489yF);
        c1011p9.f11368g = obj;
        return c1011p9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C1011P9) create((C7818oa) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f11367f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0945O9 c0945o9 = new C0945O9((C7818oa) this.f11368g, this.f11369h, this.f11370i, this.f11371j, null);
            this.f11367f = 1;
            if (AbstractC1676ZI.m8934m(c0945o9, this) == enumC1281TG) {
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
