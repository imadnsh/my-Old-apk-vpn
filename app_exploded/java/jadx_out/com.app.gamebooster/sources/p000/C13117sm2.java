package p000;

import androidx.media3.common.C1848C;

/* renamed from: sm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13117sm2 implements InterfaceC12465om2 {

    /* renamed from: a */
    public final C12349o31 f57210a;

    /* renamed from: b */
    public final C12515p31 f57211b;

    /* renamed from: c */
    public final int f57212c;

    /* renamed from: d */
    public final InterfaceC0905NY f57213d;

    /* renamed from: e */
    public int[] f57214e = AbstractC12299nm2.f53440a;

    /* renamed from: f */
    public float[] f57215f;

    /* renamed from: g */
    public AbstractC7902pd f57216g;

    /* renamed from: h */
    public AbstractC7902pd f57217h;

    /* renamed from: i */
    public AbstractC7902pd f57218i;

    /* renamed from: j */
    public AbstractC7902pd f57219j;

    /* renamed from: k */
    public float[] f57220k;

    /* renamed from: l */
    public float[] f57221l;

    /* renamed from: m */
    public C13316ty2 f57222m;

    public C13117sm2(C12349o31 c12349o31, C12515p31 c12515p31, int i, InterfaceC0905NY interfaceC0905NY) {
        this.f57210a = c12349o31;
        this.f57211b = c12515p31;
        this.f57212c = i;
        this.f57213d = interfaceC0905NY;
        float[] fArr = AbstractC12299nm2.f53441b;
        this.f57215f = fArr;
        this.f57220k = fArr;
        this.f57221l = fArr;
        this.f57222m = AbstractC12299nm2.f53442c;
    }

    /* renamed from: c */
    public final int m34416c(int i) {
        int i2;
        C12349o31 c12349o31 = this.f57210a;
        int i3 = c12349o31.f53714b;
        c12349o31.getClass();
        if (i3 <= 0 || i3 > c12349o31.f53714b) {
            FB1.m2133G0("");
            throw null;
        }
        int i4 = i3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 <= i4) {
                i2 = (i5 + i4) >>> 1;
                int i6 = c12349o31.f53713a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i4 = i2 - 1;
                } else {
                    i5 = i2 + 1;
                }
            } else {
                i2 = -(i5 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    /* renamed from: d */
    public final float m34417d(int i, int i2, boolean z) {
        InterfaceC0905NY interfaceC0905NY;
        float f;
        C12349o31 c12349o31 = this.f57210a;
        if (i >= c12349o31.f53714b - 1) {
            f = i2;
        } else {
            int m32902c = c12349o31.m32902c(i);
            int m32902c2 = c12349o31.m32902c(i + 1);
            if (i2 == m32902c) {
                f = m32902c;
            } else {
                int i3 = m32902c2 - m32902c;
                C12954rm2 c12954rm2 = (C12954rm2) this.f57211b.m35548b(m32902c);
                if (c12954rm2 == null || (interfaceC0905NY = c12954rm2.f56453b) == null) {
                    interfaceC0905NY = this.f57213d;
                }
                float f2 = i3;
                float mo3196c = interfaceC0905NY.mo3196c((i2 - m32902c) / f2);
                if (z) {
                    return mo3196c;
                }
                f = (f2 * mo3196c) + m32902c;
            }
        }
        return f / 1000;
    }

    /* renamed from: e */
    public final void m34418e(AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        float[] fArr;
        boolean z = this.f57222m != AbstractC12299nm2.f53442c;
        AbstractC7902pd abstractC7902pd4 = this.f57216g;
        C12515p31 c12515p31 = this.f57211b;
        C12349o31 c12349o31 = this.f57210a;
        if (abstractC7902pd4 == null) {
            this.f57216g = abstractC7902pd.mo32240c();
            this.f57217h = abstractC7902pd3.mo32240c();
            int i = c12349o31.f53714b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = c12349o31.m32902c(i2) / 1000;
            }
            this.f57215f = fArr2;
            int i3 = c12349o31.f53714b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.f57214e = iArr;
        }
        if (z) {
            if (this.f57222m != AbstractC12299nm2.f53442c && AbstractC10379bz0.m10859k(this.f57218i, abstractC7902pd) && AbstractC10379bz0.m10859k(this.f57219j, abstractC7902pd2)) {
                return;
            }
            this.f57218i = abstractC7902pd;
            this.f57219j = abstractC7902pd2;
            int mo32239b = abstractC7902pd.mo32239b() + (abstractC7902pd.mo32239b() % 2);
            this.f57220k = new float[mo32239b];
            this.f57221l = new float[mo32239b];
            int i5 = c12349o31.f53714b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int m32902c = c12349o31.m32902c(i6);
                C12954rm2 c12954rm2 = (C12954rm2) c12515p31.m35548b(m32902c);
                if (m32902c == 0 && c12954rm2 == null) {
                    fArr = new float[mo32239b];
                    for (int i7 = 0; i7 < mo32239b; i7++) {
                        fArr[i7] = abstractC7902pd.mo32238a(i7);
                    }
                } else if (m32902c == this.f57212c && c12954rm2 == null) {
                    fArr = new float[mo32239b];
                    for (int i8 = 0; i8 < mo32239b; i8++) {
                        fArr[i8] = abstractC7902pd2.mo32238a(i8);
                    }
                } else {
                    AbstractC10379bz0.m10862n(c12954rm2);
                    AbstractC7902pd abstractC7902pd5 = c12954rm2.f56452a;
                    float[] fArr4 = new float[mo32239b];
                    for (int i9 = 0; i9 < mo32239b; i9++) {
                        fArr4[i9] = abstractC7902pd5.mo32238a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.f57222m = new C13316ty2(this.f57214e, this.f57215f, fArr3);
        }
    }

    @Override // p000.InterfaceC12465om2
    /* renamed from: i */
    public final int mo244i() {
        return 0;
    }

    @Override // p000.InterfaceC12465om2
    /* renamed from: k */
    public final int mo246k() {
        return this.f57212c;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: q */
    public final AbstractC7902pd mo251q(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        long j2 = j / C1848C.MICROS_PER_SECOND;
        int[] iArr = AbstractC12299nm2.f53440a;
        int i = 0;
        long j3 = j2 - 0;
        long j4 = this.f57212c;
        if (j3 < 0) {
            j3 = 0;
        }
        long j5 = j3 > j4 ? j4 : j3;
        if (j5 < 0) {
            return abstractC7902pd3;
        }
        m34418e(abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
        AbstractC7902pd abstractC7902pd4 = this.f57217h;
        AbstractC10379bz0.m10862n(abstractC7902pd4);
        if (this.f57222m != AbstractC12299nm2.f53442c) {
            int i2 = (int) j5;
            float m34417d = m34417d(m34416c(i2), i2, false);
            float[] fArr = this.f57221l;
            C0244Dh[][] c0244DhArr = (C0244Dh[][]) this.f57222m.f58126a;
            float f = c0244DhArr[0][0].f2827a;
            float f2 = c0244DhArr[c0244DhArr.length - 1][0].f2828b;
            if (m34417d < f) {
                m34417d = f;
            }
            if (m34417d <= f2) {
                f2 = m34417d;
            }
            int length = fArr.length;
            boolean z = false;
            for (C0244Dh[] c0244DhArr2 : c0244DhArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    C0244Dh c0244Dh = c0244DhArr2[i4];
                    if (f2 <= c0244Dh.f2828b) {
                        if (c0244Dh.f2842p) {
                            fArr[i3] = c0244Dh.f2843q;
                            fArr[i3 + 1] = c0244Dh.f2844r;
                        } else {
                            c0244Dh.m1577c(f2);
                            fArr[i3] = c0244Dh.m1575a();
                            fArr[i3 + 1] = c0244Dh.m1576b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                abstractC7902pd4.mo32242e(fArr[i], i);
                i++;
            }
        } else {
            AbstractC7902pd mo254t = mo254t((j5 - 1) * C1848C.MICROS_PER_SECOND, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
            AbstractC7902pd mo254t2 = mo254t(j5 * C1848C.MICROS_PER_SECOND, abstractC7902pd, abstractC7902pd2, abstractC7902pd3);
            int mo32239b = mo254t.mo32239b();
            while (i < mo32239b) {
                abstractC7902pd4.mo32242e((mo254t.mo32238a(i) - mo254t2.mo32238a(i)) * 1000.0f, i);
                i++;
            }
        }
        return abstractC7902pd4;
    }

    @Override // p000.InterfaceC12136mm2
    /* renamed from: t */
    public final AbstractC7902pd mo254t(long j, AbstractC7902pd abstractC7902pd, AbstractC7902pd abstractC7902pd2, AbstractC7902pd abstractC7902pd3) {
        AbstractC7902pd abstractC7902pd4;
        AbstractC7902pd abstractC7902pd5;
        float f;
        C0244Dh[][] c0244DhArr;
        boolean z;
        AbstractC7902pd abstractC7902pd6 = abstractC7902pd;
        AbstractC7902pd abstractC7902pd7 = abstractC7902pd2;
        long j2 = j / C1848C.MICROS_PER_SECOND;
        int[] iArr = AbstractC12299nm2.f53440a;
        int i = 0;
        long j3 = j2 - 0;
        int i2 = this.f57212c;
        long j4 = i2;
        if (j3 < 0) {
            j3 = 0;
        }
        if (j3 <= j4) {
            j4 = j3;
        }
        int i3 = (int) j4;
        C12515p31 c12515p31 = this.f57211b;
        C12954rm2 c12954rm2 = (C12954rm2) c12515p31.m35548b(i3);
        if (c12954rm2 != null) {
            return c12954rm2.f56452a;
        }
        if (i3 >= i2) {
            return abstractC7902pd7;
        }
        if (i3 <= 0) {
            return abstractC7902pd6;
        }
        m34418e(abstractC7902pd6, abstractC7902pd7, abstractC7902pd3);
        AbstractC7902pd abstractC7902pd8 = this.f57216g;
        AbstractC10379bz0.m10862n(abstractC7902pd8);
        boolean z2 = true;
        if (this.f57222m != AbstractC12299nm2.f53442c) {
            float m34417d = m34417d(m34416c(i3), i3, false);
            float[] fArr = this.f57220k;
            C0244Dh[][] c0244DhArr2 = (C0244Dh[][]) this.f57222m.f58126a;
            int length = c0244DhArr2.length - 1;
            float f2 = c0244DhArr2[0][0].f2827a;
            float f3 = c0244DhArr2[length][0].f2828b;
            int length2 = fArr.length;
            if (m34417d < f2 || m34417d > f3) {
                if (m34417d > f3) {
                    f2 = f3;
                } else {
                    length = 0;
                }
                float f4 = m34417d - f2;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2 - 1) {
                    C0244Dh c0244Dh = c0244DhArr2[length][i5];
                    boolean z3 = c0244Dh.f2842p;
                    float f5 = c0244Dh.f2844r;
                    float f6 = c0244Dh.f2843q;
                    if (z3) {
                        float f7 = c0244Dh.f2827a;
                        float f8 = c0244Dh.f2837k;
                        f = f4;
                        float f9 = c0244Dh.f2829c;
                        c0244DhArr = c0244DhArr2;
                        fArr[i4] = (f * f6) + AbstractC0804Lz.m4586c(c0244Dh.f2831e, f9, (f2 - f7) * f8, f9);
                        float f10 = (f2 - f7) * f8;
                        float f11 = c0244Dh.f2830d;
                        fArr[i4 + 1] = (f * f5) + AbstractC0804Lz.m4586c(c0244Dh.f2832f, f11, f10, f11);
                    } else {
                        f = f4;
                        c0244DhArr = c0244DhArr2;
                        c0244Dh.m1577c(f2);
                        fArr[i4] = (c0244Dh.m1575a() * f) + (c0244Dh.f2840n * c0244Dh.f2834h) + f6;
                        fArr[i4 + 1] = (c0244Dh.m1576b() * f) + (c0244Dh.f2841o * c0244Dh.f2835i) + f5;
                    }
                    i4 += 2;
                    i5++;
                    f4 = f;
                    c0244DhArr2 = c0244DhArr;
                }
            } else {
                int length3 = c0244DhArr2.length;
                int i6 = 0;
                boolean z4 = false;
                while (i6 < length3) {
                    int i7 = i;
                    int i8 = i7;
                    while (i7 < length2 - 1) {
                        C0244Dh c0244Dh2 = c0244DhArr2[i6][i8];
                        if (m34417d <= c0244Dh2.f2828b) {
                            if (c0244Dh2.f2842p) {
                                float f12 = c0244Dh2.f2827a;
                                float f13 = c0244Dh2.f2837k;
                                float f14 = c0244Dh2.f2829c;
                                z = z2;
                                fArr[i7] = AbstractC0804Lz.m4586c(c0244Dh2.f2831e, f14, (m34417d - f12) * f13, f14);
                                float f15 = c0244Dh2.f2830d;
                                fArr[i7 + 1] = AbstractC0804Lz.m4586c(c0244Dh2.f2832f, f15, (m34417d - f12) * f13, f15);
                            } else {
                                z = z2;
                                c0244Dh2.m1577c(m34417d);
                                fArr[i7] = (c0244Dh2.f2840n * c0244Dh2.f2834h) + c0244Dh2.f2843q;
                                fArr[i7 + 1] = (c0244Dh2.f2841o * c0244Dh2.f2835i) + c0244Dh2.f2844r;
                            }
                            z4 = z;
                        } else {
                            z = z2;
                        }
                        i7 += 2;
                        i8++;
                        z2 = z;
                    }
                    boolean z5 = z2;
                    if (z4) {
                        break;
                    }
                    i6++;
                    z2 = z5;
                    i = 0;
                }
            }
            int length4 = fArr.length;
            for (int i9 = 0; i9 < length4; i9++) {
                abstractC7902pd8.mo32242e(fArr[i9], i9);
            }
        } else {
            int m34416c = m34416c(i3);
            float m34417d2 = m34417d(m34416c, i3, true);
            C12349o31 c12349o31 = this.f57210a;
            C12954rm2 c12954rm22 = (C12954rm2) c12515p31.m35548b(c12349o31.m32902c(m34416c));
            if (c12954rm22 != null && (abstractC7902pd5 = c12954rm22.f56452a) != null) {
                abstractC7902pd6 = abstractC7902pd5;
            }
            C12954rm2 c12954rm23 = (C12954rm2) c12515p31.m35548b(c12349o31.m32902c(m34416c + 1));
            if (c12954rm23 != null && (abstractC7902pd4 = c12954rm23.f56452a) != null) {
                abstractC7902pd7 = abstractC7902pd4;
            }
            int mo32239b = abstractC7902pd8.mo32239b();
            for (int i10 = 0; i10 < mo32239b; i10++) {
                abstractC7902pd8.mo32242e((abstractC7902pd7.mo32238a(i10) * m34417d2) + ((1 - m34417d2) * abstractC7902pd6.mo32238a(i10)), i10);
            }
        }
        return abstractC7902pd8;
    }
}
