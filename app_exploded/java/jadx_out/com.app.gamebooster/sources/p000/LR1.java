package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LR1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f8687f;

    /* renamed from: g */
    public /* synthetic */ Object f8688g;

    /* renamed from: h */
    public final /* synthetic */ C1437Vg f8689h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LR1(C1437Vg c1437Vg, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f8689h = c1437Vg;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        LR1 lr1 = new LR1(this.f8689h, interfaceC8489yF);
        lr1.f8688g = obj;
        return lr1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LR1) create((C13551vR1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f8687f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C13551vR1 c13551vR1 = (C13551vR1) this.f8688g;
        String str = this.f8689h.f16414a;
        this.f8687f = 1;
        C1437Vg c1437Vg = (C1437Vg) c13551vR1.f59059a.remove(str);
        if (c1437Vg != null) {
            c1437Vg.f16416c.m31798h(null);
            c1437Vg.f16415b.set(false);
            c1437Vg.f16425l.mo8854c(null);
        }
        return ti2 == enumC1281TG ? enumC1281TG : ti2;
    }
}
