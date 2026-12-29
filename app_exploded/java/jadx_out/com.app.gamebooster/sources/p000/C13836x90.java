package p000;

/* renamed from: x90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13836x90 {

    /* renamed from: a */
    public int f60155a;

    /* renamed from: d */
    public C1150RD f60158d;

    /* renamed from: e */
    public C1150RD f60159e;

    /* renamed from: f */
    public C1150RD f60160f;

    /* renamed from: g */
    public C1150RD f60161g;

    /* renamed from: h */
    public int f60162h;

    /* renamed from: i */
    public int f60163i;

    /* renamed from: j */
    public int f60164j;

    /* renamed from: k */
    public int f60165k;

    /* renamed from: q */
    public int f60171q;

    /* renamed from: r */
    public final /* synthetic */ C14161z90 f60172r;

    /* renamed from: b */
    public C7662mE f60156b = null;

    /* renamed from: c */
    public int f60157c = 0;

    /* renamed from: l */
    public int f60166l = 0;

    /* renamed from: m */
    public int f60167m = 0;

    /* renamed from: n */
    public int f60168n = 0;

    /* renamed from: o */
    public int f60169o = 0;

    /* renamed from: p */
    public int f60170p = 0;

    public C13836x90(C14161z90 c14161z90, int i, C1150RD c1150rd, C1150RD c1150rd2, C1150RD c1150rd3, C1150RD c1150rd4, int i2) {
        this.f60172r = c14161z90;
        this.f60155a = i;
        this.f60158d = c1150rd;
        this.f60159e = c1150rd2;
        this.f60160f = c1150rd3;
        this.f60161g = c1150rd4;
        this.f60162h = c14161z90.f61691w0;
        this.f60163i = c14161z90.f61687s0;
        this.f60164j = c14161z90.f61692x0;
        this.f60165k = c14161z90.f61688t0;
        this.f60171q = i2;
    }

    /* renamed from: a */
    public final void m35657a(C7662mE c7662mE) {
        int i = this.f60155a;
        C14161z90 c14161z90 = this.f60172r;
        if (i == 0) {
            int m36289U = c14161z90.m36289U(c7662mE, this.f60171q);
            if (c7662mE.f52267p0[0] == 3) {
                this.f60170p++;
                m36289U = 0;
            }
            this.f60166l = m36289U + (c7662mE.f52249g0 != 8 ? c14161z90.f61674P0 : 0) + this.f60166l;
            int m36288T = c14161z90.m36288T(c7662mE, this.f60171q);
            if (this.f60156b == null || this.f60157c < m36288T) {
                this.f60156b = c7662mE;
                this.f60157c = m36288T;
                this.f60167m = m36288T;
            }
        } else {
            int m36289U2 = c14161z90.m36289U(c7662mE, this.f60171q);
            int m36288T2 = c14161z90.m36288T(c7662mE, this.f60171q);
            if (c7662mE.f52267p0[1] == 3) {
                this.f60170p++;
                m36288T2 = 0;
            }
            this.f60167m = m36288T2 + (c7662mE.f52249g0 != 8 ? c14161z90.f61675Q0 : 0) + this.f60167m;
            if (this.f60156b == null || this.f60157c < m36289U2) {
                this.f60156b = c7662mE;
                this.f60157c = m36289U2;
                this.f60166l = m36289U2;
            }
        }
        this.f60169o++;
    }

    /* renamed from: b */
    public final void m35658b(int i, boolean z, boolean z2) {
        C14161z90 c14161z90;
        int i2;
        int i3;
        int i4;
        C7662mE c7662mE;
        boolean z3;
        int i5;
        int i6;
        char c;
        float f;
        float f2;
        float f3;
        int i7;
        float f4;
        float f5;
        int i8;
        int i9 = this.f60169o;
        int i10 = 0;
        while (true) {
            c14161z90 = this.f60172r;
            if (i10 >= i9 || (i8 = this.f60168n + i10) >= c14161z90.f61686b1) {
                break;
            }
            C7662mE c7662mE2 = c14161z90.f61685a1[i8];
            if (c7662mE2 != null) {
                c7662mE2.m32409D();
            }
            i10++;
        }
        if (i9 == 0 || this.f60156b == null) {
            return;
        }
        boolean z4 = z2 && i == 0;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = this.f60168n + (z ? (i9 - 1) - i13 : i13);
            if (i14 >= c14161z90.f61686b1) {
                break;
            }
            C7662mE c7662mE3 = c14161z90.f61685a1[i14];
            if (c7662mE3 != null && c7662mE3.f52249g0 == 0) {
                if (i11 == -1) {
                    i11 = i13;
                }
                i12 = i13;
            }
        }
        if (this.f60155a == 0) {
            C7662mE c7662mE4 = this.f60156b;
            c7662mE4.f52255j0 = c14161z90.f61663E0;
            C1150RD c1150rd = c7662mE4.f52221L;
            C1150RD c1150rd2 = c7662mE4.f52219J;
            int i15 = this.f60163i;
            if (i > 0) {
                i15 += c14161z90.f61675Q0;
            }
            c1150rd2.m6269a(this.f60159e, i15);
            if (z2) {
                c1150rd.m6269a(this.f60161g, this.f60165k);
            }
            if (i > 0) {
                this.f60159e.f12950d.f52221L.m6269a(c1150rd2, 0);
            }
            if (c14161z90.f61677S0 == 3 && !c7662mE4.f52214E) {
                for (int i16 = 0; i16 < i9; i16++) {
                    int i17 = this.f60168n + (z ? (i9 - 1) - i16 : i16);
                    if (i17 >= c14161z90.f61686b1) {
                        break;
                    }
                    c7662mE = c14161z90.f61685a1[i17];
                    if (c7662mE.f52214E) {
                        break;
                    }
                }
            }
            c7662mE = c7662mE4;
            int i18 = 0;
            C7662mE c7662mE5 = null;
            while (i18 < i9) {
                int i19 = z ? (i9 - 1) - i18 : i18;
                int i20 = this.f60168n + i19;
                if (i20 >= c14161z90.f61686b1) {
                    return;
                }
                C7662mE c7662mE6 = c14161z90.f61685a1[i20];
                if (c7662mE6 == null) {
                    i6 = i9;
                    z3 = z4;
                    i5 = i12;
                    c = 3;
                } else {
                    C1150RD c1150rd3 = c7662mE6.f52221L;
                    C1150RD c1150rd4 = c7662mE6.f52219J;
                    C1150RD c1150rd5 = c7662mE6.f52218I;
                    z3 = z4;
                    if (i18 == 0) {
                        i5 = i12;
                        c7662mE6.m32423f(c1150rd5, this.f60158d, this.f60162h);
                    } else {
                        i5 = i12;
                    }
                    if (i19 == 0) {
                        int i21 = c14161z90.f61662D0;
                        if (z) {
                            f = 1.0f;
                            f2 = 1.0f - c14161z90.f61668J0;
                        } else {
                            f = 1.0f;
                            f2 = c14161z90.f61668J0;
                        }
                        if (this.f60168n == 0) {
                            i7 = c14161z90.f61664F0;
                            f3 = f2;
                            if (i7 != -1) {
                                if (z) {
                                    f5 = c14161z90.f61670L0;
                                    f4 = f - f5;
                                    c7662mE6.f52253i0 = i7;
                                    c7662mE6.f52243d0 = f4;
                                } else {
                                    f4 = c14161z90.f61670L0;
                                    c7662mE6.f52253i0 = i7;
                                    c7662mE6.f52243d0 = f4;
                                }
                            }
                        } else {
                            f3 = f2;
                        }
                        if (!z2 || (i7 = c14161z90.f61666H0) == -1) {
                            i7 = i21;
                            f4 = f3;
                        } else if (z) {
                            f5 = c14161z90.f61672N0;
                            f4 = f - f5;
                        } else {
                            f4 = c14161z90.f61672N0;
                        }
                        c7662mE6.f52253i0 = i7;
                        c7662mE6.f52243d0 = f4;
                    }
                    if (i18 == i9 - 1) {
                        i6 = i9;
                        c7662mE6.m32423f(c7662mE6.f52220K, this.f60160f, this.f60164j);
                    } else {
                        i6 = i9;
                    }
                    if (c7662mE5 != null) {
                        C1150RD c1150rd6 = c7662mE5.f52220K;
                        c1150rd5.m6269a(c1150rd6, c14161z90.f61674P0);
                        if (i18 == i11) {
                            int i22 = this.f60162h;
                            if (c1150rd5.m6276h()) {
                                c1150rd5.f12954h = i22;
                            }
                        }
                        c1150rd6.m6269a(c1150rd5, 0);
                        if (i18 == i5 + 1) {
                            int i23 = this.f60164j;
                            if (c1150rd6.m6276h()) {
                                c1150rd6.f12954h = i23;
                            }
                        }
                    }
                    if (c7662mE6 != c7662mE4) {
                        int i24 = c14161z90.f61677S0;
                        c = 3;
                        if (i24 == 3 && c7662mE.f52214E && c7662mE6 != c7662mE && c7662mE6.f52214E) {
                            c7662mE6.f52222M.m6269a(c7662mE.f52222M, 0);
                        } else if (i24 == 0) {
                            c1150rd4.m6269a(c1150rd2, 0);
                        } else if (i24 == 1) {
                            c1150rd3.m6269a(c1150rd, 0);
                        } else if (z3) {
                            c1150rd4.m6269a(this.f60159e, this.f60163i);
                            c1150rd3.m6269a(this.f60161g, this.f60165k);
                        } else {
                            c1150rd4.m6269a(c1150rd2, 0);
                            c1150rd3.m6269a(c1150rd, 0);
                        }
                    } else {
                        c = 3;
                    }
                    c7662mE5 = c7662mE6;
                }
                i18++;
                z4 = z3;
                i12 = i5;
                i9 = i6;
            }
            return;
        }
        int i25 = i9;
        boolean z5 = z4;
        int i26 = i12;
        C7662mE c7662mE7 = this.f60156b;
        c7662mE7.f52253i0 = c14161z90.f61662D0;
        C1150RD c1150rd7 = c7662mE7.f52218I;
        C1150RD c1150rd8 = c7662mE7.f52220K;
        int i27 = this.f60162h;
        if (i > 0) {
            i27 += c14161z90.f61674P0;
        }
        if (z) {
            c1150rd8.m6269a(this.f60160f, i27);
            if (z2) {
                c1150rd7.m6269a(this.f60158d, this.f60164j);
            }
            if (i > 0) {
                this.f60160f.f12950d.f52218I.m6269a(c1150rd8, 0);
            }
        } else {
            c1150rd7.m6269a(this.f60158d, i27);
            if (z2) {
                c1150rd8.m6269a(this.f60160f, this.f60164j);
            }
            if (i > 0) {
                this.f60158d.f12950d.f52220K.m6269a(c1150rd7, 0);
            }
        }
        int i28 = 0;
        C7662mE c7662mE8 = null;
        while (true) {
            int i29 = i25;
            if (i28 >= i29 || (i2 = this.f60168n + i28) >= c14161z90.f61686b1) {
                return;
            }
            C7662mE c7662mE9 = c14161z90.f61685a1[i2];
            if (c7662mE9 == null) {
                i25 = i29;
            } else {
                C1150RD c1150rd9 = c7662mE9.f52219J;
                C1150RD c1150rd10 = c7662mE9.f52220K;
                C1150RD c1150rd11 = c7662mE9.f52218I;
                if (i28 == 0) {
                    c7662mE9.m32423f(c1150rd9, this.f60159e, this.f60163i);
                    int i30 = c14161z90.f61663E0;
                    float f6 = c14161z90.f61669K0;
                    if (this.f60168n == 0) {
                        i4 = c14161z90.f61665G0;
                        i25 = i29;
                        i3 = -1;
                        if (i4 != -1) {
                            f6 = c14161z90.f61671M0;
                            i30 = i4;
                            c7662mE9.f52255j0 = i30;
                            c7662mE9.f52245e0 = f6;
                        }
                    } else {
                        i25 = i29;
                        i3 = -1;
                    }
                    if (z2 && (i4 = c14161z90.f61667I0) != i3) {
                        f6 = c14161z90.f61673O0;
                        i30 = i4;
                    }
                    c7662mE9.f52255j0 = i30;
                    c7662mE9.f52245e0 = f6;
                } else {
                    i25 = i29;
                }
                if (i28 == i25 - 1) {
                    c7662mE9.m32423f(c7662mE9.f52221L, this.f60161g, this.f60165k);
                }
                if (c7662mE8 != null) {
                    C1150RD c1150rd12 = c7662mE8.f52221L;
                    c1150rd9.m6269a(c1150rd12, c14161z90.f61675Q0);
                    if (i28 == i11) {
                        int i31 = this.f60163i;
                        if (c1150rd9.m6276h()) {
                            c1150rd9.f12954h = i31;
                        }
                    }
                    c1150rd12.m6269a(c1150rd9, 0);
                    if (i28 == i26 + 1) {
                        int i32 = this.f60165k;
                        if (c1150rd12.m6276h()) {
                            c1150rd12.f12954h = i32;
                        }
                    }
                }
                if (c7662mE9 != c7662mE7) {
                    if (z) {
                        int i33 = c14161z90.f61676R0;
                        if (i33 == 0) {
                            c1150rd10.m6269a(c1150rd8, 0);
                        } else if (i33 == 1) {
                            c1150rd11.m6269a(c1150rd7, 0);
                        } else if (i33 == 2) {
                            c1150rd11.m6269a(c1150rd7, 0);
                            c1150rd10.m6269a(c1150rd8, 0);
                        }
                    } else {
                        int i34 = c14161z90.f61676R0;
                        if (i34 == 0) {
                            c1150rd11.m6269a(c1150rd7, 0);
                        } else if (i34 == 1) {
                            c1150rd10.m6269a(c1150rd8, 0);
                        } else if (i34 == 2) {
                            if (z5) {
                                c1150rd11.m6269a(this.f60158d, this.f60162h);
                                c1150rd10.m6269a(this.f60160f, this.f60164j);
                            } else {
                                c1150rd11.m6269a(c1150rd7, 0);
                                c1150rd10.m6269a(c1150rd8, 0);
                            }
                        }
                        c7662mE8 = c7662mE9;
                    }
                }
                c7662mE8 = c7662mE9;
            }
            i28++;
        }
    }

    /* renamed from: c */
    public final int m35659c() {
        return this.f60155a == 1 ? this.f60167m - this.f60172r.f61675Q0 : this.f60167m;
    }

    /* renamed from: d */
    public final int m35660d() {
        return this.f60155a == 0 ? this.f60166l - this.f60172r.f61674P0 : this.f60166l;
    }

    /* renamed from: e */
    public final void m35661e(int i) {
        C14161z90 c14161z90;
        int i2;
        int i3 = this.f60170p;
        if (i3 == 0) {
            return;
        }
        int i4 = this.f60169o;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            c14161z90 = this.f60172r;
            if (i6 >= i4 || (i2 = this.f60168n + i6) >= c14161z90.f61686b1) {
                break;
            }
            C7662mE c7662mE = c14161z90.f61685a1[i2];
            if (this.f60155a == 0) {
                if (c7662mE != null) {
                    int[] iArr = c7662mE.f52267p0;
                    if (iArr[0] == 3 && c7662mE.f52269r == 0) {
                        c14161z90.m36290V(1, i5, iArr[1], c7662mE.m32427k(), c7662mE);
                    }
                }
            } else if (c7662mE != null) {
                int[] iArr2 = c7662mE.f52267p0;
                if (iArr2[1] == 3 && c7662mE.f52270s == 0) {
                    int i7 = i5;
                    c14161z90.m36290V(iArr2[0], c7662mE.m32431q(), 1, i7, c7662mE);
                    i5 = i7;
                }
            }
            i6++;
        }
        this.f60166l = 0;
        this.f60167m = 0;
        this.f60156b = null;
        this.f60157c = 0;
        int i8 = this.f60169o;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f60168n + i9;
            if (i10 >= c14161z90.f61686b1) {
                return;
            }
            C7662mE c7662mE2 = c14161z90.f61685a1[i10];
            if (this.f60155a == 0) {
                int m32431q = c7662mE2.m32431q();
                int i11 = c14161z90.f61674P0;
                if (c7662mE2.f52249g0 == 8) {
                    i11 = 0;
                }
                this.f60166l = m32431q + i11 + this.f60166l;
                int m36288T = c14161z90.m36288T(c7662mE2, this.f60171q);
                if (this.f60156b == null || this.f60157c < m36288T) {
                    this.f60156b = c7662mE2;
                    this.f60157c = m36288T;
                    this.f60167m = m36288T;
                }
            } else {
                int m36289U = c14161z90.m36289U(c7662mE2, this.f60171q);
                int m36288T2 = c14161z90.m36288T(c7662mE2, this.f60171q);
                int i12 = c14161z90.f61675Q0;
                if (c7662mE2.f52249g0 == 8) {
                    i12 = 0;
                }
                this.f60167m = m36288T2 + i12 + this.f60167m;
                if (this.f60156b == null || this.f60157c < m36289U) {
                    this.f60156b = c7662mE2;
                    this.f60157c = m36289U;
                    this.f60166l = m36289U;
                }
            }
        }
    }

    /* renamed from: f */
    public final void m35662f(int i, C1150RD c1150rd, C1150RD c1150rd2, C1150RD c1150rd3, C1150RD c1150rd4, int i2, int i3, int i4, int i5, int i6) {
        this.f60155a = i;
        this.f60158d = c1150rd;
        this.f60159e = c1150rd2;
        this.f60160f = c1150rd3;
        this.f60161g = c1150rd4;
        this.f60162h = i2;
        this.f60163i = i3;
        this.f60164j = i4;
        this.f60165k = i5;
        this.f60171q = i6;
    }
}
