package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Km2 extends Ws2 {

    /* renamed from: k */
    public C7534kR f8192k;

    /* renamed from: l */
    public C1314Tm f8193l;

    @Override // p000.InterfaceC6628gR
    /* renamed from: a */
    public final void mo4183a(InterfaceC6628gR interfaceC6628gR) {
        float f;
        float f2;
        float f3;
        int i;
        if (AbstractC0804Lz.m4582A(this.f17231j) == 3) {
            C7662mE c7662mE = this.f17223b;
            m8026l(c7662mE.f52219J, c7662mE.f52221L, 1);
            return;
        }
        C0965OT c0965ot = this.f17226e;
        if (c0965ot.f50839c && !c0965ot.f50846j && this.f17225d == 3) {
            C7662mE c7662mE2 = this.f17223b;
            int i2 = c7662mE2.f52270s;
            if (i2 == 2) {
                C7662mE c7662mE3 = c7662mE2.f52229T;
                if (c7662mE3 != null) {
                    if (c7662mE3.f52244e.f17226e.f50846j) {
                        c0965ot.mo5207d((int) ((r5.f50843g * c7662mE2.f52277z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                C0965OT c0965ot2 = c7662mE2.f52242d.f17226e;
                if (c0965ot2.f50846j) {
                    int i3 = c7662mE2.f52233X;
                    if (i3 == -1) {
                        f = c0965ot2.f50843g;
                        f2 = c7662mE2.f52232W;
                    } else if (i3 == 0) {
                        f3 = c0965ot2.f50843g * c7662mE2.f52232W;
                        i = (int) (f3 + 0.5f);
                        c0965ot.mo5207d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        c0965ot.mo5207d(i);
                    } else {
                        f = c0965ot2.f50843g;
                        f2 = c7662mE2.f52232W;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    c0965ot.mo5207d(i);
                }
            }
        }
        C7534kR c7534kR = this.f17229h;
        if (c7534kR.f50839c) {
            C7534kR c7534kR2 = this.f17230i;
            if (c7534kR2.f50839c) {
                if (c7534kR.f50846j && c7534kR2.f50846j && c0965ot.f50846j) {
                    return;
                }
                if (!c0965ot.f50846j && this.f17225d == 3) {
                    C7662mE c7662mE4 = this.f17223b;
                    if (c7662mE4.f52269r == 0 && !c7662mE4.m32439y()) {
                        C7534kR c7534kR3 = (C7534kR) c7534kR.f50848l.get(0);
                        C7534kR c7534kR4 = (C7534kR) c7534kR2.f50848l.get(0);
                        int i4 = c7534kR3.f50843g + c7534kR.f50842f;
                        int i5 = c7534kR4.f50843g + c7534kR2.f50842f;
                        c7534kR.mo5207d(i4);
                        c7534kR2.mo5207d(i5);
                        c0965ot.mo5207d(i5 - i4);
                        return;
                    }
                }
                if (!c0965ot.f50846j && this.f17225d == 3 && this.f17222a == 1 && c7534kR.f50848l.size() > 0 && c7534kR2.f50848l.size() > 0) {
                    C7534kR c7534kR5 = (C7534kR) c7534kR.f50848l.get(0);
                    int i6 = (((C7534kR) c7534kR2.f50848l.get(0)).f50843g + c7534kR2.f50842f) - (c7534kR5.f50843g + c7534kR.f50842f);
                    int i7 = c0965ot.f10906m;
                    if (i6 < i7) {
                        c0965ot.mo5207d(i6);
                    } else {
                        c0965ot.mo5207d(i7);
                    }
                }
                if (c0965ot.f50846j && c7534kR.f50848l.size() > 0 && c7534kR2.f50848l.size() > 0) {
                    C7534kR c7534kR6 = (C7534kR) c7534kR.f50848l.get(0);
                    C7534kR c7534kR7 = (C7534kR) c7534kR2.f50848l.get(0);
                    int i8 = c7534kR6.f50843g;
                    int i9 = c7534kR.f50842f + i8;
                    int i10 = c7534kR7.f50843g;
                    int i11 = c7534kR2.f50842f + i10;
                    float f4 = this.f17223b.f52245e0;
                    if (c7534kR6 == c7534kR7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    c7534kR.mo5207d((int) ((((i10 - i8) - c0965ot.f50843g) * f4) + i8 + 0.5f));
                    c7534kR2.mo5207d(c7534kR.f50843g + c0965ot.f50843g);
                }
            }
        }
    }

    @Override // p000.Ws2
    /* renamed from: d */
    public final void mo4184d() {
        C7662mE c7662mE;
        C7662mE c7662mE2;
        C7662mE c7662mE3;
        C7662mE c7662mE4;
        C7534kR c7534kR = this.f8192k;
        C7662mE c7662mE5 = this.f17223b;
        boolean z = c7662mE5.f52236a;
        C0965OT c0965ot = this.f17226e;
        if (z) {
            c0965ot.mo5207d(c7662mE5.m32427k());
        }
        boolean z2 = c0965ot.f50846j;
        C7534kR c7534kR2 = this.f17230i;
        C7534kR c7534kR3 = this.f17229h;
        if (!z2) {
            C7662mE c7662mE6 = this.f17223b;
            this.f17225d = c7662mE6.f52267p0[1];
            if (c7662mE6.f52214E) {
                this.f8193l = new C1314Tm(this);
            }
            int i = this.f17225d;
            if (i != 3) {
                if (i == 4 && (c7662mE4 = this.f17223b.f52229T) != null && c7662mE4.f52267p0[1] == 1) {
                    int m32427k = (c7662mE4.m32427k() - this.f17223b.f52219J.m6273e()) - this.f17223b.f52221L.m6273e();
                    Ws2.m8020b(c7534kR3, c7662mE4.f52244e.f17229h, this.f17223b.f52219J.m6273e());
                    Ws2.m8020b(c7534kR2, c7662mE4.f52244e.f17230i, -this.f17223b.f52221L.m6273e());
                    c0965ot.mo5207d(m32427k);
                    return;
                }
                if (i == 1) {
                    c0965ot.mo5207d(this.f17223b.m32427k());
                }
            }
        } else if (this.f17225d == 4 && (c7662mE2 = (c7662mE = this.f17223b).f52229T) != null && c7662mE2.f52267p0[1] == 1) {
            Ws2.m8020b(c7534kR3, c7662mE2.f52244e.f17229h, c7662mE.f52219J.m6273e());
            Ws2.m8020b(c7534kR2, c7662mE2.f52244e.f17230i, -this.f17223b.f52221L.m6273e());
            return;
        }
        boolean z3 = c0965ot.f50846j;
        if (z3) {
            C7662mE c7662mE7 = this.f17223b;
            if (c7662mE7.f52236a) {
                C1150RD[] c1150rdArr = c7662mE7.f52226Q;
                C1150RD c1150rd = c1150rdArr[2];
                C1150RD c1150rd2 = c1150rd.f12952f;
                if (c1150rd2 != null && c1150rdArr[3].f12952f != null) {
                    if (c7662mE7.m32439y()) {
                        c7534kR3.f50842f = this.f17223b.f52226Q[2].m6273e();
                        c7534kR2.f50842f = -this.f17223b.f52226Q[3].m6273e();
                    } else {
                        C7534kR m8021h = Ws2.m8021h(this.f17223b.f52226Q[2]);
                        if (m8021h != null) {
                            Ws2.m8020b(c7534kR3, m8021h, this.f17223b.f52226Q[2].m6273e());
                        }
                        C7534kR m8021h2 = Ws2.m8021h(this.f17223b.f52226Q[3]);
                        if (m8021h2 != null) {
                            Ws2.m8020b(c7534kR2, m8021h2, -this.f17223b.f52226Q[3].m6273e());
                        }
                        c7534kR3.f50838b = true;
                        c7534kR2.f50838b = true;
                    }
                    C7662mE c7662mE8 = this.f17223b;
                    if (c7662mE8.f52214E) {
                        Ws2.m8020b(c7534kR, c7534kR3, c7662mE8.f52237a0);
                        return;
                    }
                    return;
                }
                if (c1150rd2 != null) {
                    C7534kR m8021h3 = Ws2.m8021h(c1150rd);
                    if (m8021h3 != null) {
                        Ws2.m8020b(c7534kR3, m8021h3, this.f17223b.f52226Q[2].m6273e());
                        Ws2.m8020b(c7534kR2, c7534kR3, c0965ot.f50843g);
                        C7662mE c7662mE9 = this.f17223b;
                        if (c7662mE9.f52214E) {
                            Ws2.m8020b(c7534kR, c7534kR3, c7662mE9.f52237a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1150RD c1150rd3 = c1150rdArr[3];
                if (c1150rd3.f12952f != null) {
                    C7534kR m8021h4 = Ws2.m8021h(c1150rd3);
                    if (m8021h4 != null) {
                        Ws2.m8020b(c7534kR2, m8021h4, -this.f17223b.f52226Q[3].m6273e());
                        Ws2.m8020b(c7534kR3, c7534kR2, -c0965ot.f50843g);
                    }
                    C7662mE c7662mE10 = this.f17223b;
                    if (c7662mE10.f52214E) {
                        Ws2.m8020b(c7534kR, c7534kR3, c7662mE10.f52237a0);
                        return;
                    }
                    return;
                }
                C1150RD c1150rd4 = c1150rdArr[4];
                if (c1150rd4.f12952f != null) {
                    C7534kR m8021h5 = Ws2.m8021h(c1150rd4);
                    if (m8021h5 != null) {
                        Ws2.m8020b(c7534kR, m8021h5, 0);
                        Ws2.m8020b(c7534kR3, c7534kR, -this.f17223b.f52237a0);
                        Ws2.m8020b(c7534kR2, c7534kR3, c0965ot.f50843g);
                        return;
                    }
                    return;
                }
                if ((c7662mE7 instanceof AbstractC9860Wj0) || c7662mE7.f52229T == null || c7662mE7.mo8000i(7).f12952f != null) {
                    return;
                }
                C7662mE c7662mE11 = this.f17223b;
                Ws2.m8020b(c7534kR3, c7662mE11.f52229T.f52244e.f17229h, c7662mE11.m32433s());
                Ws2.m8020b(c7534kR2, c7534kR3, c0965ot.f50843g);
                C7662mE c7662mE12 = this.f17223b;
                if (c7662mE12.f52214E) {
                    Ws2.m8020b(c7534kR, c7534kR3, c7662mE12.f52237a0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.f17225d != 3) {
            c0965ot.m31919b(this);
        } else {
            C7662mE c7662mE13 = this.f17223b;
            int i2 = c7662mE13.f52270s;
            if (i2 == 2) {
                C7662mE c7662mE14 = c7662mE13.f52229T;
                if (c7662mE14 != null) {
                    C0965OT c0965ot2 = c7662mE14.f52244e.f17226e;
                    c0965ot.f50848l.add(c0965ot2);
                    c0965ot2.f50847k.add(c0965ot);
                    c0965ot.f50838b = true;
                    c0965ot.f50847k.add(c7534kR3);
                    c0965ot.f50847k.add(c7534kR2);
                }
            } else if (i2 == 3 && !c7662mE13.m32439y()) {
                C7662mE c7662mE15 = this.f17223b;
                if (c7662mE15.f52269r != 3) {
                    C0965OT c0965ot3 = c7662mE15.f52242d.f17226e;
                    c0965ot.f50848l.add(c0965ot3);
                    c0965ot3.f50847k.add(c0965ot);
                    c0965ot.f50838b = true;
                    c0965ot.f50847k.add(c7534kR3);
                    c0965ot.f50847k.add(c7534kR2);
                }
            }
        }
        C7662mE c7662mE16 = this.f17223b;
        C1150RD[] c1150rdArr2 = c7662mE16.f52226Q;
        C1150RD c1150rd5 = c1150rdArr2[2];
        C1150RD c1150rd6 = c1150rd5.f12952f;
        if (c1150rd6 != null && c1150rdArr2[3].f12952f != null) {
            if (c7662mE16.m32439y()) {
                c7534kR3.f50842f = this.f17223b.f52226Q[2].m6273e();
                c7534kR2.f50842f = -this.f17223b.f52226Q[3].m6273e();
            } else {
                C7534kR m8021h6 = Ws2.m8021h(this.f17223b.f52226Q[2]);
                C7534kR m8021h7 = Ws2.m8021h(this.f17223b.f52226Q[3]);
                if (m8021h6 != null) {
                    m8021h6.m31919b(this);
                }
                if (m8021h7 != null) {
                    m8021h7.m31919b(this);
                }
                this.f17231j = 4;
            }
            if (this.f17223b.f52214E) {
                m8023c(c7534kR, c7534kR3, 1, this.f8193l);
            }
        } else if (c1150rd6 != null) {
            C7534kR m8021h8 = Ws2.m8021h(c1150rd5);
            if (m8021h8 != null) {
                Ws2.m8020b(c7534kR3, m8021h8, this.f17223b.f52226Q[2].m6273e());
                m8023c(c7534kR2, c7534kR3, 1, c0965ot);
                if (this.f17223b.f52214E) {
                    m8023c(c7534kR, c7534kR3, 1, this.f8193l);
                }
                if (this.f17225d == 3) {
                    C7662mE c7662mE17 = this.f17223b;
                    if (c7662mE17.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        C10664dl0 c10664dl0 = c7662mE17.f52242d;
                        if (c10664dl0.f17225d == 3) {
                            c10664dl0.f17226e.f50847k.add(c0965ot);
                            c0965ot.f50848l.add(this.f17223b.f52242d.f17226e);
                            c0965ot.f50837a = this;
                        }
                    }
                }
            }
        } else {
            C1150RD c1150rd7 = c1150rdArr2[3];
            if (c1150rd7.f12952f != null) {
                C7534kR m8021h9 = Ws2.m8021h(c1150rd7);
                if (m8021h9 != null) {
                    Ws2.m8020b(c7534kR2, m8021h9, -this.f17223b.f52226Q[3].m6273e());
                    m8023c(c7534kR3, c7534kR2, -1, c0965ot);
                    if (this.f17223b.f52214E) {
                        m8023c(c7534kR, c7534kR3, 1, this.f8193l);
                    }
                }
            } else {
                C1150RD c1150rd8 = c1150rdArr2[4];
                if (c1150rd8.f12952f != null) {
                    C7534kR m8021h10 = Ws2.m8021h(c1150rd8);
                    if (m8021h10 != null) {
                        Ws2.m8020b(c7534kR, m8021h10, 0);
                        m8023c(c7534kR3, c7534kR, -1, this.f8193l);
                        m8023c(c7534kR2, c7534kR3, 1, c0965ot);
                    }
                } else if (!(c7662mE16 instanceof AbstractC9860Wj0) && (c7662mE3 = c7662mE16.f52229T) != null) {
                    Ws2.m8020b(c7534kR3, c7662mE3.f52244e.f17229h, c7662mE16.m32433s());
                    m8023c(c7534kR2, c7534kR3, 1, c0965ot);
                    if (this.f17223b.f52214E) {
                        m8023c(c7534kR, c7534kR3, 1, this.f8193l);
                    }
                    if (this.f17225d == 3) {
                        C7662mE c7662mE18 = this.f17223b;
                        if (c7662mE18.f52232W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            C10664dl0 c10664dl02 = c7662mE18.f52242d;
                            if (c10664dl02.f17225d == 3) {
                                c10664dl02.f17226e.f50847k.add(c0965ot);
                                c0965ot.f50848l.add(this.f17223b.f52242d.f17226e);
                                c0965ot.f50837a = this;
                            }
                        }
                    }
                }
            }
        }
        if (c0965ot.f50848l.size() == 0) {
            c0965ot.f50839c = true;
        }
    }

    @Override // p000.Ws2
    /* renamed from: e */
    public final void mo4185e() {
        C7534kR c7534kR = this.f17229h;
        if (c7534kR.f50846j) {
            this.f17223b.f52235Z = c7534kR.f50843g;
        }
    }

    @Override // p000.Ws2
    /* renamed from: f */
    public final void mo4186f() {
        this.f17224c = null;
        this.f17229h.m31920c();
        this.f17230i.m31920c();
        this.f8192k.m31920c();
        this.f17226e.m31920c();
        this.f17228g = false;
    }

    @Override // p000.Ws2
    /* renamed from: k */
    public final boolean mo4187k() {
        return this.f17225d != 3 || this.f17223b.f52270s == 0;
    }

    /* renamed from: m */
    public final void m4188m() {
        this.f17228g = false;
        C7534kR c7534kR = this.f17229h;
        c7534kR.m31920c();
        c7534kR.f50846j = false;
        C7534kR c7534kR2 = this.f17230i;
        c7534kR2.m31920c();
        c7534kR2.f50846j = false;
        C7534kR c7534kR3 = this.f8192k;
        c7534kR3.m31920c();
        c7534kR3.f50846j = false;
        this.f17226e.f50846j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f17223b.f52251h0;
    }
}
