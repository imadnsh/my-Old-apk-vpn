package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: la0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11935la0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ int f51651f;

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11935la0 c11935la0 = new C11935la0(2, interfaceC8489yF);
        c11935la0.f51651f = ((Number) obj).intValue();
        return c11935la0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11935la0) create(Integer.valueOf(((Number) obj).intValue()), (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        return Boolean.valueOf(this.f51651f > 0);
    }
}
