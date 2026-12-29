package p000;

import android.view.View;

/* renamed from: hV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11273hV0 extends AbstractC11039g11 implements InterfaceC8938Fh0, InterfaceC0499HW, OP1, InterfaceC12271nd1 {

    /* renamed from: a */
    public C1689ZV f46315a;

    /* renamed from: b */
    public C13183t82 f46316b;

    /* renamed from: c */
    public InterfaceC13937xo1 f46317c;

    /* renamed from: d */
    public View f46318d;

    /* renamed from: e */
    public InterfaceC2015cR f46319e;

    /* renamed from: f */
    public InterfaceC13774wo1 f46320f;

    /* renamed from: h */
    public C8024rR f46322h;

    /* renamed from: j */
    public C9024Gx0 f46324j;

    /* renamed from: k */
    public C7496jr f46325k;

    /* renamed from: g */
    public final C9433Ol1 f46321g = new C9433Ol1(null, Y81.f18282g);

    /* renamed from: i */
    public long f46323i = 9205357640488583168L;

    public C11273hV0(C1689ZV c1689zv, C13183t82 c13183t82, InterfaceC13937xo1 interfaceC13937xo1) {
        this.f46315a = c1689zv;
        this.f46316b = c13183t82;
        this.f46317c = interfaceC13937xo1;
    }

    @Override // p000.InterfaceC8938Fh0
    /* renamed from: A */
    public final void mo2338A(AbstractC11715k91 abstractC11715k91) {
        this.f46321g.setValue(abstractC11715k91);
    }

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        AbstractC12602pe0.m33334I(this, new C10947fV0(this, 0));
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        yp1.mo100a(AbstractC11436iV0.f47144a, new C10947fV0(this, 1));
    }

    @Override // p000.InterfaceC0499HW
    public final void draw(InterfaceC0683KE interfaceC0683KE) {
        ((C13697wJ0) interfaceC0683KE).m35344a();
        C7496jr c7496jr = this.f46325k;
        if (c7496jr != null) {
            c7496jr.mo30060l(Ti2.f14964a);
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        mo3317E();
        this.f46325k = AbstractC13426uh0.m34960a(0, 7, null);
        AbstractC13263th0.m34687G(getCoroutineScope(), null, EnumC1408VG.f16170d, new C11110gV0(this, null), 1);
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        InterfaceC13774wo1 interfaceC13774wo1 = this.f46320f;
        if (interfaceC13774wo1 != null) {
            ((C14099yo1) interfaceC13774wo1).m36216b();
        }
        this.f46320f = null;
    }

    /* renamed from: r0 */
    public final long m30068r0() {
        if (this.f46322h == null) {
            this.f46322h = AbstractC11621je0.m31691t(new C10947fV0(this, 2));
        }
        C8024rR c8024rR = this.f46322h;
        if (c8024rR != null) {
            return ((C13089sd1) c8024rR.getValue()).f57104a;
        }
        return 9205357640488583168L;
    }

    /* renamed from: s0 */
    public final void m30069s0() {
        InterfaceC13774wo1 interfaceC13774wo1 = this.f46320f;
        if (interfaceC13774wo1 != null) {
            ((C14099yo1) interfaceC13774wo1).m36216b();
        }
        View view = this.f46318d;
        if (view == null) {
            view = H02.m2920U(this);
        }
        this.f46318d = view;
        InterfaceC2015cR interfaceC2015cR = this.f46319e;
        if (interfaceC2015cR == null) {
            interfaceC2015cR = IK1.m3494s0(this).f20688z;
        }
        this.f46319e = interfaceC2015cR;
        this.f46320f = this.f46317c.mo35860a(view, interfaceC2015cR);
        m30071u0();
    }

    /* renamed from: t0 */
    public final void m30070t0() {
        InterfaceC2015cR interfaceC2015cR = this.f46319e;
        if (interfaceC2015cR == null) {
            interfaceC2015cR = IK1.m3494s0(this).f20688z;
            this.f46319e = interfaceC2015cR;
        }
        long j = ((C13089sd1) this.f46315a.invoke(interfaceC2015cR)).f57104a;
        if ((j & 9223372034707292159L) == 9205357640488583168L || (9223372034707292159L & m30068r0()) == 9205357640488583168L) {
            this.f46323i = 9205357640488583168L;
            InterfaceC13774wo1 interfaceC13774wo1 = this.f46320f;
            if (interfaceC13774wo1 != null) {
                ((C14099yo1) interfaceC13774wo1).m36216b();
                return;
            }
            return;
        }
        this.f46323i = C13089sd1.m34282g(m30068r0(), j);
        if (this.f46320f == null) {
            m30069s0();
        }
        InterfaceC13774wo1 interfaceC13774wo12 = this.f46320f;
        if (interfaceC13774wo12 != null) {
            interfaceC13774wo12.mo315a(this.f46323i, 9205357640488583168L);
        }
        m30071u0();
    }

    /* renamed from: u0 */
    public final void m30071u0() {
        InterfaceC2015cR interfaceC2015cR;
        InterfaceC13774wo1 interfaceC13774wo1 = this.f46320f;
        if (interfaceC13774wo1 == null || (interfaceC2015cR = this.f46319e) == null) {
            return;
        }
        C14099yo1 c14099yo1 = (C14099yo1) interfaceC13774wo1;
        long m36217c = c14099yo1.m36217c();
        C9024Gx0 c9024Gx0 = this.f46324j;
        if (c9024Gx0 != null && m36217c == c9024Gx0.f5379a) {
            return;
        }
        this.f46316b.invoke(new C0625JV(interfaceC2015cR.mo1658i(H02.m2931c0(c14099yo1.m36217c()))));
        this.f46324j = new C9024Gx0(c14099yo1.m36217c());
    }
}
