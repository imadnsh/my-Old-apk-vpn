package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: DK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0221DK extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f2576f;

    /* renamed from: g */
    public final /* synthetic */ C10037Zq1 f2577g;

    /* renamed from: h */
    public final /* synthetic */ C10037Zq1 f2578h;

    /* renamed from: i */
    public final /* synthetic */ C10037Zq1 f2579i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0221DK(C10037Zq1 c10037Zq1, C10037Zq1 c10037Zq12, C10037Zq1 c10037Zq13, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f2577g = c10037Zq1;
        this.f2578h = c10037Zq12;
        this.f2579i = c10037Zq13;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0221DK c0221dk = new C0221DK(this.f2577g, this.f2578h, this.f2579i, interfaceC8489yF);
        c0221dk.f2576f = obj;
        return c0221dk;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C0221DK c0221dk = (C0221DK) create((I31) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c0221dk.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        I31 i31 = (I31) this.f2576f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        i31.m3412f(this.f2577g);
        i31.m3412f(this.f2578h);
        i31.m3412f(this.f2579i);
        return Ti2.f14964a;
    }
}
