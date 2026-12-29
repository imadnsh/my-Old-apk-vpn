package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DN1 extends AbstractC11039g11 implements InterfaceC12227nJ0, OP1 {

    /* renamed from: a */
    public HN1 f2631a;

    /* renamed from: b */
    public boolean f2632b;

    /* renamed from: c */
    public boolean f2633c;

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        WP1.m7944g(yp1);
        final int i = 0;
        final int i2 = 1;
        C12728qN1 c12728qN1 = new C12728qN1(new InterfaceC13254te0(this) { // from class: CN1

            /* renamed from: b */
            public final /* synthetic */ DN1 f1826b;

            {
                this.f1826b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                int m4510h;
                switch (i) {
                    case 0:
                        m4510h = this.f1826b.f2631a.f5679a.m4510h();
                        break;
                    default:
                        m4510h = this.f1826b.f2631a.f5683e.m4510h();
                        break;
                }
                return Float.valueOf(m4510h);
            }
        }, new InterfaceC13254te0(this) { // from class: CN1

            /* renamed from: b */
            public final /* synthetic */ DN1 f1826b;

            {
                this.f1826b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                int m4510h;
                switch (i2) {
                    case 0:
                        m4510h = this.f1826b.f2631a.f5679a.m4510h();
                        break;
                    default:
                        m4510h = this.f1826b.f2631a.f5683e.m4510h();
                        break;
                }
                return Float.valueOf(m4510h);
            }
        }, this.f2632b);
        if (this.f2633c) {
            XP1 xp1 = UP1.f15430v;
            InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[13];
            yp1.mo100a(xp1, c12728qN1);
        } else {
            XP1 xp12 = UP1.f15429u;
            InterfaceC12711qF0 interfaceC12711qF02 = WP1.f16935a[12];
            yp1.mo100a(xp12, c12728qN1);
        }
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (!this.f2633c) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC9674Sy0.mo937c(i);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int maxIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (this.f2633c) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC9674Sy0.mo935N(i);
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        QF0.m5986r(j, this.f2633c ? EnumC8937Fg1.f4454a : EnumC8937Fg1.f4455b);
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(C7945qE.m33506a(j, 0, this.f2633c ? C7945qE.m33513h(j) : Integer.MAX_VALUE, 0, this.f2633c ? Integer.MAX_VALUE : C7945qE.m33512g(j), 5));
        int i = mo936P.f44409a;
        int m33513h = C7945qE.m33513h(j);
        if (i > m33513h) {
            i = m33513h;
        }
        int i2 = mo936P.f44410b;
        int m33512g = C7945qE.m33512g(j);
        if (i2 > m33512g) {
            i2 = m33512g;
        }
        int i3 = mo936P.f44410b - i2;
        int i4 = mo936P.f44409a - i;
        if (!this.f2633c) {
            i3 = i4;
        }
        HN1 hn1 = this.f2631a;
        C9271Ll1 c9271Ll1 = hn1.f5683e;
        C9271Ll1 c9271Ll12 = hn1.f5679a;
        c9271Ll1.m4511i(i3);
        OW1 m29041J = AbstractC6490eM.m29041J();
        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
        try {
            if (c9271Ll12.m4510h() > i3) {
                c9271Ll12.m4511i(i3);
            }
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            this.f2631a.f5680b.m4511i(this.f2633c ? i2 : i);
            this.f2631a.f5681c.m4511i(this.f2633c ? mo936P.f44410b : mo936P.f44409a);
            return interfaceC12584pX0.mo3059R(i, i2, C13157t00.f57499a, new MD1(this, i3, mo936P, 1));
        } catch (Throwable th) {
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
            throw th;
        }
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicHeight(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (!this.f2633c) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC9674Sy0.mo932E(i);
    }

    @Override // p000.InterfaceC12227nJ0
    public final int minIntrinsicWidth(InterfaceC9728Ty0 interfaceC9728Ty0, InterfaceC9674Sy0 interfaceC9674Sy0, int i) {
        if (this.f2633c) {
            i = Integer.MAX_VALUE;
        }
        return interfaceC9674Sy0.mo934L(i);
    }
}
