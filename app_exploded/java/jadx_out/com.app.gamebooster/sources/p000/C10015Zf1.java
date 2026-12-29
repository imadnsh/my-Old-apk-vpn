package p000;

import kotlin.jvm.functions.Function2;
import p000.C9799Vf1;

/* renamed from: Zf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10015Zf1 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ C9799Vf1 f19477f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC9637Sf1 f19478g;

    /* renamed from: h */
    public final /* synthetic */ boolean f19479h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10015Zf1(C9799Vf1 c9799Vf1, AbstractC9637Sf1 abstractC9637Sf1, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f19477f = c9799Vf1;
        this.f19478g = abstractC9637Sf1;
        this.f19479h = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10015Zf1(this.f19477f, this.f19478g, this.f19479h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C10015Zf1 c10015Zf1 = (C10015Zf1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c10015Zf1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9799Vf1 c9799Vf1 = this.f19477f;
        c9799Vf1.m7717i(new C9799Vf1.C1435b(this.f19478g, null, c9799Vf1.f16406m, 0, 10, null), this.f19479h, true, null);
        return Ti2.f14964a;
    }
}
