package p000;

/* renamed from: hb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11286hb0 extends AbstractC0766LQ implements InterfaceC12271nd1, InterfaceC0882NC {

    /* renamed from: c */
    public final C11612jb0 f46388c;

    /* renamed from: d */
    public OL0 f46389d;

    public C11286hb0() {
        C11612jb0 c11612jb0 = new C11612jb0(0, 9, new C0443Gg(2, this, C11286hb0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 1));
        m4337r0(c11612jb0);
        this.f46388c = c11612jb0;
    }

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        YE1 ye1 = new YE1();
        AbstractC12602pe0.m33334I(this, new C6539f3(7, ye1, this));
        OL0 ol0 = (OL0) ye1.f18428a;
        if (this.f46388c.m31632w0().m29161a()) {
            OL0 ol02 = this.f46389d;
            if (ol02 != null) {
                ol02.m5196b();
            }
            if (ol0 != null) {
                ol0.m5195a();
            } else {
                ol0 = null;
            }
            this.f46389d = ol0;
        }
    }
}
