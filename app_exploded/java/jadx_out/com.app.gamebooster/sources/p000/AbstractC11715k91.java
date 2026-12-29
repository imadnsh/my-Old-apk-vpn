package p000;

import android.os.Build;
import android.view.ViewParent;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;

/* renamed from: k91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11715k91 extends YT0 implements InterfaceC11440iX0, YI0, InterfaceC9213Kj1 {

    /* renamed from: M */
    public static final BI1 f50636M = new BI1();

    /* renamed from: N */
    public static final MI0 f50637N = new MI0();

    /* renamed from: O */
    public static final float[] f50638O = VW0.m7635a();

    /* renamed from: P */
    public static final C10737e91 f50639P = new C10737e91();

    /* renamed from: Q */
    public static final C10900f91 f50640Q = new C10900f91();

    /* renamed from: A */
    public float f50641A;

    /* renamed from: B */
    public N31 f50642B;

    /* renamed from: C */
    public MI0 f50643C;

    /* renamed from: E */
    public boolean f50645E;

    /* renamed from: F */
    public boolean f50646F;

    /* renamed from: G */
    public C12940ri0 f50647G;

    /* renamed from: H */
    public InterfaceC8202tu f50648H;

    /* renamed from: I */
    public C1931b7 f50649I;

    /* renamed from: K */
    public boolean f50651K;

    /* renamed from: L */
    public InterfaceC8943Fj1 f50652L;

    /* renamed from: o */
    public final LayoutNode f50653o;

    /* renamed from: p */
    public AbstractC11715k91 f50654p;

    /* renamed from: q */
    public AbstractC11715k91 f50655q;

    /* renamed from: r */
    public boolean f50656r;

    /* renamed from: s */
    public boolean f50657s;

    /* renamed from: t */
    public Function1 f50658t;

    /* renamed from: u */
    public InterfaceC2015cR f50659u;

    /* renamed from: v */
    public EnumC10270bJ0 f50660v;

    /* renamed from: x */
    public InterfaceC12420oX0 f50662x;

    /* renamed from: y */
    public A31 f50663y;

    /* renamed from: w */
    public float f50661w = 0.8f;

    /* renamed from: z */
    public long f50664z = 0;

    /* renamed from: D */
    public AS1 f50644D = AbstractC6490eM.f44028d;

    /* renamed from: J */
    public final C11226h91 f50650J = new C11226h91(this, 1);

    public AbstractC11715k91(LayoutNode layoutNode) {
        this.f50653o = layoutNode;
        this.f50659u = layoutNode.f20688z;
        this.f50660v = layoutNode.f20645A;
    }

    /* renamed from: o1 */
    public static AbstractC11715k91 m31850o1(YI0 yi0) {
        AbstractC11715k91 abstractC11715k91;
        C10292bU0 c10292bU0 = yi0 instanceof C10292bU0 ? (C10292bU0) yi0 : null;
        if (c10292bU0 != null && (abstractC11715k91 = c10292bU0.f21812a.f20069o) != null) {
            return abstractC11715k91;
        }
        AbstractC10379bz0.m10863o(yi0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (AbstractC11715k91) yi0;
    }

    @Override // p000.YI0
    /* renamed from: A */
    public final long mo8545A(YI0 yi0, long j) {
        if (yi0 instanceof C10292bU0) {
            C10292bU0 c10292bU0 = (C10292bU0) yi0;
            c10292bU0.f21812a.f20069o.m31867d1();
            return c10292bU0.mo8545A(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        AbstractC11715k91 m31850o1 = m31850o1(yi0);
        m31850o1.m31867d1();
        AbstractC11715k91 m31857Q0 = m31857Q0(m31850o1);
        while (m31850o1 != m31857Q0) {
            InterfaceC8943Fj1 interfaceC8943Fj1 = m31850o1.f50652L;
            if (interfaceC8943Fj1 != null) {
                j = ((C13429ui0) interfaceC8943Fj1).m34984c(j, false);
            }
            j = FB1.m2170t0(j, m31850o1.f50664z);
            m31850o1 = m31850o1.f50655q;
            AbstractC10379bz0.m10862n(m31850o1);
        }
        return m31852K0(m31857Q0, j);
    }

    @Override // p000.YT0
    /* renamed from: A0 */
    public final boolean mo8608A0() {
        return this.f50662x != null;
    }

    @Override // p000.YT0
    /* renamed from: B0 */
    public final LayoutNode mo8609B0() {
        return this.f50653o;
    }

    @Override // p000.YI0
    /* renamed from: C */
    public final C11403iE1 mo8546C(YI0 yi0, boolean z) {
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!yi0.mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinates " + yi0 + " is not attached!");
        }
        AbstractC11715k91 m31850o1 = m31850o1(yi0);
        m31850o1.m31867d1();
        AbstractC11715k91 m31857Q0 = m31857Q0(m31850o1);
        N31 n31 = this.f50642B;
        if (n31 == null) {
            n31 = new N31();
            this.f50642B = n31;
        }
        n31.f9854a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        n31.f9855b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        n31.f9856c = (int) (yi0.mo8555o() >> 32);
        n31.f9857d = (int) (yi0.mo8555o() & 4294967295L);
        while (m31850o1 != m31857Q0) {
            m31850o1.m31874l1(n31, z, false);
            if (n31.m4885b()) {
                return C11403iE1.f47004e;
            }
            m31850o1 = m31850o1.f50655q;
            AbstractC10379bz0.m10862n(m31850o1);
        }
        m31851J0(m31857Q0, n31, z);
        return new C11403iE1(n31.f9854a, n31.f9855b, n31.f9856c, n31.f9857d);
    }

    @Override // p000.YT0
    /* renamed from: C0 */
    public final InterfaceC12420oX0 mo8610C0() {
        InterfaceC12420oX0 interfaceC12420oX0 = this.f50662x;
        if (interfaceC12420oX0 != null) {
            return interfaceC12420oX0;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // p000.YT0
    /* renamed from: D0 */
    public final YT0 mo8611D0() {
        return this.f50655q;
    }

    @Override // p000.YT0
    /* renamed from: E0 */
    public final long mo8612E0() {
        return this.f50664z;
    }

    @Override // p000.YI0
    /* renamed from: F */
    public final long mo8547F(long j) {
        long mo8551W = mo8551W(j);
        AndroidComposeView androidComposeView = (AndroidComposeView) AbstractC13860xJ0.m35710a(this.f50653o);
        androidComposeView.m9522A();
        return VW0.m7636b(mo8551W, androidComposeView.f20731b0);
    }

    @Override // p000.YT0
    /* renamed from: I0 */
    public final void mo8615I0() {
        mo1423q0(this.f50664z, this.f50641A, this.f50658t);
    }

    /* renamed from: J0 */
    public final void m31851J0(AbstractC11715k91 abstractC11715k91, N31 n31, boolean z) {
        if (abstractC11715k91 == this) {
            return;
        }
        AbstractC11715k91 abstractC11715k912 = this.f50655q;
        if (abstractC11715k912 != null) {
            abstractC11715k912.m31851J0(abstractC11715k91, n31, z);
        }
        long j = this.f50664z;
        float f = (int) (j >> 32);
        n31.f9854a -= f;
        n31.f9856c -= f;
        float f2 = (int) (j & 4294967295L);
        n31.f9855b -= f2;
        n31.f9857d -= f2;
        InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
        if (interfaceC8943Fj1 != null) {
            C13429ui0 c13429ui0 = (C13429ui0) interfaceC8943Fj1;
            float[] m34982a = c13429ui0.m34982a();
            if (!c13429ui0.f58615s) {
                if (m34982a == null) {
                    n31.f9854a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    n31.f9855b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    n31.f9856c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    n31.f9857d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else {
                    VW0.m7637c(m34982a, n31);
                }
            }
            if (this.f50657s && z) {
                long j2 = this.f44411c;
                n31.m4884a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    @Override // p000.YI0
    /* renamed from: K */
    public final void mo8548K(float[] fArr) {
        InterfaceC9159Jj1 m35710a = AbstractC13860xJ0.m35710a(this.f50653o);
        AbstractC11715k91 m31850o1 = m31850o1(AbstractC13263th0.m34729v(this));
        m31879r1(m31850o1, fArr);
        if (m35710a instanceof XW0) {
            ((AndroidComposeView) ((XW0) m35710a)).m9538p(fArr);
            return;
        }
        long mo8549O = m31850o1.mo8549O(0L);
        if ((9223372034707292159L & mo8549O) != 9205357640488583168L) {
            VW0.m7640f(fArr, Float.intBitsToFloat((int) (mo8549O >> 32)), Float.intBitsToFloat((int) (mo8549O & 4294967295L)));
        }
    }

    /* renamed from: K0 */
    public final long m31852K0(AbstractC11715k91 abstractC11715k91, long j) {
        if (abstractC11715k91 == this) {
            return j;
        }
        AbstractC11715k91 abstractC11715k912 = this.f50655q;
        return (abstractC11715k912 == null || AbstractC10379bz0.m10859k(abstractC11715k91, abstractC11715k912)) ? m31858R0(j) : m31858R0(abstractC11715k912.m31852K0(abstractC11715k91, j));
    }

    /* renamed from: L0 */
    public final long m31853L0(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - mo29123l0();
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - mo29121i0();
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intBitsToFloat / 2.0f);
        float max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(max2) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
    }

    /* renamed from: M0 */
    public final float m31854M0(long j, long j2) {
        if (mo29123l0() >= Float.intBitsToFloat((int) (j2 >> 32)) && mo29121i0() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long m31853L0 = m31853L0(j2);
        float intBitsToFloat = Float.intBitsToFloat((int) (m31853L0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (m31853L0 & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float max = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, intBitsToFloat3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -intBitsToFloat3 : intBitsToFloat3 - mo29123l0());
        long floatToRawIntBits = (Float.floatToRawIntBits(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Float.intBitsToFloat((int) (j & 4294967295L)) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -r9 : r9 - mo29121i0())) & 4294967295L) | (Float.floatToRawIntBits(max) << 32);
        if (intBitsToFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || intBitsToFloat2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int i = (int) (floatToRawIntBits >> 32);
            if (Float.intBitsToFloat(i) <= intBitsToFloat) {
                int i2 = (int) (floatToRawIntBits & 4294967295L);
                if (Float.intBitsToFloat(i2) <= intBitsToFloat2) {
                    float intBitsToFloat4 = Float.intBitsToFloat(i);
                    float intBitsToFloat5 = Float.intBitsToFloat(i2);
                    return (intBitsToFloat5 * intBitsToFloat5) + (intBitsToFloat4 * intBitsToFloat4);
                }
            }
        }
        return Float.POSITIVE_INFINITY;
    }

    /* renamed from: N0 */
    public final void m31855N0(InterfaceC8202tu interfaceC8202tu, C12940ri0 c12940ri0) {
        InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
        if (interfaceC8943Fj1 == null) {
            long j = this.f50664z;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            interfaceC8202tu.mo28753f(f, f2);
            m31856O0(interfaceC8202tu, c12940ri0);
            interfaceC8202tu.mo28753f(-f, -f2);
            return;
        }
        C13429ui0 c13429ui0 = (C13429ui0) interfaceC8943Fj1;
        C8333vu c8333vu = c13429ui0.f58609m;
        c13429ui0.m34987f();
        c13429ui0.f58616t = c13429ui0.f58597a.f56356a.mo729L() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        C0495HS c0495hs = c8333vu.f59386b;
        c0495hs.m3169S(interfaceC8202tu);
        c0495hs.f5794b = c12940ri0;
        AbstractC0492HP.m3138v(c8333vu, c13429ui0.f58597a);
    }

    @Override // p000.YI0
    /* renamed from: O */
    public final long mo8549O(long j) {
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return ((AndroidComposeView) AbstractC13860xJ0.m35710a(this.f50653o)).m9539q(mo8551W(j));
    }

    /* renamed from: O0 */
    public final void m31856O0(InterfaceC8202tu interfaceC8202tu, C12940ri0 c12940ri0) {
        InterfaceC8202tu interfaceC8202tu2;
        C12940ri0 c12940ri02;
        AbstractC11039g11 m31860V0 = m31860V0(4);
        if (m31860V0 == null) {
            mo1422j1(interfaceC8202tu, c12940ri0);
            return;
        }
        LayoutNode layoutNode = this.f50653o;
        layoutNode.getClass();
        C13697wJ0 sharedDrawScope = AbstractC13860xJ0.m35710a(layoutNode).getSharedDrawScope();
        long m2931c0 = H02.m2931c0(this.f44411c);
        sharedDrawScope.getClass();
        X31 x31 = null;
        while (m31860V0 != null) {
            if (m31860V0 instanceof InterfaceC0499HW) {
                interfaceC8202tu2 = interfaceC8202tu;
                c12940ri02 = c12940ri0;
                sharedDrawScope.m35345c(interfaceC8202tu2, m2931c0, this, (InterfaceC0499HW) m31860V0, c12940ri02);
            } else {
                interfaceC8202tu2 = interfaceC8202tu;
                c12940ri02 = c12940ri0;
                if ((m31860V0.getKindSet$ui() & 4) != 0 && (m31860V0 instanceof AbstractC0766LQ)) {
                    int i = 0;
                    for (AbstractC11039g11 abstractC11039g11 = ((AbstractC0766LQ) m31860V0).f8682b; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getChild$ui()) {
                        if ((abstractC11039g11.getKindSet$ui() & 4) != 0) {
                            i++;
                            if (i == 1) {
                                m31860V0 = abstractC11039g11;
                            } else {
                                if (x31 == null) {
                                    x31 = new X31(new AbstractC11039g11[16]);
                                }
                                if (m31860V0 != null) {
                                    x31.m8107b(m31860V0);
                                    m31860V0 = null;
                                }
                                x31.m8107b(abstractC11039g11);
                            }
                        }
                    }
                    if (i == 1) {
                        interfaceC8202tu = interfaceC8202tu2;
                        c12940ri0 = c12940ri02;
                    }
                }
            }
            m31860V0 = IK1.m3465M(x31);
            interfaceC8202tu = interfaceC8202tu2;
            c12940ri0 = c12940ri02;
        }
    }

    /* renamed from: P0 */
    public abstract void mo1418P0();

    @Override // p000.InterfaceC9213Kj1
    /* renamed from: Q */
    public final boolean mo1875Q() {
        return (this.f50652L == null || this.f50656r || !this.f50653o.m9469J()) ? false : true;
    }

    /* renamed from: Q0 */
    public final AbstractC11715k91 m31857Q0(AbstractC11715k91 abstractC11715k91) {
        LayoutNode layoutNode = abstractC11715k91.f50653o;
        LayoutNode layoutNode2 = this.f50653o;
        if (layoutNode == layoutNode2) {
            AbstractC11039g11 mo1420U0 = abstractC11715k91.mo1420U0();
            AbstractC11039g11 mo1420U02 = mo1420U0();
            if (!mo1420U02.getNode().isAttached()) {
                AbstractC13145sw0.m34491b("visitLocalAncestors called on an unattached node");
            }
            for (AbstractC11039g11 parent$ui = mo1420U02.getNode().getParent$ui(); parent$ui != null; parent$ui = parent$ui.getParent$ui()) {
                if ((parent$ui.getKindSet$ui() & 2) != 0 && parent$ui == mo1420U0) {
                    return abstractC11715k91;
                }
            }
            return this;
        }
        while (layoutNode.f20679q > layoutNode2.f20679q) {
            layoutNode = layoutNode.m9509w();
            AbstractC10379bz0.m10862n(layoutNode);
        }
        LayoutNode layoutNode3 = layoutNode2;
        while (layoutNode3.f20679q > layoutNode.f20679q) {
            layoutNode3 = layoutNode3.m9509w();
            AbstractC10379bz0.m10862n(layoutNode3);
        }
        while (layoutNode != layoutNode3) {
            layoutNode = layoutNode.m9509w();
            layoutNode3 = layoutNode3.m9509w();
            if (layoutNode == null || layoutNode3 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (layoutNode3 != layoutNode2) {
            if (layoutNode != abstractC11715k91.f50653o) {
                return (C8806Cw0) layoutNode.f20651G.f55489d;
            }
            return abstractC11715k91;
        }
        return this;
    }

    /* renamed from: R0 */
    public final long m31858R0(long j) {
        long j2 = this.f50664z;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
        return interfaceC8943Fj1 != null ? ((C13429ui0) interfaceC8943Fj1).m34984c(floatToRawIntBits, true) : floatToRawIntBits;
    }

    /* renamed from: S0 */
    public abstract AbstractC10129aU0 mo1419S0();

    @Override // p000.YI0
    /* renamed from: T */
    public final YI0 mo8550T() {
        boolean mo8553k = mo8553k();
        LayoutNode layoutNode = this.f50653o;
        if (!mo8553k) {
            StringBuilder sb = new StringBuilder("LayoutCoordinate operations are only valid when isAttached is true");
            for (LayoutNode layoutNode2 = layoutNode; layoutNode2 != null; layoutNode2 = layoutNode2.m9509w()) {
                sb.append("\n|");
                sb.append(layoutNode2);
                sb.append(" isAttached=");
                sb.append(layoutNode2.m9469J());
                sb.append(" modifier=");
                sb.append(layoutNode2.f20656L);
                sb.append(" tail=");
                sb.append(mo1420U0());
            }
            AbstractC13145sw0.m34491b(sb.toString());
        }
        m31867d1();
        return layoutNode.getOuterCoordinator$ui().f50655q;
    }

    /* renamed from: T0 */
    public final long m31859T0() {
        return this.f50659u.mo1660m0(this.f50653o.f20646B.mo853d());
    }

    /* renamed from: U0 */
    public abstract AbstractC11039g11 mo1420U0();

    /* renamed from: V0 */
    public final AbstractC11039g11 m31860V0(int i) {
        boolean m32398h = AbstractC12041m91.m32398h(i);
        AbstractC11039g11 mo1420U0 = mo1420U0();
        if (!m32398h && (mo1420U0 = mo1420U0.getParent$ui()) == null) {
            return null;
        }
        for (AbstractC11039g11 m31861W0 = m31861W0(m32398h); m31861W0 != null && (m31861W0.getAggregateChildKindSet$ui() & i) != 0; m31861W0 = m31861W0.getChild$ui()) {
            if ((m31861W0.getKindSet$ui() & i) != 0) {
                return m31861W0;
            }
            if (m31861W0 == mo1420U0) {
                return null;
            }
        }
        return null;
    }

    @Override // p000.YI0
    /* renamed from: W */
    public final long mo8551W(long j) {
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m31867d1();
        for (AbstractC11715k91 abstractC11715k91 = this; abstractC11715k91 != null; abstractC11715k91 = abstractC11715k91.f50655q) {
            LayoutNode layoutNode = abstractC11715k91.f50653o;
            if (abstractC11715k91 == layoutNode.getOuterCoordinator$ui() && !layoutNode.f20665c) {
                long m31894b = AbstractC13860xJ0.m35710a(layoutNode).getRectManager().m31894b(layoutNode);
                if (!C14125yx0.m36232a(m31894b, 9223372034707292159L)) {
                    return FB1.m2170t0(j, m31894b);
                }
            }
            InterfaceC8943Fj1 interfaceC8943Fj1 = abstractC11715k91.f50652L;
            if (interfaceC8943Fj1 != null) {
                j = ((C13429ui0) interfaceC8943Fj1).m34984c(j, false);
            }
            j = FB1.m2170t0(j, abstractC11715k91.f50664z);
        }
        return j;
    }

    /* renamed from: W0 */
    public final AbstractC11039g11 m31861W0(boolean z) {
        AbstractC11039g11 mo1420U0;
        LayoutNode layoutNode = this.f50653o;
        if (layoutNode.getOuterCoordinator$ui() == this) {
            return (AbstractC11039g11) layoutNode.f20651G.f55492g;
        }
        if (!z) {
            AbstractC11715k91 abstractC11715k91 = this.f50655q;
            if (abstractC11715k91 != null) {
                return abstractC11715k91.mo1420U0();
            }
            return null;
        }
        AbstractC11715k91 abstractC11715k912 = this.f50655q;
        if (abstractC11715k912 == null || (mo1420U0 = abstractC11715k912.mo1420U0()) == null) {
            return null;
        }
        return mo1420U0.getChild$ui();
    }

    /* renamed from: X0 */
    public final void m31862X0(AbstractC11039g11 abstractC11039g11, InterfaceC11063g91 interfaceC11063g91, long j, C11802kk0 c11802kk0, int i, boolean z) {
        if (abstractC11039g11 == null) {
            mo1421a1(interfaceC11063g91, j, c11802kk0, i, z);
            return;
        }
        int i2 = c11802kk0.f51095c;
        E31 e31 = c11802kk0.f51093a;
        c11802kk0.m32037b(i2 + 1, e31.f3112b);
        c11802kk0.f51095c++;
        e31.m1768a(abstractC11039g11);
        c11802kk0.f51094b.m35047a(AbstractC12586pY0.m33274b(-1.0f, z, false));
        m31862X0(AbstractC13032sC2.m34181e(abstractC11039g11, interfaceC11063g91.mo29007c()), interfaceC11063g91, j, c11802kk0, i, z);
        c11802kk0.f51095c = i2;
    }

    /* renamed from: Y0 */
    public final void m31863Y0(AbstractC11039g11 abstractC11039g11, InterfaceC11063g91 interfaceC11063g91, long j, C11802kk0 c11802kk0, int i, boolean z, float f) {
        if (abstractC11039g11 == null) {
            mo1421a1(interfaceC11063g91, j, c11802kk0, i, z);
            return;
        }
        int i2 = c11802kk0.f51095c;
        E31 e31 = c11802kk0.f51093a;
        c11802kk0.m32037b(i2 + 1, e31.f3112b);
        c11802kk0.f51095c++;
        e31.m1768a(abstractC11039g11);
        c11802kk0.f51094b.m35047a(AbstractC12586pY0.m33274b(f, z, false));
        m31872i1(AbstractC13032sC2.m34181e(abstractC11039g11, interfaceC11063g91.mo29007c()), interfaceC11063g91, j, c11802kk0, i, z, f, true);
        c11802kk0.f51095c = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c2, code lost:
    
        if (p000.AbstractC6490eM.m29082q(r18.m32036a(), p000.AbstractC12586pY0.m33274b(r2, r7, false)) > 0) goto L38;
     */
    /* renamed from: Z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m31864Z0(p000.InterfaceC11063g91 r15, long r16, p000.C11802kk0 r18, int r19, boolean r20) {
        /*
            r14 = this;
            r3 = r16
            r5 = r18
            r6 = r19
            int r0 = r15.mo29007c()
            g11 r1 = r14.m31860V0(r0)
            boolean r0 = r14.m31882u1(r3)
            r8 = 0
            r9 = 2139095040(0x7f800000, float:Infinity)
            r10 = 2147483647(0x7fffffff, float:NaN)
            r11 = 1
            if (r0 != 0) goto L4b
            if (r6 != r11) goto L4a
            long r11 = r14.m31859T0()
            float r0 = r14.m31854M0(r3, r11)
            int r2 = java.lang.Float.floatToRawIntBits(r0)
            r2 = r2 & r10
            if (r2 >= r9) goto L4a
            int r2 = r5.f51095c
            int r7 = p000.Uv2.m7475H(r5)
            if (r2 != r7) goto L35
            goto L43
        L35:
            long r7 = p000.AbstractC12586pY0.m33274b(r0, r8, r8)
            long r9 = r5.m32036a()
            int r2 = p000.AbstractC6490eM.m29082q(r9, r7)
            if (r2 <= 0) goto L4a
        L43:
            r7 = 0
            r2 = r15
            r8 = r0
            r0 = r14
            r0.m31863Y0(r1, r2, r3, r5, r6, r7, r8)
        L4a:
            return
        L4b:
            if (r1 != 0) goto L51
            r14.mo1421a1(r15, r16, r18, r19, r20)
            return
        L51:
            r0 = 32
            long r2 = r16 >> r0
            int r0 = (int) r2
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r16 & r2
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            r3 = 0
            int r4 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r4 < 0) goto L8f
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 < 0) goto L8f
            int r3 = r14.mo29123l0()
            float r3 = (float) r3
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L8f
            int r0 = r14.mo29121i0()
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8f
            r0 = r14
            r2 = r15
            r3 = r16
            r5 = r18
            r6 = r19
            r7 = r20
            r0.m31862X0(r1, r2, r3, r5, r6, r7)
            return
        L8f:
            r3 = r16
            r5 = r18
            r6 = r19
            if (r6 != r11) goto La0
            long r12 = r14.m31859T0()
            float r2 = r14.m31854M0(r3, r12)
            goto La2
        La0:
            r2 = 2139095040(0x7f800000, float:Infinity)
        La2:
            int r7 = java.lang.Float.floatToRawIntBits(r2)
            r7 = r7 & r10
            if (r7 >= r9) goto Lc9
            int r7 = r5.f51095c
            int r9 = p000.Uv2.m7475H(r5)
            if (r7 != r9) goto Lb4
            r7 = r20
            goto Lc4
        Lb4:
            r7 = r20
            long r9 = p000.AbstractC12586pY0.m33274b(r2, r7, r8)
            long r12 = r5.m32036a()
            int r9 = p000.AbstractC6490eM.m29082q(r12, r9)
            if (r9 <= 0) goto Lcb
        Lc4:
            r9 = r11
        Lc5:
            r0 = r14
            r8 = r2
            r2 = r15
            goto Lcd
        Lc9:
            r7 = r20
        Lcb:
            r9 = r8
            goto Lc5
        Lcd:
            r0.m31872i1(r1, r2, r3, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11715k91.m31864Z0(g91, long, kk0, int, boolean):void");
    }

    /* renamed from: a1 */
    public void mo1421a1(InterfaceC11063g91 interfaceC11063g91, long j, C11802kk0 c11802kk0, int i, boolean z) {
        AbstractC11715k91 abstractC11715k91 = this.f50654p;
        if (abstractC11715k91 != null) {
            abstractC11715k91.m31864Z0(interfaceC11063g91, abstractC11715k91.m31858R0(j), c11802kk0, i, z);
        }
    }

    /* renamed from: b1 */
    public final void m31865b1() {
        InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
        if (interfaceC8943Fj1 != null) {
            interfaceC8943Fj1.invalidate();
            return;
        }
        AbstractC11715k91 abstractC11715k91 = this.f50655q;
        if (abstractC11715k91 != null) {
            abstractC11715k91.m31865b1();
        }
    }

    /* renamed from: c1 */
    public final boolean m31866c1() {
        if (this.f50652L != null && this.f50661w <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return true;
        }
        AbstractC11715k91 abstractC11715k91 = this.f50655q;
        if (abstractC11715k91 != null) {
            return abstractC11715k91.m31866c1();
        }
        return false;
    }

    @Override // p000.InterfaceC2015cR
    /* renamed from: d0 */
    public final float mo498d0() {
        return this.f50653o.f20688z.mo498d0();
    }

    /* renamed from: d1 */
    public final void m31867d1() {
        this.f50653o.f20652H.m36056b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [g11] */
    /* JADX WARN: Type inference failed for: r7v7, types: [g11] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* renamed from: e1 */
    public final void m31868e1() {
        AbstractC11039g11 parent$ui;
        boolean m32398h = AbstractC12041m91.m32398h(128);
        AbstractC11039g11 m31861W0 = m31861W0(m32398h);
        if (m31861W0 == null || (m31861W0.getNode().getAggregateChildKindSet$ui() & 128) == 0) {
            return;
        }
        OW1 m29041J = AbstractC6490eM.m29041J();
        Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
        OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
        try {
            if (m32398h) {
                parent$ui = mo1420U0();
            } else {
                parent$ui = mo1420U0().getParent$ui();
                if (parent$ui == null) {
                }
            }
            for (AbstractC11039g11 m31861W02 = m31861W0(m32398h); m31861W02 != null; m31861W02 = m31861W02.getChild$ui()) {
                if ((m31861W02.getAggregateChildKindSet$ui() & 128) == 0) {
                    break;
                }
                if ((m31861W02.getKindSet$ui() & 128) != 0) {
                    AbstractC0766LQ abstractC0766LQ = m31861W02;
                    ?? r8 = 0;
                    while (abstractC0766LQ != 0) {
                        if (abstractC0766LQ instanceof TI0) {
                            ((TI0) abstractC0766LQ).mo4503f(this.f44411c);
                        } else if ((abstractC0766LQ.getKindSet$ui() & 128) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                            AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                            int i = 0;
                            abstractC0766LQ = abstractC0766LQ;
                            r8 = r8;
                            while (abstractC11039g11 != null) {
                                if ((abstractC11039g11.getKindSet$ui() & 128) != 0) {
                                    i++;
                                    r8 = r8;
                                    if (i == 1) {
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
                            if (i == 1) {
                            }
                        }
                        abstractC0766LQ = IK1.m3465M(r8);
                    }
                }
                if (m31861W02 == parent$ui) {
                    break;
                }
            }
        } finally {
            AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
        }
    }

    @Override // p000.YI0
    /* renamed from: f */
    public final YI0 mo8552f() {
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m31867d1();
        return this.f50655q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [g11] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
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
    /* renamed from: f1 */
    public final void m31869f1() {
        boolean m32398h = AbstractC12041m91.m32398h(4194304);
        AbstractC11039g11 mo1420U0 = mo1420U0();
        if (!m32398h && (mo1420U0 = mo1420U0.getParent$ui()) == null) {
            return;
        }
        for (AbstractC11039g11 m31861W0 = m31861W0(m32398h); m31861W0 != null && (m31861W0.getAggregateChildKindSet$ui() & 4194304) != 0; m31861W0 = m31861W0.getChild$ui()) {
            if ((m31861W0.getKindSet$ui() & 4194304) != 0) {
                AbstractC0766LQ abstractC0766LQ = m31861W0;
                ?? r5 = 0;
                while (abstractC0766LQ != 0) {
                    if (abstractC0766LQ instanceof TI0) {
                        ((TI0) abstractC0766LQ).mo2798N(this);
                    } else if ((abstractC0766LQ.getKindSet$ui() & 4194304) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                        AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                        int i = 0;
                        abstractC0766LQ = abstractC0766LQ;
                        r5 = r5;
                        while (abstractC11039g11 != null) {
                            if ((abstractC11039g11.getKindSet$ui() & 4194304) != 0) {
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
            if (m31861W0 == mo1420U0) {
                return;
            }
        }
    }

    /* renamed from: g1 */
    public final void m31870g1() {
        this.f50656r = true;
        this.f50650J.invoke();
        m31875m1();
        if (C14125yx0.m36232a(this.f50664z, 0L)) {
            return;
        }
        this.f50653o.m9475P();
    }

    @Override // p000.InterfaceC2015cR
    public final float getDensity() {
        return this.f50653o.f20688z.getDensity();
    }

    @Override // p000.InterfaceC9728Ty0
    public final EnumC10270bJ0 getLayoutDirection() {
        return this.f50653o.f20645A;
    }

    /* renamed from: h1 */
    public final void m31871h1() {
        boolean m32398h = AbstractC12041m91.m32398h(1048576);
        AbstractC11039g11 m31861W0 = m31861W0(m32398h);
        if (m31861W0 == null || (m31861W0.getNode().getAggregateChildKindSet$ui() & 1048576) == 0) {
            return;
        }
        AbstractC11039g11 mo1420U0 = mo1420U0();
        if (!m32398h && (mo1420U0 = mo1420U0.getParent$ui()) == null) {
            return;
        }
        for (AbstractC11039g11 m31861W02 = m31861W0(m32398h); m31861W02 != null && (m31861W02.getAggregateChildKindSet$ui() & 1048576) != 0; m31861W02 = m31861W02.getChild$ui()) {
            if ((m31861W02.getKindSet$ui() & 1048576) != 0) {
                AbstractC11039g11 abstractC11039g11 = m31861W02;
                X31 x31 = null;
                while (abstractC11039g11 != null) {
                    if ((abstractC11039g11.getKindSet$ui() & 1048576) != 0 && (abstractC11039g11 instanceof AbstractC0766LQ)) {
                        int i = 0;
                        for (AbstractC11039g11 abstractC11039g112 = ((AbstractC0766LQ) abstractC11039g11).f8682b; abstractC11039g112 != null; abstractC11039g112 = abstractC11039g112.getChild$ui()) {
                            if ((abstractC11039g112.getKindSet$ui() & 1048576) != 0) {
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
            if (m31861W02 == mo1420U0) {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* renamed from: i1 */
    public final void m31872i1(AbstractC11039g11 abstractC11039g11, InterfaceC11063g91 interfaceC11063g91, long j, C11802kk0 c11802kk0, int i, boolean z, float f, boolean z2) {
        AbstractC11039g11 m3465M;
        int i2;
        if (abstractC11039g11 == null) {
            mo1421a1(interfaceC11063g91, j, c11802kk0, i, z);
            return;
        }
        int i3 = i;
        if (i3 == 3 || i3 == 4) {
            AbstractC0766LQ abstractC0766LQ = abstractC11039g11;
            X31 x31 = null;
            while (true) {
                if (abstractC0766LQ == 0) {
                    break;
                }
                if (abstractC0766LQ instanceof InterfaceC9927Xp1) {
                    long mo5109O = ((InterfaceC9927Xp1) abstractC0766LQ).mo5109O();
                    int i4 = (int) (j >> 32);
                    float intBitsToFloat = Float.intBitsToFloat(i4);
                    LayoutNode layoutNode = this.f50653o;
                    EnumC10270bJ0 enumC10270bJ0 = layoutNode.f20645A;
                    int i5 = Dc2.f2790b;
                    long j2 = Long.MIN_VALUE & mo5109O;
                    if (intBitsToFloat >= (-((j2 == 0 || enumC10270bJ0 == EnumC10270bJ0.f21742a) ? C13252td1.m34668c(0, mo5109O) : C13252td1.m34668c(2, mo5109O)))) {
                        if (Float.intBitsToFloat(i4) < mo29123l0() + ((j2 == 0 || layoutNode.f20645A == EnumC10270bJ0.f21742a) ? C13252td1.m34668c(2, mo5109O) : C13252td1.m34668c(0, mo5109O))) {
                            int i6 = (int) (j & 4294967295L);
                            if (Float.intBitsToFloat(i6) >= (-C13252td1.m34668c(1, mo5109O))) {
                                if (Float.intBitsToFloat(i6) < C13252td1.m34668c(3, mo5109O) + mo29121i0()) {
                                    C11389i91 c11389i91 = new C11389i91(this, abstractC11039g11, interfaceC11063g91, j, c11802kk0, i3, z, f, z2);
                                    C13493v31 c13493v31 = c11802kk0.f51094b;
                                    E31 e31 = c11802kk0.f51093a;
                                    if (c11802kk0.f51095c == Uv2.m7475H(c11802kk0)) {
                                        int i7 = c11802kk0.f51095c;
                                        c11802kk0.m32037b(i7 + 1, e31.f3112b);
                                        c11802kk0.f51095c++;
                                        e31.m1768a(abstractC11039g11);
                                        c13493v31.m35047a(AbstractC12586pY0.m33274b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z, true));
                                        c11389i91.invoke();
                                        c11802kk0.f51095c = i7;
                                        return;
                                    }
                                    long m32036a = c11802kk0.m32036a();
                                    int i8 = c11802kk0.f51095c;
                                    if (!AbstractC6490eM.m29053W(m32036a)) {
                                        if (AbstractC6490eM.m29042K(m32036a) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                            int i9 = c11802kk0.f51095c;
                                            c11802kk0.m32037b(i9 + 1, e31.f3112b);
                                            c11802kk0.f51095c++;
                                            e31.m1768a(abstractC11039g11);
                                            c13493v31.m35047a(AbstractC12586pY0.m33274b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z, true));
                                            c11389i91.invoke();
                                            c11802kk0.f51095c = i9;
                                            return;
                                        }
                                        return;
                                    }
                                    int m7475H = Uv2.m7475H(c11802kk0);
                                    c11802kk0.f51095c = m7475H;
                                    c11802kk0.m32037b(m7475H + 1, e31.f3112b);
                                    c11802kk0.f51095c++;
                                    e31.m1768a(abstractC11039g11);
                                    c13493v31.m35047a(AbstractC12586pY0.m33274b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z, true));
                                    c11389i91.invoke();
                                    c11802kk0.f51095c = m7475H;
                                    if (AbstractC6490eM.m29042K(c11802kk0.m32036a()) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                        c11802kk0.m32037b(i8 + 1, c11802kk0.f51095c + 1);
                                    }
                                    c11802kk0.f51095c = i8;
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    if ((abstractC0766LQ.getKindSet$ui() & 16) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                        AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                        int i10 = 0;
                        m3465M = abstractC0766LQ;
                        x31 = x31;
                        while (abstractC11039g112 != null) {
                            if ((abstractC11039g112.getKindSet$ui() & 16) != 0) {
                                i10++;
                                x31 = x31;
                                if (i10 == 1) {
                                    m3465M = abstractC11039g112;
                                } else {
                                    if (x31 == null) {
                                        x31 = new X31(new AbstractC11039g11[16]);
                                    }
                                    if (m3465M != null) {
                                        x31.m8107b(m3465M);
                                        m3465M = null;
                                    }
                                    x31.m8107b(abstractC11039g112);
                                }
                            }
                            abstractC11039g112 = abstractC11039g112.getChild$ui();
                            m3465M = m3465M;
                            x31 = x31;
                        }
                        if (i10 == 1) {
                            i3 = i;
                            abstractC0766LQ = m3465M;
                            x31 = x31;
                        }
                    }
                    m3465M = IK1.m3465M(x31);
                    i3 = i;
                    abstractC0766LQ = m3465M;
                    x31 = x31;
                }
            }
        }
        if (z2) {
            m31863Y0(abstractC11039g11, interfaceC11063g91, j, c11802kk0, i, z, f);
            return;
        }
        if (!interfaceC11063g91.mo29006a(abstractC11039g11)) {
            m31872i1(AbstractC13032sC2.m34181e(abstractC11039g11, interfaceC11063g91.mo29007c()), interfaceC11063g91, j, c11802kk0, i, z, f, false);
            return;
        }
        C11552j91 c11552j91 = new C11552j91(this, abstractC11039g11, interfaceC11063g91, j, c11802kk0, i, z, f);
        C13493v31 c13493v312 = c11802kk0.f51094b;
        E31 e312 = c11802kk0.f51093a;
        if (c11802kk0.f51095c != Uv2.m7475H(c11802kk0)) {
            long m32036a2 = c11802kk0.m32036a();
            int i11 = c11802kk0.f51095c;
            int m7475H2 = Uv2.m7475H(c11802kk0);
            c11802kk0.f51095c = m7475H2;
            c11802kk0.m32037b(m7475H2 + 1, e312.f3112b);
            c11802kk0.f51095c++;
            e312.m1768a(abstractC11039g11);
            c13493v312.m35047a(AbstractC12586pY0.m33274b(f, z, false));
            c11552j91.invoke();
            c11802kk0.f51095c = m7475H2;
            long m32036a3 = c11802kk0.m32036a();
            if (c11802kk0.f51095c + 1 >= Uv2.m7475H(c11802kk0) || AbstractC6490eM.m29082q(m32036a2, m32036a3) <= 0) {
                c11802kk0.m32037b(c11802kk0.f51095c + 1, e312.f3112b);
            } else {
                c11802kk0.m32037b(i11 + 1, AbstractC6490eM.m29053W(m32036a3) ? c11802kk0.f51095c + 2 : c11802kk0.f51095c + 1);
            }
            c11802kk0.f51095c = i11;
            return;
        }
        int i12 = c11802kk0.f51095c;
        int i13 = i12 + 1;
        c11802kk0.m32037b(i13, e312.f3112b);
        c11802kk0.f51095c++;
        e312.m1768a(abstractC11039g11);
        c13493v312.m35047a(AbstractC12586pY0.m33274b(f, z, false));
        c11552j91.invoke();
        c11802kk0.f51095c = i12;
        if (i13 == Uv2.m7475H(c11802kk0) || AbstractC6490eM.m29053W(c11802kk0.m32036a())) {
            int i14 = c11802kk0.f51095c;
            int i15 = i14 + 1;
            e312.m1778k(i15);
            if (i15 < 0 || i15 >= (i2 = c13493v312.f58827b)) {
                FB1.m2133G0("Index must be between 0 and size");
                throw null;
            }
            long[] jArr = c13493v312.f58826a;
            long j3 = jArr[i15];
            if (i15 != i2 - 1) {
                AbstractC7626li.m32290i0(jArr, jArr, i15, i14 + 2, i2);
            }
            c13493v312.f58827b--;
        }
    }

    /* renamed from: j1 */
    public abstract void mo1422j1(InterfaceC8202tu interfaceC8202tu, C12940ri0 c12940ri0);

    @Override // p000.YI0
    /* renamed from: k */
    public final boolean mo8553k() {
        return mo1420U0().isAttached();
    }

    /* renamed from: k1 */
    public final void m31873k1(long j, float f, Function1 function1) {
        m31880s1(function1, false);
        boolean m36232a = C14125yx0.m36232a(this.f50664z, j);
        LayoutNode layoutNode = this.f50653o;
        if (!m36232a) {
            ((AndroidComposeView) AbstractC13860xJ0.m35710a(layoutNode)).m9532K(-4.0f);
            this.f50664z = j;
            layoutNode.f20652H.f61021p.m32489w0();
            InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
            if (interfaceC8943Fj1 != null) {
                ((C13429ui0) interfaceC8943Fj1).m34985d(j);
            } else {
                AbstractC11715k91 abstractC11715k91 = this.f50655q;
                if (abstractC11715k91 != null) {
                    abstractC11715k91.m31865b1();
                }
            }
            layoutNode.m9475P();
            YT0.m8607G0(this);
            InterfaceC9159Jj1 interfaceC9159Jj1 = layoutNode.f20677o;
            if (interfaceC9159Jj1 != null) {
                ((AndroidComposeView) interfaceC9159Jj1).m9545w(layoutNode);
            }
        }
        this.f50641A = f;
        if (this == layoutNode.getOuterCoordinator$ui()) {
            AbstractC13860xJ0.m35710a(layoutNode).getRectManager().m31897e(layoutNode, false);
        }
        if (this.f18587k) {
            return;
        }
        m8619w0(mo8610C0());
    }

    /* renamed from: l1 */
    public final void m31874l1(N31 n31, boolean z, boolean z2) {
        InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
        if (interfaceC8943Fj1 != null) {
            if (this.f50657s) {
                if (z2) {
                    long m31859T0 = m31859T0();
                    float intBitsToFloat = Float.intBitsToFloat((int) (m31859T0 >> 32)) / 2.0f;
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (m31859T0 & 4294967295L)) / 2.0f;
                    long j = this.f44411c;
                    n31.m4884a(-intBitsToFloat, -intBitsToFloat2, ((int) (j >> 32)) + intBitsToFloat, ((int) (j & 4294967295L)) + intBitsToFloat2);
                } else if (z) {
                    long j2 = this.f44411c;
                    n31.m4884a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (n31.m4885b()) {
                    return;
                }
            }
            C13429ui0 c13429ui0 = (C13429ui0) interfaceC8943Fj1;
            float[] m34983b = c13429ui0.m34983b();
            if (!c13429ui0.f58615s) {
                if (m34983b == null) {
                    n31.f9854a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    n31.f9855b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    n31.f9856c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    n31.f9857d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else {
                    VW0.m7637c(m34983b, n31);
                }
            }
        }
        long j3 = this.f50664z;
        float f = (int) (j3 >> 32);
        n31.f9854a += f;
        n31.f9856c += f;
        float f2 = (int) (j3 & 4294967295L);
        n31.f9855b += f2;
        n31.f9857d += f2;
    }

    @Override // p000.YI0
    /* renamed from: m */
    public final void mo8554m(YI0 yi0, float[] fArr) {
        AbstractC11715k91 m31850o1 = m31850o1(yi0);
        m31850o1.m31867d1();
        AbstractC11715k91 m31857Q0 = m31857Q0(m31850o1);
        VW0.m7638d(fArr);
        m31850o1.m31879r1(m31857Q0, fArr);
        m31878q1(m31857Q0, fArr);
    }

    /* renamed from: m1 */
    public final void m31875m1() {
        if (this.f50652L != null) {
            m31880s1(null, false);
            this.f50653o.m9481X(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [g11] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [g11] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [X31] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [X31] */
    /* renamed from: n1 */
    public final void m31876n1(InterfaceC12420oX0 interfaceC12420oX0) {
        AbstractC11715k91 abstractC11715k91;
        InterfaceC12420oX0 interfaceC12420oX02 = this.f50662x;
        if (interfaceC12420oX0 != interfaceC12420oX02) {
            this.f50662x = interfaceC12420oX0;
            LayoutNode layoutNode = this.f50653o;
            int i = 0;
            if (interfaceC12420oX02 == null || interfaceC12420oX0.getWidth() != interfaceC12420oX02.getWidth() || interfaceC12420oX0.getHeight() != interfaceC12420oX02.getHeight()) {
                int width = interfaceC12420oX0.getWidth();
                int height = interfaceC12420oX0.getHeight();
                InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
                if (interfaceC8943Fj1 != null) {
                    ((C13429ui0) interfaceC8943Fj1).m34986e((width << 32) | (height & 4294967295L));
                } else if (layoutNode.m9470K() && (abstractC11715k91 = this.f50655q) != null) {
                    abstractC11715k91.m31865b1();
                }
                m29200r0((height & 4294967295L) | (width << 32));
                if (this.f50658t != null) {
                    m31881t1(false);
                }
                boolean m32398h = AbstractC12041m91.m32398h(4);
                AbstractC11039g11 mo1420U0 = mo1420U0();
                if (m32398h || (mo1420U0 = mo1420U0.getParent$ui()) != null) {
                    for (AbstractC11039g11 m31861W0 = m31861W0(m32398h); m31861W0 != null && (m31861W0.getAggregateChildKindSet$ui() & 4) != 0; m31861W0 = m31861W0.getChild$ui()) {
                        if ((m31861W0.getKindSet$ui() & 4) != 0) {
                            AbstractC0766LQ abstractC0766LQ = m31861W0;
                            ?? r9 = 0;
                            while (abstractC0766LQ != 0) {
                                if (abstractC0766LQ instanceof InterfaceC0499HW) {
                                    ((InterfaceC0499HW) abstractC0766LQ).onMeasureResultChanged();
                                } else if ((abstractC0766LQ.getKindSet$ui() & 4) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                    AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                    int i2 = 0;
                                    abstractC0766LQ = abstractC0766LQ;
                                    r9 = r9;
                                    while (abstractC11039g11 != null) {
                                        if ((abstractC11039g11.getKindSet$ui() & 4) != 0) {
                                            i2++;
                                            r9 = r9;
                                            if (i2 == 1) {
                                                abstractC0766LQ = abstractC11039g11;
                                            } else {
                                                if (r9 == 0) {
                                                    r9 = new X31(new AbstractC11039g11[16]);
                                                }
                                                if (abstractC0766LQ != 0) {
                                                    r9.m8107b(abstractC0766LQ);
                                                    abstractC0766LQ = 0;
                                                }
                                                r9.m8107b(abstractC11039g11);
                                            }
                                        }
                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                        abstractC0766LQ = abstractC0766LQ;
                                        r9 = r9;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC0766LQ = IK1.m3465M(r9);
                            }
                        }
                        if (m31861W0 == mo1420U0) {
                            break;
                        }
                    }
                }
                InterfaceC9159Jj1 interfaceC9159Jj1 = layoutNode.f20677o;
                if (interfaceC9159Jj1 != null) {
                    ((AndroidComposeView) interfaceC9159Jj1).m9545w(layoutNode);
                }
            }
            A31 a31 = this.f50663y;
            if ((a31 == null || a31.f41e == 0) && interfaceC12420oX0.mo510a().isEmpty()) {
                return;
            }
            A31 a312 = this.f50663y;
            Map mo510a = interfaceC12420oX0.mo510a();
            if (a312 != null && a312.f41e == mo510a.size()) {
                Object[] objArr = a312.f38b;
                int[] iArr = a312.f39c;
                long[] jArr = a312.f37a;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) mo510a.get((C9916Xk0) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            layoutNode.f20652H.f61021p.f52534w.m35115f();
            A31 a313 = this.f50663y;
            if (a313 == null) {
                A31 a314 = AbstractC9631Sc1.f14005a;
                a313 = new A31();
                this.f50663y = a313;
            }
            a313.m68a();
            for (Map.Entry entry : interfaceC12420oX0.mo510a().entrySet()) {
                a313.m74g(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // p000.YI0
    /* renamed from: o */
    public final long mo8555o() {
        return this.f44411c;
    }

    /* renamed from: p1 */
    public final C11403iE1 m31877p1() {
        if (mo8553k()) {
            YI0 m34729v = AbstractC13263th0.m34729v(this);
            N31 n31 = this.f50642B;
            if (n31 == null) {
                n31 = new N31();
                this.f50642B = n31;
            }
            long m31853L0 = m31853L0(m31859T0());
            int i = (int) (m31853L0 >> 32);
            n31.f9854a = -Float.intBitsToFloat(i);
            int i2 = (int) (m31853L0 & 4294967295L);
            n31.f9855b = -Float.intBitsToFloat(i2);
            n31.f9856c = Float.intBitsToFloat(i) + mo29123l0();
            n31.f9857d = Float.intBitsToFloat(i2) + mo29121i0();
            AbstractC11715k91 abstractC11715k91 = this;
            while (abstractC11715k91 != m34729v) {
                abstractC11715k91.m31874l1(n31, false, true);
                if (!n31.m4885b()) {
                    abstractC11715k91 = abstractC11715k91.f50655q;
                    AbstractC10379bz0.m10862n(abstractC11715k91);
                }
            }
            return new C11403iE1(n31.f9854a, n31.f9855b, n31.f9856c, n31.f9857d);
        }
        return C11403iE1.f47004e;
    }

    @Override // p000.YI0
    /* renamed from: q */
    public final long mo8556q(long j) {
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        YI0 m34729v = AbstractC13263th0.m34729v(this);
        AndroidComposeView androidComposeView = (AndroidComposeView) AbstractC13860xJ0.m35710a(this.f50653o);
        androidComposeView.m9522A();
        return mo8545A(m34729v, C13089sd1.m34281f(VW0.m7636b(j, androidComposeView.f20733c0), m34729v.mo8551W(0L)));
    }

    /* renamed from: q1 */
    public final void m31878q1(AbstractC11715k91 abstractC11715k91, float[] fArr) {
        float[] m34982a;
        if (AbstractC10379bz0.m10859k(abstractC11715k91, this)) {
            return;
        }
        AbstractC11715k91 abstractC11715k912 = this.f50655q;
        AbstractC10379bz0.m10862n(abstractC11715k912);
        abstractC11715k912.m31878q1(abstractC11715k91, fArr);
        if (!C14125yx0.m36232a(this.f50664z, 0L)) {
            float[] fArr2 = f50638O;
            VW0.m7638d(fArr2);
            long j = this.f50664z;
            VW0.m7640f(fArr2, -((int) (j >> 32)), -((int) (j & 4294967295L)));
            VW0.m7639e(fArr, fArr2);
        }
        InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
        if (interfaceC8943Fj1 == null || (m34982a = ((C13429ui0) interfaceC8943Fj1).m34982a()) == null) {
            return;
        }
        VW0.m7639e(fArr, m34982a);
    }

    /* renamed from: r1 */
    public final void m31879r1(AbstractC11715k91 abstractC11715k91, float[] fArr) {
        AbstractC11715k91 abstractC11715k912 = this;
        while (!abstractC11715k912.equals(abstractC11715k91)) {
            InterfaceC8943Fj1 interfaceC8943Fj1 = abstractC11715k912.f50652L;
            if (interfaceC8943Fj1 != null) {
                VW0.m7639e(fArr, ((C13429ui0) interfaceC8943Fj1).m34983b());
            }
            if (!C14125yx0.m36232a(abstractC11715k912.f50664z, 0L)) {
                float[] fArr2 = f50638O;
                VW0.m7638d(fArr2);
                VW0.m7640f(fArr2, (int) (r1 >> 32), (int) (r1 & 4294967295L));
                VW0.m7639e(fArr, fArr2);
            }
            abstractC11715k912 = abstractC11715k912.f50655q;
            AbstractC10379bz0.m10862n(abstractC11715k912);
        }
    }

    /* renamed from: s1 */
    public final void m31880s1(Function1 function1, boolean z) {
        InterfaceC9159Jj1 interfaceC9159Jj1;
        X31 x31;
        Reference poll;
        C1931b7 c1931b7;
        X31 x312;
        Reference poll2;
        Object obj;
        LayoutNode layoutNode = this.f50653o;
        boolean z2 = (!z && this.f50658t == function1 && AbstractC10379bz0.m10859k(this.f50659u, layoutNode.f20688z) && this.f50660v == layoutNode.f20645A) ? false : true;
        this.f50659u = layoutNode.f20688z;
        this.f50660v = layoutNode.f20645A;
        boolean m9469J = layoutNode.m9469J();
        C11226h91 c11226h91 = this.f50650J;
        if (!m9469J || function1 == null) {
            this.f50658t = null;
            InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
            if (interfaceC8943Fj1 != null) {
                C13429ui0 c13429ui0 = (C13429ui0) interfaceC8943Fj1;
                AndroidComposeView androidComposeView = c13429ui0.f58599c;
                if (!AbstractC11621je0.m31641B(c13429ui0.m34983b())) {
                    layoutNode.m9475P();
                }
                c13429ui0.f58600d = null;
                c13429ui0.f58601e = null;
                c13429ui0.f58603g = true;
                if (c13429ui0.f58606j) {
                    c13429ui0.f58606j = false;
                    androidComposeView.m9543u(c13429ui0, false);
                }
                InterfaceC12777qi0 interfaceC12777qi0 = c13429ui0.f58598b;
                if (interfaceC12777qi0 != null) {
                    interfaceC12777qi0.mo2116a(c13429ui0.f58597a);
                    PH1 ph1 = androidComposeView.f20773w0;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) ph1.f11465b;
                        x31 = (X31) ph1.f11464a;
                        poll = referenceQueue.poll();
                        if (poll != null) {
                            x31.m8115k(poll);
                        }
                    } while (poll != null);
                    x31.m8107b(new WeakReference(c13429ui0, (ReferenceQueue) ph1.f11465b));
                    androidComposeView.f20701D.m1777j(c13429ui0);
                }
                layoutNode.f20655K = true;
                c11226h91.invoke();
                if (mo8553k() && layoutNode.m9470K() && (interfaceC9159Jj1 = layoutNode.f20677o) != null) {
                    ((AndroidComposeView) interfaceC9159Jj1).m9545w(layoutNode);
                }
            }
            this.f50652L = null;
            this.f50651K = false;
            return;
        }
        this.f50658t = function1;
        if (this.f50652L != null) {
            if (z2) {
                m31881t1(true);
                return;
            }
            return;
        }
        InterfaceC9159Jj1 m35710a = AbstractC13860xJ0.m35710a(layoutNode);
        C1931b7 c1931b72 = this.f50649I;
        if (c1931b72 == null) {
            C1931b7 c1931b73 = new C1931b7(9, this, new C11226h91(this, 0));
            this.f50649I = c1931b73;
            c1931b7 = c1931b73;
        } else {
            c1931b7 = c1931b72;
        }
        AndroidComposeView androidComposeView2 = (AndroidComposeView) m35710a;
        PH1 ph12 = androidComposeView2.f20773w0;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) ph12.f11465b;
            x312 = (X31) ph12.f11464a;
            poll2 = referenceQueue2.poll();
            if (poll2 != null) {
                x312.m8115k(poll2);
            }
        } while (poll2 != null);
        while (true) {
            int i = x312.f17380c;
            if (i == 0) {
                obj = null;
                break;
            } else {
                obj = ((Reference) x312.m8116l(i - 1)).get();
                if (obj != null) {
                    break;
                }
            }
        }
        InterfaceC8943Fj1 interfaceC8943Fj12 = (InterfaceC8943Fj1) obj;
        if (interfaceC8943Fj12 != null) {
            C13429ui0 c13429ui02 = (C13429ui0) interfaceC8943Fj12;
            InterfaceC12777qi0 interfaceC12777qi02 = c13429ui02.f58598b;
            if (interfaceC12777qi02 == null) {
                throw AbstractC0804Lz.m4600q("currently reuse is only supported when we manage the layer lifecycle");
            }
            if (!c13429ui02.f58597a.f56374s) {
                AbstractC13145sw0.m34490a("layer should have been released before reuse");
            }
            c13429ui02.f58597a = interfaceC12777qi02.mo2117b();
            c13429ui02.f58603g = false;
            c13429ui02.f58600d = c1931b7;
            c13429ui02.f58601e = c11226h91;
            c13429ui02.f58613q = false;
            c13429ui02.f58614r = false;
            c13429ui02.f58615s = true;
            VW0.m7638d(c13429ui02.f58604h);
            float[] fArr = c13429ui02.f58605i;
            if (fArr != null) {
                VW0.m7638d(fArr);
            }
            c13429ui02.f58611o = Gd2.f5153b;
            c13429ui02.f58616t = false;
            long j = Integer.MAX_VALUE;
            c13429ui02.f58602f = (j & 4294967295L) | (j << 32);
            c13429ui02.f58612p = null;
            c13429ui02.f58610n = 0;
        } else {
            interfaceC8943Fj12 = new C13429ui0(androidComposeView2.getGraphicsContext().mo2117b(), androidComposeView2.getGraphicsContext(), androidComposeView2, c1931b7, c11226h91);
        }
        C13429ui0 c13429ui03 = (C13429ui0) interfaceC8943Fj12;
        c13429ui03.m34986e(this.f44411c);
        c13429ui03.m34985d(this.f50664z);
        this.f50652L = interfaceC8943Fj12;
        m31881t1(true);
        layoutNode.f20655K = true;
        c11226h91.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [g11] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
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
    @Override // p000.AbstractC10837eo1, p000.InterfaceC9674Sy0
    /* renamed from: t */
    public final Object mo3081t() {
        LayoutNode layoutNode = this.f50653o;
        if (!layoutNode.f20651G.m33526e(64)) {
            return null;
        }
        mo1420U0();
        Object obj = null;
        for (AbstractC11039g11 abstractC11039g11 = (C13663w52) layoutNode.f20651G.f55491f; abstractC11039g11 != null; abstractC11039g11 = abstractC11039g11.getParent$ui()) {
            if ((abstractC11039g11.getKindSet$ui() & 64) != 0) {
                AbstractC0766LQ abstractC0766LQ = abstractC11039g11;
                ?? r6 = 0;
                while (abstractC0766LQ != 0) {
                    if (abstractC0766LQ instanceof InterfaceC9595Rl1) {
                        obj = ((InterfaceC9595Rl1) abstractC0766LQ).mo3318j(layoutNode.f20688z, obj);
                    } else if ((abstractC0766LQ.getKindSet$ui() & 64) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                        AbstractC11039g11 abstractC11039g112 = abstractC0766LQ.f8682b;
                        int i = 0;
                        abstractC0766LQ = abstractC0766LQ;
                        r6 = r6;
                        while (abstractC11039g112 != null) {
                            if ((abstractC11039g112.getKindSet$ui() & 64) != 0) {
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
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [int] */
    /* renamed from: t1 */
    public final void m31881t1(boolean z) {
        char c;
        AndroidComposeView androidComposeView;
        boolean z2;
        AndroidComposeView androidComposeView2;
        boolean z3;
        InterfaceC9159Jj1 interfaceC9159Jj1;
        InterfaceC13254te0 interfaceC13254te0;
        int i;
        InterfaceC13254te0 interfaceC13254te02;
        InterfaceC8943Fj1 interfaceC8943Fj1 = this.f50652L;
        if (interfaceC8943Fj1 == null) {
            if (this.f50658t == null) {
                return;
            }
            AbstractC13145sw0.m34491b("null layer with a non-null layerBlock");
            return;
        }
        Function1 function1 = this.f50658t;
        if (function1 == null) {
            throw AbstractC0804Lz.m4600q("updateLayerParameters requires a non-null layerBlock");
        }
        BI1 bi1 = f50636M;
        bi1.m496a();
        LayoutNode layoutNode = this.f50653o;
        bi1.f961q = layoutNode.f20688z;
        bi1.f962r = layoutNode.f20645A;
        bi1.f960p = H02.m2931c0(this.f44411c);
        AbstractC13860xJ0.m35710a(layoutNode).getSnapshotObserver().f9584a.m32751c(this, C7952qL.f55454E, new C6539f3(12, function1, this));
        MI0 mi0 = this.f50643C;
        if (mi0 == null) {
            mi0 = new MI0();
            this.f50643C = mi0;
        }
        MI0 mi02 = f50637N;
        mi02.getClass();
        mi02.f9270a = mi0.f9270a;
        mi02.f9271b = mi0.f9271b;
        mi02.f9272c = mi0.f9272c;
        mi02.f9273d = mi0.f9273d;
        mi02.f9274e = mi0.f9274e;
        mi02.f9275f = mi0.f9275f;
        mi02.f9276g = mi0.f9276g;
        float f = bi1.f946b;
        mi0.f9270a = f;
        mi0.f9271b = bi1.f947c;
        mi0.f9272c = bi1.f949e;
        mi0.f9273d = bi1.f953i;
        mi0.f9274e = bi1.f954j;
        mi0.f9275f = bi1.f955k;
        long j = bi1.f956l;
        mi0.f9276g = j;
        C13429ui0 c13429ui0 = (C13429ui0) interfaceC8943Fj1;
        AndroidComposeView androidComposeView3 = c13429ui0.f58599c;
        int i2 = bi1.f945a | c13429ui0.f58610n;
        c13429ui0.f58608l = bi1.f962r;
        c13429ui0.f58607k = bi1.f961q;
        int i3 = i2 & 4096;
        if (i3 != 0) {
            c13429ui0.f58611o = j;
        }
        if ((i2 & 1) != 0) {
            InterfaceC13266ti0 interfaceC13266ti0 = c13429ui0.f58597a.f56356a;
            if (interfaceC13266ti0.mo756y() != f) {
                interfaceC13266ti0.mo747p(f);
            }
        }
        if ((i2 & 2) != 0) {
            C12940ri0 c12940ri0 = c13429ui0.f58597a;
            float f2 = bi1.f947c;
            InterfaceC13266ti0 interfaceC13266ti02 = c12940ri0.f56356a;
            if (interfaceC13266ti02.mo730M() != f2) {
                interfaceC13266ti02.mo721D(f2);
            }
        }
        if ((i2 & 4) != 0) {
            C12940ri0 c12940ri02 = c13429ui0.f58597a;
            float f3 = bi1.f948d;
            InterfaceC13266ti0 interfaceC13266ti03 = c12940ri02.f56356a;
            if (interfaceC13266ti03.mo733a() != f3) {
                interfaceC13266ti03.mo723F(f3);
            }
        }
        if ((i2 & 8) != 0) {
            InterfaceC13266ti0 interfaceC13266ti04 = c13429ui0.f58597a.f56356a;
            if (interfaceC13266ti04.mo725H() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                interfaceC13266ti04.mo726I();
            }
        }
        if ((i2 & 16) != 0) {
            C12940ri0 c12940ri03 = c13429ui0.f58597a;
            float f4 = bi1.f949e;
            InterfaceC13266ti0 interfaceC13266ti05 = c12940ri03.f56356a;
            if (interfaceC13266ti05.mo724G() != f4) {
                interfaceC13266ti05.mo734b(f4);
            }
        }
        if ((i2 & 32) != 0) {
            C12940ri0 c12940ri04 = c13429ui0.f58597a;
            float f5 = bi1.f950f;
            InterfaceC13266ti0 interfaceC13266ti06 = c12940ri04.f56356a;
            if (interfaceC13266ti06.mo729L() != f5) {
                interfaceC13266ti06.mo757z(f5);
                c12940ri04.f56362g = true;
                c12940ri04.m33936a();
            }
            if (bi1.f950f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && !c13429ui0.f58616t && (interfaceC13254te02 = c13429ui0.f58601e) != null) {
                interfaceC13254te02.invoke();
            }
        }
        if ((i2 & 64) != 0) {
            C12940ri0 c12940ri05 = c13429ui0.f58597a;
            long j2 = bi1.f951g;
            InterfaceC13266ti0 interfaceC13266ti07 = c12940ri05.f56356a;
            if (!C8604zz.m36409c(j2, interfaceC13266ti07.mo742k())) {
                interfaceC13266ti07.mo745n(j2);
            }
        }
        if ((i2 & 128) != 0) {
            C12940ri0 c12940ri06 = c13429ui0.f58597a;
            long j3 = bi1.f952h;
            InterfaceC13266ti0 interfaceC13266ti08 = c12940ri06.f56356a;
            if (!C8604zz.m36409c(j3, interfaceC13266ti08.mo744m())) {
                interfaceC13266ti08.mo751t(j3);
            }
        }
        if ((i2 & 1024) != 0) {
            C12940ri0 c12940ri07 = c13429ui0.f58597a;
            float f6 = bi1.f954j;
            InterfaceC13266ti0 interfaceC13266ti09 = c12940ri07.f56356a;
            if (interfaceC13266ti09.mo741j() != f6) {
                interfaceC13266ti09.mo718A(f6);
            }
        }
        if ((i2 & 256) != 0) {
            C12940ri0 c12940ri08 = c13429ui0.f58597a;
            float f7 = bi1.f953i;
            InterfaceC13266ti0 interfaceC13266ti010 = c12940ri08.f56356a;
            if (interfaceC13266ti010.mo727J() != f7) {
                interfaceC13266ti010.mo754w(f7);
            }
        }
        if ((i2 & 512) != 0) {
            InterfaceC13266ti0 interfaceC13266ti011 = c13429ui0.f58597a.f56356a;
            if (interfaceC13266ti011.mo740h() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                interfaceC13266ti011.mo743l();
            }
        }
        if ((i2 & 2048) != 0) {
            C12940ri0 c12940ri09 = c13429ui0.f58597a;
            float f8 = bi1.f955k;
            InterfaceC13266ti0 interfaceC13266ti012 = c12940ri09.f56356a;
            if (interfaceC13266ti012.mo748q() != f8) {
                interfaceC13266ti012.mo753v(f8);
            }
        }
        if (i3 != 0) {
            c = ' ';
            if (Gd2.m2741a(c13429ui0.f58611o, Gd2.f5153b)) {
                C12940ri0 c12940ri010 = c13429ui0.f58597a;
                if (!C13089sd1.m34277b(c12940ri010.f56377v, 9205357640488583168L)) {
                    c12940ri010.f56377v = 9205357640488583168L;
                    c12940ri010.f56356a.mo722E(9205357640488583168L);
                }
            } else {
                C12940ri0 c12940ri011 = c13429ui0.f58597a;
                long floatToRawIntBits = (Float.floatToRawIntBits(Gd2.m2742b(c13429ui0.f58611o) * ((int) (c13429ui0.f58602f >> 32))) << 32) | (Float.floatToRawIntBits(Gd2.m2743c(c13429ui0.f58611o) * ((int) (c13429ui0.f58602f & 4294967295L))) & 4294967295L);
                if (!C13089sd1.m34277b(c12940ri011.f56377v, floatToRawIntBits)) {
                    c12940ri011.f56377v = floatToRawIntBits;
                    c12940ri011.f56356a.mo722E(floatToRawIntBits);
                }
            }
        } else {
            c = ' ';
        }
        if ((i2 & 16384) != 0) {
            C12940ri0 c12940ri012 = c13429ui0.f58597a;
            boolean z4 = bi1.f958n;
            if (c12940ri012.f56378w != z4) {
                c12940ri012.f56378w = z4;
                c12940ri012.f56362g = true;
                c12940ri012.m33936a();
            }
        }
        if ((131072 & i2) != 0) {
            InterfaceC13266ti0 interfaceC13266ti013 = c13429ui0.f58597a.f56356a;
        }
        if ((262144 & i2) != 0) {
            InterfaceC13266ti0 interfaceC13266ti014 = c13429ui0.f58597a.f56356a;
            if (!AbstractC10379bz0.m10859k(interfaceC13266ti014.mo738f(), null)) {
                interfaceC13266ti014.mo746o();
            }
        }
        if ((524288 & i2) != 0) {
            C12940ri0 c12940ri013 = c13429ui0.f58597a;
            int i4 = bi1.f963s;
            InterfaceC13266ti0 interfaceC13266ti015 = c12940ri013.f56356a;
            if (interfaceC13266ti015.mo755x() != i4) {
                interfaceC13266ti015.mo735c(i4);
            }
        }
        if ((32768 & i2) != 0) {
            C12940ri0 c12940ri014 = c13429ui0.f58597a;
            int i5 = bi1.f959o;
            if (i5 == 0) {
                i = 0;
            } else if (i5 == 1) {
                i = 1;
            } else {
                i = 2;
                if (i5 != 2) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            InterfaceC13266ti0 interfaceC13266ti016 = c12940ri014.f56356a;
            if (interfaceC13266ti016.mo737e() != i) {
                interfaceC13266ti016.mo728K(i);
            }
        }
        if ((i2 & 7963) != 0) {
            c13429ui0.f58613q = true;
            c13429ui0.f58614r = true;
        }
        if (AbstractC10379bz0.m10859k(c13429ui0.f58612p, bi1.f964t)) {
            androidComposeView = androidComposeView3;
            z2 = false;
        } else {
            AbstractC13590vh1 abstractC13590vh1 = bi1.f964t;
            c13429ui0.f58612p = abstractC13590vh1;
            if (abstractC13590vh1 == null) {
                androidComposeView = androidComposeView3;
            } else {
                C12940ri0 c12940ri015 = c13429ui0.f58597a;
                if (abstractC13590vh1 instanceof C13264th1) {
                    C11403iE1 c11403iE1 = ((C13264th1) abstractC13590vh1).f57930a;
                    float f9 = c11403iE1.f47005a;
                    float f10 = c11403iE1.f47006b;
                    androidComposeView = androidComposeView3;
                    c12940ri015.m33941f((Float.floatToRawIntBits(f9) << c) | (Float.floatToRawIntBits(f10) & 4294967295L), (Float.floatToRawIntBits(c11403iE1.f47007c - f9) << c) | (Float.floatToRawIntBits(c11403iE1.f47008d - f10) & 4294967295L), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                } else {
                    androidComposeView = androidComposeView3;
                    if (abstractC13590vh1 instanceof C13101sh1) {
                        InterfaceC11809km1 interfaceC11809km1 = ((C13101sh1) abstractC13590vh1).f57148a;
                        c12940ri015.f56366k = null;
                        c12940ri015.f56364i = 9205357640488583168L;
                        c12940ri015.f56363h = 0L;
                        c12940ri015.f56365j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        c12940ri015.f56362g = true;
                        c12940ri015.f56369n = false;
                        c12940ri015.f56367l = interfaceC11809km1;
                        c12940ri015.m33936a();
                    } else {
                        if (!(abstractC13590vh1 instanceof C13427uh1)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        C13427uh1 c13427uh1 = (C13427uh1) abstractC13590vh1;
                        C6768ia c6768ia = c13427uh1.f58593b;
                        if (c6768ia != null) {
                            c12940ri015.f56366k = null;
                            c12940ri015.f56364i = 9205357640488583168L;
                            c12940ri015.f56363h = 0L;
                            c12940ri015.f56365j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                            c12940ri015.f56362g = true;
                            c12940ri015.f56369n = false;
                            c12940ri015.f56367l = c6768ia;
                            c12940ri015.m33936a();
                        } else {
                            c12940ri015.m33941f((Float.floatToRawIntBits(r8.f9277a) << c) | (Float.floatToRawIntBits(r8.f9278b) & 4294967295L), (Float.floatToRawIntBits(r8.m4715b()) << c) | (Float.floatToRawIntBits(r8.m4714a()) & 4294967295L), Float.intBitsToFloat((int) (c13427uh1.f58592a.f9284h >> c)));
                        }
                    }
                }
                if ((abstractC13590vh1 instanceof C13101sh1) && Build.VERSION.SDK_INT < 33 && (interfaceC13254te0 = c13429ui0.f58601e) != null) {
                    interfaceC13254te0.invoke();
                }
            }
            z2 = true;
        }
        c13429ui0.f58610n = bi1.f945a;
        if (i2 != 0 || z2) {
            ViewParent parent = androidComposeView.getParent();
            if (parent != null) {
                androidComposeView2 = androidComposeView;
                parent.onDescendantInvalidated(androidComposeView2, androidComposeView2);
            } else {
                androidComposeView2 = androidComposeView;
            }
            if (androidComposeView2.f20750l) {
                androidComposeView2.m9532K(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        boolean z5 = this.f50657s;
        this.f50657s = bi1.f958n;
        this.f50661w = bi1.f948d;
        boolean z6 = mi02.f9270a == mi0.f9270a && mi02.f9271b == mi0.f9271b && mi02.f9272c == mi0.f9272c && mi02.f9273d == mi0.f9273d && mi02.f9274e == mi0.f9274e && mi02.f9275f == mi0.f9275f && Gd2.m2741a(mi02.f9276g, mi0.f9276g);
        if (z && ((!z6 || z5 != this.f50657s) && (interfaceC9159Jj1 = layoutNode.f20677o) != null)) {
            ((AndroidComposeView) interfaceC9159Jj1).m9545w(layoutNode);
        }
        if (z6) {
            return;
        }
        C14022yJ0 c14022yJ0 = layoutNode.f20652H;
        if (c14022yJ0.f61017l > 0) {
            if (c14022yJ0.f61016k || c14022yJ0.f61015j) {
                z3 = false;
                layoutNode.m9481X(false);
            } else {
                z3 = false;
            }
            c14022yJ0.f61021p.m32489w0();
        } else {
            z3 = false;
        }
        layoutNode.m9475P();
        InterfaceC9159Jj1 m35710a = AbstractC13860xJ0.m35710a(layoutNode);
        C11729kE1 rectManager = m35710a.getRectManager();
        if (this == layoutNode.getOuterCoordinator$ui()) {
            rectManager.m31897e(layoutNode, z3);
        } else {
            rectManager.getClass();
            if (layoutNode.m9470K()) {
                long m31891f = C11729kE1.m31891f(layoutNode);
                if (C14125yx0.m36232a(m31891f, 9223372034707292159L)) {
                    rectManager.m31895c(layoutNode);
                } else {
                    layoutNode.f20668f = m31891f;
                    layoutNode.f20669g = z3;
                    X31 m9461B = layoutNode.m9461B();
                    Object[] objArr = m9461B.f17378a;
                    int i6 = m9461B.f17380c;
                    for (?? r9 = z3; r9 < i6; r9++) {
                        rectManager.m31897e((LayoutNode) objArr[r9], z3);
                    }
                    rectManager.m31896d(layoutNode);
                }
            }
        }
        if (layoutNode.f20661Q > 0) {
            AndroidComposeView androidComposeView4 = (AndroidComposeView) m35710a;
            C10251bA2 c10251bA2 = androidComposeView4.f20725U.f50934e;
            c10251bA2.getClass();
            if (layoutNode.f20661Q > 0) {
                ((X31) c10251bA2.f21691a).m8107b(layoutNode);
                layoutNode.f20660P = true;
            }
            androidComposeView4.m9525D(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: u1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m31882u1(long r26) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11715k91.m31882u1(long):boolean");
    }

    @Override // p000.YI0
    /* renamed from: x */
    public final long mo8557x(YI0 yi0, long j) {
        return mo8545A(yi0, j);
    }

    @Override // p000.YI0
    /* renamed from: y */
    public final long mo8558y(long j) {
        if (!mo8553k()) {
            AbstractC13145sw0.m34491b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return mo8545A(AbstractC13263th0.m34729v(this), ((AndroidComposeView) AbstractC13860xJ0.m35710a(this.f50653o)).m9526E(j));
    }

    @Override // p000.YT0
    /* renamed from: y0 */
    public final YT0 mo8621y0() {
        return this.f50654p;
    }

    @Override // p000.YT0
    /* renamed from: z0 */
    public final YI0 mo8622z0() {
        return this;
    }
}
