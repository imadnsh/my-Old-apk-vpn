package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: eX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10789eX1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f44173f;

    /* renamed from: g */
    public /* synthetic */ Object f44174g;

    /* renamed from: h */
    public final /* synthetic */ Function2 f44175h;

    /* renamed from: i */
    public final /* synthetic */ V31 f44176i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10789eX1(Function2 function2, V31 v31, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f44175h = function2;
        this.f44176i = v31;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10789eX1 c10789eX1 = new C10789eX1(this.f44175h, this.f44176i, interfaceC8489yF);
        c10789eX1.f44174g = obj;
        return c10789eX1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10789eX1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f44173f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C13297ts1 c13297ts1 = new C13297ts1(this.f44176i, ((InterfaceC1218SG) this.f44174g).getCoroutineContext());
            this.f44173f = 1;
            if (this.f44175h.invoke(c13297ts1, this) == enumC1281TG) {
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
