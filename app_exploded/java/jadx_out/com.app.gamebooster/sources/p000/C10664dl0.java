package p000;

/* renamed from: dl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10664dl0 extends Ws2 {

    /* renamed from: k */
    public static final int[] f43595k = new int[2];

    /* renamed from: m */
    public static void m28884m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0243, code lost:
    
        if (r5 != 1) goto L125;
     */
    @Override // p000.InterfaceC6628gR
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo4183a(p000.InterfaceC6628gR r24) {
        /*
            Method dump skipped, instructions count: 913
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10664dl0.mo4183a(gR):void");
    }

    @Override // p000.Ws2
    /* renamed from: d */
    public final void mo4184d() {
        C7662mE c7662mE;
        C7662mE c7662mE2;
        int i;
        C7662mE c7662mE3;
        C7662mE c7662mE4;
        int i2;
        C7662mE c7662mE5 = this.f17223b;
        boolean z = c7662mE5.f52236a;
        C0965OT c0965ot = this.f17226e;
        if (z) {
            c0965ot.mo5207d(c7662mE5.m32431q());
        }
        boolean z2 = c0965ot.f50846j;
        C7534kR c7534kR = this.f17230i;
        C7534kR c7534kR2 = this.f17229h;
        if (!z2) {
            C7662mE c7662mE6 = this.f17223b;
            int i3 = c7662mE6.f52267p0[0];
            this.f17225d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (c7662mE4 = c7662mE6.f52229T) != null && ((i2 = c7662mE4.f52267p0[0]) == 1 || i2 == 4)) {
                    int m32431q = (c7662mE4.m32431q() - this.f17223b.f52218I.m6273e()) - this.f17223b.f52220K.m6273e();
                    Ws2.m8020b(c7534kR2, c7662mE4.f52242d.f17229h, this.f17223b.f52218I.m6273e());
                    Ws2.m8020b(c7534kR, c7662mE4.f52242d.f17230i, -this.f17223b.f52220K.m6273e());
                    c0965ot.mo5207d(m32431q);
                    return;
                }
                if (i3 == 1) {
                    c0965ot.mo5207d(c7662mE6.m32431q());
                }
            }
        } else if (this.f17225d == 4 && (c7662mE2 = (c7662mE = this.f17223b).f52229T) != null && ((i = c7662mE2.f52267p0[0]) == 1 || i == 4)) {
            Ws2.m8020b(c7534kR2, c7662mE2.f52242d.f17229h, c7662mE.f52218I.m6273e());
            Ws2.m8020b(c7534kR, c7662mE2.f52242d.f17230i, -this.f17223b.f52220K.m6273e());
            return;
        }
        if (c0965ot.f50846j) {
            C7662mE c7662mE7 = this.f17223b;
            if (c7662mE7.f52236a) {
                C1150RD[] c1150rdArr = c7662mE7.f52226Q;
                C1150RD c1150rd = c1150rdArr[0];
                C1150RD c1150rd2 = c1150rd.f12952f;
                if (c1150rd2 != null && c1150rdArr[1].f12952f != null) {
                    if (c7662mE7.m32438x()) {
                        c7534kR2.f50842f = this.f17223b.f52226Q[0].m6273e();
                        c7534kR.f50842f = -this.f17223b.f52226Q[1].m6273e();
                        return;
                    }
                    C7534kR m8021h = Ws2.m8021h(this.f17223b.f52226Q[0]);
                    if (m8021h != null) {
                        Ws2.m8020b(c7534kR2, m8021h, this.f17223b.f52226Q[0].m6273e());
                    }
                    C7534kR m8021h2 = Ws2.m8021h(this.f17223b.f52226Q[1]);
                    if (m8021h2 != null) {
                        Ws2.m8020b(c7534kR, m8021h2, -this.f17223b.f52226Q[1].m6273e());
                    }
                    c7534kR2.f50838b = true;
                    c7534kR.f50838b = true;
                    return;
                }
                if (c1150rd2 != null) {
                    C7534kR m8021h3 = Ws2.m8021h(c1150rd);
                    if (m8021h3 != null) {
                        Ws2.m8020b(c7534kR2, m8021h3, this.f17223b.f52226Q[0].m6273e());
                        Ws2.m8020b(c7534kR, c7534kR2, c0965ot.f50843g);
                        return;
                    }
                    return;
                }
                C1150RD c1150rd3 = c1150rdArr[1];
                if (c1150rd3.f12952f != null) {
                    C7534kR m8021h4 = Ws2.m8021h(c1150rd3);
                    if (m8021h4 != null) {
                        Ws2.m8020b(c7534kR, m8021h4, -this.f17223b.f52226Q[1].m6273e());
                        Ws2.m8020b(c7534kR2, c7534kR, -c0965ot.f50843g);
                        return;
                    }
                    return;
                }
                if ((c7662mE7 instanceof AbstractC9860Wj0) || c7662mE7.f52229T == null || c7662mE7.mo8000i(7).f12952f != null) {
                    return;
                }
                C7662mE c7662mE8 = this.f17223b;
                Ws2.m8020b(c7534kR2, c7662mE8.f52229T.f52242d.f17229h, c7662mE8.m32432r());
                Ws2.m8020b(c7534kR, c7534kR2, c0965ot.f50843g);
                return;
            }
        }
        if (this.f17225d == 3) {
            C7662mE c7662mE9 = this.f17223b;
            int i4 = c7662mE9.f52269r;
            if (i4 == 2) {
                C7662mE c7662mE10 = c7662mE9.f52229T;
                if (c7662mE10 != null) {
                    C0965OT c0965ot2 = c7662mE10.f52244e.f17226e;
                    c0965ot.f50848l.add(c0965ot2);
                    c0965ot2.f50847k.add(c0965ot);
                    c0965ot.f50838b = true;
                    c0965ot.f50847k.add(c7534kR2);
                    c0965ot.f50847k.add(c7534kR);
                }
            } else if (i4 == 3) {
                if (c7662mE9.f52270s == 3) {
                    c7534kR2.f50837a = this;
                    c7534kR.f50837a = this;
                    Km2 km2 = c7662mE9.f52244e;
                    km2.f17229h.f50837a = this;
                    km2.f17230i.f50837a = this;
                    c0965ot.f50837a = this;
                    if (c7662mE9.m32439y()) {
                        c0965ot.f50848l.add(this.f17223b.f52244e.f17226e);
                        this.f17223b.f52244e.f17226e.f50847k.add(c0965ot);
                        Km2 km22 = this.f17223b.f52244e;
                        km22.f17226e.f50837a = this;
                        c0965ot.f50848l.add(km22.f17229h);
                        c0965ot.f50848l.add(this.f17223b.f52244e.f17230i);
                        this.f17223b.f52244e.f17229h.f50847k.add(c0965ot);
                        this.f17223b.f52244e.f17230i.f50847k.add(c0965ot);
                    } else if (this.f17223b.m32438x()) {
                        this.f17223b.f52244e.f17226e.f50848l.add(c0965ot);
                        c0965ot.f50847k.add(this.f17223b.f52244e.f17226e);
                    } else {
                        this.f17223b.f52244e.f17226e.f50848l.add(c0965ot);
                    }
                } else {
                    C0965OT c0965ot3 = c7662mE9.f52244e.f17226e;
                    c0965ot.f50848l.add(c0965ot3);
                    c0965ot3.f50847k.add(c0965ot);
                    this.f17223b.f52244e.f17229h.f50847k.add(c0965ot);
                    this.f17223b.f52244e.f17230i.f50847k.add(c0965ot);
                    c0965ot.f50838b = true;
                    c0965ot.f50847k.add(c7534kR2);
                    c0965ot.f50847k.add(c7534kR);
                    c7534kR2.f50848l.add(c0965ot);
                    c7534kR.f50848l.add(c0965ot);
                }
            }
        }
        C7662mE c7662mE11 = this.f17223b;
        C1150RD[] c1150rdArr2 = c7662mE11.f52226Q;
        C1150RD c1150rd4 = c1150rdArr2[0];
        C1150RD c1150rd5 = c1150rd4.f12952f;
        if (c1150rd5 != null && c1150rdArr2[1].f12952f != null) {
            if (c7662mE11.m32438x()) {
                c7534kR2.f50842f = this.f17223b.f52226Q[0].m6273e();
                c7534kR.f50842f = -this.f17223b.f52226Q[1].m6273e();
                return;
            }
            C7534kR m8021h5 = Ws2.m8021h(this.f17223b.f52226Q[0]);
            C7534kR m8021h6 = Ws2.m8021h(this.f17223b.f52226Q[1]);
            if (m8021h5 != null) {
                m8021h5.m31919b(this);
            }
            if (m8021h6 != null) {
                m8021h6.m31919b(this);
            }
            this.f17231j = 4;
            return;
        }
        if (c1150rd5 != null) {
            C7534kR m8021h7 = Ws2.m8021h(c1150rd4);
            if (m8021h7 != null) {
                Ws2.m8020b(c7534kR2, m8021h7, this.f17223b.f52226Q[0].m6273e());
                m8023c(c7534kR, c7534kR2, 1, c0965ot);
                return;
            }
            return;
        }
        C1150RD c1150rd6 = c1150rdArr2[1];
        if (c1150rd6.f12952f != null) {
            C7534kR m8021h8 = Ws2.m8021h(c1150rd6);
            if (m8021h8 != null) {
                Ws2.m8020b(c7534kR, m8021h8, -this.f17223b.f52226Q[1].m6273e());
                m8023c(c7534kR2, c7534kR, -1, c0965ot);
                return;
            }
            return;
        }
        if ((c7662mE11 instanceof AbstractC9860Wj0) || (c7662mE3 = c7662mE11.f52229T) == null) {
            return;
        }
        Ws2.m8020b(c7534kR2, c7662mE3.f52242d.f17229h, c7662mE11.m32432r());
        m8023c(c7534kR, c7534kR2, 1, c0965ot);
    }

    @Override // p000.Ws2
    /* renamed from: e */
    public final void mo4185e() {
        C7534kR c7534kR = this.f17229h;
        if (c7534kR.f50846j) {
            this.f17223b.f52234Y = c7534kR.f50843g;
        }
    }

    @Override // p000.Ws2
    /* renamed from: f */
    public final void mo4186f() {
        this.f17224c = null;
        this.f17229h.m31920c();
        this.f17230i.m31920c();
        this.f17226e.m31920c();
        this.f17228g = false;
    }

    @Override // p000.Ws2
    /* renamed from: k */
    public final boolean mo4187k() {
        return this.f17225d != 3 || this.f17223b.f52269r == 0;
    }

    /* renamed from: n */
    public final void m28885n() {
        this.f17228g = false;
        C7534kR c7534kR = this.f17229h;
        c7534kR.m31920c();
        c7534kR.f50846j = false;
        C7534kR c7534kR2 = this.f17230i;
        c7534kR2.m31920c();
        c7534kR2.f50846j = false;
        this.f17226e.f50846j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f17223b.f52251h0;
    }
}
