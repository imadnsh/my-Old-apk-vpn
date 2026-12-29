package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: i0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6731i0 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ AbstractC7442j0 f46760f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6731i0(AbstractC7442j0 abstractC7442j0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46760f = abstractC7442j0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C6731i0(this.f46760f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C6731i0 c6731i0 = (C6731i0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c6731i0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        AbstractC7442j0 abstractC7442j0 = this.f46760f;
        C11479il0 c11479il0 = abstractC7442j0.f49695o;
        if (c11479il0 != null) {
            C11642jl0 c11642jl0 = new C11642jl0(c11479il0);
            InterfaceC13004s31 interfaceC13004s31 = abstractC7442j0.f49683c;
            if (interfaceC13004s31 != null) {
                AbstractC13263th0.m34687G(abstractC7442j0.getCoroutineScope(), null, null, new C1328U(interfaceC13004s31, c11642jl0, null), 3);
            }
            abstractC7442j0.f49695o = null;
        }
        return Ti2.f14964a;
    }
}
