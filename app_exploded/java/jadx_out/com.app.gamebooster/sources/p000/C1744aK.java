package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: aK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1744aK extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f19954f;

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C1744aK c1744aK = new C1744aK(2, interfaceC8489yF);
        c1744aK.f19954f = obj;
        return c1744aK;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1744aK) create((AbstractC10221b02) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        return Boolean.valueOf(!(((AbstractC10221b02) this.f19954f) instanceof V70));
    }
}
