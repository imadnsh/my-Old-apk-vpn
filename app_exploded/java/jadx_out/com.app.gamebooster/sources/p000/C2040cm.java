package p000;

/* renamed from: cm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2040cm extends AbstractC9860Wj0 {

    /* renamed from: s0 */
    public int f22763s0;

    /* renamed from: t0 */
    public boolean f22764t0;

    /* renamed from: u0 */
    public int f22765u0;

    /* renamed from: v0 */
    public boolean f22766v0;

    @Override // p000.C7662mE
    /* renamed from: A */
    public final boolean mo7993A() {
        return this.f22766v0;
    }

    @Override // p000.C7662mE
    /* renamed from: B */
    public final boolean mo7994B() {
        return this.f22766v0;
    }

    /* renamed from: T */
    public final boolean m11153T() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.f17154r0;
            if (i4 >= i) {
                break;
            }
            C7662mE c7662mE = this.f17153q0[i4];
            if ((this.f22764t0 || c7662mE.mo7999c()) && ((((i2 = this.f22763s0) == 0 || i2 == 1) && !c7662mE.mo7993A()) || (((i3 = this.f22763s0) == 2 || i3 == 3) && !c7662mE.mo7994B()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.f17154r0; i6++) {
            C7662mE c7662mE2 = this.f17153q0[i6];
            if (this.f22764t0 || c7662mE2.mo7999c()) {
                if (!z2) {
                    int i7 = this.f22763s0;
                    if (i7 == 0) {
                        i5 = c7662mE2.mo8000i(2).m6272d();
                    } else if (i7 == 1) {
                        i5 = c7662mE2.mo8000i(4).m6272d();
                    } else if (i7 == 2) {
                        i5 = c7662mE2.mo8000i(3).m6272d();
                    } else if (i7 == 3) {
                        i5 = c7662mE2.mo8000i(5).m6272d();
                    }
                    z2 = true;
                }
                int i8 = this.f22763s0;
                if (i8 == 0) {
                    i5 = Math.min(i5, c7662mE2.mo8000i(2).m6272d());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, c7662mE2.mo8000i(4).m6272d());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, c7662mE2.mo8000i(3).m6272d());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, c7662mE2.mo8000i(5).m6272d());
                }
            }
        }
        int i9 = i5 + this.f22765u0;
        int i10 = this.f22763s0;
        if (i10 == 0 || i10 == 1) {
            m32413J(i9, i9);
        } else {
            m32414K(i9, i9);
        }
        this.f22766v0 = true;
        return true;
    }

    /* renamed from: U */
    public final int m11154U() {
        int i = this.f22763s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // p000.C7662mE
    /* renamed from: b */
    public final void mo7998b(GO0 go0, boolean z) {
        boolean z2;
        int i;
        int i2;
        C1150RD[] c1150rdArr = this.f52226Q;
        C1150RD c1150rd = this.f52218I;
        c1150rdArr[0] = c1150rd;
        int i3 = 2;
        C1150RD c1150rd2 = this.f52219J;
        c1150rdArr[2] = c1150rd2;
        C1150RD c1150rd3 = this.f52220K;
        c1150rdArr[1] = c1150rd3;
        C1150RD c1150rd4 = this.f52221L;
        c1150rdArr[3] = c1150rd4;
        for (C1150RD c1150rd5 : c1150rdArr) {
            c1150rd5.f12955i = go0.m2586k(c1150rd5);
        }
        int i4 = this.f22763s0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        C1150RD c1150rd6 = c1150rdArr[i4];
        if (!this.f22766v0) {
            m11153T();
        }
        if (this.f22766v0) {
            this.f22766v0 = false;
            int i5 = this.f22763s0;
            if (i5 == 0 || i5 == 1) {
                go0.m2579d(c1150rd.f12955i, this.f52234Y);
                go0.m2579d(c1150rd3.f12955i, this.f52234Y);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    go0.m2579d(c1150rd2.f12955i, this.f52235Z);
                    go0.m2579d(c1150rd4.f12955i, this.f52235Z);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.f17154r0; i6++) {
            C7662mE c7662mE = this.f17153q0[i6];
            if ((this.f22764t0 || c7662mE.mo7999c()) && ((((i2 = this.f22763s0) == 0 || i2 == 1) && c7662mE.f52267p0[0] == 3 && c7662mE.f52218I.f12952f != null && c7662mE.f52220K.f12952f != null) || ((i2 == 2 || i2 == 3) && c7662mE.f52267p0[1] == 3 && c7662mE.f52219J.f12952f != null && c7662mE.f52221L.f12952f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = c1150rd.m6275g() || c1150rd3.m6275g();
        boolean z4 = c1150rd2.m6275g() || c1150rd4.m6275g();
        int i7 = !(!z2 && (((i = this.f22763s0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.f17154r0) {
            C7662mE c7662mE2 = this.f17153q0[i8];
            if (this.f22764t0 || c7662mE2.mo7999c()) {
                CX1 m2586k = go0.m2586k(c7662mE2.f52226Q[this.f22763s0]);
                C1150RD[] c1150rdArr2 = c7662mE2.f52226Q;
                int i9 = this.f22763s0;
                C1150RD c1150rd7 = c1150rdArr2[i9];
                c1150rd7.f12955i = m2586k;
                C1150RD c1150rd8 = c1150rd7.f12952f;
                int i10 = (c1150rd8 == null || c1150rd8.f12950d != this) ? 0 : c1150rd7.f12953g;
                if (i9 == 0 || i9 == i3) {
                    CX1 cx1 = c1150rd6.f12955i;
                    int i11 = this.f22765u0 - i10;
                    C6581fi m2587l = go0.m2587l();
                    CX1 m2588m = go0.m2588m();
                    m2588m.f1987d = 0;
                    m2587l.m29522c(cx1, m2586k, m2588m, i11);
                    go0.m2578c(m2587l);
                } else {
                    CX1 cx12 = c1150rd6.f12955i;
                    int i12 = this.f22765u0 + i10;
                    C6581fi m2587l2 = go0.m2587l();
                    CX1 m2588m2 = go0.m2588m();
                    m2588m2.f1987d = 0;
                    m2587l2.m29521b(cx12, m2586k, m2588m2, i12);
                    go0.m2578c(m2587l2);
                }
                go0.m2580e(c1150rd6.f12955i, m2586k, this.f22765u0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.f22763s0;
        if (i13 == 0) {
            go0.m2580e(c1150rd3.f12955i, c1150rd.f12955i, 0, 8);
            go0.m2580e(c1150rd.f12955i, this.f52229T.f52220K.f12955i, 0, 4);
            go0.m2580e(c1150rd.f12955i, this.f52229T.f52218I.f12955i, 0, 0);
            return;
        }
        if (i13 == 1) {
            go0.m2580e(c1150rd.f12955i, c1150rd3.f12955i, 0, 8);
            go0.m2580e(c1150rd.f12955i, this.f52229T.f52218I.f12955i, 0, 4);
            go0.m2580e(c1150rd.f12955i, this.f52229T.f52220K.f12955i, 0, 0);
        } else if (i13 == 2) {
            go0.m2580e(c1150rd4.f12955i, c1150rd2.f12955i, 0, 8);
            go0.m2580e(c1150rd2.f12955i, this.f52229T.f52221L.f12955i, 0, 4);
            go0.m2580e(c1150rd2.f12955i, this.f52229T.f52219J.f12955i, 0, 0);
        } else if (i13 == 3) {
            go0.m2580e(c1150rd2.f12955i, c1150rd4.f12955i, 0, 8);
            go0.m2580e(c1150rd2.f12955i, this.f52229T.f52219J.f12955i, 0, 4);
            go0.m2580e(c1150rd2.f12955i, this.f52229T.f52221L.f12955i, 0, 0);
        }
    }

    @Override // p000.C7662mE
    /* renamed from: c */
    public final boolean mo7999c() {
        return true;
    }

    @Override // p000.C7662mE
    public final String toString() {
        String m4595l = AbstractC0804Lz.m4595l(this.f52251h0, " {", new StringBuilder("[Barrier] "));
        for (int i = 0; i < this.f17154r0; i++) {
            C7662mE c7662mE = this.f17153q0[i];
            if (i > 0) {
                m4595l = AbstractC0804Lz.m4593j(m4595l, ", ");
            }
            StringBuilder m35205p = AbstractC8323vk.m35205p(m4595l);
            m35205p.append(c7662mE.f52251h0);
            m4595l = m35205p.toString();
        }
        return AbstractC0804Lz.m4593j(m4595l, "}");
    }
}
