package p000;

/* renamed from: Sd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9633Sd1 implements PN0, InterfaceC7565ku {

    /* renamed from: a */
    public final HN0 f14024a;

    /* renamed from: b */
    public final AbstractC9309Md1 f14025b;

    /* renamed from: c */
    public C9687Td1 f14026c;

    /* renamed from: d */
    public final /* synthetic */ C9741Ud1 f14027d;

    public C9633Sd1(C9741Ud1 c9741Ud1, HN0 hn0, AbstractC9309Md1 abstractC9309Md1) {
        AbstractC10379bz0.m10865q(abstractC9309Md1, "onBackPressedCallback");
        this.f14027d = c9741Ud1;
        this.f14024a = hn0;
        this.f14025b = abstractC9309Md1;
        hn0.mo3078a(this);
    }

    @Override // p000.InterfaceC7565ku
    public final void cancel() {
        this.f14024a.mo3079b(this);
        this.f14025b.removeCancellable(this);
        C9687Td1 c9687Td1 = this.f14026c;
        if (c9687Td1 != null) {
            c9687Td1.cancel();
        }
        this.f14026c = null;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        if (en0 == EN0.ON_START) {
            this.f14026c = this.f14027d.m7370b(this.f14025b);
            return;
        }
        if (en0 != EN0.ON_STOP) {
            if (en0 == EN0.ON_DESTROY) {
                cancel();
            }
        } else {
            C9687Td1 c9687Td1 = this.f14026c;
            if (c9687Td1 != null) {
                c9687Td1.cancel();
            }
        }
    }
}
