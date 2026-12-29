package p000;

/* renamed from: bU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10292bU0 implements YI0 {

    /* renamed from: a */
    public final AbstractC10129aU0 f21812a;

    public C10292bU0(AbstractC10129aU0 abstractC10129aU0) {
        this.f21812a = abstractC10129aU0;
    }

    @Override // p000.YI0
    /* renamed from: A */
    public final long mo8545A(YI0 yi0, long j) {
        boolean z = yi0 instanceof C10292bU0;
        AbstractC10129aU0 abstractC10129aU0 = this.f21812a;
        if (!z) {
            AbstractC10129aU0 m2902A = H02.m2902A(abstractC10129aU0);
            YI0 yi02 = m2902A.f20069o;
            long mo8545A = mo8545A(m2902A.f20072r, j);
            long j2 = m2902A.f20070p;
            long m34281f = C13089sd1.m34281f(mo8545A, (4294967295L & Float.floatToRawIntBits((int) (j2 & 4294967295L))) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32));
            YI0 mo8552f = yi02.mo8552f();
            if (mo8552f != null) {
                yi02 = mo8552f;
            }
            return C13089sd1.m34282g(m34281f, ((AbstractC11715k91) yi02).mo8545A(yi0, 0L));
        }
        AbstractC10129aU0 abstractC10129aU02 = ((C10292bU0) yi0).f21812a;
        AbstractC11715k91 abstractC11715k91 = abstractC10129aU02.f20069o;
        abstractC11715k91.m31867d1();
        AbstractC10129aU0 mo1419S0 = abstractC10129aU0.f20069o.m31857Q0(abstractC11715k91).mo1419S0();
        if (mo1419S0 != null) {
            long m36233b = C14125yx0.m36233b(C14125yx0.m36234c(abstractC10129aU02.m9271M0(mo1419S0, false), FB1.m2126A0(j)), abstractC10129aU0.m9271M0(mo1419S0, false));
            return (Float.floatToRawIntBits((int) (m36233b >> 32)) << 32) | (Float.floatToRawIntBits((int) (m36233b & 4294967295L)) & 4294967295L);
        }
        AbstractC10129aU0 m2902A2 = H02.m2902A(abstractC10129aU02);
        long m36234c = C14125yx0.m36234c(C14125yx0.m36234c(abstractC10129aU02.m9271M0(m2902A2, false), m2902A2.f20070p), FB1.m2126A0(j));
        AbstractC10129aU0 m2902A3 = H02.m2902A(abstractC10129aU0);
        long m36233b2 = C14125yx0.m36233b(m36234c, C14125yx0.m36234c(abstractC10129aU0.m9271M0(m2902A3, false), m2902A3.f20070p));
        long floatToRawIntBits = Float.floatToRawIntBits((int) (m36233b2 >> 32));
        long floatToRawIntBits2 = Float.floatToRawIntBits((int) (m36233b2 & 4294967295L)) & 4294967295L;
        AbstractC11715k91 abstractC11715k912 = m2902A3.f20069o.f50655q;
        AbstractC10379bz0.m10862n(abstractC11715k912);
        AbstractC11715k91 abstractC11715k913 = m2902A2.f20069o.f50655q;
        AbstractC10379bz0.m10862n(abstractC11715k913);
        return abstractC11715k912.mo8545A(abstractC11715k913, floatToRawIntBits2 | (floatToRawIntBits << 32));
    }

    @Override // p000.YI0
    /* renamed from: C */
    public final C11403iE1 mo8546C(YI0 yi0, boolean z) {
        return this.f21812a.f20069o.mo8546C(yi0, z);
    }

    @Override // p000.YI0
    /* renamed from: F */
    public final long mo8547F(long j) {
        return this.f21812a.f20069o.mo8547F(C13089sd1.m34282g(j, m10660a()));
    }

    @Override // p000.YI0
    /* renamed from: K */
    public final void mo8548K(float[] fArr) {
        this.f21812a.f20069o.mo8548K(fArr);
    }

    @Override // p000.YI0
    /* renamed from: O */
    public final long mo8549O(long j) {
        return this.f21812a.f20069o.mo8549O(C13089sd1.m34282g(0L, m10660a()));
    }

    @Override // p000.YI0
    /* renamed from: T */
    public final YI0 mo8550T() {
        AbstractC10129aU0 mo1419S0;
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        AbstractC11715k91 abstractC11715k91 = this.f21812a.f20069o.f50653o.getOuterCoordinator$ui().f50655q;
        if (abstractC11715k91 == null || (mo1419S0 = abstractC11715k91.mo1419S0()) == null) {
            return null;
        }
        return mo1419S0.f20072r;
    }

    @Override // p000.YI0
    /* renamed from: W */
    public final long mo8551W(long j) {
        return this.f21812a.f20069o.mo8551W(C13089sd1.m34282g(j, m10660a()));
    }

    /* renamed from: a */
    public final long m10660a() {
        AbstractC10129aU0 abstractC10129aU0 = this.f21812a;
        AbstractC10129aU0 m2902A = H02.m2902A(abstractC10129aU0);
        return C13089sd1.m34281f(mo8545A(m2902A.f20072r, 0L), abstractC10129aU0.f20069o.mo8545A(m2902A.f20069o, 0L));
    }

    @Override // p000.YI0
    /* renamed from: f */
    public final YI0 mo8552f() {
        AbstractC10129aU0 mo1419S0;
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        AbstractC11715k91 abstractC11715k91 = this.f21812a.f20069o.f50655q;
        if (abstractC11715k91 == null || (mo1419S0 = abstractC11715k91.mo1419S0()) == null) {
            return null;
        }
        return mo1419S0.f20072r;
    }

    @Override // p000.YI0
    /* renamed from: k */
    public final boolean mo8553k() {
        return this.f21812a.f20069o.mo8553k();
    }

    @Override // p000.YI0
    /* renamed from: m */
    public final void mo8554m(YI0 yi0, float[] fArr) {
        this.f21812a.f20069o.mo8554m(yi0, fArr);
    }

    @Override // p000.YI0
    /* renamed from: o */
    public final long mo8555o() {
        AbstractC10129aU0 abstractC10129aU0 = this.f21812a;
        return (abstractC10129aU0.f44409a << 32) | (abstractC10129aU0.f44410b & 4294967295L);
    }

    @Override // p000.YI0
    /* renamed from: q */
    public final long mo8556q(long j) {
        return C13089sd1.m34282g(this.f21812a.f20069o.mo8556q(j), m10660a());
    }

    @Override // p000.YI0
    /* renamed from: x */
    public final long mo8557x(YI0 yi0, long j) {
        return mo8545A(yi0, j);
    }

    @Override // p000.YI0
    /* renamed from: y */
    public final long mo8558y(long j) {
        return C13089sd1.m34282g(this.f21812a.f20069o.mo8558y(j), m10660a());
    }
}
