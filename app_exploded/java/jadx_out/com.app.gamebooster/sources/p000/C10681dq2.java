package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: dq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10681dq2 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f43660f;

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10681dq2 c10681dq2 = new C10681dq2(2, interfaceC8489yF);
        c10681dq2.f43660f = ((C0930Nv) obj).f10536a;
        return c10681dq2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = ((C0930Nv) obj).f10536a;
        C10681dq2 c10681dq2 = new C10681dq2(2, (InterfaceC8489yF) obj2);
        c10681dq2.f43660f = obj3;
        return c10681dq2.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.f43660f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        Yp2 yp2 = (Yp2) C0930Nv.m5061b(obj2);
        if (yp2 != null) {
            return new Zp2(yp2);
        }
        return null;
    }
}
