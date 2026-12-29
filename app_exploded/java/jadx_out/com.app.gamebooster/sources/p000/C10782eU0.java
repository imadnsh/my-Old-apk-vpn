package p000;

import androidx.compose.p003ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;

/* renamed from: eU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10782eU0 extends AbstractC10837eo1 implements InterfaceC11440iX0, InterfaceC8216u7, InterfaceC10553d21 {

    /* renamed from: A */
    public boolean f44113A;

    /* renamed from: f */
    public final C14022yJ0 f44114f;

    /* renamed from: g */
    public boolean f44115g;

    /* renamed from: k */
    public boolean f44119k;

    /* renamed from: l */
    public boolean f44120l;

    /* renamed from: m */
    public C7945qE f44121m;

    /* renamed from: o */
    public Function1 f44123o;

    /* renamed from: t */
    public boolean f44128t;

    /* renamed from: w */
    public Object f44131w;

    /* renamed from: h */
    public int f44116h = Integer.MAX_VALUE;

    /* renamed from: i */
    public int f44117i = Integer.MAX_VALUE;

    /* renamed from: j */
    public EnumC13208tJ0 f44118j = EnumC13208tJ0.f57653c;

    /* renamed from: n */
    public long f44122n = 0;

    /* renamed from: p */
    public EnumC10455cU0 f44124p = EnumC10455cU0.f22540c;

    /* renamed from: q */
    public final C13534vJ0 f44125q = new C13534vJ0(this, 1);

    /* renamed from: r */
    public final X31 f44126r = new X31(new C10782eU0[16]);

    /* renamed from: s */
    public boolean f44127s = true;

    /* renamed from: u */
    public final C10619dU0 f44129u = new C10619dU0(this, 0);

    /* renamed from: v */
    public boolean f44130v = true;

    /* renamed from: x */
    public long f44132x = AbstractC8158tE.m34612b(0, 0, 15);

    /* renamed from: y */
    public final C10619dU0 f44133y = new C10619dU0(this, 2);

    /* renamed from: z */
    public final C10619dU0 f44134z = new C10619dU0(this, 1);

    public C10782eU0(C14022yJ0 c14022yJ0) {
        this.f44114f = c14022yJ0;
        this.f44131w = c14022yJ0.f61021p.f52528q;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0077, B:33:0x0082, B:34:0x008c, B:38:0x009d, B:39:0x00a2, B:41:0x00b8, B:46:0x0085), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[Catch: all -> 0x0010, LOOP:0: B:28:0x0062->B:29:0x0064, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0077, B:33:0x0082, B:34:0x008c, B:38:0x009d, B:39:0x00a2, B:41:0x00b8, B:46:0x0085), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0077, B:33:0x0082, B:34:0x008c, B:38:0x009d, B:39:0x00a2, B:41:0x00b8, B:46:0x0085), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0077, B:33:0x0082, B:34:0x008c, B:38:0x009d, B:39:0x00a2, B:41:0x00b8, B:46:0x0085), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0013, B:9:0x001f, B:13:0x0027, B:15:0x002f, B:20:0x003e, B:22:0x0042, B:23:0x0047, B:26:0x0035, B:27:0x004b, B:29:0x0064, B:31:0x0077, B:33:0x0082, B:34:0x008c, B:38:0x009d, B:39:0x00a2, B:41:0x00b8, B:46:0x0085), top: B:2:0x0006 }] */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m29115A0(long r13) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10782eU0.m29115A0(long):boolean");
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: E */
    public final int mo932E(int i) {
        m29129x0();
        AbstractC10129aU0 mo1419S0 = this.f44114f.m36055a().mo1419S0();
        AbstractC10379bz0.m10862n(mo1419S0);
        return mo1419S0.mo932E(i);
    }

    @Override // p000.InterfaceC8216u7
    /* renamed from: J */
    public final C8806Cw0 mo29116J() {
        return (C8806Cw0) this.f44114f.f61006a.f20651G.f55489d;
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: L */
    public final int mo934L(int i) {
        m29129x0();
        AbstractC10129aU0 mo1419S0 = this.f44114f.m36055a().mo1419S0();
        AbstractC10379bz0.m10862n(mo1419S0);
        return mo1419S0.mo934L(i);
    }

    @Override // p000.InterfaceC8216u7
    /* renamed from: M */
    public final int mo29117M() {
        return this.f44117i;
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: N */
    public final int mo935N(int i) {
        m29129x0();
        AbstractC10129aU0 mo1419S0 = this.f44114f.m36055a().mo1419S0();
        AbstractC10379bz0.m10862n(mo1419S0);
        return mo1419S0.mo935N(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r1 != null ? r1.f20652H.f61009d : null) == p000.EnumC12882rJ0.f56056d) goto L13;
     */
    @Override // p000.InterfaceC11440iX0
    /* renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.AbstractC10837eo1 mo936P(long r6) {
        /*
            r5 = this;
            yJ0 r0 = r5.f44114f
            androidx.compose.ui.node.LayoutNode r1 = r0.f61006a
            androidx.compose.ui.node.LayoutNode r1 = r1.m9509w()
            r2 = 0
            if (r1 == 0) goto L10
            yJ0 r1 = r1.f20652H
            rJ0 r1 = r1.f61009d
            goto L11
        L10:
            r1 = r2
        L11:
            rJ0 r3 = p000.EnumC12882rJ0.f56054b
            if (r1 == r3) goto L25
            androidx.compose.ui.node.LayoutNode r1 = r0.f61006a
            androidx.compose.ui.node.LayoutNode r1 = r1.m9509w()
            if (r1 == 0) goto L21
            yJ0 r1 = r1.f20652H
            rJ0 r2 = r1.f61009d
        L21:
            rJ0 r1 = p000.EnumC12882rJ0.f56056d
            if (r2 != r1) goto L28
        L25:
            r1 = 0
            r0.f61007b = r1
        L28:
            androidx.compose.ui.node.LayoutNode r1 = r0.f61006a
            androidx.compose.ui.node.LayoutNode r2 = r1.m9509w()
            if (r2 == 0) goto L72
            yJ0 r2 = r2.f20652H
            tJ0 r3 = r5.f44118j
            tJ0 r4 = p000.EnumC13208tJ0.f57653c
            if (r3 == r4) goto L42
            boolean r1 = r1.f20650F
            if (r1 == 0) goto L3d
            goto L42
        L3d:
            java.lang.String r1 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
            p000.AbstractC13145sw0.m34491b(r1)
        L42:
            rJ0 r1 = r2.f61009d
            int r1 = r1.ordinal()
            if (r1 == 0) goto L6d
            r3 = 1
            if (r1 == r3) goto L6d
            r3 = 2
            if (r1 == r3) goto L6a
            r3 = 3
            if (r1 != r3) goto L54
            goto L6a
        L54:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
            r7.<init>(r0)
            rJ0 r0 = r2.f61009d
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L6a:
            tJ0 r1 = p000.EnumC13208tJ0.f57652b
            goto L6f
        L6d:
            tJ0 r1 = p000.EnumC13208tJ0.f57651a
        L6f:
            r5.f44118j = r1
            goto L76
        L72:
            tJ0 r1 = p000.EnumC13208tJ0.f57653c
            r5.f44118j = r1
        L76:
            androidx.compose.ui.node.LayoutNode r0 = r0.f61006a
            tJ0 r1 = r0.f20648D
            tJ0 r2 = p000.EnumC13208tJ0.f57653c
            if (r1 != r2) goto L81
            r0.m9487d()
        L81:
            r5.m29115A0(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10782eU0.mo936P(long):eo1");
    }

    @Override // p000.InterfaceC8216u7
    /* renamed from: V */
    public final void mo29118V(C8150t7 c8150t7) {
        X31 m9461B = this.f44114f.f61006a.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            C10782eU0 c10782eU0 = ((LayoutNode) objArr[i2]).f20652H.f61022q;
            AbstractC10379bz0.m10862n(c10782eU0);
            c8150t7.invoke(c10782eU0);
        }
    }

    @Override // p000.InterfaceC8216u7
    /* renamed from: a */
    public final C13534vJ0 mo29119a() {
        return this.f44125q;
    }

    @Override // p000.InterfaceC9674Sy0
    /* renamed from: c */
    public final int mo937c(int i) {
        m29129x0();
        AbstractC10129aU0 mo1419S0 = this.f44114f.m36055a().mo1419S0();
        AbstractC10379bz0.m10862n(mo1419S0);
        return mo1419S0.mo937c(i);
    }

    @Override // p000.InterfaceC8216u7
    /* renamed from: g0 */
    public final void mo29120g0() {
        LayoutNode.m9456W(this.f44114f.f61006a, false, 7);
    }

    @Override // p000.AbstractC10837eo1
    /* renamed from: i0 */
    public final int mo29121i0() {
        AbstractC10129aU0 mo1419S0 = this.f44114f.m36055a().mo1419S0();
        AbstractC10379bz0.m10862n(mo1419S0);
        return mo1419S0.mo29121i0();
    }

    @Override // p000.InterfaceC8216u7
    /* renamed from: j */
    public final InterfaceC8216u7 mo29122j() {
        C14022yJ0 c14022yJ0;
        LayoutNode m9509w = this.f44114f.f61006a.m9509w();
        if (m9509w == null || (c14022yJ0 = m9509w.f20652H) == null) {
            return null;
        }
        return c14022yJ0.f61022q;
    }

    @Override // p000.AbstractC10837eo1
    /* renamed from: l0 */
    public final int mo29123l0() {
        AbstractC10129aU0 mo1419S0 = this.f44114f.m36055a().mo1419S0();
        AbstractC10379bz0.m10862n(mo1419S0);
        return mo1419S0.mo29123l0();
    }

    @Override // p000.AbstractC10837eo1
    /* renamed from: q0 */
    public final void mo1423q0(long j, float f, Function1 function1) {
        m29131z0(j, function1);
    }

    @Override // p000.InterfaceC8216u7
    public final void requestLayout() {
        this.f44114f.f61006a.m9480V(false);
    }

    @Override // p000.AbstractC10837eo1, p000.InterfaceC9674Sy0
    /* renamed from: t */
    public final Object mo3081t() {
        return this.f44131w;
    }

    /* renamed from: t0 */
    public final boolean m29124t0() {
        C14022yJ0 c14022yJ0 = this.f44114f;
        return AbstractC10216az0.m10528x(c14022yJ0.f61006a) || c14022yJ0.f61008c;
    }

    /* renamed from: u0 */
    public final void m29125u0(boolean z) {
        if (z && m29124t0()) {
            return;
        }
        if (z || m29124t0()) {
            this.f44124p = EnumC10455cU0.f22540c;
            X31 m9461B = this.f44114f.f61006a.m9461B();
            Object[] objArr = m9461B.f17378a;
            int i = m9461B.f17380c;
            for (int i2 = 0; i2 < i; i2++) {
                C10782eU0 c10782eU0 = ((LayoutNode) objArr[i2]).f20652H.f61022q;
                AbstractC10379bz0.m10862n(c10782eU0);
                c10782eU0.m29125u0(true);
            }
        }
    }

    @Override // p000.InterfaceC10553d21
    /* renamed from: v */
    public final void mo8617v(boolean z) {
        AbstractC10129aU0 mo1419S0;
        C14022yJ0 c14022yJ0 = this.f44114f;
        AbstractC10129aU0 mo1419S02 = c14022yJ0.m36055a().mo1419S0();
        if (Boolean.valueOf(z).equals(mo1419S02 != null ? Boolean.valueOf(mo1419S02.f18585i) : null) || (mo1419S0 = c14022yJ0.m36055a().mo1419S0()) == null) {
            return;
        }
        mo1419S0.f18585i = z;
    }

    /* renamed from: v0 */
    public final void m29126v0() {
        EnumC10455cU0 enumC10455cU0 = this.f44124p;
        C14022yJ0 c14022yJ0 = this.f44114f;
        boolean z = c14022yJ0.f61008c;
        LayoutNode layoutNode = c14022yJ0.f61006a;
        if (z) {
            this.f44124p = EnumC10455cU0.f22539b;
        } else {
            this.f44124p = EnumC10455cU0.f22538a;
        }
        if (enumC10455cU0 != EnumC10455cU0.f22538a && c14022yJ0.f61010e) {
            LayoutNode.m9456W(layoutNode, true, 6);
        }
        X31 m9461B = layoutNode.m9461B();
        Object[] objArr = m9461B.f17378a;
        int i = m9461B.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            C10782eU0 c10782eU0 = layoutNode2.f20652H.f61022q;
            if (c10782eU0 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (c10782eU0.f44117i != Integer.MAX_VALUE) {
                c10782eU0.m29126v0();
                LayoutNode.m9458Z(layoutNode2);
            }
        }
    }

    @Override // p000.InterfaceC8216u7
    /* renamed from: w */
    public final void mo29127w() {
        this.f44128t = true;
        C13534vJ0 c13534vJ0 = this.f44125q;
        c13534vJ0.m35117h();
        C14022yJ0 c14022yJ0 = this.f44114f;
        boolean z = c14022yJ0.f61011f;
        LayoutNode layoutNode = c14022yJ0.f61006a;
        if (z) {
            X31 m9461B = layoutNode.m9461B();
            Object[] objArr = m9461B.f17378a;
            int i = m9461B.f17380c;
            for (int i2 = 0; i2 < i; i2++) {
                LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
                C14022yJ0 c14022yJ02 = layoutNode2.f20652H;
                if (c14022yJ02.f61010e && layoutNode2.m9506t() == EnumC13208tJ0.f57651a) {
                    C10782eU0 c10782eU0 = c14022yJ02.f61022q;
                    AbstractC10379bz0.m10862n(c10782eU0);
                    C10782eU0 c10782eU02 = c14022yJ02.f61022q;
                    C7945qE c7945qE = c10782eU02 != null ? c10782eU02.f44121m : null;
                    AbstractC10379bz0.m10862n(c7945qE);
                    if (c10782eU0.m29115A0(c7945qE.f55405a)) {
                        LayoutNode.m9456W(layoutNode, false, 7);
                    }
                }
            }
        }
        C8752Bw0 c8752Bw0 = mo29116J().f2312S;
        AbstractC10379bz0.m10862n(c8752Bw0);
        if (c14022yJ0.f61012g || (!c8752Bw0.f18587k && c14022yJ0.f61011f)) {
            c14022yJ0.f61011f = false;
            EnumC12882rJ0 enumC12882rJ0 = c14022yJ0.f61009d;
            c14022yJ0.f61009d = EnumC12882rJ0.f56056d;
            c14022yJ0.m36063i(false);
            C9321Mj1 snapshotObserver = AbstractC13860xJ0.m35710a(layoutNode).getSnapshotObserver();
            snapshotObserver.f9584a.m32751c(layoutNode, snapshotObserver.f9591h, this.f44129u);
            c14022yJ0.f61009d = enumC12882rJ0;
            if (c14022yJ0.f61018m && c8752Bw0.f18587k) {
                requestLayout();
            }
            c14022yJ0.f61012g = false;
        }
        if (c13534vJ0.f58961b && c13534vJ0.m35114e()) {
            c13534vJ0.m35116g();
        }
        this.f44128t = false;
    }

    /* renamed from: w0 */
    public final void m29128w0() {
        C14022yJ0 c14022yJ0 = this.f44114f;
        if (c14022yJ0.f61020o > 0) {
            X31 m9461B = c14022yJ0.f61006a.m9461B();
            Object[] objArr = m9461B.f17378a;
            int i = m9461B.f17380c;
            for (int i2 = 0; i2 < i; i2++) {
                LayoutNode layoutNode = (LayoutNode) objArr[i2];
                C14022yJ0 c14022yJ02 = layoutNode.f20652H;
                if ((c14022yJ02.f61018m || c14022yJ02.f61019n) && !c14022yJ02.f61011f) {
                    layoutNode.m9480V(false);
                }
                C10782eU0 c10782eU0 = c14022yJ02.f61022q;
                if (c10782eU0 != null) {
                    c10782eU0.m29128w0();
                }
            }
        }
    }

    /* renamed from: x0 */
    public final void m29129x0() {
        C14022yJ0 c14022yJ0 = this.f44114f;
        LayoutNode.m9456W(c14022yJ0.f61006a, false, 7);
        LayoutNode layoutNode = c14022yJ0.f61006a;
        LayoutNode m9509w = layoutNode.m9509w();
        if (m9509w == null || layoutNode.f20648D != EnumC13208tJ0.f57653c) {
            return;
        }
        int ordinal = m9509w.f20652H.f61009d.ordinal();
        layoutNode.f20648D = ordinal != 0 ? ordinal != 2 ? m9509w.f20648D : EnumC13208tJ0.f57652b : EnumC13208tJ0.f57651a;
    }

    /* renamed from: y0 */
    public final void m29130y0() {
        EnumC12882rJ0 enumC12882rJ0;
        this.f44113A = true;
        C14022yJ0 c14022yJ0 = this.f44114f;
        LayoutNode m9509w = c14022yJ0.f61006a.m9509w();
        EnumC10455cU0 enumC10455cU0 = this.f44124p;
        if ((enumC10455cU0 != EnumC10455cU0.f22538a && !c14022yJ0.f61008c) || (enumC10455cU0 != EnumC10455cU0.f22539b && c14022yJ0.f61008c)) {
            m29126v0();
            if (this.f44115g && m9509w != null) {
                m9509w.m9480V(false);
            }
        }
        if (m9509w != null) {
            C14022yJ0 c14022yJ02 = m9509w.f20652H;
            if (!this.f44115g && ((enumC12882rJ0 = c14022yJ02.f61009d) == EnumC12882rJ0.f56055c || enumC12882rJ0 == EnumC12882rJ0.f56056d)) {
                if (this.f44117i != Integer.MAX_VALUE) {
                    AbstractC13145sw0.m34491b("Place was called on a node which was placed already");
                }
                int i = c14022yJ02.f61013h;
                this.f44117i = i;
                c14022yJ02.f61013h = i + 1;
            }
        } else {
            this.f44117i = 0;
        }
        mo29127w();
    }

    /* renamed from: z0 */
    public final void m29131z0(long j, Function1 function1) {
        C14022yJ0 c14022yJ0 = this.f44114f;
        LayoutNode layoutNode = c14022yJ0.f61006a;
        LayoutNode layoutNode2 = c14022yJ0.f61006a;
        try {
            LayoutNode m9509w = layoutNode.m9509w();
            EnumC12882rJ0 enumC12882rJ0 = m9509w != null ? m9509w.f20652H.f61009d : null;
            EnumC12882rJ0 enumC12882rJ02 = EnumC12882rJ0.f56056d;
            if (enumC12882rJ0 == enumC12882rJ02) {
                c14022yJ0.f61008c = false;
            }
            if (layoutNode2.f20662R) {
                AbstractC13145sw0.m34490a("place is called on a deactivated node");
            }
            c14022yJ0.f61009d = enumC12882rJ02;
            boolean z = true;
            this.f44119k = true;
            this.f44113A = false;
            if (!C14125yx0.m36232a(j, this.f44122n)) {
                if (c14022yJ0.f61019n || c14022yJ0.f61018m) {
                    c14022yJ0.f61011f = true;
                }
                m29128w0();
            }
            InterfaceC9159Jj1 m35710a = AbstractC13860xJ0.m35710a(layoutNode2);
            this.f44122n = j;
            if (!c14022yJ0.f61011f) {
                if (this.f44124p == EnumC10455cU0.f22540c) {
                    z = false;
                }
                if (z) {
                    AbstractC10129aU0 mo1419S0 = c14022yJ0.m36055a().mo1419S0();
                    AbstractC10379bz0.m10862n(mo1419S0);
                    mo1419S0.m9270L0(C14125yx0.m36234c(j, mo1419S0.f44413e));
                    m29130y0();
                    this.f44123o = function1;
                    c14022yJ0.f61009d = EnumC12882rJ0.f56057e;
                }
            }
            c14022yJ0.m36062h(false);
            this.f44125q.f58964e = false;
            C9321Mj1 snapshotObserver = m35710a.getSnapshotObserver();
            snapshotObserver.f9584a.m32751c(layoutNode2, snapshotObserver.f9590g, this.f44134z);
            this.f44123o = function1;
            c14022yJ0.f61009d = EnumC12882rJ0.f56057e;
        } catch (Throwable th) {
            layoutNode.m9484b0(th);
            throw null;
        }
    }
}
