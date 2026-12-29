package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JN0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f7072f;

    /* renamed from: g */
    public final /* synthetic */ KN0 f7073g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JN0(KN0 kn0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7073g = kn0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        JN0 jn0 = new JN0(this.f7073g, interfaceC8489yF);
        jn0.f7072f = obj;
        return jn0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        JN0 jn0 = (JN0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        jn0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f7072f;
        KN0 kn0 = this.f7073g;
        HN0 hn0 = kn0.f7880a;
        if (((ZN0) hn0).f19234d.compareTo(FN0.f4189b) >= 0) {
            hn0.mo3078a(kn0);
        } else {
            AbstractC13426uh0.m34967j(interfaceC1218SG.getCoroutineContext(), null);
        }
        return Ti2.f14964a;
    }
}
