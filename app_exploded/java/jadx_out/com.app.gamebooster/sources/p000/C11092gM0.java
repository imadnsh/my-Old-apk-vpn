package p000;

/* renamed from: gM0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11092gM0 extends AbstractC11039g11 implements OP1 {

    /* renamed from: a */
    public InterfaceC13254te0 f45552a;

    /* renamed from: b */
    public ZL0 f45553b;

    /* renamed from: c */
    public EnumC8937Fg1 f45554c;

    /* renamed from: d */
    public boolean f45555d;

    /* renamed from: e */
    public C12728qN1 f45556e;

    /* renamed from: f */
    public final C10603dM0 f45557f = new C10603dM0(this, 0);

    /* renamed from: g */
    public C10603dM0 f45558g;

    public C11092gM0(InterfaceC13254te0 interfaceC13254te0, ZL0 zl0, EnumC8937Fg1 enumC8937Fg1, boolean z) {
        this.f45552a = interfaceC13254te0;
        this.f45553b = zl0;
        this.f45554c = enumC8937Fg1;
        this.f45555d = z;
        m29763r0();
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        WP1.m7944g(yp1);
        yp1.mo100a(UP1.f15405M, this.f45557f);
        if (this.f45554c == EnumC8937Fg1.f4454a) {
            C12728qN1 c12728qN1 = this.f45556e;
            if (c12728qN1 == null) {
                AbstractC10379bz0.m10851d0("scrollAxisRange");
                throw null;
            }
            XP1 xp1 = UP1.f15430v;
            InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[13];
            yp1.mo100a(xp1, c12728qN1);
        } else {
            C12728qN1 c12728qN12 = this.f45556e;
            if (c12728qN12 == null) {
                AbstractC10379bz0.m10851d0("scrollAxisRange");
                throw null;
            }
            XP1 xp12 = UP1.f15429u;
            InterfaceC12711qF0 interfaceC12711qF02 = WP1.f16935a[12];
            yp1.mo100a(xp12, c12728qN12);
        }
        C10603dM0 c10603dM0 = this.f45558g;
        if (c10603dM0 != null) {
            yp1.mo100a(JP1.f7110f, new C8543z2(null, c10603dM0));
        }
        yp1.mo100a(JP1.f7104C, new C8543z2(null, new C9739Uc1(new C10766eM0(this, 2), 5)));
        C7929pz mo1868c = this.f45553b.mo1868c();
        XP1 xp13 = UP1.f15414f;
        InterfaceC12711qF0 interfaceC12711qF03 = WP1.f16935a[23];
        yp1.mo100a(xp13, mo1868c);
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    /* renamed from: r0 */
    public final void m29763r0() {
        this.f45556e = new C12728qN1(new C10766eM0(this, 0), new C10766eM0(this, 1), false);
        this.f45558g = this.f45555d ? new C10603dM0(this, 1) : null;
    }
}
