package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WV1 extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ C10297bW1 f16992f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WV1(C10297bW1 c10297bW1, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.f16992f = c10297bW1;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).floatValue();
        WV1 wv1 = new WV1(this.f16992f, (InterfaceC8489yF) obj3);
        Ti2 ti2 = Ti2.f14964a;
        wv1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f16992f.f21845k.invoke();
        return Ti2.f14964a;
    }
}
