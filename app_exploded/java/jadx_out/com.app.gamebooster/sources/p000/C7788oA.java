package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: oA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7788oA extends P32 implements Function2 {

    /* renamed from: f */
    public int f53788f;

    /* renamed from: g */
    public /* synthetic */ Object f53789g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC13999y90 f53790h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7788oA(InterfaceC13999y90 interfaceC13999y90, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53790h = interfaceC13999y90;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C7788oA c7788oA = new C7788oA(this.f53790h, interfaceC8489yF);
        c7788oA.f53789g = obj;
        return c7788oA;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7788oA) create((InterfaceC14273zs1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53788f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0748L9 c0748l9 = new C0748L9((InterfaceC14273zs1) this.f53789g, 2);
            this.f53788f = 1;
            if (this.f53790h.collect(c0748l9, this) == enumC1281TG) {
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
