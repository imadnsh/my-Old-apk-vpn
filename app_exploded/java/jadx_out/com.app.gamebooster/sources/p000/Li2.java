package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Li2 extends P32 implements Function2 {

    /* renamed from: f */
    public int f8832f;

    /* renamed from: g */
    public /* synthetic */ Object f8833g;

    /* renamed from: h */
    public final /* synthetic */ A90 f8834h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Li2(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8834h = a90;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        Li2 li2 = new Li2(this.f8834h, interfaceC8489yF);
        li2.f8833g = obj;
        return li2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Li2) create(obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8832f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            Object obj2 = this.f8833g;
            this.f8832f = 1;
            if (this.f8834h.emit(obj2, this) == enumC1281TG) {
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
