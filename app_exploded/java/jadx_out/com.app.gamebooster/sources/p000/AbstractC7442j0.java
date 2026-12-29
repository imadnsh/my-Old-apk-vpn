package p000;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;

/* renamed from: j0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7442j0 extends AbstractC0766LQ implements InterfaceC9927Xp1, TF0, OP1, InterfaceC14232ze2, InterfaceC0882NC, InterfaceC12271nd1, InterfaceC10204av0 {

    /* renamed from: x */
    public static final U81 f49682x = new U81(11);

    /* renamed from: c */
    public InterfaceC13004s31 f49683c;

    /* renamed from: d */
    public InterfaceC9396Nu0 f49684d;

    /* renamed from: e */
    public boolean f49685e;

    /* renamed from: f */
    public String f49686f;

    /* renamed from: g */
    public C12720qJ1 f49687g;

    /* renamed from: h */
    public boolean f49688h;

    /* renamed from: i */
    public InterfaceC13254te0 f49689i;

    /* renamed from: j */
    public final C12756qb0 f49690j;

    /* renamed from: k */
    public InterfaceC9396Nu0 f49691k;

    /* renamed from: l */
    public Z32 f49692l;

    /* renamed from: m */
    public InterfaceC0620JQ f49693m;

    /* renamed from: n */
    public C8959Fr1 f49694n;

    /* renamed from: o */
    public C11479il0 f49695o;

    /* renamed from: p */
    public final C13656w31 f49696p;

    /* renamed from: q */
    public long f49697q;

    /* renamed from: r */
    public C8959Fr1 f49698r;

    /* renamed from: s */
    public InterfaceC13004s31 f49699s;

    /* renamed from: t */
    public boolean f49700t;

    /* renamed from: u */
    public C9076Hw0 f49701u;

    /* renamed from: v */
    public C14217zZ1 f49702v;

    /* renamed from: w */
    public final U81 f49703w;

    public AbstractC7442j0(InterfaceC13004s31 interfaceC13004s31, InterfaceC9396Nu0 interfaceC9396Nu0, boolean z, boolean z2, String str, C12720qJ1 c12720qJ1, InterfaceC13254te0 interfaceC13254te0) {
        this.f49683c = interfaceC13004s31;
        this.f49684d = interfaceC9396Nu0;
        this.f49685e = z;
        this.f49686f = str;
        this.f49687g = c12720qJ1;
        this.f49688h = z2;
        this.f49689i = interfaceC13254te0;
        this.f49690j = new C12756qb0(interfaceC13004s31, 0, new C1391V(1, this, AbstractC7442j0.class, "onFocusChange", "onFocusChange(Z)V", 0, 0));
        int i = AT0.f223a;
        this.f49696p = new C13656w31(6);
        this.f49697q = 0L;
        InterfaceC13004s31 interfaceC13004s312 = this.f49683c;
        this.f49699s = interfaceC13004s312;
        this.f49700t = interfaceC13004s312 == null;
        this.f49703w = f49682x;
    }

    /* renamed from: A0 */
    public final void m31396A0(long j, boolean z) {
        InterfaceC13004s31 interfaceC13004s31 = this.f49683c;
        if (interfaceC13004s31 != null) {
            C8959Fr1 c8959Fr1 = new C8959Fr1(j);
            if (m31401w0()) {
                this.f49702v = AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C1924b0(interfaceC13004s31, c8959Fr1, z, this, null), 3);
                return;
            }
            if (z) {
                this.f49698r = c8959Fr1;
            } else {
                this.f49694n = c8959Fr1;
            }
            AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C1988c0(null, interfaceC13004s31, c8959Fr1), 3);
        }
    }

    /* renamed from: B0 */
    public final void m31397B0() {
        if (this.f49693m != null) {
            return;
        }
        InterfaceC9396Nu0 interfaceC9396Nu0 = this.f49685e ? this.f49691k : this.f49684d;
        if (interfaceC9396Nu0 != null) {
            if (this.f49683c == null) {
                this.f49683c = new C13167t31();
            }
            this.f49690j.m33554w0(this.f49683c);
            InterfaceC13004s31 interfaceC13004s31 = this.f49683c;
            AbstractC10379bz0.m10862n(interfaceC13004s31);
            InterfaceC0620JQ mo4970a = interfaceC9396Nu0.mo4970a(interfaceC13004s31);
            m4337r0(mo4970a);
            this.f49693m = mo4970a;
        }
    }

    /* renamed from: C0 */
    public void mo31398C0() {
    }

    /* renamed from: D0 */
    public abstract boolean mo4859D0(KeyEvent keyEvent);

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        if (this.f49685e) {
            AbstractC12602pe0.m33334I(this, new C1068Q(this, 0));
        }
    }

    /* renamed from: E0 */
    public abstract void mo4860E0(KeyEvent keyEvent);

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        if (r3.f49693m == null) goto L40;
     */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31399F0(p000.InterfaceC13004s31 r4, p000.InterfaceC9396Nu0 r5, boolean r6, boolean r7, java.lang.String r8, p000.C12720qJ1 r9, p000.InterfaceC13254te0 r10) {
        /*
            r3 = this;
            s31 r0 = r3.f49699s
            boolean r0 = p000.AbstractC10379bz0.m10859k(r0, r4)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            r3.m31402x0()
            r3.f49699s = r4
            r3.f49683c = r4
            r4 = r1
            goto L14
        L13:
            r4 = r2
        L14:
            Nu0 r0 = r3.f49684d
            boolean r0 = p000.AbstractC10379bz0.m10859k(r0, r5)
            if (r0 != 0) goto L1f
            r3.f49684d = r5
            r4 = r1
        L1f:
            boolean r5 = r3.f49685e
            if (r5 == r6) goto L2b
            r3.f49685e = r6
            if (r6 == 0) goto L2a
            r3.mo3317E()
        L2a:
            r4 = r1
        L2b:
            boolean r5 = r3.f49688h
            qb0 r6 = r3.f49690j
            if (r5 == r7) goto L46
            if (r7 == 0) goto L37
            r3.m4337r0(r6)
            goto L3d
        L37:
            r3.m4338s0(r6)
            r3.m31402x0()
        L3d:
            androidx.compose.ui.node.LayoutNode r5 = p000.IK1.m3494s0(r3)
            r5.m9467H()
            r3.f49688h = r7
        L46:
            java.lang.String r5 = r3.f49686f
            boolean r5 = p000.AbstractC10379bz0.m10859k(r5, r8)
            if (r5 != 0) goto L57
            r3.f49686f = r8
            androidx.compose.ui.node.LayoutNode r5 = p000.IK1.m3494s0(r3)
            r5.m9467H()
        L57:
            qJ1 r5 = r3.f49687g
            boolean r5 = p000.AbstractC10379bz0.m10859k(r5, r9)
            if (r5 != 0) goto L68
            r3.f49687g = r9
            androidx.compose.ui.node.LayoutNode r5 = p000.IK1.m3494s0(r3)
            r5.m9467H()
        L68:
            r3.f49689i = r10
            boolean r5 = r3.f49700t
            s31 r7 = r3.f49699s
            if (r7 != 0) goto L72
            r8 = r1
            goto L73
        L72:
            r8 = r2
        L73:
            if (r5 == r8) goto L81
            if (r7 != 0) goto L78
            r2 = r1
        L78:
            r3.f49700t = r2
            if (r2 != 0) goto L81
            JQ r5 = r3.f49693m
            if (r5 != 0) goto L81
            goto L82
        L81:
            r1 = r4
        L82:
            if (r1 == 0) goto L97
            JQ r4 = r3.f49693m
            if (r4 != 0) goto L8c
            boolean r5 = r3.f49700t
            if (r5 != 0) goto L97
        L8c:
            if (r4 == 0) goto L91
            r3.m4338s0(r4)
        L91:
            r4 = 0
            r3.f49693m = r4
            r3.m31397B0()
        L97:
            s31 r4 = r3.f49683c
            r6.m33554w0(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7442j0.m31399F0(s31, Nu0, boolean, boolean, java.lang.String, qJ1, te0):void");
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        C12720qJ1 c12720qJ1 = this.f49687g;
        if (c12720qJ1 != null) {
            WP1.m7941d(yp1, c12720qJ1.f55431a);
        }
        String str = this.f49686f;
        C1068Q c1068q = new C1068Q(this, 1);
        InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
        yp1.mo100a(JP1.f7106b, new C8543z2(str, c1068q));
        if (this.f49688h) {
            this.f49690j.mo643J(yp1);
        } else {
            yp1.mo100a(UP1.f15417i, Ti2.f14964a);
        }
        mo31400u0(yp1);
    }

    @Override // p000.TF0
    /* renamed from: L */
    public final boolean mo6984L(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0077 A[RETURN] */
    @Override // p000.TF0
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo6985T(android.view.KeyEvent r11) {
        /*
            r10 = this;
            r10.m31397B0()
            long r0 = p000.QF0.m5950D(r11)
            boolean r2 = r10.f49688h
            r3 = 3
            r4 = 0
            w31 r5 = r10.f49696p
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4a
            int r2 = p000.QF0.m5952F(r11)
            r8 = 2
            if (r2 != r8) goto L4a
            boolean r2 = p000.AbstractC13019s81.m34077T(r11)
            if (r2 == 0) goto L4a
            boolean r2 = r5.m35309b(r0)
            if (r2 != 0) goto L40
            Fr1 r2 = new Fr1
            long r8 = r10.f49697q
            r2.<init>(r8)
            r5.m35314g(r0, r2)
            s31 r0 = r10.f49683c
            if (r0 == 0) goto L3e
            SG r0 = r10.getCoroutineScope()
            f0 r1 = new f0
            r1.<init>(r10, r2, r4)
            p000.AbstractC13263th0.m34687G(r0, r4, r4, r1, r3)
        L3e:
            r0 = r6
            goto L41
        L40:
            r0 = r7
        L41:
            boolean r11 = r10.mo4859D0(r11)
            if (r11 != 0) goto L77
            if (r0 == 0) goto L78
            goto L77
        L4a:
            boolean r2 = r10.f49688h
            if (r2 == 0) goto L78
            int r2 = p000.QF0.m5952F(r11)
            if (r2 != r6) goto L78
            boolean r2 = p000.AbstractC13019s81.m34077T(r11)
            if (r2 == 0) goto L78
            java.lang.Object r0 = r5.m35313f(r0)
            Fr1 r0 = (p000.C8959Fr1) r0
            if (r0 == 0) goto L75
            s31 r1 = r10.f49683c
            if (r1 == 0) goto L72
            SG r1 = r10.getCoroutineScope()
            g0 r2 = new g0
            r2.<init>(r10, r0, r4)
            p000.AbstractC13263th0.m34687G(r1, r4, r4, r2, r3)
        L72:
            r10.mo4860E0(r11)
        L75:
            if (r0 == 0) goto L78
        L77:
            return r6
        L78:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7442j0.mo6985T(android.view.KeyEvent):boolean");
    }

    /* renamed from: V */
    public void mo4502V() {
        C11479il0 c11479il0;
        InterfaceC13004s31 interfaceC13004s31 = this.f49683c;
        if (interfaceC13004s31 != null && (c11479il0 = this.f49695o) != null) {
            ((C13167t31) interfaceC13004s31).m34550b(new C11642jl0(c11479il0));
        }
        this.f49695o = null;
        Z32 z32 = this.f49692l;
        if (z32 != null) {
            z32.mo4502V();
        }
    }

    @Override // p000.InterfaceC14232ze2
    /* renamed from: c */
    public final Object mo708c() {
        return this.f49703w;
    }

    @Override // p000.InterfaceC10204av0
    /* renamed from: g0 */
    public final void mo10483g0() {
        C9076Hw0 c9076Hw0 = this.f49701u;
        if (c9076Hw0 != null) {
            c9076Hw0.m3346M();
        }
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.InterfaceC10204av0
    /* renamed from: k */
    public final void mo10484k(C0473H9 c0473h9, EnumC9387Np1 enumC9387Np1) {
        ArrayList arrayList = (ArrayList) c0473h9.f5504c;
        m31397B0();
        if (this.f49688h) {
            if (this.f49701u == null) {
                this.f49701u = new C9076Hw0(this, 2);
            }
            C9076Hw0 c9076Hw0 = this.f49701u;
            if (c9076Hw0 != null) {
                InterfaceC13254te0 interfaceC13254te0 = this.f49689i;
                AbstractC7442j0 abstractC7442j0 = (AbstractC7442j0) c9076Hw0.f6090b;
                int i = 0;
                if (enumC9387Np1 != EnumC9387Np1.f10456b) {
                    if (enumC9387Np1 != EnumC9387Np1.f10457c || ((C9612Ru0) c9076Hw0.f6091c) == null) {
                        return;
                    }
                    int size = arrayList.size();
                    while (i < size) {
                        C9612Ru0 c9612Ru0 = (C9612Ru0) arrayList.get(i);
                        if (c9612Ru0.f13450i && !c9612Ru0.equals((C9612Ru0) c9076Hw0.f6091c)) {
                            c9076Hw0.m3346M();
                            return;
                        }
                        i++;
                    }
                    return;
                }
                C9612Ru0 c9612Ru02 = (C9612Ru0) c9076Hw0.f6091c;
                if (c9612Ru02 == null) {
                    int size2 = arrayList.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        C9612Ru0 c9612Ru03 = (C9612Ru0) arrayList.get(i2);
                        if (!c9612Ru03.f13449h && c9612Ru03.f13445d) {
                            C9612Ru0 c9612Ru04 = (C9612Ru0) arrayList.get(0);
                            c9076Hw0.f6091c = c9612Ru04;
                            abstractC7442j0.m31396A0(c9612Ru04.f13444c, true);
                            c9612Ru04.f13450i = true;
                            return;
                        }
                    }
                    return;
                }
                long j = c9612Ru02.f13444c;
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    C9612Ru0 c9612Ru05 = (C9612Ru0) arrayList.get(i3);
                    if (c9612Ru05.f13449h && c9612Ru05.f13445d) {
                        if (Math.abs(C13089sd1.m34278c(C13089sd1.m34281f(((C9612Ru0) arrayList.get(0)).f13444c, j))) > ((Bn2) AbstractC10379bz0.m10819B(abstractC7442j0, AbstractC1277TC.f14562s)).mo855f()) {
                            c9076Hw0.m3346M();
                            return;
                        }
                        return;
                    }
                }
                int size4 = arrayList.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    C9612Ru0 c9612Ru06 = (C9612Ru0) arrayList.get(i4);
                    if (c9612Ru06.f13450i || !c9612Ru06.f13449h || c9612Ru06.f13445d) {
                        int size5 = arrayList.size();
                        while (i < size5) {
                            if (((C9612Ru0) arrayList.get(i)).f13450i) {
                                c9076Hw0.m3346M();
                                return;
                            }
                            i++;
                        }
                        return;
                    }
                }
                ((C9612Ru0) arrayList.get(0)).f13450i = true;
                abstractC7442j0.m31404z0(j, true);
                interfaceC13254te0.invoke();
                c9076Hw0.f6091c = null;
            }
        }
    }

    /* renamed from: m */
    public void mo4505m(C9279Lp1 c9279Lp1, EnumC9387Np1 enumC9387Np1, long j) {
        Z32 mo4861v0;
        long m2949x = H02.m2949x(j);
        this.f49697q = (Float.floatToRawIntBits((int) (m2949x & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (m2949x >> 32)) << 32);
        m31397B0();
        if (this.f49688h && enumC9387Np1 == EnumC9387Np1.f10456b) {
            int i = c9279Lp1.f8969f;
            if (i == 4) {
                AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C6666h0(this, null), 3);
            } else if (i == 5) {
                AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C6731i0(this, null), 3);
            }
        }
        if (this.f49692l == null && (mo4861v0 = mo4861v0()) != null) {
            m4337r0(mo4861v0);
            this.f49692l = mo4861v0;
        }
        Z32 z32 = this.f49692l;
        if (z32 != null) {
            z32.mo4505m(c9279Lp1, enumC9387Np1, j);
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        mo3317E();
        if (!this.f49700t) {
            m31397B0();
        }
        if (this.f49688h) {
            m4337r0(this.f49690j);
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        m31402x0();
        if (this.f49699s == null) {
            this.f49683c = null;
        }
        InterfaceC0620JQ interfaceC0620JQ = this.f49693m;
        if (interfaceC0620JQ != null) {
            m4338s0(interfaceC0620JQ);
        }
        this.f49693m = null;
    }

    @Override // p000.OP1
    /* renamed from: q0 */
    public final boolean mo5200q0() {
        return true;
    }

    /* renamed from: u0 */
    public void mo31400u0(YP1 yp1) {
    }

    /* renamed from: v0 */
    public abstract Z32 mo4861v0();

    /* renamed from: w0 */
    public final boolean m31401w0() {
        TE1 te1 = new TE1();
        AbstractC9028Gz0.m2872b0(this, MN1.f9306b, new C7507k0(te1, 14));
        if (te1.f14597a) {
            return true;
        }
        int i = AbstractC0932Nx.f10546b;
        ViewParent parent = H02.m2920U(this).getParent();
        while (parent != null && (parent instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = viewGroup.getParent();
        }
        return false;
    }

    /* renamed from: x0 */
    public final void m31402x0() {
        InterfaceC13004s31 interfaceC13004s31 = this.f49683c;
        C13656w31 c13656w31 = this.f49696p;
        if (interfaceC13004s31 != null) {
            C8959Fr1 c8959Fr1 = this.f49694n;
            if (c8959Fr1 != null) {
                ((C13167t31) interfaceC13004s31).m34550b(new C8905Er1(c8959Fr1));
            }
            C8959Fr1 c8959Fr12 = this.f49698r;
            if (c8959Fr12 != null) {
                ((C13167t31) interfaceC13004s31).m34550b(new C8905Er1(c8959Fr12));
            }
            C11479il0 c11479il0 = this.f49695o;
            if (c11479il0 != null) {
                ((C13167t31) interfaceC13004s31).m34550b(new C11642jl0(c11479il0));
            }
            Object[] objArr = c13656w31.f59498c;
            long[] jArr = c13656w31.f59496a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                ((C13167t31) interfaceC13004s31).m34550b(new C8905Er1((C8959Fr1) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        this.f49694n = null;
        this.f49698r = null;
        this.f49695o = null;
        c13656w31.m35308a();
    }

    /* renamed from: y0 */
    public final void m31403y0(boolean z) {
        InterfaceC13004s31 interfaceC13004s31 = this.f49683c;
        if (interfaceC13004s31 != null) {
            C14217zZ1 c14217zZ1 = this.f49702v;
            if (c14217zZ1 == null || !c14217zZ1.isActive()) {
                C8959Fr1 c8959Fr1 = z ? this.f49698r : this.f49694n;
                if (c8959Fr1 != null) {
                    C8905Er1 c8905Er1 = new C8905Er1(c8959Fr1);
                    ZA0 za0 = (ZA0) getCoroutineScope().getCoroutineContext().get(V81.f16067h);
                    AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C1589Y(interfaceC13004s31, c8905Er1, za0 != null ? za0.mo8849A(new C1201S(0, interfaceC13004s31, c8905Er1)) : null, null), 3);
                }
            } else {
                C14217zZ1 c14217zZ12 = this.f49702v;
                if (c14217zZ12 != null) {
                    c14217zZ12.mo8854c(null);
                }
            }
            if (z) {
                this.f49698r = null;
            } else {
                this.f49694n = null;
            }
        }
    }

    /* renamed from: z0 */
    public final void m31404z0(long j, boolean z) {
        InterfaceC13004s31 interfaceC13004s31 = this.f49683c;
        if (interfaceC13004s31 != null) {
            C14217zZ1 c14217zZ1 = this.f49702v;
            if (c14217zZ1 == null || !c14217zZ1.isActive()) {
                C8959Fr1 c8959Fr1 = z ? this.f49698r : this.f49694n;
                if (c8959Fr1 != null) {
                    AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C1723a0(null, interfaceC13004s31, c8959Fr1), 3);
                }
            } else {
                c14217zZ1.mo8854c(null);
                AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C1656Z(c14217zZ1, j, interfaceC13004s31, null), 3);
            }
            if (z) {
                this.f49698r = null;
            } else {
                this.f49694n = null;
            }
        }
    }
}
