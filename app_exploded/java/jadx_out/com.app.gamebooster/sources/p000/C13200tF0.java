package p000;

/* renamed from: tF0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13200tF0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f57628a;

    /* renamed from: b */
    public final AbstractC13363uF0 f57629b;

    public /* synthetic */ C13200tF0(AbstractC13363uF0 abstractC13363uF0, int i) {
        this.f57628a = i;
        this.f57629b = abstractC13363uF0;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f57628a) {
            case 0:
                AbstractC13363uF0 abstractC13363uF0 = this.f57629b;
                C8801Ct1 getter = abstractC13363uF0.mo2253u().mo7883p().getGetter();
                return getter == null ? AbstractC12776qh2.m33663v(abstractC13363uF0.mo2253u().mo7883p(), W81.f16751c) : getter;
            default:
                return Uv2.m7506h(this.f57629b, true);
        }
    }
}
