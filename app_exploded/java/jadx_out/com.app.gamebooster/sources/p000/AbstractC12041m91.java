package p000;

import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;

/* renamed from: m91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12041m91 {

    /* renamed from: a */
    public static final A31 f52157a;

    static {
        A31 a31 = AbstractC9631Sc1.f14005a;
        f52157a = new A31();
    }

    /* renamed from: a */
    public static final void m32391a(AbstractC11039g11 abstractC11039g11) {
        if (!abstractC11039g11.isAttached()) {
            AbstractC13145sw0.m34491b("autoInvalidateInsertedNode called on unattached node");
        }
        m32392b(abstractC11039g11, -1, 1);
    }

    /* renamed from: b */
    public static final void m32392b(AbstractC11039g11 abstractC11039g11, int i, int i2) {
        if (!(abstractC11039g11 instanceof AbstractC0766LQ)) {
            m32393c(abstractC11039g11, i & abstractC11039g11.getKindSet$ui(), i2);
            return;
        }
        AbstractC0766LQ abstractC0766LQ = (AbstractC0766LQ) abstractC11039g11;
        m32393c(abstractC11039g11, abstractC0766LQ.f8681a & i, i2);
        int i3 = (~abstractC0766LQ.f8681a) & i;
        for (AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
            m32392b(abstractC11039g112, i3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final void m32393c(AbstractC11039g11 abstractC11039g11, int i, int i2) {
        if (i2 != 0 || abstractC11039g11.getShouldAutoInvalidate()) {
            if ((i & 2) != 0 && (abstractC11039g11 instanceof InterfaceC12227nJ0)) {
                IK1.m3494s0((InterfaceC12227nJ0) abstractC11039g11).m9466G();
                if (i2 == 2) {
                    IK1.m3492q0(abstractC11039g11, 2).m31870g1();
                }
            }
            if ((i & 128) != 0 && i2 != 2) {
                IK1.m3494s0(abstractC11039g11).m9466G();
            }
            if ((4194304 & i) != 0 && i2 != 2) {
                IK1.m3494s0(abstractC11039g11).m9481X(false);
            }
            if ((i & 256) != 0 && (abstractC11039g11 instanceof InterfaceC8938Fh0)) {
                if (i2 == 1) {
                    LayoutNode m3494s0 = IK1.m3494s0(abstractC11039g11);
                    m3494s0.m9488d0(m3494s0.f20661Q + 1);
                } else if (i2 == 2) {
                    IK1.m3494s0(abstractC11039g11).m9488d0(r0.f20661Q - 1);
                }
                if (i2 != 2) {
                    LayoutNode m3494s02 = IK1.m3494s0(abstractC11039g11);
                    if (m3494s02.f20661Q != 0 && !m3494s02.m9503q() && !m3494s02.m9504r() && !m3494s02.f20660P) {
                        AndroidComposeView androidComposeView = (AndroidComposeView) AbstractC13860xJ0.m35710a(m3494s02);
                        C10251bA2 c10251bA2 = androidComposeView.f20725U.f50934e;
                        c10251bA2.getClass();
                        if (m3494s02.f20661Q > 0) {
                            ((X31) c10251bA2.f21691a).m8107b(m3494s02);
                            m3494s02.f20660P = true;
                        }
                        androidComposeView.m9525D(null);
                    }
                }
            }
            if ((i & 4) != 0 && (abstractC11039g11 instanceof InterfaceC0499HW)) {
                AbstractC10216az0.m10525u((InterfaceC0499HW) abstractC11039g11);
            }
            if ((i & 8) != 0 && (abstractC11039g11 instanceof OP1)) {
                IK1.m3494s0(abstractC11039g11).f20681s = true;
            }
            if ((i & 64) != 0 && (abstractC11039g11 instanceof InterfaceC9595Rl1)) {
                C14022yJ0 c14022yJ0 = IK1.m3494s0((InterfaceC9595Rl1) abstractC11039g11).f20652H;
                c14022yJ0.f61021p.f52527p = true;
                C10782eU0 c10782eU0 = c14022yJ0.f61022q;
                if (c10782eU0 != null) {
                    c10782eU0.f44130v = true;
                }
            }
            if ((i & 2048) != 0 && (abstractC11039g11 instanceof InterfaceC9948Ya0)) {
                InterfaceC9948Ya0 interfaceC9948Ya0 = (InterfaceC9948Ya0) abstractC11039g11;
                C6396cu.f42876b = null;
                interfaceC9948Ya0.mo4448o(C6396cu.f42875a);
                if (C6396cu.f42876b != null) {
                    AbstractC11039g11 abstractC11039g112 = (AbstractC11039g11) interfaceC9948Ya0;
                    if (!abstractC11039g112.getNode().isAttached()) {
                        AbstractC13145sw0.m34491b("visitChildren called on an unattached node");
                    }
                    X31 x31 = new X31(new AbstractC11039g11[16]);
                    AbstractC11039g11 child$ui = abstractC11039g112.getNode().getChild$ui();
                    if (child$ui == null) {
                        IK1.m3463K(x31, abstractC11039g112.getNode());
                    } else {
                        x31.m8107b(child$ui);
                    }
                    while (true) {
                        int i3 = x31.f17380c;
                        if (i3 == 0) {
                            break;
                        }
                        AbstractC11039g11 abstractC11039g113 = (AbstractC11039g11) x31.m8116l(i3 - 1);
                        if ((abstractC11039g113.getAggregateChildKindSet$ui() & 1024) == 0) {
                            IK1.m3463K(x31, abstractC11039g113);
                        } else {
                            while (true) {
                                if (abstractC11039g113 == null) {
                                    break;
                                }
                                if ((abstractC11039g113.getKindSet$ui() & 1024) != 0) {
                                    X31 x312 = null;
                                    while (abstractC11039g113 != null) {
                                        if (abstractC11039g113 instanceof C11612jb0) {
                                            C11612jb0 c11612jb0 = (C11612jb0) abstractC11039g113;
                                            C9516Qa0 c9516Qa0 = ((C9786Va0) IK1.m3495t0(c11612jb0).getFocusOwner()).f16342d;
                                            if (c9516Qa0.f12537c.m5519a(c11612jb0)) {
                                                c9516Qa0.m6062a();
                                            }
                                        } else if ((abstractC11039g113.getKindSet$ui() & 1024) != 0 && (abstractC11039g113 instanceof AbstractC0766LQ)) {
                                            int i4 = 0;
                                            for (AbstractC11039g11 abstractC11039g114 = ((AbstractC0766LQ) abstractC11039g113).f8682b; abstractC11039g114 != null; abstractC11039g114 = abstractC11039g114.getChild$ui()) {
                                                if ((abstractC11039g114.getKindSet$ui() & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        abstractC11039g113 = abstractC11039g114;
                                                    } else {
                                                        if (x312 == null) {
                                                            x312 = new X31(new AbstractC11039g11[16]);
                                                        }
                                                        if (abstractC11039g113 != null) {
                                                            x312.m8107b(abstractC11039g113);
                                                            abstractC11039g113 = null;
                                                        }
                                                        x312.m8107b(abstractC11039g114);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        abstractC11039g113 = IK1.m3465M(x312);
                                    }
                                } else {
                                    abstractC11039g113 = abstractC11039g113.getChild$ui();
                                }
                            }
                        }
                    }
                }
            }
            if ((i & 4096) == 0 || !(abstractC11039g11 instanceof InterfaceC9084Ia0)) {
                return;
            }
            InterfaceC9084Ia0 interfaceC9084Ia0 = (InterfaceC9084Ia0) abstractC11039g11;
            C9516Qa0 c9516Qa02 = ((C9786Va0) IK1.m3495t0(interfaceC9084Ia0).getFocusOwner()).f16342d;
            if (c9516Qa02.f12538d.m5519a(interfaceC9084Ia0)) {
                c9516Qa02.m6062a();
            }
        }
    }

    /* renamed from: d */
    public static final void m32394d(AbstractC11039g11 abstractC11039g11) {
        if (!abstractC11039g11.isAttached()) {
            AbstractC13145sw0.m34491b("autoInvalidateUpdatedNode called on unattached node");
        }
        m32392b(abstractC11039g11, -1, 0);
    }

    /* renamed from: e */
    public static final int m32395e(InterfaceC10876f11 interfaceC10876f11) {
        int i = interfaceC10876f11 instanceof InterfaceC11901lJ0 ? 3 : 1;
        if (interfaceC10876f11 instanceof C9234Ku0) {
            i |= 4;
        }
        if (interfaceC10876f11 instanceof MP1) {
            i |= 8;
        }
        if (interfaceC10876f11 instanceof C10353bq1) {
            i |= 16;
        }
        if (interfaceC10876f11 instanceof InterfaceC9541Ql1) {
            i |= 64;
        }
        return interfaceC10876f11 instanceof InterfaceC8262uq ? 524288 | i : i;
    }

    /* renamed from: f */
    public static final int m32396f(AbstractC11039g11 abstractC11039g11) {
        if (abstractC11039g11.getKindSet$ui() != 0) {
            return abstractC11039g11.getKindSet$ui();
        }
        Class<?> cls = abstractC11039g11.getClass();
        A31 a31 = f52157a;
        int m71d = a31.m71d(cls);
        if (m71d >= 0) {
            return a31.f39c[m71d];
        }
        int i = abstractC11039g11 instanceof InterfaceC12227nJ0 ? 3 : 1;
        if (abstractC11039g11 instanceof InterfaceC0499HW) {
            i |= 4;
        }
        if (abstractC11039g11 instanceof OP1) {
            i |= 8;
        }
        if (abstractC11039g11 instanceof InterfaceC9927Xp1) {
            i |= 16;
        }
        if (abstractC11039g11 instanceof InterfaceC11691k11) {
            i |= 32;
        }
        if (abstractC11039g11 instanceof InterfaceC9595Rl1) {
            i |= 64;
        }
        if (abstractC11039g11 instanceof C11785ke1) {
            i |= 128;
        } else if (abstractC11039g11 instanceof TI0) {
            i |= 4194432;
        }
        if (abstractC11039g11 instanceof InterfaceC8938Fh0) {
            i |= 256;
        }
        if (abstractC11039g11 instanceof C11612jb0) {
            i |= 1024;
        }
        if (abstractC11039g11 instanceof InterfaceC9948Ya0) {
            i |= 2048;
        }
        if (abstractC11039g11 instanceof InterfaceC9084Ia0) {
            i |= 4096;
        }
        if (abstractC11039g11 instanceof TF0) {
            i |= 8192;
        }
        if (abstractC11039g11 instanceof C7588l8) {
            i |= 16384;
        }
        if (abstractC11039g11 instanceof InterfaceC0882NC) {
            i |= 32768;
        }
        if (abstractC11039g11 instanceof InterfaceC14232ze2) {
            i |= 262144;
        }
        if (abstractC11039g11 instanceof InterfaceC8262uq) {
            i |= 524288;
        }
        if (abstractC11039g11 instanceof InterfaceC10204av0) {
            i |= 2097152;
        }
        if (abstractC11039g11 instanceof C13538vL0) {
            i |= 8388608;
        }
        a31.m74g(i, cls);
        return i;
    }

    /* renamed from: g */
    public static final int m32397g(AbstractC11039g11 abstractC11039g11) {
        if (!(abstractC11039g11 instanceof AbstractC0766LQ)) {
            return m32396f(abstractC11039g11);
        }
        AbstractC0766LQ abstractC0766LQ = (AbstractC0766LQ) abstractC11039g11;
        int i = abstractC0766LQ.f8681a;
        for (AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
            i |= m32397g(abstractC11039g112);
        }
        return i;
    }

    /* renamed from: h */
    public static final boolean m32398h(int i) {
        return ((i & 128) != 0) | ((i & 4194304) != 0);
    }
}
