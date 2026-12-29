package p000;

import kotlin.jvm.functions.Function1;
import p000.C13228tT0;

/* renamed from: Qe1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9527Qe1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C9149Je1 f12568f;

    /* renamed from: g */
    public final /* synthetic */ C13228tT0.C8174a f12569g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9527Qe1(C9149Je1 c9149Je1, C13228tT0.C8174a c8174a, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f12568f = c9149Je1;
        this.f12569g = c8174a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9527Qe1(this.f12568f, this.f12569g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C9527Qe1 c9527Qe1 = (C9527Qe1) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        c9527Qe1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C13228tT0 c13228tT0 = (C13228tT0) this.f12568f.f7309x.getValue();
        c13228tT0.getClass();
        C13228tT0.C8174a c8174a = this.f12569g;
        AbstractC10379bz0.m10865q(c8174a, "context");
        H02.m2946u(c13228tT0.f57741c, new C12412oT0(c8174a.f57746a, c8174a.f57747b, null, null, 8, null));
        return Ti2.f14964a;
    }
}
