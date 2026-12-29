package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QP0 extends RP0 implements PN0 {

    /* renamed from: e */
    public final XN0 f12454e;

    /* renamed from: f */
    public final /* synthetic */ SP0 f12455f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QP0(SP0 sp0, XN0 xn0, InterfaceC11945ld1 interfaceC11945ld1) {
        super(sp0, interfaceC11945ld1);
        this.f12455f = sp0;
        this.f12454e = xn0;
    }

    @Override // p000.RP0
    /* renamed from: b */
    public final void mo6013b() {
        this.f12454e.getLifecycle().mo3079b(this);
    }

    @Override // p000.RP0
    /* renamed from: c */
    public final boolean mo6014c(XN0 xn0) {
        return this.f12454e == xn0;
    }

    @Override // p000.RP0
    /* renamed from: d */
    public final boolean mo5617d() {
        return ((ZN0) this.f12454e.getLifecycle()).f19234d.m2258a(FN0.f4191d);
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        XN0 xn02 = this.f12454e;
        FN0 fn0 = ((ZN0) xn02.getLifecycle()).f19234d;
        if (fn0 == FN0.f4188a) {
            this.f12455f.mo6707h(this.f13099a);
            return;
        }
        FN0 fn02 = null;
        while (fn02 != fn0) {
            m6379a(mo5617d());
            fn02 = fn0;
            fn0 = ((ZN0) xn02.getLifecycle()).f19234d;
        }
    }
}
