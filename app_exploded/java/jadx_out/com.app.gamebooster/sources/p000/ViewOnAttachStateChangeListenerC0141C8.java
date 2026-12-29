package p000;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.p003ui.node.LayoutNode;
import androidx.compose.p003ui.platform.AndroidComposeView;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: C8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnAttachStateChangeListenerC0141C8 extends C0134C2 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: O */
    public static final C12349o31 f1613O = AbstractC13474ux0.m35013a(2131361812, 2131361813, 2131361824, 2131361835, 2131361838, 2131361839, 2131361840, 2131361841, 2131361842, 2131361843, 2131361814, 2131361815, 2131361816, 2131361817, 2131361818, 2131361819, 2131361820, 2131361821, 2131361822, 2131361823, 2131361825, 2131361826, 2131361827, 2131361828, 2131361829, 2131361830, 2131361831, 2131361832, 2131361833, 2131361834, 2131361836, 2131361837);

    /* renamed from: A */
    public C12515p31 f1614A;

    /* renamed from: B */
    public final C12678q31 f1615B;

    /* renamed from: C */
    public final C12186n31 f1616C;

    /* renamed from: D */
    public final C12186n31 f1617D;

    /* renamed from: E */
    public final String f1618E;

    /* renamed from: F */
    public final String f1619F;

    /* renamed from: G */
    public final C12555pI1 f1620G;

    /* renamed from: H */
    public final C12515p31 f1621H;

    /* renamed from: I */
    public RP1 f1622I;

    /* renamed from: J */
    public boolean f1623J;

    /* renamed from: K */
    public final C12186n31 f1624K;

    /* renamed from: L */
    public final RunnableC7512k5 f1625L;

    /* renamed from: M */
    public final ArrayList f1626M;

    /* renamed from: N */
    public final C0076B8 f1627N;

    /* renamed from: d */
    public final AndroidComposeView f1628d;

    /* renamed from: e */
    public int f1629e = Integer.MIN_VALUE;

    /* renamed from: f */
    public final C0076B8 f1630f;

    /* renamed from: g */
    public final AccessibilityManager f1631g;

    /* renamed from: h */
    public long f1632h;

    /* renamed from: i */
    public List f1633i;

    /* renamed from: j */
    public final Handler f1634j;

    /* renamed from: k */
    public final C8418x8 f1635k;

    /* renamed from: l */
    public int f1636l;

    /* renamed from: m */
    public int f1637m;

    /* renamed from: n */
    public C1592Y2 f1638n;

    /* renamed from: o */
    public C1592Y2 f1639o;

    /* renamed from: p */
    public boolean f1640p;

    /* renamed from: q */
    public final C12515p31 f1641q;

    /* renamed from: r */
    public final C12515p31 f1642r;

    /* renamed from: s */
    public final WX1 f1643s;

    /* renamed from: t */
    public final WX1 f1644t;

    /* renamed from: u */
    public int f1645u;

    /* renamed from: v */
    public Integer f1646v;

    /* renamed from: w */
    public final C6646gi f1647w;

    /* renamed from: x */
    public final C7496jr f1648x;

    /* renamed from: y */
    public boolean f1649y;

    /* renamed from: z */
    public C8482y8 f1650z;

    public ViewOnAttachStateChangeListenerC0141C8(AndroidComposeView androidComposeView) {
        this.f1628d = androidComposeView;
        int i = 0;
        this.f1630f = new C0076B8(this, i);
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.f1631g = (AccessibilityManager) systemService;
        this.f1632h = 100L;
        this.f1634j = new Handler(Looper.getMainLooper());
        this.f1635k = new C8418x8(this, i);
        this.f1636l = Integer.MIN_VALUE;
        this.f1637m = Integer.MIN_VALUE;
        this.f1641q = new C12515p31();
        this.f1642r = new C12515p31();
        this.f1643s = new WX1(0);
        this.f1644t = new WX1(0);
        this.f1645u = -1;
        this.f1647w = new C6646gi(0);
        int i2 = 1;
        this.f1648x = AbstractC13426uh0.m34960a(1, 6, null);
        this.f1649y = true;
        C12515p31 c12515p31 = AbstractC13963xx0.f60838a;
        AbstractC10379bz0.m10863o(c12515p31, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1614A = c12515p31;
        this.f1615B = new C12678q31();
        this.f1616C = new C12186n31();
        this.f1617D = new C12186n31();
        this.f1618E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.f1619F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.f1620G = new C12555pI1(11);
        this.f1621H = new C12515p31();
        QP1 m6998a = androidComposeView.getSemanticsOwner().m6998a();
        AbstractC10379bz0.m10863o(c12515p31, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1622I = new RP1(m6998a, c12515p31);
        int i3 = AbstractC13148sx0.f57387a;
        this.f1624K = new C12186n31();
        androidComposeView.addOnAttachStateChangeListener(this);
        this.f1625L = new RunnableC7512k5(this, i2);
        this.f1626M = new ArrayList();
        this.f1627N = new C0076B8(this, i2);
    }

    /* renamed from: E */
    public static /* synthetic */ void m1006E(ViewOnAttachStateChangeListenerC0141C8 viewOnAttachStateChangeListenerC0141C8, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        viewOnAttachStateChangeListenerC0141C8.m1018D(i, i2, num, null);
    }

    /* renamed from: L */
    public static Rect m1007L(AbstractC13590vh1 abstractC13590vh1, float f, float f2) {
        if (!(abstractC13590vh1 instanceof C13264th1) && !(abstractC13590vh1 instanceof C13427uh1)) {
            return null;
        }
        C11403iE1 mo34379a = abstractC13590vh1.mo34379a();
        return new Rect((int) (mo34379a.f47005a + f), (int) (mo34379a.f47006b + f2), (int) (mo34379a.f47007c + f), (int) (mo34379a.f47008d + f2));
    }

    /* renamed from: N */
    public static float[] m1008N(AbstractC13590vh1 abstractC13590vh1) {
        if (!(abstractC13590vh1 instanceof C13427uh1)) {
            return null;
        }
        C13427uh1 c13427uh1 = (C13427uh1) abstractC13590vh1;
        MJ1 mj1 = c13427uh1.f58592a;
        MJ1 mj12 = c13427uh1.f58592a;
        return new float[]{Float.intBitsToFloat((int) (mj1.f9281e >> 32)), Float.intBitsToFloat((int) (mj12.f9281e & 4294967295L)), Float.intBitsToFloat((int) (mj12.f9282f >> 32)), Float.intBitsToFloat((int) (mj12.f9282f & 4294967295L)), Float.intBitsToFloat((int) (mj12.f9283g >> 32)), Float.intBitsToFloat((int) (mj12.f9283g & 4294967295L)), Float.intBitsToFloat((int) (mj12.f9284h >> 32)), Float.intBitsToFloat((int) (4294967295L & mj12.f9284h))};
    }

    /* renamed from: O */
    public static Region m1009O(AbstractC13590vh1 abstractC13590vh1, float f, float f2) {
        if (!(abstractC13590vh1 instanceof C13101sh1)) {
            return null;
        }
        C13101sh1 c13101sh1 = (C13101sh1) abstractC13590vh1;
        C11403iE1 m30273h = c13101sh1.mo34379a().m30273h(f, f2);
        Region region = new Region(new Rect((int) (m30273h.f47005a + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), (int) (m30273h.f47006b + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), (int) (m30273h.f47007c + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), (int) (m30273h.f47008d + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)));
        Region region2 = new Region();
        InterfaceC11809km1 interfaceC11809km1 = c13101sh1.f57148a;
        if (!(interfaceC11809km1 instanceof C6768ia)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C6768ia) interfaceC11809km1).f47186a;
        path.offset(f, f2);
        region2.setPath(path, region);
        return region2;
    }

    /* renamed from: P */
    public static CharSequence m1010P(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i);
                AbstractC10379bz0.m10863o(subSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return subSequence;
            }
        }
        return charSequence;
    }

    /* renamed from: t */
    public static String m1011t(QP1 qp1) {
        C8380wd c8380wd;
        if (qp1 != null) {
            KP1 kp1 = qp1.f12459d;
            O31 o31 = kp1.f7900a;
            XP1 xp1 = UP1.f15409a;
            if (o31.m5131c(xp1)) {
                return AbstractC13220tP0.m34641a((List) kp1.m4117d(xp1), ",", null, 62);
            }
            XP1 xp12 = UP1.f15398F;
            if (o31.m5131c(xp12)) {
                Object m5135g = o31.m5135g(xp12);
                if (m5135g == null) {
                    m5135g = null;
                }
                C8380wd c8380wd2 = (C8380wd) m5135g;
                if (c8380wd2 != null) {
                    return c8380wd2.f59823b;
                }
            } else {
                Object m5135g2 = o31.m5135g(UP1.f15394B);
                if (m5135g2 == null) {
                    m5135g2 = null;
                }
                List list = (List) m5135g2;
                if (list != null && (c8380wd = (C8380wd) AbstractC8207tz.m34797S0(list)) != null) {
                    return c8380wd.f59823b;
                }
            }
        }
        return null;
    }

    /* renamed from: x */
    public static final boolean m1012x(C12728qN1 c12728qN1, float f) {
        InterfaceC13254te0 interfaceC13254te0 = c12728qN1.f55497a;
        if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || ((Number) interfaceC13254te0.invoke()).floatValue() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && ((Number) interfaceC13254te0.invoke()).floatValue() < ((Number) c12728qN1.f55498b.invoke()).floatValue();
        }
        return true;
    }

    /* renamed from: y */
    public static final boolean m1013y(C12728qN1 c12728qN1) {
        InterfaceC13254te0 interfaceC13254te0 = c12728qN1.f55497a;
        boolean z = c12728qN1.f55499c;
        if (((Number) interfaceC13254te0.invoke()).floatValue() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || z) {
            return ((Number) interfaceC13254te0.invoke()).floatValue() < ((Number) c12728qN1.f55498b.invoke()).floatValue() && z;
        }
        return true;
    }

    /* renamed from: z */
    public static final boolean m1014z(C12728qN1 c12728qN1) {
        InterfaceC13254te0 interfaceC13254te0 = c12728qN1.f55497a;
        boolean z = c12728qN1.f55499c;
        if (((Number) interfaceC13254te0.invoke()).floatValue() >= ((Number) c12728qN1.f55498b.invoke()).floatValue() || z) {
            return ((Number) interfaceC13254te0.invoke()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && z;
        }
        return true;
    }

    /* renamed from: A */
    public final int m1015A(int i) {
        if (i == this.f1628d.getSemanticsOwner().m6998a().f12462g) {
            return -1;
        }
        return i;
    }

    /* renamed from: B */
    public final void m1016B(QP1 qp1, RP1 rp1) {
        int[] iArr = AbstractC8970Fx0.f4654a;
        C12678q31 c12678q31 = new C12678q31();
        List m6015j = QP1.m6015j(4, qp1);
        LayoutNode layoutNode = qp1.f12458c;
        int size = m6015j.size();
        for (int i = 0; i < size; i++) {
            QP1 qp12 = (QP1) m6015j.get(i);
            AbstractC13800wx0 m1036s = m1036s();
            int i2 = qp12.f12462g;
            if (m1036s.m35547a(i2)) {
                if (!rp1.f13104b.m33469b(i2)) {
                    m1039w(layoutNode);
                    return;
                }
                c12678q31.m33468a(i2);
            }
        }
        C12678q31 c12678q312 = rp1.f13104b;
        int[] iArr2 = c12678q312.f55282b;
        long[] jArr = c12678q312.f55281a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128 && !c12678q31.m33469b(iArr2[(i3 << 3) + i5])) {
                            m1039w(layoutNode);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    }
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        List m6015j2 = QP1.m6015j(4, qp1);
        int size2 = m6015j2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            QP1 qp13 = (QP1) m6015j2.get(i6);
            RP1 rp12 = (RP1) this.f1621H.m35548b(qp13.f12462g);
            if (rp12 != null && m1036s().m35547a(qp13.f12462g)) {
                m1016B(qp13, rp12);
            }
        }
    }

    /* renamed from: C */
    public final boolean m1017C(AccessibilityEvent accessibilityEvent) {
        if (!m1038v()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f1640p = true;
        }
        try {
            return ((Boolean) this.f1630f.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.f1640p = false;
        }
    }

    /* renamed from: D */
    public final boolean m1018D(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !m1038v()) {
            return false;
        }
        AccessibilityEvent m1032o = m1032o(i, i2);
        if (num != null) {
            m1032o.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            m1032o.setContentDescription(AbstractC13220tP0.m34641a(list, ",", null, 62));
        }
        return m1017C(m1032o);
    }

    /* renamed from: F */
    public final void m1019F(int i, int i2, String str) {
        AccessibilityEvent m1032o = m1032o(m1015A(i), 32);
        m1032o.setContentChangeTypes(i2);
        if (str != null) {
            m1032o.getText().add(str);
        }
        m1017C(m1032o);
    }

    /* renamed from: G */
    public final void m1020G(int i) {
        C8482y8 c8482y8 = this.f1650z;
        if (c8482y8 != null) {
            QP1 qp1 = c8482y8.f60931a;
            if (i != qp1.f12462g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c8482y8.f60936f <= 1000) {
                AccessibilityEvent m1032o = m1032o(m1015A(qp1.f12462g), 131072);
                m1032o.setFromIndex(c8482y8.f60934d);
                m1032o.setToIndex(c8482y8.f60935e);
                m1032o.setAction(c8482y8.f60932b);
                m1032o.setMovementGranularity(c8482y8.f60933c);
                m1032o.getText().add(m1011t(qp1));
                m1017C(m1032o);
            }
        }
        this.f1650z = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x04bb, code lost:
    
        if (r1.containsAll(r4) != false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x04be, code lost:
    
        r38 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x04ce, code lost:
    
        if (r1.isEmpty() == false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x04fe, code lost:
    
        if (r6 != null) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0503, code lost:
    
        if (r6 == null) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0508, code lost:
    
        if (r1 != false) goto L208;
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1021H(p000.AbstractC13800wx0 r60) {
        /*
            Method dump skipped, instructions count: 1633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC0141C8.m1021H(wx0):void");
    }

    /* renamed from: I */
    public final void m1022I(LayoutNode layoutNode, C12678q31 c12678q31) {
        KP1 m9511y;
        if (layoutNode.m9469J() && !this.f1628d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(layoutNode)) {
            LayoutNode layoutNode2 = null;
            if (!layoutNode.f20651G.m33526e(8)) {
                layoutNode = layoutNode.m9509w();
                while (true) {
                    if (layoutNode == null) {
                        layoutNode = null;
                        break;
                    } else if (layoutNode.f20651G.m33526e(8)) {
                        break;
                    } else {
                        layoutNode = layoutNode.m9509w();
                    }
                }
            }
            if (layoutNode == null || (m9511y = layoutNode.m9511y()) == null) {
                return;
            }
            if (!m9511y.f7902c) {
                LayoutNode m9509w = layoutNode.m9509w();
                while (true) {
                    if (m9509w != null) {
                        KP1 m9511y2 = m9509w.m9511y();
                        if (m9511y2 != null && m9511y2.f7902c) {
                            layoutNode2 = m9509w;
                            break;
                        }
                        m9509w = m9509w.m9509w();
                    } else {
                        break;
                    }
                }
                if (layoutNode2 != null) {
                    layoutNode = layoutNode2;
                }
            }
            int i = layoutNode.f20664b;
            if (c12678q31.m33468a(i)) {
                m1006E(this, m1015A(i), 2048, 1, 8);
            }
        }
    }

    /* renamed from: J */
    public final void m1023J(LayoutNode layoutNode) {
        if (layoutNode.m9469J() && !this.f1628d.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int i = layoutNode.f20664b;
            C12728qN1 c12728qN1 = (C12728qN1) this.f1641q.m35548b(i);
            C12728qN1 c12728qN12 = (C12728qN1) this.f1642r.m35548b(i);
            if (c12728qN1 == null && c12728qN12 == null) {
                return;
            }
            AccessibilityEvent m1032o = m1032o(i, 4096);
            if (c12728qN1 != null) {
                m1032o.setScrollX((int) ((Number) c12728qN1.f55497a.invoke()).floatValue());
                m1032o.setMaxScrollX((int) ((Number) c12728qN1.f55498b.invoke()).floatValue());
            }
            if (c12728qN12 != null) {
                m1032o.setScrollY((int) ((Number) c12728qN12.f55497a.invoke()).floatValue());
                m1032o.setMaxScrollY((int) ((Number) c12728qN12.f55498b.invoke()).floatValue());
            }
            m1017C(m1032o);
        }
    }

    /* renamed from: K */
    public final boolean m1024K(QP1 qp1, int i, int i2, boolean z) {
        String m1011t;
        KP1 kp1 = qp1.f12459d;
        int i3 = qp1.f12462g;
        XP1 xp1 = JP1.f7114j;
        if (kp1.f7900a.m5131c(xp1) && QF0.m5972d(qp1)) {
            InterfaceC9040He0 interfaceC9040He0 = (InterfaceC9040He0) ((C8543z2) qp1.f12459d.m4117d(xp1)).f61603b;
            if (interfaceC9040He0 != null) {
                return ((Boolean) interfaceC9040He0.invoke(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.f1645u) && (m1011t = m1011t(qp1)) != null) {
            if (i < 0 || i != i2 || i2 > m1011t.length()) {
                i = -1;
            }
            this.f1645u = i;
            boolean z2 = m1011t.length() > 0;
            m1017C(m1033p(m1015A(i3), z2 ? Integer.valueOf(this.f1645u) : null, z2 ? Integer.valueOf(this.f1645u) : null, z2 ? Integer.valueOf(m1011t.length()) : null, m1011t));
            m1020G(i3);
            return true;
        }
        return false;
    }

    /* renamed from: M */
    public final Rect m1025M(float f, float f2, float f3, float f4) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        AndroidComposeView androidComposeView = this.f1628d;
        long m9539q = androidComposeView.m9539q(floatToRawIntBits);
        long m9539q2 = androidComposeView.m9539q((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (m9539q >> 32);
        int i2 = (int) (m9539q2 >> 32);
        int i3 = (int) (m9539q & 4294967295L);
        int i4 = (int) (m9539q2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1026Q() {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC0141C8.m1026Q():void");
    }

    @Override // p000.C0134C2
    /* renamed from: b */
    public final C0941O5 mo988b(View view) {
        return this.f1635k;
    }

    /* renamed from: j */
    public final void m1027j(int i, C1592Y2 c1592y2, String str, Bundle bundle) {
        QP1 qp1;
        int i2;
        int i3;
        C10738e92 c10738e92;
        AccessibilityNodeInfo accessibilityNodeInfo;
        RectF rectF;
        AccessibilityNodeInfo accessibilityNodeInfo2 = c1592y2.f18207a;
        SP1 sp1 = (SP1) m1036s().m35548b(i);
        if (sp1 == null || (qp1 = sp1.f13869a) == null) {
            return;
        }
        LayoutNode layoutNode = qp1.f12458c;
        KP1 kp1 = qp1.f12459d;
        O31 o31 = kp1.f7900a;
        String m1011t = m1011t(qp1);
        if (AbstractC10379bz0.m10859k(str, this.f1618E)) {
            int m32578d = this.f1616C.m32578d(i);
            if (m32578d != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, m32578d);
                return;
            }
            return;
        }
        if (AbstractC10379bz0.m10859k(str, this.f1619F)) {
            int m32578d2 = this.f1617D.m32578d(i);
            if (m32578d2 != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, m32578d2);
                return;
            }
            return;
        }
        boolean m5131c = o31.m5131c(JP1.f7105a);
        AndroidComposeView androidComposeView = this.f1628d;
        boolean z = false;
        if (m5131c && bundle != null && AbstractC10379bz0.m10859k(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i4 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i5 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i5 > 0 && i4 >= 0) {
                if (i4 < (m1011t != null ? m1011t.length() : Integer.MAX_VALUE)) {
                    C10738e92 m10521q = AbstractC10216az0.m10521q(kp1);
                    if (m10521q == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int i6 = 0;
                    while (i6 < i5) {
                        int i7 = i4 + i6;
                        if (i7 >= m10521q.f43865a.f19049a.f59823b.length()) {
                            arrayList.add(z);
                            i2 = i4;
                            i3 = i5;
                            c10738e92 = m10521q;
                            accessibilityNodeInfo = accessibilityNodeInfo2;
                        } else {
                            C11403iE1 m29011b = m10521q.m29011b(i7);
                            AbstractC11715k91 m6019d = qp1.m6019d();
                            long j = 0;
                            if (m6019d != null) {
                                if (!m6019d.mo8553k()) {
                                    m6019d = null;
                                }
                                if (m6019d != null) {
                                    j = m6019d.mo8551W(0L);
                                }
                            }
                            C11403iE1 m30274i = m29011b.m30274i(j);
                            C11403iE1 m6022g = qp1.m6022g();
                            if ((m30274i.m30272g(m6022g) ? m30274i.m30270e(m6022g) : null) != null) {
                                long m9539q = androidComposeView.m9539q((Float.floatToRawIntBits(r9.f47006b) & 4294967295L) | (Float.floatToRawIntBits(r9.f47005a) << 32));
                                androidComposeView = androidComposeView;
                                long m9539q2 = androidComposeView.m9539q((Float.floatToRawIntBits(r9.f47008d) & 4294967295L) | (Float.floatToRawIntBits(r9.f47007c) << 32));
                                i2 = i4;
                                i3 = i5;
                                int i8 = (int) (m9539q >> 32);
                                c10738e92 = m10521q;
                                accessibilityNodeInfo = accessibilityNodeInfo2;
                                int i9 = (int) (m9539q2 >> 32);
                                int i10 = (int) (m9539q & 4294967295L);
                                int i11 = (int) (m9539q2 & 4294967295L);
                                rectF = new RectF(Math.min(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)), Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.max(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9)), Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)));
                            } else {
                                i2 = i4;
                                i3 = i5;
                                c10738e92 = m10521q;
                                accessibilityNodeInfo = accessibilityNodeInfo2;
                                rectF = null;
                            }
                            arrayList.add(rectF);
                        }
                        i6++;
                        i4 = i2;
                        i5 = i3;
                        accessibilityNodeInfo2 = accessibilityNodeInfo;
                        m10521q = c10738e92;
                        z = false;
                    }
                    accessibilityNodeInfo2.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            AbstractC6925S.m30751h("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        XP1 xp1 = UP1.f15434z;
        if (o31.m5131c(xp1) && bundle != null && AbstractC10379bz0.m10859k(str, "androidx.compose.ui.semantics.testTag")) {
            Object m5135g = o31.m5135g(xp1);
            String str2 = (String) (m5135g == null ? null : m5135g);
            if (str2 != null) {
                accessibilityNodeInfo2.getExtras().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (AbstractC10379bz0.m10859k(str, "androidx.compose.ui.semantics.id")) {
            accessibilityNodeInfo2.getExtras().putInt(str, qp1.f12462g);
            return;
        }
        if (AbstractC10379bz0.m10859k(str, "androidx.compose.ui.semantics.shapeType")) {
            Object m5135g2 = o31.m5135g(UP1.f15408P);
            AS1 as1 = (AS1) (m5135g2 == null ? null : m5135g2);
            if (as1 != null) {
                Rect rect = new Rect();
                c1592y2.m8365g(rect);
                C11403iE1 m1037u = m1037u(qp1, rect, as1);
                float f = m1037u.f47006b;
                float f2 = m1037u.f47005a;
                AbstractC13590vh1 mo36416createOutlinePq9zytI = as1.mo36416createOutlinePq9zytI(m1037u.m30268c(), layoutNode.f20645A, androidComposeView.getDensity());
                if (mo36416createOutlinePq9zytI instanceof C13264th1) {
                    accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", m1007L(mo36416createOutlinePq9zytI, f2, f));
                    return;
                } else if (mo36416createOutlinePq9zytI instanceof C13427uh1) {
                    accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", m1007L(mo36416createOutlinePq9zytI, f2, f));
                    accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", m1008N(mo36416createOutlinePq9zytI));
                    return;
                } else {
                    if (!(mo36416createOutlinePq9zytI instanceof C13101sh1)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", m1009O(mo36416createOutlinePq9zytI, f2, f));
                    return;
                }
            }
            return;
        }
        if (AbstractC10379bz0.m10859k(str, "androidx.compose.ui.semantics.shapeRect")) {
            Object m5135g3 = o31.m5135g(UP1.f15408P);
            AS1 as12 = (AS1) (m5135g3 == null ? null : m5135g3);
            if (as12 != null) {
                Rect rect2 = new Rect();
                c1592y2.m8365g(rect2);
                C11403iE1 m1037u2 = m1037u(qp1, rect2, as12);
                Rect m1007L = m1007L(as12.mo36416createOutlinePq9zytI(m1037u2.m30268c(), layoutNode.f20645A, androidComposeView.getDensity()), m1037u2.f47005a, m1037u2.f47006b);
                if (m1007L != null) {
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", m1007L);
                    return;
                }
                return;
            }
            return;
        }
        if (AbstractC10379bz0.m10859k(str, "androidx.compose.ui.semantics.shapeCorners")) {
            Object m5135g4 = o31.m5135g(UP1.f15408P);
            AS1 as13 = (AS1) (m5135g4 == null ? null : m5135g4);
            if (as13 != null) {
                Rect rect3 = new Rect();
                c1592y2.m8365g(rect3);
                float[] m1008N = m1008N(as13.mo36416createOutlinePq9zytI(m1037u(qp1, rect3, as13).m30268c(), layoutNode.f20645A, androidComposeView.getDensity()));
                if (m1008N != null) {
                    accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", m1008N);
                    return;
                }
                return;
            }
            return;
        }
        if (AbstractC10379bz0.m10859k(str, "androidx.compose.ui.semantics.shapeRegion")) {
            Object m5135g5 = o31.m5135g(UP1.f15408P);
            AS1 as14 = (AS1) (m5135g5 == null ? null : m5135g5);
            if (as14 != null) {
                Rect rect4 = new Rect();
                c1592y2.m8365g(rect4);
                C11403iE1 m1037u3 = m1037u(qp1, rect4, as14);
                Region m1009O = m1009O(as14.mo36416createOutlinePq9zytI(m1037u3.m30268c(), layoutNode.f20645A, androidComposeView.getDensity()), m1037u3.f47005a, m1037u3.f47006b);
                if (m1009O != null) {
                    accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", m1009O);
                }
            }
        }
    }

    /* renamed from: k */
    public final Rect m1028k(SP1 sp1) {
        C8808Cx0 c8808Cx0 = sp1.f13870b;
        return m1025M(c8808Cx0.f2320a, c8808Cx0.f2321b, c8808Cx0.f2322c, c8808Cx0.f2323d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00f2, code lost:
    
        if (p000.FB1.m2152Y(r5, r2) == r3) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0030, B:15:0x005d, B:21:0x006f, B:23:0x0077, B:25:0x0080, B:27:0x0085, B:29:0x0094, B:31:0x009d, B:53:0x0047, B:55:0x004e), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f2 -> B:14:0x00f5). Please report as a decompilation issue!!! */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m1029l(p000.AbstractC0017AF r17) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnAttachStateChangeListenerC0141C8.m1029l(AF):java.lang.Object");
    }

    /* renamed from: m */
    public final boolean m1030m(int i, long j, boolean z) {
        XP1 xp1;
        int i2;
        if (!AbstractC10379bz0.m10859k(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        AbstractC13800wx0 m1036s = m1036s();
        if (C13089sd1.m34277b(j, 9205357640488583168L) || (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        if (z) {
            xp1 = UP1.f15430v;
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            xp1 = UP1.f15429u;
        }
        Object[] objArr = m1036s.f60033c;
        long[] jArr = m1036s.f60031a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            long j2 = jArr[i3];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j2 & 255) < 128) {
                        SP1 sp1 = (SP1) objArr[(i3 << 3) + i6];
                        C8808Cx0 c8808Cx0 = sp1.f13870b;
                        i2 = i4;
                        float f = c8808Cx0.f2320a;
                        float f2 = c8808Cx0.f2321b;
                        float f3 = c8808Cx0.f2322c;
                        float f4 = c8808Cx0.f2323d;
                        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                        if ((intBitsToFloat2 < f4) & (intBitsToFloat >= f) & (intBitsToFloat < f3) & (intBitsToFloat2 >= f2)) {
                            Object m5135g = sp1.f13869a.f12459d.f7900a.m5135g(xp1);
                            if (m5135g == null) {
                                m5135g = null;
                            }
                            C12728qN1 c12728qN1 = (C12728qN1) m5135g;
                            if (c12728qN1 != null) {
                                InterfaceC13254te0 interfaceC13254te0 = c12728qN1.f55497a;
                                boolean z3 = c12728qN1.f55499c;
                                int i7 = z3 ? -i : i;
                                if (i == 0 && z3) {
                                    i7 = -1;
                                }
                                if (i7 < 0) {
                                    if (((Number) interfaceC13254te0.invoke()).floatValue() <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                    }
                                    z2 = true;
                                } else {
                                    if (((Number) interfaceC13254te0.invoke()).floatValue() >= ((Number) c12728qN1.f55498b.invoke()).floatValue()) {
                                    }
                                    z2 = true;
                                }
                            }
                        }
                    } else {
                        i2 = i4;
                    }
                    j2 >>= i2;
                    i6++;
                    i4 = i2;
                }
                if (i5 != i4) {
                    return z2;
                }
            }
            if (i3 == length) {
                return z2;
            }
            i3++;
        }
    }

    /* renamed from: n */
    public final void m1031n() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m1038v()) {
                m1016B(this.f1628d.getSemanticsOwner().m6998a(), this.f1622I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                m1021H(m1036s());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    m1026Q();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: o */
    public final AccessibilityEvent m1032o(int i, int i2) {
        SP1 sp1;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.f1628d;
        obtain.setPackageName(androidComposeView.getContext().getPackageName());
        obtain.setSource(androidComposeView, i);
        if (m1038v() && (sp1 = (SP1) m1036s().m35548b(i)) != null) {
            QP1 qp1 = sp1.f13869a;
            obtain.setPassword(qp1.f12459d.f7900a.m5131c(UP1.f15403K));
            Object m5135g = qp1.f12459d.f7900a.m5135g(UP1.f15422n);
            if (m5135g == null) {
                m5135g = null;
            }
            boolean m10859k = AbstractC10379bz0.m10859k(m5135g, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                AbstractC0201D2.m1448i(obtain, m10859k);
            }
        }
        return obtain;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.f1633i = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.f1633i = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.f1631g;
        if (accessibilityManager.isEnabled()) {
            this.f1633i = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f1634j.removeCallbacks(this.f1625L);
        AccessibilityManager accessibilityManager = this.f1631g;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* renamed from: p */
    public final AccessibilityEvent m1033p(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent m1032o = m1032o(i, 8192);
        if (num != null) {
            m1032o.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            m1032o.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            m1032o.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            m1032o.getText().add(charSequence);
        }
        return m1032o;
    }

    /* renamed from: q */
    public final int m1034q(QP1 qp1) {
        KP1 kp1 = qp1.f12459d;
        KP1 kp12 = qp1.f12459d;
        XP1 xp1 = UP1.f15409a;
        if (!kp1.f7900a.m5131c(UP1.f15409a)) {
            XP1 xp12 = UP1.f15399G;
            if (kp12.f7900a.m5131c(xp12)) {
                return (int) (((C13512v92) kp12.m4117d(xp12)).f58877a & 4294967295L);
            }
        }
        return this.f1645u;
    }

    /* renamed from: r */
    public final int m1035r(QP1 qp1) {
        KP1 kp1 = qp1.f12459d;
        KP1 kp12 = qp1.f12459d;
        XP1 xp1 = UP1.f15409a;
        if (!kp1.f7900a.m5131c(UP1.f15409a)) {
            XP1 xp12 = UP1.f15399G;
            if (kp12.f7900a.m5131c(xp12)) {
                return (int) (((C13512v92) kp12.m4117d(xp12)).f58877a >> 32);
            }
        }
        return this.f1645u;
    }

    /* renamed from: s */
    public final AbstractC13800wx0 m1036s() {
        if (this.f1649y) {
            this.f1649y = false;
            AndroidComposeView androidComposeView = this.f1628d;
            this.f1614A = QF0.m5992x(androidComposeView.getSemanticsOwner(), C6734i3.f46802l);
            if (m1038v()) {
                C12515p31 c12515p31 = this.f1614A;
                Resources resources = androidComposeView.getContext().getResources();
                C12186n31 c12186n31 = this.f1616C;
                c12186n31.m32575a();
                C12186n31 c12186n312 = this.f1617D;
                c12186n312.m32575a();
                SP1 sp1 = (SP1) c12515p31.m35548b(-1);
                QP1 qp1 = sp1 != null ? sp1.f13869a : null;
                AbstractC10379bz0.m10862n(qp1);
                ArrayList m8959b = ZP1.m8959b(qp1, new C8150t7(c12515p31, 3), new C8150t7(resources, 4), Uv2.m7483R(qp1));
                int m7475H = Uv2.m7475H(m8959b);
                int i = 1;
                if (1 <= m7475H) {
                    while (true) {
                        int i2 = ((QP1) m8959b.get(i - 1)).f12462g;
                        int i3 = ((QP1) m8959b.get(i)).f12462g;
                        c12186n31.m32580f(i2, i3);
                        c12186n312.m32580f(i3, i2);
                        if (i == m7475H) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.f1614A;
    }

    /* renamed from: u */
    public final C11403iE1 m1037u(QP1 qp1, Rect rect, AS1 as1) {
        AbstractC11039g11 node;
        C0010A8 c0010a8 = new C0010A8(as1);
        LayoutNode layoutNode = qp1.f12458c;
        C7954qN c7954qN = layoutNode.f20651G;
        InterfaceC0620JQ interfaceC0620JQ = null;
        if ((((AbstractC11039g11) c7954qN.f55492g).getAggregateChildKindSet$ui() & 8) != 0) {
            AbstractC11039g11 abstractC11039g11 = (AbstractC11039g11) c7954qN.f55492g;
            loop0: while (true) {
                if (abstractC11039g11 == null) {
                    break;
                }
                if ((abstractC11039g11.getKindSet$ui() & 8) != 0) {
                    AbstractC11039g11 abstractC11039g112 = abstractC11039g11;
                    X31 x31 = null;
                    while (abstractC11039g112 != null) {
                        if (abstractC11039g112 instanceof OP1) {
                            ((OP1) abstractC11039g112).mo643J(c0010a8);
                            if (c0010a8.f78a) {
                                interfaceC0620JQ = abstractC11039g112;
                                break loop0;
                            }
                        } else if ((abstractC11039g112.getKindSet$ui() & 8) != 0 && (abstractC11039g112 instanceof AbstractC0766LQ)) {
                            int i = 0;
                            for (AbstractC11039g11 abstractC11039g113 = ((AbstractC0766LQ) abstractC11039g112).f8682b; abstractC11039g113 != null; abstractC11039g113 = abstractC11039g113.getChild$ui()) {
                                if ((abstractC11039g113.getKindSet$ui() & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC11039g112 = abstractC11039g113;
                                    } else {
                                        if (x31 == null) {
                                            x31 = new X31(new AbstractC11039g11[16]);
                                        }
                                        if (abstractC11039g112 != null) {
                                            x31.m8107b(abstractC11039g112);
                                            abstractC11039g112 = null;
                                        }
                                        x31.m8107b(abstractC11039g113);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC11039g112 = IK1.m3465M(x31);
                    }
                }
                if ((abstractC11039g11.getAggregateChildKindSet$ui() & 8) == 0) {
                    break;
                }
                abstractC11039g11 = abstractC11039g11.getChild$ui();
            }
        }
        InterfaceC0620JQ interfaceC0620JQ2 = (OP1) interfaceC0620JQ;
        if (interfaceC0620JQ2 == null || (node = ((AbstractC11039g11) interfaceC0620JQ2).getNode()) == null || !node.isAttached()) {
            return AbstractC13263th0.m34719j(layoutNode.getOuterCoordinator$ui(), false);
        }
        AbstractC11715k91 m3493r0 = IK1.m3493r0(interfaceC0620JQ2);
        C11403iE1 mo8546C = AbstractC13263th0.m34729v(m3493r0).mo8546C(m3493r0, true);
        Rect m1025M = m1025M(mo8546C.f47005a, mo8546C.f47006b, mo8546C.f47007c, mo8546C.f47008d);
        float f = m1025M.left - rect.left;
        float f2 = m1025M.top - rect.top;
        return new C11403iE1(f, f2, m1025M.width() + f, m1025M.height() + f2);
    }

    /* renamed from: v */
    public final boolean m1038v() {
        AccessibilityManager accessibilityManager = this.f1631g;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> list = this.f1633i;
        if (list == null) {
            list = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.f1633i = list;
        }
        return !list.isEmpty();
    }

    /* renamed from: w */
    public final void m1039w(LayoutNode layoutNode) {
        if (this.f1647w.add(layoutNode)) {
            this.f1648x.mo30060l(Ti2.f14964a);
        }
    }
}
