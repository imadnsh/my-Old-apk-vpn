package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: dX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10626dX1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f43415f;

    /* renamed from: g */
    public /* synthetic */ Object f43416g;

    /* renamed from: h */
    public final /* synthetic */ Function2 f43417h;

    /* renamed from: i */
    public final /* synthetic */ V31 f43418i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10626dX1(Function2 function2, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f43417h = function2;
        this.f43418i = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10626dX1 c10626dX1 = new C10626dX1(this.f43417h, this.f43418i, interfaceC8489yF);
        c10626dX1.f43416g = obj;
        return c10626dX1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10626dX1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f43415f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13297ts1 c13297ts1 = new C13297ts1(this.f43418i, ((InterfaceC1218SG) this.f43416g).getCoroutineContext());
            this.f43415f = 1;
            if (this.f43417h.invoke(c13297ts1, this) == enumC1281TG) {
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
