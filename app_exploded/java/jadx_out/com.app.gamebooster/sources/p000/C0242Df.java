package p000;

/* renamed from: Df */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0242Df extends AbstractViewOnTouchListenerC9036Hc0 {

    /* renamed from: j */
    public final /* synthetic */ C0717Kf f2806j;

    /* renamed from: k */
    public final /* synthetic */ C0913Nf f2807k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0242Df(C0913Nf c0913Nf, C0913Nf c0913Nf2, C0717Kf c0717Kf) {
        super(c0913Nf2);
        this.f2807k = c0913Nf;
        this.f2806j = c0717Kf;
    }

    @Override // p000.AbstractViewOnTouchListenerC9036Hc0
    /* renamed from: b */
    public final UT1 mo1459b() {
        return this.f2806j;
    }

    @Override // p000.AbstractViewOnTouchListenerC9036Hc0
    /* renamed from: c */
    public final boolean mo1460c() {
        C0913Nf c0913Nf = this.f2807k;
        if (c0913Nf.getInternalPopup().mo2748a()) {
            return true;
        }
        c0913Nf.f10363f.mo2756j(c0913Nf.getTextDirection(), c0913Nf.getTextAlignment());
        return true;
    }
}
