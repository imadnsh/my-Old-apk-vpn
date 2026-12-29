package p000;

/* renamed from: XU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1556XU implements InterfaceC13999y90 {

    /* renamed from: a */
    public final InterfaceC13999y90 f17695a;

    public C1556XU(InterfaceC13999y90 interfaceC13999y90) {
        this.f17695a = interfaceC13999y90;
    }

    @Override // p000.InterfaceC13999y90
    public final Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        YE1 ye1 = new YE1();
        ye1.f18428a = Y51.f18240g;
        Object collect = this.f17695a.collect(new C1491WU(this, ye1, a90), interfaceC8489yF);
        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
    }
}
