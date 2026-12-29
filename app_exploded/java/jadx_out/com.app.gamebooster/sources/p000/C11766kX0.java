package p000;

import androidx.compose.p003ui.node.LayoutNode;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: kX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11766kX0 {

    /* renamed from: a */
    public final LayoutNode f50930a;

    /* renamed from: c */
    public boolean f50932c;

    /* renamed from: d */
    public boolean f50933d;

    /* renamed from: i */
    public C7945qE f50938i;

    /* renamed from: b */
    public final C0495HS f50931b = new C0495HS(29);

    /* renamed from: e */
    public final C10251bA2 f50934e = new C10251bA2(25);

    /* renamed from: f */
    public final X31 f50935f = new X31(new LayoutNode[16]);

    /* renamed from: g */
    public final long f50936g = 1;

    /* renamed from: h */
    public final X31 f50937h = new X31(new C11603jX0[16]);

    public C11766kX0(LayoutNode layoutNode) {
        this.f50930a = layoutNode;
    }

    /* renamed from: b */
    public static boolean m31986b(LayoutNode layoutNode, C7945qE c7945qE) {
        boolean m29115A0;
        LayoutNode layoutNode2 = layoutNode.f20671i;
        C14022yJ0 c14022yJ0 = layoutNode.f20652H;
        if (layoutNode2 == null) {
            return false;
        }
        if (c7945qE != null) {
            if (layoutNode2 != null) {
                C10782eU0 c10782eU0 = c14022yJ0.f61022q;
                AbstractC10379bz0.m10862n(c10782eU0);
                m29115A0 = c10782eU0.m29115A0(c7945qE.f55405a);
            }
            m29115A0 = false;
        } else {
            C10782eU0 c10782eU02 = c14022yJ0.f61022q;
            C7945qE c7945qE2 = c10782eU02 != null ? c10782eU02.f44121m : null;
            if (c7945qE2 != null && layoutNode2 != null) {
                AbstractC10379bz0.m10862n(c10782eU02);
                m29115A0 = c10782eU02.m29115A0(c7945qE2.f55405a);
            }
            m29115A0 = false;
        }
        LayoutNode m9509w = layoutNode.m9509w();
        if (m29115A0 && m9509w != null) {
            if (m9509w.f20671i == null) {
                LayoutNode.m9457Y(m9509w, false, 3);
                return m29115A0;
            }
            if (layoutNode.m9506t() == EnumC13208tJ0.f57651a) {
                LayoutNode.m9456W(m9509w, false, 3);
                return m29115A0;
            }
            if (layoutNode.m9506t() == EnumC13208tJ0.f57652b) {
                m9509w.m9480V(false);
            }
        }
        return m29115A0;
    }

    /* renamed from: c */
    public static boolean m31987c(LayoutNode layoutNode, C7945qE c7945qE) {
        boolean z;
        if (c7945qE != null) {
            if (layoutNode.f20648D == EnumC13208tJ0.f57653c) {
                layoutNode.m9487d();
            }
            z = layoutNode.f20652H.f61021p.m32485A0(c7945qE.f55405a);
        } else {
            C12092mX0 c12092mX0 = layoutNode.f20652H.f61021p;
            C7945qE c7945qE2 = c12092mX0.f52521j ? new C7945qE(c12092mX0.f44412d) : null;
            if (c7945qE2 != null) {
                if (layoutNode.f20648D == EnumC13208tJ0.f57653c) {
                    layoutNode.m9487d();
                }
                z = layoutNode.f20652H.f61021p.m32485A0(c7945qE2.f55405a);
            } else {
                layoutNode.getClass();
                z = false;
            }
        }
        LayoutNode m9509w = layoutNode.m9509w();
        if (z && m9509w != null) {
            if (layoutNode.m9505s() == EnumC13208tJ0.f57651a) {
                LayoutNode.m9457Y(m9509w, false, 3);
                return z;
            }
            if (layoutNode.m9505s() == EnumC13208tJ0.f57652b) {
                m9509w.m9481X(false);
            }
        }
        return z;
    }

    /* renamed from: h */
    public static boolean m31988h(LayoutNode layoutNode) {
        C10782eU0 c10782eU0;
        C13534vJ0 c13534vJ0;
        if (layoutNode.f20652H.f61010e) {
            return (layoutNode.m9506t() == EnumC13208tJ0.f57653c && ((c10782eU0 = layoutNode.f20652H.f61022q) == null || (c13534vJ0 = c10782eU0.f44125q) == null || !c13534vJ0.m35114e())) ? false : true;
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m31989i(LayoutNode layoutNode) {
        if (!layoutNode.m9504r()) {
            return false;
        }
        do {
            if (layoutNode.m9505s() == EnumC13208tJ0.f57653c && !layoutNode.f20652H.f61021p.f52534w.m35114e()) {
                LayoutNode m9509w = layoutNode.m9509w();
                if ((m9509w != null ? m9509w.f20652H.f61009d : null) != EnumC12882rJ0.f56053a) {
                    return false;
                }
            }
            layoutNode = layoutNode.m9509w();
            if (layoutNode == null) {
                return false;
            }
        } while (!layoutNode.m9470K());
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r4 < r2) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31990a(boolean r8) {
        /*
            r7 = this;
            r0 = 1
            bA2 r1 = r7.f50934e
            if (r8 == 0) goto L17
            java.lang.Object r8 = r1.f21691a
            X31 r8 = (p000.X31) r8
            androidx.compose.ui.node.LayoutNode r2 = r7.f50930a
            int r3 = r2.f20661Q
            if (r3 <= 0) goto L17
            r8.m8112h()
            r8.m8107b(r2)
            r2.f20660P = r0
        L17:
            java.lang.Object r8 = r1.f21691a
            X31 r8 = (p000.X31) r8
            int r2 = r8.f17380c
            if (r2 == 0) goto L62
            mb0 r3 = p000.C12101mb0.f52592e
            java.lang.Object[] r4 = r8.f17378a
            r5 = 0
            p000.AbstractC7626li.m32274L0(r4, r3, r5, r2)
            int r2 = r8.f17380c
            java.lang.Object r3 = r1.f21692b
            androidx.compose.ui.node.LayoutNode[] r3 = (androidx.compose.p003ui.node.LayoutNode[]) r3
            if (r3 == 0) goto L32
            int r4 = r3.length
            if (r4 >= r2) goto L3a
        L32:
            r3 = 16
            int r3 = java.lang.Math.max(r3, r2)
            androidx.compose.ui.node.LayoutNode[] r3 = new androidx.compose.p003ui.node.LayoutNode[r3]
        L3a:
            r4 = 0
            r1.f21692b = r4
        L3d:
            if (r5 >= r2) goto L48
            java.lang.Object[] r6 = r8.f17378a
            r6 = r6[r5]
            r3[r5] = r6
            int r5 = r5 + 1
            goto L3d
        L48:
            r8.m8112h()
            int r2 = r2 - r0
        L4c:
            r8 = -1
            if (r8 >= r2) goto L60
            r8 = r3[r2]
            p000.AbstractC10379bz0.m10862n(r8)
            boolean r0 = r8.f20660P
            if (r0 == 0) goto L5b
            p000.C10251bA2.m10592J(r8)
        L5b:
            r3[r2] = r4
            int r2 = r2 + (-1)
            goto L4c
        L60:
            r1.f21692b = r3
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11766kX0.m31990a(boolean):void");
    }

    /* renamed from: d */
    public final void m31991d() {
        X31 x31 = this.f50937h;
        int i = x31.f17380c;
        if (i != 0) {
            Object[] objArr = x31.f17378a;
            for (int i2 = 0; i2 < i; i2++) {
                C11603jX0 c11603jX0 = (C11603jX0) objArr[i2];
                LayoutNode layoutNode = c11603jX0.f50072a;
                boolean z = c11603jX0.f50074c;
                LayoutNode layoutNode2 = c11603jX0.f50072a;
                if (layoutNode.m9469J()) {
                    if (c11603jX0.f50073b) {
                        LayoutNode.m9456W(layoutNode2, z, 2);
                    } else {
                        LayoutNode.m9457Y(layoutNode2, z, 2);
                    }
                }
            }
            x31.m8112h();
        }
    }

    /* renamed from: e */
    public final void m31992e(LayoutNode layoutNode) {
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if (AbstractC10379bz0.m10859k(layoutNode2.m9471L(), Boolean.TRUE) && !layoutNode2.f20662R) {
                if (this.f50931b.m3188u(layoutNode2)) {
                    layoutNode2.m9472M();
                }
                m31992e(layoutNode2);
            }
        }
    }

    /* renamed from: f */
    public final void m31993f(LayoutNode layoutNode, boolean z) {
        if (!this.f50932c) {
            AbstractC13145sw0.m34491b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? layoutNode.f20652H.f61010e : layoutNode.m9504r()) {
            AbstractC13145sw0.m34490a("node not yet measured");
        }
        m31994g(layoutNode, z);
    }

    /* renamed from: g */
    public final void m31994g(LayoutNode layoutNode, boolean z) {
        C10782eU0 c10782eU0;
        C13534vJ0 c13534vJ0;
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if ((!z && (layoutNode2.m9505s() == EnumC13208tJ0.f57651a || layoutNode2.f20652H.f61021p.f52534w.m35114e())) || (z && (layoutNode2.m9506t() == EnumC13208tJ0.f57651a || ((c10782eU0 = layoutNode2.f20652H.f61022q) != null && (c13534vJ0 = c10782eU0.f44125q) != null && c13534vJ0.m35114e())))) {
                boolean m10528x = AbstractC10216az0.m10528x(layoutNode2);
                C14022yJ0 c14022yJ0 = layoutNode2.f20652H;
                if (m10528x && !z) {
                    if (c14022yJ0.f61010e && this.f50931b.m3188u(layoutNode2)) {
                        m31998m(layoutNode2, true, false);
                    } else {
                        m31993f(layoutNode2, true);
                    }
                }
                if (z ? c14022yJ0.f61010e : layoutNode2.m9504r()) {
                    m31998m(layoutNode2, z, false);
                }
                if (!(z ? c14022yJ0.f61010e : layoutNode2.m9504r())) {
                    m31994g(layoutNode2, z);
                }
            }
        }
        if (z ? layoutNode.f20652H.f61010e : layoutNode.m9504r()) {
            m31998m(layoutNode, z, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [g11] */
    /* renamed from: j */
    public final boolean m31995j(C8217u8 c8217u8) {
        boolean z;
        AbstractC11039g11 parent$ui;
        AbstractC11039g11 abstractC11039g11;
        boolean z2;
        LayoutNode layoutNode;
        boolean z3;
        C0495HS c0495hs = this.f50931b;
        LayoutNode layoutNode2 = this.f50930a;
        if (!layoutNode2.m9469J()) {
            AbstractC13145sw0.m34490a("performMeasureAndLayout called with unattached root");
        }
        if (!layoutNode2.m9470K()) {
            AbstractC13145sw0.m34490a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f50932c) {
            AbstractC13145sw0.m34490a("performMeasureAndLayout called during measure layout");
        }
        int i = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        if (this.f50938i != null) {
            this.f50932c = true;
            this.f50933d = true;
            try {
                boolean m3161J = c0495hs.m3161J();
                K71 k71 = (K71) c0495hs.f5793a;
                if (m3161J) {
                    z = false;
                    while (true) {
                        K71 k712 = (K71) c0495hs.f5795c;
                        K71 k713 = (K71) c0495hs.f5794b;
                        if (!((FX1) k71.f7670b).isEmpty()) {
                            layoutNode = (LayoutNode) ((FX1) k71.f7670b).first();
                            k71.m3996x(layoutNode);
                            z3 = layoutNode.f20671i != null;
                            z2 = false;
                        } else if (!((FX1) k713.f7670b).isEmpty()) {
                            layoutNode = (LayoutNode) ((FX1) k713.f7670b).first();
                            k713.m3996x(layoutNode);
                            z3 = layoutNode.f20671i != null;
                            z2 = true;
                        } else {
                            if (((FX1) k712.f7670b).isEmpty()) {
                                break;
                            }
                            LayoutNode layoutNode3 = (LayoutNode) ((FX1) k712.f7670b).first();
                            k712.m3996x(layoutNode3);
                            z2 = true;
                            layoutNode = layoutNode3;
                            z3 = false;
                        }
                        boolean m31998m = m31998m(layoutNode, z3, z2);
                        if (!z2) {
                            if (layoutNode.f20652H.f61011f) {
                                c0495hs.m3182k(layoutNode, EnumC11684jz0.f50514b);
                            }
                            if (layoutNode.m9503q()) {
                                c0495hs.m3182k(layoutNode, EnumC11684jz0.f50516d);
                            }
                        }
                        if (layoutNode == layoutNode2 && m31998m) {
                            z = true;
                        }
                    }
                    if (c8217u8 != null) {
                        c8217u8.invoke();
                    }
                } else {
                    z = false;
                }
            } finally {
            }
        } else {
            z = false;
        }
        X31 x31 = this.f50935f;
        Object[] objArr = x31.f17378a;
        int i2 = x31.f17380c;
        int i3 = 0;
        while (i3 < i2) {
            C7954qN c7954qN = ((LayoutNode) objArr[i3]).f20651G;
            C8806Cw0 c8806Cw0 = (C8806Cw0) c7954qN.f55489d;
            int i4 = 4194304;
            boolean m32398h = AbstractC12041m91.m32398h(4194304);
            if (m32398h) {
                parent$ui = c8806Cw0.f2311R;
            } else {
                parent$ui = c8806Cw0.f2311R.getParent$ui();
                if (parent$ui == null) {
                    i3++;
                    i = 0;
                }
            }
            BI1 bi1 = AbstractC11715k91.f50636M;
            AbstractC11039g11 m31861W0 = c8806Cw0.m31861W0(m32398h);
            while (m31861W0 != null && (m31861W0.getAggregateChildKindSet$ui() & i4) != 0) {
                if ((m31861W0.getKindSet$ui() & i4) != 0) {
                    AbstractC0766LQ abstractC0766LQ = m31861W0;
                    X31 x312 = null;
                    while (abstractC0766LQ != 0) {
                        if (abstractC0766LQ instanceof TI0) {
                            ((TI0) abstractC0766LQ).mo2798N((C8806Cw0) c7954qN.f55489d);
                        } else if ((abstractC0766LQ.getKindSet$ui() & i4) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                            AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                            abstractC11039g11 = abstractC0766LQ;
                            x312 = x312;
                            while (abstractC11039g112 != null) {
                                if ((abstractC11039g112.getKindSet$ui() & i4) != 0) {
                                    i++;
                                    x312 = x312;
                                    if (i == 1) {
                                        abstractC11039g11 = abstractC11039g112;
                                    } else {
                                        if (x312 == null) {
                                            x312 = new X31(new AbstractC11039g11[16]);
                                        }
                                        if (abstractC11039g11 != null) {
                                            x312.m8107b(abstractC11039g11);
                                            abstractC11039g11 = null;
                                        }
                                        x312.m8107b(abstractC11039g112);
                                    }
                                }
                                abstractC11039g112 = abstractC11039g112.getChild$ui();
                                i4 = 4194304;
                                abstractC11039g11 = abstractC11039g11;
                                x312 = x312;
                            }
                            if (i == 1) {
                                i = 0;
                                i4 = 4194304;
                                abstractC0766LQ = abstractC11039g11;
                                x312 = x312;
                            }
                        }
                        abstractC11039g11 = IK1.m3465M(x312);
                        i = 0;
                        i4 = 4194304;
                        abstractC0766LQ = abstractC11039g11;
                        x312 = x312;
                    }
                }
                if (m31861W0 != parent$ui) {
                    m31861W0 = m31861W0.getChild$ui();
                    i = 0;
                    i4 = 4194304;
                }
            }
            i3++;
            i = 0;
        }
        x31.m8112h();
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084 A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:21:0x0043, B:23:0x0065, B:26:0x007b, B:28:0x0084, B:29:0x0087, B:32:0x0095, B:34:0x009d, B:35:0x00a2, B:37:0x00aa, B:38:0x00ad, B:40:0x00b3, B:42:0x00b9, B:44:0x00c5, B:45:0x00ce, B:48:0x006c, B:50:0x0078), top: B:20:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:21:0x0043, B:23:0x0065, B:26:0x007b, B:28:0x0084, B:29:0x0087, B:32:0x0095, B:34:0x009d, B:35:0x00a2, B:37:0x00aa, B:38:0x00ad, B:40:0x00b3, B:42:0x00b9, B:44:0x00c5, B:45:0x00ce, B:48:0x006c, B:50:0x0078), top: B:20:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2 A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:21:0x0043, B:23:0x0065, B:26:0x007b, B:28:0x0084, B:29:0x0087, B:32:0x0095, B:34:0x009d, B:35:0x00a2, B:37:0x00aa, B:38:0x00ad, B:40:0x00b3, B:42:0x00b9, B:44:0x00c5, B:45:0x00ce, B:48:0x006c, B:50:0x0078), top: B:20:0x0043 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5 A[Catch: all -> 0x006a, TryCatch #1 {all -> 0x006a, blocks: (B:21:0x0043, B:23:0x0065, B:26:0x007b, B:28:0x0084, B:29:0x0087, B:32:0x0095, B:34:0x009d, B:35:0x00a2, B:37:0x00aa, B:38:0x00ad, B:40:0x00b3, B:42:0x00b9, B:44:0x00c5, B:45:0x00ce, B:48:0x006c, B:50:0x0078), top: B:20:0x0043 }] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [g11] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r18v0, types: [androidx.compose.ui.node.LayoutNode, java.lang.Object] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31996k(androidx.compose.p003ui.node.LayoutNode r18, long r19) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11766kX0.m31996k(androidx.compose.ui.node.LayoutNode, long):void");
    }

    /* renamed from: l */
    public final void m31997l() {
        C0495HS c0495hs = this.f50931b;
        if (c0495hs.m3161J()) {
            LayoutNode layoutNode = this.f50930a;
            if (!layoutNode.m9469J()) {
                AbstractC13145sw0.m34490a("performMeasureAndLayout called with unattached root");
            }
            if (!layoutNode.m9470K()) {
                AbstractC13145sw0.m34490a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f50932c) {
                AbstractC13145sw0.m34490a("performMeasureAndLayout called during measure layout");
            }
            if (this.f50938i != null) {
                this.f50932c = true;
                this.f50933d = false;
                try {
                    if (!((FX1) ((K71) c0495hs.f5795c).f7670b).isEmpty() && !((FX1) ((K71) c0495hs.f5793a).f7670b).isEmpty()) {
                        if (layoutNode.f20671i != null) {
                            m32000o(layoutNode, true);
                        } else {
                            m31999n(layoutNode);
                        }
                    }
                    m32000o(layoutNode, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        this.f50932c = false;
                        this.f50933d = false;
                    }
                }
            }
        }
    }

    /* renamed from: m */
    public final boolean m31998m(LayoutNode layoutNode, boolean z, boolean z2) {
        C7945qE c7945qE;
        boolean z3;
        AbstractC10674do1 placementScope;
        C8806Cw0 c8806Cw0;
        LayoutNode m9509w;
        C10782eU0 c10782eU0;
        C13534vJ0 c13534vJ0;
        boolean z4 = layoutNode.f20662R;
        C14022yJ0 c14022yJ0 = layoutNode.f20652H;
        if (z4 || (!layoutNode.m9470K() && !c14022yJ0.f61021p.f52530s && !m31989i(layoutNode) && !AbstractC10379bz0.m10859k(layoutNode.m9471L(), Boolean.TRUE) && !m31988h(layoutNode) && !c14022yJ0.f61021p.f52534w.m35114e() && ((c10782eU0 = c14022yJ0.f61022q) == null || (c13534vJ0 = c10782eU0.f44125q) == null || !c13534vJ0.m35114e()))) {
            return false;
        }
        LayoutNode layoutNode2 = this.f50930a;
        if (layoutNode == layoutNode2) {
            c7945qE = this.f50938i;
            AbstractC10379bz0.m10862n(c7945qE);
        } else {
            c7945qE = null;
        }
        if (z) {
            z3 = c14022yJ0.f61010e ? m31986b(layoutNode, c7945qE) : false;
            if (z2 && ((z3 || c14022yJ0.f61011f) && AbstractC10379bz0.m10859k(layoutNode.m9471L(), Boolean.TRUE))) {
                layoutNode.m9472M();
            }
        } else {
            boolean m31987c = layoutNode.m9504r() ? m31987c(layoutNode, c7945qE) : false;
            if (z2 && layoutNode.m9503q() && (layoutNode == layoutNode2 || ((m9509w = layoutNode.m9509w()) != null && m9509w.m9470K() && c14022yJ0.f61021p.f52530s))) {
                if (layoutNode == layoutNode2) {
                    if (layoutNode.f20648D == EnumC13208tJ0.f57653c) {
                        layoutNode.m9491g();
                    }
                    LayoutNode m9509w2 = layoutNode.m9509w();
                    if (m9509w2 == null || (c8806Cw0 = (C8806Cw0) m9509w2.f20651G.f55489d) == null || (placementScope = c8806Cw0.f18588l) == null) {
                        placementScope = AbstractC13860xJ0.m35710a(layoutNode).getPlacementScope();
                    }
                    AbstractC10674do1.m28913q(placementScope, c14022yJ0.f61021p, 0, 0);
                } else {
                    layoutNode.m9479U();
                }
                C10251bA2 c10251bA2 = this.f50934e;
                c10251bA2.getClass();
                if (layoutNode.f20661Q > 0) {
                    ((X31) c10251bA2.f21691a).m8107b(layoutNode);
                    layoutNode.f20660P = true;
                }
            }
            z3 = m31987c;
        }
        m31991d();
        return z3;
    }

    /* renamed from: n */
    public final void m31999n(LayoutNode layoutNode) {
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if (layoutNode2.m9505s() == EnumC13208tJ0.f57651a || layoutNode2.f20652H.f61021p.f52534w.m35114e()) {
                if (AbstractC10216az0.m10528x(layoutNode2)) {
                    m32000o(layoutNode2, true);
                } else {
                    m31999n(layoutNode2);
                }
            }
        }
    }

    /* renamed from: o */
    public final void m32000o(LayoutNode layoutNode, boolean z) {
        C7945qE c7945qE;
        if (layoutNode.f20662R) {
            return;
        }
        if (layoutNode == this.f50930a) {
            c7945qE = this.f50938i;
            AbstractC10379bz0.m10862n(c7945qE);
        } else {
            c7945qE = null;
        }
        if (z) {
            m31986b(layoutNode, c7945qE);
        } else {
            m31987c(layoutNode, c7945qE);
        }
    }

    /* renamed from: p */
    public final boolean m32001p(LayoutNode layoutNode, boolean z) {
        int ordinal = layoutNode.f20652H.f61009d.ordinal();
        if (ordinal != 0 && ordinal != 1) {
            if (ordinal == 2 || ordinal == 3) {
                this.f50937h.m8107b(new C11603jX0(layoutNode, false, z));
            } else {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!layoutNode.m9504r() || z) {
                    layoutNode.f20652H.f61021p.f52531t = true;
                    if (!layoutNode.f20662R && (layoutNode.m9470K() || m31989i(layoutNode))) {
                        LayoutNode m9509w = layoutNode.m9509w();
                        if (m9509w == null || !m9509w.m9504r()) {
                            this.f50931b.m3182k(layoutNode, EnumC11684jz0.f50515c);
                        }
                        if (!this.f50933d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: q */
    public final void m32002q(long j) {
        C7945qE c7945qE = this.f50938i;
        if (c7945qE == null ? false : C7945qE.m33507b(c7945qE.f55405a, j)) {
            return;
        }
        if (this.f50932c) {
            AbstractC13145sw0.m34490a("updateRootConstraints called while measuring");
        }
        this.f50938i = new C7945qE(j);
        LayoutNode layoutNode = this.f50930a;
        LayoutNode layoutNode2 = layoutNode.f20671i;
        C14022yJ0 c14022yJ0 = layoutNode.f20652H;
        if (layoutNode2 != null) {
            c14022yJ0.f61010e = true;
        }
        c14022yJ0.f61021p.f52531t = true;
        this.f50931b.m3182k(layoutNode, layoutNode2 != null ? EnumC11684jz0.f50513a : EnumC11684jz0.f50515c);
    }
}
