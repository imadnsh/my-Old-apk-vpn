package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Hg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9044Hg0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f5931f;

    /* renamed from: g */
    public /* synthetic */ Object f5932g;

    /* renamed from: h */
    public final /* synthetic */ C0784Lg f5933h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9044Hg0(C0784Lg c0784Lg, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f5933h = c0784Lg;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9044Hg0 c9044Hg0 = new C9044Hg0(this.f5933h, interfaceC8489yF);
        c9044Hg0.f5932g = obj;
        return c9044Hg0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9044Hg0) create((C13551vR1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f5931f;
        Ti2 ti2 = Ti2.f14964a;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C13551vR1 c13551vR1 = (C13551vR1) this.f5932g;
        String m34973p = AbstractC13426uh0.m34973p(this.f5933h.f8804a);
        this.f5931f = 1;
        C1437Vg c1437Vg = (C1437Vg) c13551vR1.f59059a.remove(m34973p);
        if (c1437Vg != null) {
            c1437Vg.f16416c.m31798h(null);
            c1437Vg.f16415b.set(false);
            c1437Vg.f16425l.mo8854c(null);
        }
        return ti2 == enumC1281TG ? enumC1281TG : ti2;
    }
}
