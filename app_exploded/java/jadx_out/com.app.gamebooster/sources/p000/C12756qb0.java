package p000;

import androidx.compose.p003ui.node.LayoutNode;
import kotlin.jvm.functions.Function1;

/* renamed from: qb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12756qb0 extends AbstractC0766LQ implements OP1, InterfaceC8938Fh0, InterfaceC0882NC, InterfaceC12271nd1, InterfaceC14232ze2 {

    /* renamed from: i */
    public static final C14046yV0 f55678i = new C14046yV0(24);

    /* renamed from: c */
    public InterfaceC13004s31 f55679c;

    /* renamed from: d */
    public final Function1 f55680d;

    /* renamed from: e */
    public C9300Ma0 f55681e;

    /* renamed from: f */
    public OL0 f55682f;

    /* renamed from: g */
    public AbstractC11715k91 f55683g;

    /* renamed from: h */
    public final C11612jb0 f55684h;

    public C12756qb0(InterfaceC13004s31 interfaceC13004s31, int i, C1391V c1391v) {
        this.f55679c = interfaceC13004s31;
        this.f55680d = c1391v;
        C11612jb0 c11612jb0 = new C11612jb0(i, 10, new C0443Gg(2, this, C12756qb0.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, 2));
        m4337r0(c11612jb0);
        this.f55684h = c11612jb0;
    }

    @Override // p000.InterfaceC8938Fh0
    /* renamed from: A */
    public final void mo2338A(AbstractC11715k91 abstractC11715k91) {
        this.f55683g = abstractC11715k91;
        if (this.f55684h.m31632w0().m29161a()) {
            if (!abstractC11715k91.mo8553k()) {
                m33553v0();
                return;
            }
            AbstractC11715k91 abstractC11715k912 = this.f55683g;
            if (abstractC11715k912 == null || !abstractC11715k912.mo8553k()) {
                return;
            }
            m33553v0();
        }
    }

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        YE1 ye1 = new YE1();
        AbstractC12602pe0.m33334I(this, new C1401V9(12, ye1, this));
        OL0 ol0 = (OL0) ye1.f18428a;
        if (this.f55684h.m31632w0().m29161a()) {
            OL0 ol02 = this.f55682f;
            if (ol02 != null) {
                ol02.m5196b();
            }
            if (ol0 != null) {
                ol0.m5195a();
            } else {
                ol0 = null;
            }
            this.f55682f = ol0;
        }
    }

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        boolean m29161a = this.f55684h.m31632w0().m29161a();
        InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
        XP1 xp1 = UP1.f15419k;
        InterfaceC12711qF0 interfaceC12711qF0 = WP1.f16935a[4];
        yp1.mo100a(xp1, Boolean.valueOf(m29161a));
        yp1.mo100a(JP1.f7127w, new C8543z2(null, new C7870p8(0, this, C12756qb0.class, "requestFocus", "requestFocus()Z", 0, 6)));
    }

    @Override // p000.InterfaceC14232ze2
    /* renamed from: c */
    public final Object mo708c() {
        return f55678i;
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final void onReset() {
        OL0 ol0 = this.f55682f;
        if (ol0 != null) {
            ol0.m5196b();
        }
        this.f55682f = null;
    }

    /* renamed from: u0 */
    public final void m33552u0(InterfaceC13004s31 interfaceC13004s31, InterfaceC9618Rx0 interfaceC9618Rx0) {
        if (!isAttached()) {
            ((C13167t31) interfaceC13004s31).m34550b(interfaceC9618Rx0);
        } else {
            ZA0 za0 = (ZA0) getCoroutineScope().getCoroutineContext().get(V81.f16067h);
            AbstractC13263th0.m34687G(getCoroutineScope(), null, null, new C12429ob0(interfaceC13004s31, interfaceC9618Rx0, za0 != null ? za0.mo8849A(new C1201S(10, interfaceC13004s31, interfaceC9618Rx0)) : null, null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [g11] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* renamed from: v0 */
    public final void m33553v0() {
        C7954qN c7954qN;
        if (isAttached()) {
            if (!getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
            }
            AbstractC11039g11 parent$ui = getNode().getParent$ui();
            LayoutNode m3494s0 = IK1.m3494s0(this);
            while (m3494s0 != null) {
                if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                    while (parent$ui != null) {
                        if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                            AbstractC0766LQ abstractC0766LQ = parent$ui;
                            ?? r5 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                    if (AbstractC12919rb0.f56223a.equals(((InterfaceC14232ze2) abstractC0766LQ).mo708c())) {
                                        return;
                                    }
                                } else if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r5 = r5;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r5.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r5.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r5);
                            }
                        }
                        parent$ui = parent$ui.getParent$ui();
                    }
                }
                m3494s0 = m3494s0.m9509w();
                parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
            }
        }
    }

    /* renamed from: w0 */
    public final void m33554w0(InterfaceC13004s31 interfaceC13004s31) {
        C9300Ma0 c9300Ma0;
        if (AbstractC10379bz0.m10859k(this.f55679c, interfaceC13004s31)) {
            return;
        }
        InterfaceC13004s31 interfaceC13004s312 = this.f55679c;
        if (interfaceC13004s312 != null && (c9300Ma0 = this.f55681e) != null) {
            ((C13167t31) interfaceC13004s312).m34550b(new C9354Na0(c9300Ma0));
        }
        this.f55681e = null;
        this.f55679c = interfaceC13004s31;
    }
}
