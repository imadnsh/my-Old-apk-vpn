package p000;

/* renamed from: NV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0902NV extends AbstractC11039g11 implements InterfaceC14232ze2, TI0 {

    /* renamed from: a */
    public C0902NV f10193a;

    /* renamed from: b */
    public C0902NV f10194b;

    /* renamed from: c */
    public long f10195c;

    @Override // p000.InterfaceC14232ze2
    /* renamed from: c */
    public final Object mo708c() {
        return C8364wN.f59682e;
    }

    @Override // p000.TI0
    /* renamed from: f */
    public final void mo4503f(long j) {
        this.f10195c = j;
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        this.f10194b = null;
        this.f10193a = null;
    }

    /* renamed from: r0 */
    public final boolean m4986r0(Ow2 ow2) {
        C0902NV c0902nv = this.f10193a;
        if (c0902nv != null) {
            return c0902nv.m4986r0(ow2);
        }
        C0902NV c0902nv2 = this.f10194b;
        if (c0902nv2 != null) {
            return c0902nv2.m4986r0(ow2);
        }
        return false;
    }

    /* renamed from: s0 */
    public final void m4987s0(Ow2 ow2) {
        C0902NV c0902nv = this.f10194b;
        if (c0902nv != null) {
            c0902nv.m4987s0(ow2);
            return;
        }
        C0902NV c0902nv2 = this.f10193a;
        if (c0902nv2 != null) {
            c0902nv2.m4987s0(ow2);
        }
    }

    /* renamed from: t0 */
    public final void m4988t0(Ow2 ow2) {
        C0902NV c0902nv = this.f10194b;
        if (c0902nv != null) {
            c0902nv.m4988t0(ow2);
        }
        C0902NV c0902nv2 = this.f10193a;
        if (c0902nv2 != null) {
            c0902nv2.m4988t0(ow2);
        }
        this.f10193a = null;
    }

    /* renamed from: u0 */
    public final void m4989u0(Ow2 ow2) {
        InterfaceC14232ze2 interfaceC14232ze2;
        C0902NV c0902nv;
        C0902NV c0902nv2 = this.f10193a;
        if (c0902nv2 == null || !AbstractC13100sh0.m34359g(c0902nv2, AbstractC13263th0.m34681A(ow2))) {
            if (getNode().isAttached()) {
                YE1 ye1 = new YE1();
                AbstractC9028Gz0.m2878e0(this, new C1991c3(ye1, this, ow2, 3));
                interfaceC14232ze2 = (InterfaceC14232ze2) ye1.f18428a;
            } else {
                interfaceC14232ze2 = null;
            }
            c0902nv = (C0902NV) interfaceC14232ze2;
        } else {
            c0902nv = c0902nv2;
        }
        if (c0902nv != null && c0902nv2 == null) {
            c0902nv.m4987s0(ow2);
            c0902nv.m4989u0(ow2);
            C0902NV c0902nv3 = this.f10194b;
            if (c0902nv3 != null) {
                c0902nv3.m4988t0(ow2);
            }
        } else if (c0902nv == null && c0902nv2 != null) {
            C0902NV c0902nv4 = this.f10194b;
            if (c0902nv4 != null) {
                c0902nv4.m4987s0(ow2);
                c0902nv4.m4989u0(ow2);
            }
            c0902nv2.m4988t0(ow2);
        } else if (!AbstractC10379bz0.m10859k(c0902nv, c0902nv2)) {
            if (c0902nv != null) {
                c0902nv.m4987s0(ow2);
                c0902nv.m4989u0(ow2);
            }
            if (c0902nv2 != null) {
                c0902nv2.m4988t0(ow2);
            }
        } else if (c0902nv != null) {
            c0902nv.m4989u0(ow2);
        } else {
            C0902NV c0902nv5 = this.f10194b;
            if (c0902nv5 != null) {
                c0902nv5.m4989u0(ow2);
            }
        }
        this.f10193a = c0902nv;
    }

    /* renamed from: v0 */
    public final void m4990v0(Ow2 ow2) {
        C0902NV c0902nv = this.f10194b;
        if (c0902nv != null) {
            c0902nv.m4990v0(ow2);
            return;
        }
        C0902NV c0902nv2 = this.f10193a;
        if (c0902nv2 != null) {
            c0902nv2.m4990v0(ow2);
        }
    }
}
