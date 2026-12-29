package p000;

import android.os.Trace;
import androidx.compose.p003ui.node.LayoutNode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* renamed from: jb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11612jb0 extends AbstractC11039g11 implements InterfaceC0882NC, TI0, InterfaceC12271nd1, InterfaceC11691k11, InterfaceC0620JQ {

    /* renamed from: a */
    public final boolean f50130a;

    /* renamed from: b */
    public final Function2 f50131b;

    /* renamed from: c */
    public boolean f50132c;

    /* renamed from: d */
    public boolean f50133d;

    /* renamed from: e */
    public final int f50134e;

    public C11612jb0(int i, int i2, Function2 function2) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        function2 = (i2 & 4) != 0 ? null : function2;
        this.f50130a = z;
        this.f50131b = function2;
        this.f50134e = i;
    }

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        m31633x0();
    }

    @Override // p000.TI0
    /* renamed from: N */
    public final void mo2798N(YI0 yi0) {
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        int ordinal = m31632w0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                InterfaceC9678Ta0 focusOwner = IK1.m3495t0(this).getFocusOwner();
                C11612jb0 m10515k = AbstractC10216az0.m10515k(this);
                if (m10515k == null || !m10515k.f50130a) {
                    return;
                }
                C9786Va0 c9786Va0 = (C9786Va0) focusOwner;
                c9786Va0.f16339a.m9524C();
                c9786Va0.f16342d.m6062a();
                return;
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        C9786Va0 c9786Va02 = (C9786Va0) IK1.m3495t0(this).getFocusOwner();
        c9786Va02.m7674b(8, true, false);
        if (this.f50130a) {
            c9786Va02.f16339a.m9524C();
        }
        c9786Va02.f16342d.m6062a();
    }

    @Override // p000.AbstractC11039g11
    public final void onReset() {
        if (m31632w0().m29161a()) {
            ((C9786Va0) IK1.m3495t0(this).getFocusOwner()).m7674b(8, true, true);
        }
    }

    /* renamed from: r0 */
    public final boolean m31627r0(int i) {
        int ordinal = AbstractC13426uh0.m34947K(this, i).ordinal();
        if (ordinal == 0) {
            return AbstractC13426uh0.m34948L(this);
        }
        if (ordinal == 1) {
            return false;
        }
        if (ordinal == 2) {
            return true;
        }
        if (ordinal == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: s0 */
    public final void m31628s0(EnumC10797eb0 enumC10797eb0, EnumC10797eb0 enumC10797eb02) {
        C7954qN c7954qN;
        Function2 function2;
        C9786Va0 c9786Va0 = (C9786Va0) IK1.m3495t0(this).getFocusOwner();
        C11612jb0 m7678f = c9786Va0.m7678f();
        if (!enumC10797eb0.equals(enumC10797eb02) && (function2 = this.f50131b) != null) {
            function2.invoke(enumC10797eb0, enumC10797eb02);
        }
        AbstractC11039g11 node = getNode();
        if (!getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
        }
        AbstractC11039g11 node2 = getNode();
        LayoutNode m3494s0 = IK1.m3494s0(this);
        while (m3494s0 != null) {
            if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 5120) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet$ui() & 5120) != 0) {
                        if (node2 != node && (node2.getKindSet$ui() & 1024) != 0) {
                            return;
                        }
                        if ((node2.getKindSet$ui() & 4096) != 0) {
                            AbstractC0766LQ abstractC0766LQ = node2;
                            ?? r6 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC9084Ia0) {
                                    InterfaceC9084Ia0 interfaceC9084Ia0 = (InterfaceC9084Ia0) abstractC0766LQ;
                                    if (m7678f == c9786Va0.m7678f()) {
                                        interfaceC9084Ia0.mo2667q(enumC10797eb02);
                                    }
                                } else if ((abstractC0766LQ.getKindSet$ui() & 4096) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r6 = r6;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 4096) != 0) {
                                            i++;
                                            r6 = r6;
                                            if (i == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r6 == 0) {
                                                    r6 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r6.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r6.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r6 = r6;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r6);
                            }
                        }
                    }
                    node2 = node2.getParent$ui();
                }
            }
            m3494s0 = m3494s0.m9509w();
            node2 = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: t0 */
    public final C9894Xa0 m31629t0() {
        boolean z;
        C7954qN c7954qN;
        C9894Xa0 c9894Xa0 = new C9894Xa0();
        c9894Xa0.f17740a = true;
        C10002Za0 c10002Za0 = C10002Za0.f19408b;
        c9894Xa0.f17741b = c10002Za0;
        c9894Xa0.f17742c = c10002Za0;
        c9894Xa0.f17743d = c10002Za0;
        c9894Xa0.f17744e = c10002Za0;
        c9894Xa0.f17745f = c10002Za0;
        c9894Xa0.f17746g = c10002Za0;
        c9894Xa0.f17747h = c10002Za0;
        c9894Xa0.f17748i = c10002Za0;
        c9894Xa0.f17749j = C7952qL.f55476w;
        c9894Xa0.f17750k = C7952qL.f55477x;
        c9894Xa0.f17751l = Z81.f19036e;
        int i = this.f50134e;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((C9184Jw0) ((C9292Lw0) ((InterfaceC9238Kw0) AbstractC10379bz0.m10819B(this, AbstractC1277TC.f14556m))).f9028a.getValue()).f7520a == 1);
        } else {
            if (i != 2) {
                throw new IllegalStateException("Unknown Focusability");
            }
            z = false;
        }
        c9894Xa0.f17740a = z;
        AbstractC11039g11 node = getNode();
        if (!getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
        }
        AbstractC11039g11 node2 = getNode();
        LayoutNode m3494s0 = IK1.m3494s0(this);
        loop0: while (m3494s0 != null) {
            if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 3072) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet$ui() & 3072) != 0) {
                        if (node2 != node && (node2.getKindSet$ui() & 1024) != 0) {
                            break loop0;
                        }
                        if ((node2.getKindSet$ui() & 2048) != 0) {
                            AbstractC0766LQ abstractC0766LQ = node2;
                            ?? r8 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC9948Ya0) {
                                    ((InterfaceC9948Ya0) abstractC0766LQ).mo4448o(c9894Xa0);
                                } else if ((abstractC0766LQ.getKindSet$ui() & 2048) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i2 = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r8 = r8;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 2048) != 0) {
                                            i2++;
                                            r8 = r8;
                                            if (i2 == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r8 == 0) {
                                                    r8 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r8.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r8.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r8 = r8;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r8);
                            }
                        }
                    }
                    node2 = node2.getParent$ui();
                }
            }
            m3494s0 = m3494s0.m9509w();
            node2 = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
        }
        return c9894Xa0;
    }

    /* renamed from: u0 */
    public final C11403iE1 m31630u0(YI0 yi0) {
        C11403iE1 c11403iE1 = m31629t0().f17751l;
        return c11403iE1 != Z81.f19036e ? yi0 == null ? c11403iE1 : c11403iE1.m30274i(yi0.mo8545A(IK1.m3493r0(this), 0L)) : yi0 != null ? yi0.mo8546C(IK1.m3493r0(this), false) : Uv2.m7504g(0L, H02.m2931c0(IK1.m3493r0(this).f44411c));
    }

    /* renamed from: v0 */
    public final C13538vL0 m31631v0() {
        C7954qN c7954qN;
        Object obj;
        if (!getNode().isAttached()) {
            AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
        }
        AbstractC11039g11 parent$ui = getNode().getParent$ui();
        LayoutNode m3494s0 = IK1.m3494s0(this);
        while (true) {
            if (m3494s0 == null) {
                break;
            }
            if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 8388640) != 0) {
                while (parent$ui != null) {
                    if ((parent$ui.getKindSet$ui() & 8388640) != 0) {
                        if ((8388608 & parent$ui.getKindSet$ui()) != 0) {
                            if (!(parent$ui instanceof C13538vL0)) {
                                if (parent$ui instanceof AbstractC0766LQ) {
                                    AbstractC11039g11 abstractC11039g11 = null;
                                    for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) parent$ui).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                        if (abstractC11039g112 instanceof C13538vL0) {
                                            abstractC11039g11 = abstractC11039g112;
                                        }
                                    }
                                    parent$ui = abstractC11039g11;
                                } else {
                                    parent$ui = null;
                                }
                            }
                            C13538vL0 c13538vL0 = (C13538vL0) parent$ui;
                            if (c13538vL0 != null) {
                                return c13538vL0;
                            }
                        } else if ((parent$ui.getKindSet$ui() & 32) != 0) {
                            if (parent$ui instanceof InterfaceC11691k11) {
                                obj = parent$ui;
                            } else if (parent$ui instanceof AbstractC0766LQ) {
                                obj = null;
                                for (AbstractC11039g11 abstractC11039g113 = ((AbstractC0766LQ) parent$ui).f8682b; abstractC11039g113 != null; abstractC11039g113 = abstractC11039g113.getChild$ui()) {
                                    if (abstractC11039g113 instanceof InterfaceC11691k11) {
                                        obj = abstractC11039g113;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            InterfaceC11691k11 interfaceC11691k11 = (InterfaceC11691k11) obj;
                            if (interfaceC11691k11 != null) {
                                interfaceC11691k11.mo4509y().getClass();
                            }
                        }
                    }
                    parent$ui = parent$ui.getParent$ui();
                }
            }
            m3494s0 = m3494s0.m9509w();
            parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
        }
        return null;
    }

    /* renamed from: w0 */
    public final EnumC10797eb0 m31632w0() {
        C11612jb0 m7678f;
        C7954qN c7954qN;
        if (isAttached() && (m7678f = ((C9786Va0) IK1.m3495t0(this).getFocusOwner()).m7678f()) != null) {
            if (this == m7678f) {
                return EnumC10797eb0.f44250a;
            }
            if (m7678f.isAttached()) {
                if (!m7678f.getNode().isAttached()) {
                    AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                }
                AbstractC11039g11 parent$ui = m7678f.getNode().getParent$ui();
                LayoutNode m3494s0 = IK1.m3494s0(m7678f);
                while (m3494s0 != null) {
                    if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 1024) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 1024) != 0) {
                                AbstractC11039g11 abstractC11039g11 = parent$ui;
                                X31 x31 = null;
                                while (abstractC11039g11 != null) {
                                    if (abstractC11039g11 instanceof C11612jb0) {
                                        if (this == ((C11612jb0) abstractC11039g11)) {
                                            return EnumC10797eb0.f44251b;
                                        }
                                    } else if ((abstractC11039g11.getKindSet$ui() & 1024) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                        int i = 0;
                                        for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                                            if ((abstractC11039g112.getKindSet$ui() & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    abstractC11039g11 = abstractC11039g112;
                                                } else {
                                                    if (x31 == null) {
                                                        x31 = new X31(new AbstractC11039g11[16]);
                                                    }
                                                    if (abstractC11039g11 != null) {
                                                        x31.m8107b(abstractC11039g11);
                                                        abstractC11039g11 = null;
                                                    }
                                                    x31.m8107b(abstractC11039g112);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    abstractC11039g11 = IK1.m3465M(x31);
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                        }
                    }
                    m3494s0 = m3494s0.m9509w();
                    parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                }
            }
            return EnumC10797eb0.f44252c;
        }
        return EnumC10797eb0.f44252c;
    }

    /* renamed from: x0 */
    public final void m31633x0() {
        int ordinal = m31632w0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2) {
                if (ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        YE1 ye1 = new YE1();
        AbstractC12602pe0.m33334I(this, new C6539f3(8, ye1, this));
        Object obj = ye1.f18428a;
        if (obj == null) {
            AbstractC10379bz0.m10851d0("focusProperties");
            throw null;
        }
        if (((InterfaceC9840Wa0) obj).mo7970e()) {
            return;
        }
        ((C9786Va0) IK1.m3495t0(this).getFocusOwner()).m7674b(8, true, true);
    }

    /* renamed from: y0 */
    public final boolean m31634y0(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean m31627r0 = m31629t0().f17740a ? m31627r0(i) : Y51.m8440y(this, i, new C8151t8(i, 7));
            Trace.endSection();
            return m31627r0;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
