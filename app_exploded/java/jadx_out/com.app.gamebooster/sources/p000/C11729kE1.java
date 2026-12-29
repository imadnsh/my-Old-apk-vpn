package p000;

import android.os.Handler;
import androidx.compose.p003ui.node.LayoutNode;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: kE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11729kE1 {

    /* renamed from: a */
    public final C0473H9 f50700a;

    /* renamed from: b */
    public final C12428oa2 f50701b;

    /* renamed from: c */
    public final E31 f50702c;

    /* renamed from: d */
    public boolean f50703d;

    /* renamed from: e */
    public boolean f50704e;

    /* renamed from: f */
    public boolean f50705f;

    /* renamed from: g */
    public RunnableC7441j f50706g;

    /* renamed from: h */
    public long f50707h;

    /* renamed from: i */
    public final C7684ma f50708i;

    /* renamed from: j */
    public final N31 f50709j;

    public C11729kE1() {
        C0473H9 c0473h9 = new C0473H9(12);
        c0473h9.f5504c = new long[192];
        c0473h9.f5505d = new long[192];
        this.f50700a = c0473h9;
        this.f50701b = new C12428oa2();
        this.f50702c = new E31();
        this.f50707h = -1L;
        this.f50708i = new C7684ma(this, 23);
        this.f50709j = new N31();
    }

    /* renamed from: f */
    public static long m31891f(LayoutNode layoutNode) {
        AbstractC11715k91 outerCoordinator$ui = layoutNode.getOuterCoordinator$ui();
        long j = 0;
        for (AbstractC11715k91 abstractC11715k91 = (C8806Cw0) layoutNode.f20651G.f55489d; abstractC11715k91 != null && abstractC11715k91 != outerCoordinator$ui; abstractC11715k91 = abstractC11715k91.f50655q) {
            InterfaceC8943Fj1 interfaceC8943Fj1 = abstractC11715k91.f50652L;
            if (interfaceC8943Fj1 != null && !AbstractC11621je0.m31641B(((C13429ui0) interfaceC8943Fj1).m34983b())) {
                return 9223372034707292159L;
            }
            j = C14125yx0.m36234c(j, abstractC11715k91.f50664z);
        }
        return j;
    }

    /* renamed from: h */
    public static void m31892h(LayoutNode layoutNode) {
        if (layoutNode.f20665c) {
            InterfaceC8943Fj1 interfaceC8943Fj1 = layoutNode.getOuterCoordinator$ui().f50652L;
            if (interfaceC8943Fj1 == null || AbstractC11621je0.m31641B(((C13429ui0) interfaceC8943Fj1).m34983b())) {
                layoutNode.f20665c = false;
                if (layoutNode.f20669g) {
                    layoutNode.f20668f = m31891f(layoutNode);
                    layoutNode.f20669g = false;
                }
                if (C14125yx0.m36232a(layoutNode.f20668f, 9223372034707292159L)) {
                    return;
                }
                X31 m9461B = layoutNode.m9461B();
                Object[] objArr = m9461B.f17378a;
                int i = m9461B.f17380c;
                for (int i2 = 0; i2 < i; i2++) {
                    m31892h((LayoutNode) objArr[i2]);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31893a() {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11729kE1.m31893a():void");
    }

    /* renamed from: b */
    public final long m31894b(LayoutNode layoutNode) {
        long j;
        int i = layoutNode.f20664b & 33554431;
        C0473H9 c0473h9 = this.f50700a;
        long[] jArr = (long[]) c0473h9.f5504c;
        int i2 = c0473h9.f5503b;
        for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
            if ((((int) jArr[i3 + 2]) & 33554431) == i) {
                j = jArr[i3];
                break;
            }
        }
        j = Long.MAX_VALUE;
        if (j == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((int) (j >> 32)) << 32) | (((int) j) & 4294967295L);
    }

    /* renamed from: c */
    public final void m31895c(LayoutNode layoutNode) {
        char c;
        boolean z;
        boolean z2 = true;
        layoutNode.f20665c = true;
        C7954qN c7954qN = layoutNode.f20651G;
        layoutNode.f20666d = 9223372034707292159L;
        AbstractC11715k91 outerCoordinator$ui = layoutNode.getOuterCoordinator$ui();
        C12092mX0 c12092mX0 = layoutNode.f20652H.f61021p;
        int mo29123l0 = c12092mX0.mo29123l0();
        float mo29121i0 = c12092mX0.mo29121i0();
        N31 n31 = this.f50709j;
        n31.f9854a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        n31.f9855b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        n31.f9856c = mo29123l0;
        n31.f9857d = mo29121i0;
        while (true) {
            c = ' ';
            if (outerCoordinator$ui == null) {
                break;
            }
            LayoutNode layoutNode2 = outerCoordinator$ui.f50653o;
            if (outerCoordinator$ui == layoutNode2.getOuterCoordinator$ui() && !layoutNode2.f20665c) {
                if (!C14125yx0.m36232a(m31894b(layoutNode2), 9223372034707292159L)) {
                    n31.m4886c((Float.floatToRawIntBits((int) (r11 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (r11 >> 32)) << 32));
                    break;
                }
            }
            InterfaceC8943Fj1 interfaceC8943Fj1 = outerCoordinator$ui.f50652L;
            if (interfaceC8943Fj1 != null) {
                float[] m34983b = ((C13429ui0) interfaceC8943Fj1).m34983b();
                if (!AbstractC11621je0.m31641B(m34983b)) {
                    VW0.m7637c(m34983b, n31);
                }
            }
            long j = outerCoordinator$ui.f50664z;
            n31.m4886c((4294967295L & Float.floatToRawIntBits((int) (j & 4294967295L))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
            outerCoordinator$ui = outerCoordinator$ui.f50655q;
        }
        int i = (int) n31.f9854a;
        int i2 = (int) n31.f9855b;
        int i3 = (int) n31.f9856c;
        int i4 = (int) n31.f9857d;
        int i5 = layoutNode.f20664b;
        boolean z3 = layoutNode.f20670h;
        layoutNode.f20670h = true;
        C0473H9 c0473h9 = this.f50700a;
        if (z3) {
            int i6 = i5 & 33554431;
            long[] jArr = (long[]) c0473h9.f5504c;
            int i7 = c0473h9.f5503b;
            int i8 = 0;
            while (i8 < jArr.length - 2 && i8 < i7) {
                int i9 = i8 + 2;
                char c2 = c;
                C0473H9 c0473h92 = c0473h9;
                long j2 = jArr[i9];
                z = z2;
                if ((((int) j2) & 33554431) == i6) {
                    jArr[i8] = (i << c2) | (i2 & 4294967295L);
                    jArr[i8 + 1] = (i3 << c2) | (i4 & 4294967295L);
                    jArr[i9] = (((j2 >> 63) & 1) << 60) | j2;
                    break;
                } else {
                    i8 += 3;
                    c = c2;
                    c0473h9 = c0473h92;
                    z2 = z;
                }
            }
        }
        z = z2;
        C0473H9 c0473h93 = c0473h9;
        LayoutNode m9509w = layoutNode.m9509w();
        c0473h93.m2998p(i5, i, i2, i3, i4, (r22 & 32) != 0 ? -1 : m9509w != null ? m9509w.f20664b : -1, c7954qN.m33526e(1024), c7954qN.m33526e(16), this.f50701b.f54070a.m35547a(i5), -1);
        this.f50703d = z;
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i10 = m9461B.f17380c;
        for (int i11 = 0; i11 < i10; i11++) {
            LayoutNode layoutNode3 = (LayoutNode) objArr[i11];
            if (layoutNode3.m9470K()) {
                m31895c(layoutNode3);
            }
        }
    }

    /* renamed from: d */
    public final void m31896d(LayoutNode layoutNode) {
        if (layoutNode.f20670h) {
            this.f50703d = true;
            int i = layoutNode.f20664b & 33554431;
            C0473H9 c0473h9 = this.f50700a;
            long[] jArr = (long[]) c0473h9.f5504c;
            int i2 = c0473h9.f5503b;
            int i3 = 0;
            while (true) {
                if (i3 >= jArr.length - 2 || i3 >= i2) {
                    break;
                }
                int i4 = i3 + 2;
                long j = jArr[i4];
                if ((((int) j) & 33554431) == i) {
                    jArr[i4] = (((j >> 63) & 1) << 60) | j;
                    break;
                }
                i3 += 3;
            }
        }
        m31899i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final void m31897e(LayoutNode layoutNode, boolean z) {
        long j;
        InterfaceC8943Fj1 interfaceC8943Fj1;
        int i;
        int i2;
        int i3;
        int i4;
        boolean m9470K = layoutNode.m9470K();
        C7954qN c7954qN = layoutNode.f20651G;
        if (m9470K) {
            LayoutNode m9509w = layoutNode.m9509w();
            if (m9509w == null || m9509w.f20665c) {
                j = m9509w == null ? 0L : 9223372034707292159L;
            } else {
                if (m9509w.f20669g) {
                    m9509w.f20669g = false;
                    m9509w.f20668f = m31891f(m9509w);
                }
                j = m9509w.f20668f;
            }
            AbstractC11715k91 outerCoordinator$ui = layoutNode.getOuterCoordinator$ui();
            if (C14125yx0.m36232a(j, 9223372034707292159L) || !((interfaceC8943Fj1 = outerCoordinator$ui.f50652L) == null || AbstractC11621je0.m31641B(((C13429ui0) interfaceC8943Fj1).m34983b()))) {
                m31895c(layoutNode);
                return;
            }
            if (layoutNode.f20665c) {
                m31895c(layoutNode);
                m31892h(layoutNode);
                return;
            }
            long m36234c = C14125yx0.m36234c(j, outerCoordinator$ui.f50664z);
            C12092mX0 c12092mX0 = layoutNode.f20652H.f61021p;
            int mo29123l0 = c12092mX0.mo29123l0();
            int mo29121i0 = c12092mX0.mo29121i0();
            long j2 = (mo29123l0 << 32) | (mo29121i0 & 4294967295L);
            int i5 = layoutNode.f20664b;
            boolean z2 = layoutNode.f20670h;
            int i6 = 33554431;
            C0473H9 c0473h9 = this.f50700a;
            if (!z2) {
                layoutNode.f20670h = true;
                boolean m33526e = c7954qN.m33526e(1024);
                boolean m33526e2 = c7954qN.m33526e(16);
                boolean m35547a = this.f50701b.f54070a.m35547a(i5);
                if (m9509w != null) {
                    int i7 = m9509w.f20664b;
                    int i8 = (int) (m36234c >> 32);
                    int i9 = (int) (m36234c & 4294967295L);
                    Object[] objArr = 32;
                    int i10 = i5 & 33554431;
                    long[] jArr = (long[]) c0473h9.f5504c;
                    int i11 = c0473h9.f5503b;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= jArr.length - 2 || i12 >= i11) {
                            break;
                        }
                        Object[] objArr2 = objArr;
                        long[] jArr2 = jArr;
                        if ((((int) jArr2[i12 + 2]) & i6) == i7) {
                            long j3 = jArr2[i12];
                            int i13 = ((int) (j3 >> (objArr2 == true ? 1L : 0L))) + i8;
                            int i14 = ((int) j3) + i9;
                            c0473h9.m2998p(i10, i13, i14, i13 + mo29123l0, i14 + mo29121i0, i7, m33526e, m33526e2, m35547a, i12);
                            break;
                        }
                        i12 += 3;
                        objArr = objArr2 == true ? 1 : 0;
                        jArr = jArr2;
                        i6 = i6;
                        i7 = i7;
                    }
                } else {
                    int i15 = (int) (m36234c >> 32);
                    int i16 = (int) (m36234c & 4294967295L);
                    c0473h9.m2998p(i5, i15, i16, i15 + mo29123l0, i16 + mo29121i0, (r22 & 32) != 0 ? -1 : 0, m33526e, m33526e2, m35547a, -1);
                }
                this.f50703d = true;
            } else if (z || !C14125yx0.m36232a(m36234c, layoutNode.f20666d) || !C9024Gx0.m2832a(j2, layoutNode.f20667e)) {
                if (m9509w == null) {
                    int i17 = (int) (m36234c >> 32);
                    int i18 = (int) (m36234c & 4294967295L);
                    int i19 = i17 + mo29123l0;
                    int i20 = i18 + mo29121i0;
                    int i21 = i5 & 33554431;
                    long[] jArr3 = (long[]) c0473h9.f5504c;
                    int i22 = c0473h9.f5503b;
                    int i23 = 0;
                    while (true) {
                        if (i23 >= jArr3.length - 2 || i23 >= i22) {
                            break;
                        }
                        int i24 = i23 + 2;
                        int i25 = i22;
                        int i26 = i23;
                        long j4 = jArr3[i24];
                        long[] jArr4 = jArr3;
                        if ((((int) j4) & 33554431) == i21) {
                            long j5 = jArr4[i26];
                            jArr4[i26] = (i17 << 32) | (i18 & 4294967295L);
                            jArr4[i26 + 1] = (i19 << 32) | (i20 & 4294967295L);
                            jArr4[i24] = j4 | (((j4 >> 63) & 1) << 60);
                            int i27 = i17 - ((int) (j5 >> 32));
                            int i28 = i18 - ((int) j5);
                            if ((i27 != 0) | (i28 != 0)) {
                                c0473h9.m3005x(i27, i28, (j4 & AbstractC11566jE1.f49888b) | (((i26 + 3) & 33554431) << 25));
                            }
                        } else {
                            i23 = i26 + 3;
                            i22 = i25;
                            jArr3 = jArr4;
                        }
                    }
                } else {
                    int i29 = m9509w.f20664b;
                    int i30 = (int) (m36234c >> 32);
                    int i31 = (int) (m36234c & 4294967295L);
                    int i32 = i5 & 33554431;
                    long[] jArr5 = (long[]) c0473h9.f5504c;
                    int i33 = c0473h9.f5503b;
                    int i34 = 0;
                    while (true) {
                        if (i34 >= jArr5.length - 2 || i34 >= i33) {
                            break;
                        }
                        int i35 = mo29123l0;
                        if ((((int) jArr5[i34 + 2]) & 33554431) == i29) {
                            long j6 = jArr5[i34];
                            i3 = i30;
                            i4 = i31;
                            int i36 = ((int) (j6 >> 32)) + i3;
                            int i37 = ((int) j6) + i4;
                            int i38 = i36 + i35;
                            int i39 = i37 + mo29121i0;
                            int i40 = i34 + 3;
                            i = i29;
                            while (i40 < jArr5.length - 2 && i40 < i33) {
                                int i41 = i40 + 2;
                                int i42 = i33;
                                long j7 = jArr5[i41];
                                int i43 = i40;
                                if ((((int) j7) & 33554431) == i32) {
                                    long j8 = jArr5[i43];
                                    int i44 = i36 - ((int) (j8 >> 32));
                                    int i45 = i37 - ((int) j8);
                                    jArr5[i43] = (i36 << 32) | (i37 & 4294967295L);
                                    jArr5[i43 + 1] = (i38 << 32) | (i39 & 4294967295L);
                                    jArr5[i41] = j7 | (((j7 >> 63) & 1) << 60);
                                    if (i44 != 0 || i45 != 0) {
                                        c0473h9.m3005x(i44, i45, (j7 & AbstractC11566jE1.f49888b) | (((i43 + 3) & 33554431) << 25));
                                    }
                                } else {
                                    i40 = i43 + 3;
                                    i33 = i42;
                                }
                            }
                            i2 = i33;
                            i34 = i40;
                        } else {
                            i = i29;
                            i2 = i33;
                            i3 = i30;
                            i4 = i31;
                        }
                        i34 += 3;
                        mo29123l0 = i35;
                        i30 = i3;
                        i31 = i4;
                        i29 = i;
                        i33 = i2;
                    }
                }
                this.f50703d = true;
            }
            layoutNode.f20667e = j2;
            layoutNode.f20666d = m36234c;
        }
    }

    /* renamed from: g */
    public final void m31898g(LayoutNode layoutNode) {
        if (layoutNode.f20670h) {
            int i = layoutNode.f20664b & 33554431;
            C0473H9 c0473h9 = this.f50700a;
            long[] jArr = (long[]) c0473h9.f5504c;
            int i2 = c0473h9.f5503b;
            int i3 = 0;
            while (true) {
                if (i3 >= jArr.length - 2 || i3 >= i2) {
                    break;
                }
                int i4 = i3 + 2;
                if ((((int) jArr[i4]) & 33554431) == i) {
                    jArr[i3] = -1;
                    jArr[i3 + 1] = -1;
                    jArr[i4] = AbstractC11566jE1.f49889c;
                    break;
                }
                i3 += 3;
            }
            layoutNode.f20670h = false;
            this.f50703d = true;
            this.f50705f = true;
        }
    }

    /* renamed from: i */
    public final void m31899i() {
        RunnableC7441j runnableC7441j = this.f50706g;
        boolean z = runnableC7441j != null;
        long j = this.f50701b.f54072c;
        if (j >= 0 || !z) {
            if (this.f50707h == j && z) {
                return;
            }
            if (runnableC7441j != null) {
                Handler handler = AbstractC1530X4.f17387a;
                AbstractC1530X4.f17387a.removeCallbacks(runnableC7441j);
            }
            Handler handler2 = AbstractC1530X4.f17387a;
            long currentTimeMillis = System.currentTimeMillis();
            long max = Math.max(j, 16 + currentTimeMillis);
            this.f50707h = max;
            RunnableC7441j runnableC7441j2 = new RunnableC7441j(this.f50708i, 1);
            AbstractC1530X4.f17387a.postDelayed(runnableC7441j2, max - currentTimeMillis);
            this.f50706g = runnableC7441j2;
        }
    }
}
