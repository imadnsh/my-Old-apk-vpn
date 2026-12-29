package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PD0 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ QD0 f11412f;

    /* renamed from: g */
    public final /* synthetic */ String f11413g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PD0(QD0 qd0, String str, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f11412f = qd0;
        this.f11413g = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new PD0(this.f11412f, this.f11413g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PD0 pd0 = (PD0) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        pd0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        QD0 qd0 = this.f11412f;
        qd0.f12333e.m2065a(new OD0(qd0, this.f11413g));
        return Ti2.f14964a;
    }
}
