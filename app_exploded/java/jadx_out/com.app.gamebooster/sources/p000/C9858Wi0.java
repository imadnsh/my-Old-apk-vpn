package p000;

import java.util.ArrayList;

/* renamed from: Wi0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9858Wi0 extends C7662mE {

    /* renamed from: q0 */
    public float f17140q0 = -1.0f;

    /* renamed from: r0 */
    public int f17141r0 = -1;

    /* renamed from: s0 */
    public int f17142s0 = -1;

    /* renamed from: t0 */
    public C1150RD f17143t0 = this.f52219J;

    /* renamed from: u0 */
    public int f17144u0 = 0;

    /* renamed from: v0 */
    public boolean f17145v0;

    public C9858Wi0() {
        this.f52227R.clear();
        this.f52227R.add(this.f17143t0);
        int length = this.f52226Q.length;
        for (int i = 0; i < length; i++) {
            this.f52226Q[i] = this.f17143t0;
        }
    }

    @Override // p000.C7662mE
    /* renamed from: A */
    public final boolean mo7993A() {
        return this.f17145v0;
    }

    @Override // p000.C7662mE
    /* renamed from: B */
    public final boolean mo7994B() {
        return this.f17145v0;
    }

    @Override // p000.C7662mE
    /* renamed from: Q */
    public final void mo7995Q(GO0 go0, boolean z) {
        if (this.f52229T == null) {
            return;
        }
        C1150RD c1150rd = this.f17143t0;
        go0.getClass();
        int m2575n = GO0.m2575n(c1150rd);
        if (this.f17144u0 == 1) {
            this.f52234Y = m2575n;
            this.f52235Z = 0;
            m32415L(this.f52229T.m32427k());
            m32418O(0);
            return;
        }
        this.f52234Y = 0;
        this.f52235Z = m2575n;
        m32418O(this.f52229T.m32431q());
        m32415L(0);
    }

    /* renamed from: R */
    public final void m7996R(int i) {
        this.f17143t0.m6280l(i);
        this.f17145v0 = true;
    }

    /* renamed from: S */
    public final void m7997S(int i) {
        if (this.f17144u0 == i) {
            return;
        }
        this.f17144u0 = i;
        ArrayList arrayList = this.f52227R;
        arrayList.clear();
        if (this.f17144u0 == 1) {
            this.f17143t0 = this.f52218I;
        } else {
            this.f17143t0 = this.f52219J;
        }
        arrayList.add(this.f17143t0);
        C1150RD[] c1150rdArr = this.f52226Q;
        int length = c1150rdArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            c1150rdArr[i2] = this.f17143t0;
        }
    }

    @Override // p000.C7662mE
    /* renamed from: b */
    public final void mo7998b(GO0 go0, boolean z) {
        C7725nE c7725nE = (C7725nE) this.f52229T;
        if (c7725nE == null) {
            return;
        }
        Object mo8000i = c7725nE.mo8000i(2);
        Object mo8000i2 = c7725nE.mo8000i(4);
        C7662mE c7662mE = this.f52229T;
        boolean z2 = c7662mE != null && c7662mE.f52267p0[0] == 2;
        if (this.f17144u0 == 0) {
            mo8000i = c7725nE.mo8000i(3);
            mo8000i2 = c7725nE.mo8000i(5);
            C7662mE c7662mE2 = this.f52229T;
            z2 = c7662mE2 != null && c7662mE2.f52267p0[1] == 2;
        }
        if (this.f17145v0) {
            C1150RD c1150rd = this.f17143t0;
            if (c1150rd.f12949c) {
                CX1 m2586k = go0.m2586k(c1150rd);
                go0.m2579d(m2586k, this.f17143t0.m6272d());
                if (this.f17141r0 != -1) {
                    if (z2) {
                        go0.m2581f(go0.m2586k(mo8000i2), m2586k, 0, 5);
                    }
                } else if (this.f17142s0 != -1 && z2) {
                    CX1 m2586k2 = go0.m2586k(mo8000i2);
                    go0.m2581f(m2586k, go0.m2586k(mo8000i), 0, 5);
                    go0.m2581f(m2586k2, m2586k, 0, 5);
                }
                this.f17145v0 = false;
                return;
            }
        }
        if (this.f17141r0 != -1) {
            CX1 m2586k3 = go0.m2586k(this.f17143t0);
            go0.m2580e(m2586k3, go0.m2586k(mo8000i), this.f17141r0, 8);
            if (z2) {
                go0.m2581f(go0.m2586k(mo8000i2), m2586k3, 0, 5);
                return;
            }
            return;
        }
        if (this.f17142s0 != -1) {
            CX1 m2586k4 = go0.m2586k(this.f17143t0);
            CX1 m2586k5 = go0.m2586k(mo8000i2);
            go0.m2580e(m2586k4, m2586k5, -this.f17142s0, 8);
            if (z2) {
                go0.m2581f(m2586k4, go0.m2586k(mo8000i), 0, 5);
                go0.m2581f(m2586k5, m2586k4, 0, 5);
                return;
            }
            return;
        }
        if (this.f17140q0 != -1.0f) {
            CX1 m2586k6 = go0.m2586k(this.f17143t0);
            CX1 m2586k7 = go0.m2586k(mo8000i2);
            float f = this.f17140q0;
            C6581fi m2587l = go0.m2587l();
            m2587l.f45129d.m7064g(m2586k6, -1.0f);
            m2587l.f45129d.m7064g(m2586k7, f);
            go0.m2578c(m2587l);
        }
    }

    @Override // p000.C7662mE
    /* renamed from: c */
    public final boolean mo7999c() {
        return true;
    }

    @Override // p000.C7662mE
    /* renamed from: i */
    public final C1150RD mo8000i(int i) {
        int m4582A = AbstractC0804Lz.m4582A(i);
        if (m4582A != 1) {
            if (m4582A != 2) {
                if (m4582A != 3) {
                    if (m4582A != 4) {
                        return null;
                    }
                }
            }
            if (this.f17144u0 == 0) {
                return this.f17143t0;
            }
            return null;
        }
        if (this.f17144u0 == 1) {
            return this.f17143t0;
        }
        return null;
    }
}
