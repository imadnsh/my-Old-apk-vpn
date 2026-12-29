package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: uK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8229uK extends P32 implements Function2 {

    /* renamed from: f */
    public int f58358f;

    /* renamed from: g */
    public final /* synthetic */ Function2 f58359g;

    /* renamed from: h */
    public final /* synthetic */ C8163tJ f58360h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8229uK(Function2 function2, C8163tJ c8163tJ, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f58359g = function2;
        this.f58360h = c8163tJ;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8229uK(this.f58359g, this.f58360h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8229uK) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f58358f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        Object obj2 = this.f58360h.f57649b;
        this.f58358f = 1;
        Object invoke = this.f58359g.invoke(obj2, this);
        return invoke == enumC1281TG ? enumC1281TG : invoke;
    }
}
