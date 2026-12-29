package p000;

import java.util.ArrayList;

/* renamed from: z90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14161z90 extends AbstractC9860Wj0 {

    /* renamed from: A0 */
    public int f61659A0;

    /* renamed from: B0 */
    public C1574Xm f61660B0;

    /* renamed from: C0 */
    public C1671ZD f61661C0;

    /* renamed from: D0 */
    public int f61662D0;

    /* renamed from: E0 */
    public int f61663E0;

    /* renamed from: F0 */
    public int f61664F0;

    /* renamed from: G0 */
    public int f61665G0;

    /* renamed from: H0 */
    public int f61666H0;

    /* renamed from: I0 */
    public int f61667I0;

    /* renamed from: J0 */
    public float f61668J0;

    /* renamed from: K0 */
    public float f61669K0;

    /* renamed from: L0 */
    public float f61670L0;

    /* renamed from: M0 */
    public float f61671M0;

    /* renamed from: N0 */
    public float f61672N0;

    /* renamed from: O0 */
    public float f61673O0;

    /* renamed from: P0 */
    public int f61674P0;

    /* renamed from: Q0 */
    public int f61675Q0;

    /* renamed from: R0 */
    public int f61676R0;

    /* renamed from: S0 */
    public int f61677S0;

    /* renamed from: T0 */
    public int f61678T0;

    /* renamed from: U0 */
    public int f61679U0;

    /* renamed from: V0 */
    public int f61680V0;

    /* renamed from: W0 */
    public ArrayList f61681W0;

    /* renamed from: X0 */
    public C7662mE[] f61682X0;

    /* renamed from: Y0 */
    public C7662mE[] f61683Y0;

    /* renamed from: Z0 */
    public int[] f61684Z0;

    /* renamed from: a1 */
    public C7662mE[] f61685a1;

    /* renamed from: b1 */
    public int f61686b1;

    /* renamed from: s0 */
    public int f61687s0;

    /* renamed from: t0 */
    public int f61688t0;

    /* renamed from: u0 */
    public int f61689u0;

    /* renamed from: v0 */
    public int f61690v0;

    /* renamed from: w0 */
    public int f61691w0;

    /* renamed from: x0 */
    public int f61692x0;

    /* renamed from: y0 */
    public boolean f61693y0;

    /* renamed from: z0 */
    public int f61694z0;

    @Override // p000.AbstractC9860Wj0
    /* renamed from: S */
    public final void mo8002S() {
        for (int i = 0; i < this.f17154r0; i++) {
            C7662mE c7662mE = this.f17153q0[i];
            if (c7662mE != null) {
                c7662mE.f52215F = true;
            }
        }
    }

    /* renamed from: T */
    public final int m36288T(C7662mE c7662mE, int i) {
        C7662mE c7662mE2;
        if (c7662mE != null) {
            int[] iArr = c7662mE.f52267p0;
            if (iArr[1] == 3) {
                int i2 = c7662mE.f52270s;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (c7662mE.f52277z * i);
                        if (i3 != c7662mE.m32427k()) {
                            c7662mE.f52248g = true;
                            m36290V(iArr[0], c7662mE.m32431q(), 1, i3, c7662mE);
                        }
                        return i3;
                    }
                    c7662mE2 = c7662mE;
                    if (i2 == 1) {
                        return c7662mE2.m32427k();
                    }
                    if (i2 == 3) {
                        return (int) ((c7662mE2.m32431q() * c7662mE2.f52232W) + 0.5f);
                    }
                }
            } else {
                c7662mE2 = c7662mE;
            }
            return c7662mE2.m32427k();
        }
        return 0;
    }

    /* renamed from: U */
    public final int m36289U(C7662mE c7662mE, int i) {
        C7662mE c7662mE2;
        if (c7662mE != null) {
            int[] iArr = c7662mE.f52267p0;
            if (iArr[0] == 3) {
                int i2 = c7662mE.f52269r;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (c7662mE.f52274w * i);
                        if (i3 != c7662mE.m32431q()) {
                            c7662mE.f52248g = true;
                            m36290V(1, i3, iArr[1], c7662mE.m32427k(), c7662mE);
                        }
                        return i3;
                    }
                    c7662mE2 = c7662mE;
                    if (i2 == 1) {
                        return c7662mE2.m32431q();
                    }
                    if (i2 == 3) {
                        return (int) ((c7662mE2.m32427k() * c7662mE2.f52232W) + 0.5f);
                    }
                }
            } else {
                c7662mE2 = c7662mE;
            }
            return c7662mE2.m32431q();
        }
        return 0;
    }

    /* renamed from: V */
    public final void m36290V(int i, int i2, int i3, int i4, C7662mE c7662mE) {
        C1671ZD c1671zd;
        C7662mE c7662mE2;
        C1574Xm c1574Xm = this.f61660B0;
        while (true) {
            c1671zd = this.f61661C0;
            if (c1671zd != null || (c7662mE2 = this.f52229T) == null) {
                break;
            } else {
                this.f61661C0 = ((C7725nE) c7662mE2).f53065u0;
            }
        }
        c1574Xm.f17977a = i;
        c1574Xm.f17978b = i3;
        c1574Xm.f17979c = i2;
        c1574Xm.f17980d = i4;
        c1671zd.m8860b(c7662mE, c1574Xm);
        c7662mE.m32418O(c1574Xm.f17981e);
        c7662mE.m32415L(c1574Xm.f17982f);
        c7662mE.f52214E = c1574Xm.f17984h;
        c7662mE.m32412I(c1574Xm.f17983g);
    }

    @Override // p000.C7662mE
    /* renamed from: b */
    public final void mo7998b(GO0 go0, boolean z) {
        C7662mE c7662mE;
        float f;
        int i;
        ArrayList arrayList = this.f61681W0;
        super.mo7998b(go0, z);
        C7662mE c7662mE2 = this.f52229T;
        boolean z2 = c7662mE2 != null && ((C7725nE) c7662mE2).f53066v0;
        int i2 = this.f61678T0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((C13836x90) arrayList.get(i3)).m35658b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((C13836x90) arrayList.get(i4)).m35658b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.f61684Z0 != null && this.f61683Y0 != null && this.f61682X0 != null) {
                for (int i5 = 0; i5 < this.f61686b1; i5++) {
                    this.f61685a1[i5].m32409D();
                }
                int[] iArr = this.f61684Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.f61668J0;
                C7662mE c7662mE3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.f61668J0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    C7662mE c7662mE4 = this.f61683Y0[i];
                    if (c7662mE4 != null) {
                        C1150RD c1150rd = c7662mE4.f52218I;
                        if (c7662mE4.f52249g0 != 8) {
                            if (i8 == 0) {
                                c7662mE4.m32423f(c1150rd, this.f52218I, this.f61691w0);
                                c7662mE4.f52253i0 = this.f61662D0;
                                c7662mE4.f52243d0 = f;
                            }
                            if (i8 == i6 - 1) {
                                c7662mE4.m32423f(c7662mE4.f52220K, this.f52220K, this.f61692x0);
                            }
                            if (i8 > 0 && c7662mE3 != null) {
                                C1150RD c1150rd2 = c7662mE3.f52220K;
                                c7662mE4.m32423f(c1150rd, c1150rd2, this.f61674P0);
                                c7662mE3.m32423f(c1150rd2, c1150rd, 0);
                            }
                            c7662mE3 = c7662mE4;
                        }
                    }
                    i8++;
                    f2 = f;
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    C7662mE c7662mE5 = this.f61682X0[i9];
                    if (c7662mE5 != null) {
                        C1150RD c1150rd3 = c7662mE5.f52219J;
                        if (c7662mE5.f52249g0 != 8) {
                            if (i9 == 0) {
                                c7662mE5.m32423f(c1150rd3, this.f52219J, this.f61687s0);
                                c7662mE5.f52255j0 = this.f61663E0;
                                c7662mE5.f52245e0 = this.f61669K0;
                            }
                            if (i9 == i7 - 1) {
                                c7662mE5.m32423f(c7662mE5.f52221L, this.f52221L, this.f61688t0);
                            }
                            if (i9 > 0 && c7662mE3 != null) {
                                C1150RD c1150rd4 = c7662mE3.f52221L;
                                c7662mE5.m32423f(c1150rd3, c1150rd4, this.f61675Q0);
                                c7662mE3.m32423f(c1150rd4, c1150rd3, 0);
                            }
                            c7662mE3 = c7662mE5;
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        int i12 = (i11 * i6) + i10;
                        if (this.f61680V0 == 1) {
                            i12 = (i10 * i7) + i11;
                        }
                        C7662mE[] c7662mEArr = this.f61685a1;
                        if (i12 < c7662mEArr.length && (c7662mE = c7662mEArr[i12]) != null && c7662mE.f52249g0 != 8) {
                            C7662mE c7662mE6 = this.f61683Y0[i10];
                            C7662mE c7662mE7 = this.f61682X0[i11];
                            if (c7662mE != c7662mE6) {
                                c7662mE.m32423f(c7662mE.f52218I, c7662mE6.f52218I, 0);
                                c7662mE.m32423f(c7662mE.f52220K, c7662mE6.f52220K, 0);
                            }
                            if (c7662mE != c7662mE7) {
                                c7662mE.m32423f(c7662mE.f52219J, c7662mE7.f52219J, 0);
                                c7662mE.m32423f(c7662mE.f52221L, c7662mE7.f52221L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((C13836x90) arrayList.get(0)).m35658b(0, z2, true);
        }
        this.f61693y0 = false;
    }
}
