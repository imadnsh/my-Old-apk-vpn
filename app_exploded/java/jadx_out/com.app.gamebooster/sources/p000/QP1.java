package p000;

import androidx.compose.p003ui.node.LayoutNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class QP1 {

    /* renamed from: a */
    public final AbstractC11039g11 f12456a;

    /* renamed from: b */
    public final boolean f12457b;

    /* renamed from: c */
    public final LayoutNode f12458c;

    /* renamed from: d */
    public final KP1 f12459d;

    /* renamed from: e */
    public boolean f12460e;

    /* renamed from: f */
    public QP1 f12461f;

    /* renamed from: g */
    public final int f12462g;

    public QP1(AbstractC11039g11 abstractC11039g11, boolean z, LayoutNode layoutNode, KP1 kp1) {
        this.f12456a = abstractC11039g11;
        this.f12457b = z;
        this.f12458c = layoutNode;
        this.f12459d = kp1;
        this.f12462g = layoutNode.f20664b;
    }

    /* renamed from: j */
    public static /* synthetic */ List m6015j(int i, QP1 qp1) {
        return qp1.m6024i((i & 1) != 0 ? !qp1.f12457b : false, (i & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [g11] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [g11] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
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
    /* renamed from: a */
    public final C11403iE1 m6016a(AbstractC11715k91 abstractC11715k91) {
        AbstractC0766LQ abstractC0766LQ;
        QP1 m6026l = m6026l();
        if (m6026l == null) {
            return C11403iE1.f47004e;
        }
        C7954qN c7954qN = m6026l.f12458c.f20651G;
        if ((((AbstractC11039g11) c7954qN.f55492g).getAggregateChildKindSet$ui() & 8) != 0) {
            loop0: for (AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) c7954qN.f55492g; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
                if ((abstractC11039g11.getKindSet$ui() & 8) != 0) {
                    abstractC0766LQ = abstractC11039g11;
                    ?? r6 = 0;
                    while (abstractC0766LQ != 0) {
                        if (abstractC0766LQ instanceof OP1) {
                            if (abstractC0766LQ.mo644a()) {
                                break loop0;
                            }
                        } else if ((abstractC0766LQ.getKindSet$ui() & 8) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                            AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                            int i = 0;
                            abstractC0766LQ = abstractC0766LQ;
                            r6 = r6;
                            while (abstractC11039g112 != null) {
                                if ((abstractC11039g112.getKindSet$ui() & 8) != 0) {
                                    i++;
                                    r6 = r6;
                                    if (i == 1) {
                                        abstractC0766LQ = abstractC11039g112;
                                    } else {
                                        if (r6 == 0) {
                                            r6 = new X31(new AbstractC11039g11[16]);
                                        }
                                        if (abstractC0766LQ != 0) {
                                            r6.m8107b(abstractC0766LQ);
                                            abstractC0766LQ = 0;
                                        }
                                        r6.m8107b(abstractC11039g112);
                                    }
                                }
                                abstractC11039g112 = abstractC11039g112.getChild$ui();
                                abstractC0766LQ = abstractC0766LQ;
                                r6 = r6;
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC0766LQ = IK1.m3465M(r6);
                    }
                }
                if ((abstractC11039g11.getAggregateChildKindSet$ui() & 8) == 0) {
                    break;
                }
            }
        }
        abstractC0766LQ = 0;
        OP1 op1 = (OP1) abstractC0766LQ;
        AbstractC11715k91 m3492q0 = op1 != null ? IK1.m3492q0(op1, 8) : null;
        return m3492q0 == null ? m6026l.m6016a(abstractC11715k91) : m3492q0.mo8546C(abstractC11715k91, true);
    }

    /* renamed from: b */
    public final QP1 m6017b(C12720qJ1 c12720qJ1, Function1 function1) {
        KP1 kp1 = new KP1();
        kp1.f7902c = false;
        kp1.f7903d = false;
        function1.invoke(kp1);
        QP1 qp1 = new QP1(new PP1(function1), false, new LayoutNode(true, this.f12462g + (c12720qJ1 != null ? 1000000000 : 2000000000)), kp1);
        qp1.f12460e = true;
        qp1.f12461f = this;
        return qp1;
    }

    /* renamed from: c */
    public final void m6018c(LayoutNode layoutNode, ArrayList arrayList) {
        X31 m9460A = layoutNode.m9460A();
        Object[] objArr = m9460A.f17378a;
        int i = m9460A.f17380c;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if (layoutNode2.m9469J() && !layoutNode2.f20662R) {
                if (layoutNode2.f20651G.m33526e(8)) {
                    arrayList.add(AbstractC13426uh0.m34963d(layoutNode2, this.f12457b));
                } else {
                    m6018c(layoutNode2, arrayList);
                }
            }
        }
    }

    /* renamed from: d */
    public final AbstractC11715k91 m6019d() {
        if (!this.f12460e) {
            OP1 m6021f = m6021f();
            return m6021f != null ? IK1.m3492q0(m6021f, 8) : (C8806Cw0) this.f12458c.f20651G.f55489d;
        }
        QP1 m6026l = m6026l();
        if (m6026l != null) {
            return m6026l.m6019d();
        }
        return null;
    }

    /* renamed from: e */
    public final void m6020e(ArrayList arrayList, ArrayList arrayList2) {
        m6031q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            QP1 qp1 = (QP1) arrayList.get(size2);
            if (qp1.m6028n()) {
                arrayList2.add(qp1);
            } else if (!qp1.f12459d.f7903d) {
                qp1.m6020e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v14, types: [OP1] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [g11] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [X31] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [X31] */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* renamed from: f */
    public final OP1 m6021f() {
        AbstractC11039g11 abstractC11039g11;
        boolean z = this.f12459d.f7902c;
        LayoutNode layoutNode = this.f12458c;
        Object obj = null;
        if (!z) {
            C7954qN c7954qN = layoutNode.f20651G;
            if ((((AbstractC11039g11) c7954qN.f55492g).getAggregateChildKindSet$ui() & 8) != 0) {
                loop3: for (AbstractC11039g11 abstractC11039g112 = (AbstractC11039g11) c7954qN.f55492g; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                    if ((abstractC11039g112.getKindSet$ui() & 8) != 0) {
                        abstractC11039g11 = abstractC11039g112;
                        X31 x31 = null;
                        while (abstractC11039g11 != null) {
                            if (abstractC11039g11 instanceof OP1) {
                                if (((OP1) abstractC11039g11).mo644a()) {
                                    obj = abstractC11039g11;
                                }
                            } else if ((abstractC11039g11.getKindSet$ui() & 8) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                                int i = 0;
                                for (AbstractC11039g11 abstractC11039g113 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g113 != null; abstractC11039g113 = abstractC11039g113.getChild$ui()) {
                                    if ((abstractC11039g113.getKindSet$ui() & 8) != 0) {
                                        i++;
                                        if (i == 1) {
                                            abstractC11039g11 = abstractC11039g113;
                                        } else {
                                            if (x31 == null) {
                                                x31 = new X31(new AbstractC11039g11[16]);
                                            }
                                            if (abstractC11039g11 != null) {
                                                x31.m8107b(abstractC11039g11);
                                                abstractC11039g11 = null;
                                            }
                                            x31.m8107b(abstractC11039g113);
                                        }
                                    }
                                }
                                if (i == 1) {
                                }
                            }
                            abstractC11039g11 = IK1.m3465M(x31);
                        }
                    }
                    if ((abstractC11039g112.getAggregateChildKindSet$ui() & 8) == 0) {
                        break;
                    }
                }
            }
            return (OP1) obj;
        }
        C7954qN c7954qN2 = layoutNode.f20651G;
        if ((((AbstractC11039g11) c7954qN2.f55492g).getAggregateChildKindSet$ui() & 8) != 0) {
            abstractC11039g11 = null;
            for (AbstractC11039g11 abstractC11039g114 = (AbstractC11039g11) c7954qN2.f55492g; abstractC11039g114 != null; abstractC11039g114 = abstractC11039g114.getChild$ui()) {
                if ((abstractC11039g114.getKindSet$ui() & 8) != 0) {
                    AbstractC0766LQ abstractC0766LQ = abstractC11039g114;
                    ?? r7 = 0;
                    while (abstractC0766LQ != 0) {
                        if (abstractC0766LQ instanceof OP1) {
                            ?? r6 = (OP1) abstractC0766LQ;
                            if (r6.mo644a()) {
                                if (r6.mo5200q0()) {
                                    return r6;
                                }
                                if (abstractC11039g11 == null) {
                                    abstractC11039g11 = r6;
                                }
                            }
                        } else if ((abstractC0766LQ.getKindSet$ui() & 8) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                            AbstractC11039g11 abstractC11039g115 = abstractC0766LQ.f8682b;
                            int i2 = 0;
                            abstractC0766LQ = abstractC0766LQ;
                            r7 = r7;
                            while (abstractC11039g115 != null) {
                                if ((abstractC11039g115.getKindSet$ui() & 8) != 0) {
                                    i2++;
                                    r7 = r7;
                                    if (i2 == 1) {
                                        abstractC0766LQ = abstractC11039g115;
                                    } else {
                                        if (r7 == 0) {
                                            r7 = new X31(new AbstractC11039g11[16]);
                                        }
                                        if (abstractC0766LQ != 0) {
                                            r7.m8107b(abstractC0766LQ);
                                            abstractC0766LQ = 0;
                                        }
                                        r7.m8107b(abstractC11039g115);
                                    }
                                }
                                abstractC11039g115 = abstractC11039g115.getChild$ui();
                                abstractC0766LQ = abstractC0766LQ;
                                r7 = r7;
                            }
                            if (i2 == 1) {
                            }
                        }
                        abstractC0766LQ = IK1.m3465M(r7);
                    }
                }
                if ((abstractC11039g114.getAggregateChildKindSet$ui() & 8) == 0) {
                    break;
                }
            }
            obj = abstractC11039g11;
        }
        return (OP1) obj;
    }

    /* renamed from: g */
    public final C11403iE1 m6022g() {
        AbstractC11715k91 m6019d = m6019d();
        if (m6019d != null) {
            if (!m6019d.mo8553k()) {
                m6019d = null;
            }
            if (m6019d != null) {
                return AbstractC13263th0.m34729v(m6019d).mo8546C(m6019d, true);
            }
        }
        return C11403iE1.f47004e;
    }

    /* renamed from: h */
    public final C11403iE1 m6023h() {
        AbstractC11715k91 m6019d = m6019d();
        if (m6019d != null) {
            if (!m6019d.mo8553k()) {
                m6019d = null;
            }
            if (m6019d != null) {
                return AbstractC13263th0.m34719j(m6019d, true);
            }
        }
        return C11403iE1.f47004e;
    }

    /* renamed from: i */
    public final List m6024i(boolean z, boolean z2) {
        if (!z && this.f12459d.f7903d) {
            return C12994s00.f56619a;
        }
        ArrayList arrayList = new ArrayList();
        if (!m6028n()) {
            return m6031q(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        m6020e(arrayList, arrayList2);
        return arrayList2;
    }

    /* renamed from: k */
    public final KP1 m6025k() {
        boolean m6028n = m6028n();
        KP1 kp1 = this.f12459d;
        if (!m6028n) {
            return kp1;
        }
        KP1 m4116b = kp1.m4116b();
        m6030p(new ArrayList(), m4116b);
        return m4116b;
    }

    /* renamed from: l */
    public final QP1 m6026l() {
        LayoutNode layoutNode;
        QP1 qp1 = this.f12461f;
        if (qp1 != null) {
            return qp1;
        }
        LayoutNode layoutNode2 = this.f12458c;
        boolean z = this.f12457b;
        if (z) {
            layoutNode = layoutNode2.m9509w();
            while (layoutNode != null) {
                KP1 m9511y = layoutNode.m9511y();
                if (m9511y != null && m9511y.f7902c) {
                    break;
                }
                layoutNode = layoutNode.m9509w();
            }
        }
        layoutNode = null;
        if (layoutNode == null) {
            LayoutNode m9509w = layoutNode2.m9509w();
            while (true) {
                if (m9509w == null) {
                    layoutNode = null;
                    break;
                }
                if (m9509w.f20651G.m33526e(8)) {
                    layoutNode = m9509w;
                    break;
                }
                m9509w = m9509w.m9509w();
            }
        }
        if (layoutNode == null) {
            return null;
        }
        return AbstractC13426uh0.m34963d(layoutNode, z);
    }

    /* renamed from: m */
    public final KP1 m6027m() {
        return this.f12459d;
    }

    /* renamed from: n */
    public final boolean m6028n() {
        return this.f12457b && this.f12459d.f7902c;
    }

    /* renamed from: o */
    public final boolean m6029o() {
        if (this.f12460e || !m6015j(4, this).isEmpty()) {
            return false;
        }
        LayoutNode m9509w = this.f12458c.m9509w();
        while (true) {
            if (m9509w == null) {
                m9509w = null;
                break;
            }
            KP1 m9511y = m9509w.m9511y();
            if (m9511y != null && m9511y.f7902c) {
                break;
            }
            m9509w = m9509w.m9509w();
        }
        return m9509w == null;
    }

    /* renamed from: p */
    public final void m6030p(ArrayList arrayList, KP1 kp1) {
        if (this.f12459d.f7903d) {
            return;
        }
        m6031q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            QP1 qp1 = (QP1) arrayList.get(size2);
            if (!qp1.m6028n()) {
                kp1.m4118f(qp1.f12459d);
                qp1.m6030p(arrayList, kp1);
            }
        }
    }

    /* renamed from: q */
    public final List m6031q(ArrayList arrayList, boolean z) {
        if (this.f12460e) {
            return C12994s00.f56619a;
        }
        m6018c(this.f12458c, arrayList);
        if (z) {
            KP1 kp1 = this.f12459d;
            O31 o31 = kp1.f7900a;
            Object m5135g = o31.m5135g(UP1.f15433y);
            if (m5135g == null) {
                m5135g = null;
            }
            C12720qJ1 c12720qJ1 = (C12720qJ1) m5135g;
            if (c12720qJ1 != null && kp1.f7902c && !arrayList.isEmpty()) {
                arrayList.add(m6017b(c12720qJ1, new C9739Uc1(c12720qJ1, 4)));
            }
            XP1 xp1 = UP1.f15409a;
            if (o31.m5131c(xp1) && !arrayList.isEmpty() && kp1.f7902c) {
                Object m5135g2 = o31.m5135g(xp1);
                if (m5135g2 == null) {
                    m5135g2 = null;
                }
                List list = (List) m5135g2;
                String str = list != null ? (String) AbstractC8207tz.m34797S0(list) : null;
                if (str != null) {
                    arrayList.add(0, m6017b(null, new C1731a7(str, 7)));
                }
            }
        }
        return arrayList;
    }
}
