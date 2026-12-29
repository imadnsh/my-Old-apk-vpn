package p000;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.p003ui.node.LayoutNode;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: yb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8515yb extends ViewGroup implements G71, InterfaceC0476HB, InterfaceC9213Kj1, InterfaceC9255Ld1 {

    /* renamed from: a */
    public final C13505v71 f61259a;

    /* renamed from: b */
    public final View f61260b;

    /* renamed from: c */
    public final InterfaceC9159Jj1 f61261c;

    /* renamed from: d */
    public InterfaceC13254te0 f61262d;

    /* renamed from: e */
    public boolean f61263e;

    /* renamed from: f */
    public InterfaceC13254te0 f61264f;

    /* renamed from: g */
    public InterfaceC13254te0 f61265g;

    /* renamed from: h */
    public InterfaceC11202h11 f61266h;

    /* renamed from: i */
    public Function1 f61267i;

    /* renamed from: j */
    public InterfaceC2015cR f61268j;

    /* renamed from: k */
    public Function1 f61269k;

    /* renamed from: l */
    public XN0 f61270l;

    /* renamed from: m */
    public HL1 f61271m;

    /* renamed from: n */
    public final int[] f61272n;

    /* renamed from: o */
    public long f61273o;

    /* renamed from: p */
    public Qt2 f61274p;

    /* renamed from: q */
    public Function1 f61275q;

    /* renamed from: r */
    public final C8447xb f61276r;

    /* renamed from: s */
    public final C8447xb f61277s;

    /* renamed from: t */
    public Function1 f61278t;

    /* renamed from: u */
    public final int[] f61279u;

    /* renamed from: v */
    public int f61280v;

    /* renamed from: w */
    public int f61281w;

    /* renamed from: x */
    public final C8189ti f61282x;

    /* renamed from: y */
    public boolean f61283y;

    /* renamed from: z */
    public final LayoutNode f61284z;

    public AbstractC8515yb(Context context, C6417dC c6417dC, int i, C13505v71 c13505v71, View view, InterfaceC9159Jj1 interfaceC9159Jj1) {
        super(context);
        this.f61259a = c13505v71;
        this.f61260b = view;
        this.f61261c = interfaceC9159Jj1;
        LinkedHashMap linkedHashMap = AbstractC12160mu2.f52815a;
        setTag(2131361895, c6417dC);
        int i2 = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        En2 en2 = (En2) this;
        AbstractC13935xn2.m35859s(this, new C8034rb(en2, i2));
        AbstractC12631pn2.m33424m(this, this);
        this.f61262d = C1073Q4.f12216w;
        this.f61264f = C1073Q4.f12215v;
        this.f61265g = C1073Q4.f12214u;
        C10713e11 c10713e11 = C10713e11.f43760a;
        this.f61266h = c10713e11;
        this.f61268j = AbstractC8978Ga2.m2686b();
        int i3 = 2;
        this.f61272n = new int[2];
        this.f61273o = 0L;
        int i4 = 1;
        this.f61276r = new C8447xb(en2, i4);
        this.f61277s = new C8447xb(en2, i2);
        this.f61279u = new int[2];
        this.f61280v = Integer.MIN_VALUE;
        this.f61281w = Integer.MIN_VALUE;
        this.f61282x = new C8189ti();
        LayoutNode layoutNode = new LayoutNode(3);
        layoutNode.f20678p = en2;
        InterfaceC11202h11 m4973c = NP1.m4973c(U51.m7267z(c10713e11, AbstractC11621je0.f50167c, c13505v71), true, C6734i3.f46812v);
        C10353bq1 c10353bq1 = new C10353bq1();
        c10353bq1.f22049a = new C8182tb(en2, i3);
        C0463H c0463h = new C0463H();
        C0463H c0463h2 = c10353bq1.f22050b;
        if (c0463h2 != null) {
            c0463h2.f5418b = null;
        }
        c10353bq1.f22050b = c0463h;
        c0463h.f5418b = c10353bq1;
        setOnRequestDisallowInterceptTouchEvent$ui(c0463h);
        InterfaceC11202h11 then = R81.m6216N(AbstractC13426uh0.m34974r(m4973c.then(c10353bq1), new C1991c3(en2, layoutNode, en2, 1)), new C8111sb(en2, layoutNode, i3)).then(new C8198tq(new C8182tb(en2, i4)));
        layoutNode.m9492g0(this.f61266h.then(then));
        this.f61267i = new C6471e3(8, layoutNode, then);
        layoutNode.m9486c0(this.f61268j);
        this.f61269k = new C8150t7(layoutNode, 6);
        layoutNode.f20658N = new C8111sb(en2, layoutNode, i2);
        layoutNode.f20659O = new C8182tb(en2, i2);
        layoutNode.m9490f0(new C8246ub(en2, layoutNode));
        this.f61284z = layoutNode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C9321Mj1 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            AbstractC13145sw0.m34491b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return this.f61261c.getSnapshotObserver();
    }

    /* renamed from: l */
    public static final int m36162l(En2 en2, int i, int i2, int i3) {
        return (i3 >= 0 || i == i2) ? View.MeasureSpec.makeMeasureSpec(C10987fk0.m29587r(i3, i, i2), 1073741824) : (i3 != -2 || i2 == Integer.MAX_VALUE) ? (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824) : View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    /* renamed from: m */
    public static C9670Sw0 m36163m(C9670Sw0 c9670Sw0, int i, int i2, int i3, int i4) {
        int i5 = c9670Sw0.f14252a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = c9670Sw0.f14253b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = c9670Sw0.f14254c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = c9670Sw0.f14255d - i4;
        return C9670Sw0.m6813c(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    @Override // p000.InterfaceC9213Kj1
    /* renamed from: Q */
    public final boolean mo1875Q() {
        return isAttachedToWindow();
    }

    @Override // p000.InterfaceC0476HB
    /* renamed from: a */
    public final void mo3008a() {
        this.f61264f.invoke();
        removeAllViewsInLayout();
    }

    @Override // p000.F71
    /* renamed from: b */
    public final void mo2110b(int i, View view) {
        C8189ti c8189ti = this.f61282x;
        if (i == 1) {
            c8189ti.f57947b = 0;
        } else {
            c8189ti.f57946a = 0;
        }
    }

    @Override // p000.F71
    /* renamed from: c */
    public final void mo2111c(View view, View view2, int i, int i2) {
        C8189ti c8189ti = this.f61282x;
        if (i2 == 1) {
            c8189ti.f57947b = i;
        } else {
            c8189ti.f57946a = i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v17, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [g11] */
    @Override // p000.F71
    /* renamed from: d */
    public final void mo2112d(View view, int i, int i2, int[] iArr, int i3) {
        char c;
        long j;
        C7954qN c7954qN;
        char c2;
        long j2;
        long j3;
        if (this.f61260b.isNestedScrollingEnabled()) {
            char c3 = 65535;
            float f = -1;
            char c4 = ' ';
            long j4 = 4294967295L;
            long floatToRawIntBits = (Float.floatToRawIntBits(i2 * f) & 4294967295L) | (Float.floatToRawIntBits(i * f) << 32);
            int i4 = i3 == 0 ? 1 : 2;
            C14156z71 c14156z71 = this.f61259a.f58851a;
            C14156z71 c14156z712 = null;
            if (c14156z71 == null || !c14156z71.isAttached()) {
                c = ' ';
                j = 4294967295L;
            } else {
                if (!c14156z71.getNode().isAttached()) {
                    AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                }
                AbstractC11039g11 parent$ui = c14156z71.getNode().getParent$ui();
                LayoutNode m3494s0 = IK1.m3494s0(c14156z71);
                loop0: while (true) {
                    if (m3494s0 == null) {
                        c = c4;
                        break;
                    }
                    if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                                X31 x31 = null;
                                AbstractC0766LQ abstractC0766LQ = parent$ui;
                                while (abstractC0766LQ != 0) {
                                    c = c4;
                                    if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                        ?? r14 = (InterfaceC14232ze2) abstractC0766LQ;
                                        c2 = c3;
                                        if (AbstractC10379bz0.m10859k(c14156z71.f61639d, r14.mo708c()) && C14156z71.class == r14.getClass()) {
                                            c14156z712 = r14;
                                            break loop0;
                                        }
                                    } else {
                                        c2 = c3;
                                        if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                            AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                            int i5 = 0;
                                            AbstractC11039g11 abstractC11039g112 = abstractC0766LQ;
                                            while (abstractC11039g11 != null) {
                                                abstractC11039g112 = abstractC11039g112;
                                                if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                                    i5++;
                                                    if (i5 == 1) {
                                                        abstractC11039g112 = abstractC11039g11;
                                                    } else {
                                                        j3 = j4;
                                                        X31 x312 = x31 == null ? new X31(new AbstractC11039g11[16]) : x31;
                                                        if (abstractC11039g112 != null) {
                                                            x312.m8107b(abstractC11039g112);
                                                            abstractC11039g112 = null;
                                                        }
                                                        x312.m8107b(abstractC11039g11);
                                                        x31 = x312;
                                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                                        j4 = j3;
                                                        abstractC11039g112 = abstractC11039g112;
                                                    }
                                                }
                                                j3 = j4;
                                                abstractC11039g11 = abstractC11039g11.getChild$ui();
                                                j4 = j3;
                                                abstractC11039g112 = abstractC11039g112;
                                            }
                                            j2 = j4;
                                            if (i5 == 1) {
                                                c4 = c;
                                                c3 = c2;
                                                j4 = j2;
                                                abstractC0766LQ = abstractC11039g112;
                                            }
                                            abstractC11039g112 = IK1.m3465M(x31);
                                            c4 = c;
                                            c3 = c2;
                                            j4 = j2;
                                            abstractC0766LQ = abstractC11039g112;
                                        }
                                    }
                                    j2 = j4;
                                    abstractC11039g112 = IK1.m3465M(x31);
                                    c4 = c;
                                    c3 = c2;
                                    j4 = j2;
                                    abstractC0766LQ = abstractC11039g112;
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                            c4 = c4;
                            c3 = c3;
                            j4 = j4;
                        }
                    }
                    char c5 = c4;
                    char c6 = c3;
                    long j5 = j4;
                    m3494s0 = m3494s0.m9509w();
                    parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                    c4 = c5;
                    c3 = c6;
                    j4 = j5;
                }
                j = j4;
                c14156z712 = c14156z712;
            }
            long mo32697v = c14156z712 != null ? c14156z712.mo32697v(i4, floatToRawIntBits) : 0L;
            iArr[0] = C10987fk0.m29576l0(Float.intBitsToFloat((int) (mo32697v >> c))) * (-1);
            iArr[1] = C10987fk0.m29576l0(Float.intBitsToFloat((int) (mo32697v & j))) * (-1);
        }
    }

    @Override // p000.InterfaceC0476HB
    /* renamed from: e */
    public final void mo3009e() {
        View view = this.f61260b;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.f61264f.invoke();
        }
    }

    @Override // p000.InterfaceC0476HB
    /* renamed from: f */
    public final void mo3010f() {
        this.f61265g.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [g11] */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r1v39 */
    @Override // p000.G71
    /* renamed from: g */
    public final void mo2491g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        char c;
        long j;
        char c2;
        C7954qN c7954qN;
        if (this.f61260b.isNestedScrollingEnabled()) {
            char c3 = 65535;
            float f = -1;
            char c4 = ' ';
            long j2 = 4294967295L;
            long floatToRawIntBits = (Float.floatToRawIntBits(i * f) << 32) | (Float.floatToRawIntBits(i2 * f) & 4294967295L);
            long floatToRawIntBits2 = (Float.floatToRawIntBits(i4 * f) & 4294967295L) | (Float.floatToRawIntBits(i3 * f) << 32);
            int i6 = i5 == 0 ? 1 : 2;
            C14156z71 c14156z71 = this.f61259a.f58851a;
            C14156z71 c14156z712 = null;
            if (c14156z71 == null || !c14156z71.isAttached()) {
                c = ' ';
                j = 4294967295L;
                c2 = 0;
            } else {
                if (!c14156z71.getNode().isAttached()) {
                    AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                }
                AbstractC11039g11 parent$ui = c14156z71.getNode().getParent$ui();
                LayoutNode m3494s0 = IK1.m3494s0(c14156z71);
                loop0: while (true) {
                    if (m3494s0 == null) {
                        c = c4;
                        j = j2;
                        break;
                    }
                    c = c4;
                    if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                                X31 x31 = null;
                                AbstractC0766LQ abstractC0766LQ = parent$ui;
                                while (abstractC0766LQ != 0) {
                                    char c5 = c3;
                                    if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                        ?? r1 = (InterfaceC14232ze2) abstractC0766LQ;
                                        j = j2;
                                        if (AbstractC10379bz0.m10859k(c14156z71.f61639d, r1.mo708c()) && C14156z71.class == r1.getClass()) {
                                            c14156z712 = r1;
                                            break loop0;
                                        }
                                    } else {
                                        j = j2;
                                        if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                            AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                            int i7 = 0;
                                            AbstractC11039g11 abstractC11039g112 = abstractC0766LQ;
                                            while (abstractC11039g11 != null) {
                                                abstractC11039g112 = abstractC11039g112;
                                                if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                                    i7++;
                                                    if (i7 == 1) {
                                                        abstractC11039g112 = abstractC11039g11;
                                                    } else {
                                                        X31 x312 = x31 == null ? new X31(new AbstractC11039g11[16]) : x31;
                                                        if (abstractC11039g112 != null) {
                                                            x312.m8107b(abstractC11039g112);
                                                            abstractC11039g112 = null;
                                                        }
                                                        x312.m8107b(abstractC11039g11);
                                                        x31 = x312;
                                                        abstractC11039g11 = abstractC11039g11.getChild$ui();
                                                        abstractC11039g112 = abstractC11039g112;
                                                    }
                                                }
                                                abstractC11039g11 = abstractC11039g11.getChild$ui();
                                                abstractC11039g112 = abstractC11039g112;
                                            }
                                            if (i7 == 1) {
                                                c3 = c5;
                                                j2 = j;
                                                abstractC0766LQ = abstractC11039g112;
                                            }
                                            abstractC11039g112 = IK1.m3465M(x31);
                                            c3 = c5;
                                            j2 = j;
                                            abstractC0766LQ = abstractC11039g112;
                                        }
                                    }
                                    abstractC11039g112 = IK1.m3465M(x31);
                                    c3 = c5;
                                    j2 = j;
                                    abstractC0766LQ = abstractC11039g112;
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                            c3 = c3;
                            j2 = j2;
                        }
                    }
                    char c6 = c3;
                    long j3 = j2;
                    m3494s0 = m3494s0.m9509w();
                    parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                    c4 = c;
                    c3 = c6;
                    j2 = j3;
                }
                c2 = 0;
                c14156z712 = c14156z712;
            }
            long mo5385F = c14156z712 != null ? c14156z712.mo5385F(i6, floatToRawIntBits, floatToRawIntBits2) : 0L;
            iArr[c2] = C10987fk0.m29576l0(Float.intBitsToFloat((int) (mo5385F >> c))) * (-1);
            iArr[1] = C10987fk0.m29576l0(Float.intBitsToFloat((int) (mo5385F & j))) * (-1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.f61279u;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final InterfaceC2015cR getDensity() {
        return this.f61268j;
    }

    public final View getInteropView() {
        return this.f61260b;
    }

    public final LayoutNode getLayoutNode() {
        return this.f61284z;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.f61260b.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final XN0 getLifecycleOwner() {
        return this.f61270l;
    }

    public final InterfaceC11202h11 getModifier() {
        return this.f61266h;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C8189ti c8189ti = this.f61282x;
        return c8189ti.f57947b | c8189ti.f57946a;
    }

    public final Function1 getOnDensityChanged$ui() {
        return this.f61269k;
    }

    public final Function1 getOnModifierChanged$ui() {
        return this.f61267i;
    }

    public final Function1 getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.f61278t;
    }

    public final InterfaceC13254te0 getRelease() {
        return this.f61265g;
    }

    public final InterfaceC13254te0 getReset() {
        return this.f61264f;
    }

    public final HL1 getSavedStateRegistryOwner() {
        return this.f61271m;
    }

    public final InterfaceC13254te0 getUpdate() {
        return this.f61262d;
    }

    public final View getView() {
        return this.f61260b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [g11] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [g11] */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object, ze2] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [X31] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [X31] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // p000.F71
    /* renamed from: h */
    public final void mo2113h(View view, int i, int i2, int i3, int i4, int i5) {
        C14156z71 c14156z71;
        C14156z71 c14156z712;
        C7954qN c7954qN;
        if (this.f61260b.isNestedScrollingEnabled()) {
            float f = -1;
            long floatToRawIntBits = (Float.floatToRawIntBits(i * f) << 32) | (Float.floatToRawIntBits(i2 * f) & 4294967295L);
            long floatToRawIntBits2 = (Float.floatToRawIntBits(i3 * f) << 32) | (Float.floatToRawIntBits(i4 * f) & 4294967295L);
            int i6 = i5 == 0 ? 1 : 2;
            C14156z71 c14156z713 = this.f61259a.f58851a;
            if (c14156z713 == null || !c14156z713.isAttached()) {
                c14156z71 = null;
            } else {
                if (!c14156z713.getNode().isAttached()) {
                    AbstractC13145sw0.m34491b("visitAncestors called on an unattached node");
                }
                AbstractC11039g11 parent$ui = c14156z713.getNode().getParent$ui();
                LayoutNode m3494s0 = IK1.m3494s0(c14156z713);
                loop0: while (true) {
                    if (m3494s0 == null) {
                        c14156z712 = null;
                        break;
                    }
                    if ((((AbstractC11039g11) m3494s0.f20651G.f55492g).getAggregateChildKindSet$ui() & 262144) != 0) {
                        while (parent$ui != null) {
                            if ((parent$ui.getKindSet$ui() & 262144) != 0) {
                                AbstractC0766LQ abstractC0766LQ = parent$ui;
                                ?? r13 = 0;
                                while (abstractC0766LQ != 0) {
                                    if (abstractC0766LQ instanceof InterfaceC14232ze2) {
                                        ?? r11 = (InterfaceC14232ze2) abstractC0766LQ;
                                        if (AbstractC10379bz0.m10859k(c14156z713.f61639d, r11.mo708c()) && C14156z71.class == r11.getClass()) {
                                            c14156z712 = r11;
                                            break loop0;
                                        }
                                    } else if ((abstractC0766LQ.getKindSet$ui() & 262144) != 0 && (abstractC0766LQ instanceof AbstractC0766LQ)) {
                                        AbstractC11039g11 abstractC11039g11 = abstractC0766LQ.f8682b;
                                        int i7 = 0;
                                        abstractC0766LQ = abstractC0766LQ;
                                        r13 = r13;
                                        while (abstractC11039g11 != null) {
                                            if ((abstractC11039g11.getKindSet$ui() & 262144) != 0) {
                                                i7++;
                                                r13 = r13;
                                                if (i7 == 1) {
                                                    abstractC0766LQ = abstractC11039g11;
                                                } else {
                                                    if (r13 == 0) {
                                                        r13 = new X31(new AbstractC11039g11[16]);
                                                    }
                                                    if (abstractC0766LQ != 0) {
                                                        r13.m8107b(abstractC0766LQ);
                                                        abstractC0766LQ = 0;
                                                    }
                                                    r13.m8107b(abstractC11039g11);
                                                }
                                            }
                                            abstractC11039g11 = abstractC11039g11.getChild$ui();
                                            abstractC0766LQ = abstractC0766LQ;
                                            r13 = r13;
                                        }
                                        if (i7 == 1) {
                                        }
                                    }
                                    abstractC0766LQ = IK1.m3465M(r13);
                                }
                            }
                            parent$ui = parent$ui.getParent$ui();
                        }
                    }
                    m3494s0 = m3494s0.m9509w();
                    parent$ui = (m3494s0 == null || (c7954qN = m3494s0.f20651G) == null) ? null : (C13663w52) c7954qN.f55491f;
                }
                c14156z71 = c14156z712;
            }
            if (c14156z71 != null) {
                c14156z71.mo5385F(i6, floatToRawIntBits, floatToRawIntBits2);
            }
        }
    }

    @Override // p000.F71
    /* renamed from: i */
    public final boolean mo2114i(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.f61283y) {
            this.f61284z.m9464E();
            return null;
        }
        this.f61260b.postOnAnimation(new RunnableC7441j(this.f61277s, 4));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f61260b.isNestedScrollingEnabled();
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        this.f61274p = new Qt2(qt2);
        return m36164n(qt2);
    }

    /* renamed from: n */
    public final Qt2 m36164n(Qt2 qt2) {
        Mt2 mt2 = qt2.f12764a;
        C9670Sw0 mo2445g = mt2.mo2445g(-1);
        C9670Sw0 c9670Sw0 = C9670Sw0.f14251e;
        if (mo2445g.equals(c9670Sw0) && mt2.mo2446h(-9).equals(c9670Sw0) && mt2.mo3332f() == null) {
            return qt2;
        }
        C8806Cw0 c8806Cw0 = (C8806Cw0) this.f61284z.f20651G.f55489d;
        if (c8806Cw0.mo8553k()) {
            long m2126A0 = FB1.m2126A0(c8806Cw0.mo8551W(0L));
            int i = (int) (m2126A0 >> 32);
            if (i < 0) {
                i = 0;
            }
            int i2 = (int) (m2126A0 & 4294967295L);
            if (i2 < 0) {
                i2 = 0;
            }
            long mo8555o = AbstractC13263th0.m34729v(c8806Cw0).mo8555o();
            int i3 = (int) (mo8555o >> 32);
            int i4 = (int) (mo8555o & 4294967295L);
            long j = c8806Cw0.f44411c;
            long m2126A02 = FB1.m2126A0(c8806Cw0.mo8551W((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
            int i5 = i3 - ((int) (m2126A02 >> 32));
            if (i5 < 0) {
                i5 = 0;
            }
            int i6 = i4 - ((int) (4294967295L & m2126A02));
            int i7 = i6 >= 0 ? i6 : 0;
            if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                return qt2.f12764a.mo2448n(i, i2, i5, i7);
            }
        }
        return qt2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f61276r.invoke();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.f61283y) {
            this.f61284z.m9464E();
        } else {
            this.f61260b.postOnAnimation(new RunnableC7441j(this.f61277s, 4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0088 A[Catch: all -> 0x0096, TryCatch #0 {all -> 0x0096, blocks: (B:4:0x000e, B:6:0x0016, B:9:0x0080, B:11:0x0088, B:13:0x0098, B:15:0x008d, B:18:0x0029, B:21:0x0035, B:23:0x004a, B:25:0x0056, B:27:0x0060, B:29:0x0070, B:36:0x007b, B:39:0x009c), top: B:3:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDetachedFromWindow() {
        /*
            r22 = this;
            r1 = r22
            super.onDetachedFromWindow()
            Mj1 r0 = r1.getSnapshotObserver()
            nX1 r0 = r0.f9584a
            java.lang.Object r2 = r0.f53290g
            monitor-enter(r2)
            X31 r0 = r0.f53289f     // Catch: java.lang.Throwable -> L96
            int r3 = r0.f17380c     // Catch: java.lang.Throwable -> L96
            r5 = 0
            r6 = 0
        L14:
            if (r5 >= r3) goto L9c
            java.lang.Object[] r7 = r0.f17378a     // Catch: java.lang.Throwable -> L96
            r7 = r7[r5]     // Catch: java.lang.Throwable -> L96
            mX1 r7 = (p000.C12093mX1) r7     // Catch: java.lang.Throwable -> L96
            O31 r8 = r7.f52543f     // Catch: java.lang.Throwable -> L96
            java.lang.Object r8 = r8.m5139k(r1)     // Catch: java.lang.Throwable -> L96
            A31 r8 = (p000.A31) r8     // Catch: java.lang.Throwable -> L96
            if (r8 != 0) goto L29
        L26:
            r16 = r5
            goto L80
        L29:
            java.lang.Object[] r9 = r8.f38b     // Catch: java.lang.Throwable -> L96
            int[] r10 = r8.f39c     // Catch: java.lang.Throwable -> L96
            long[] r8 = r8.f37a     // Catch: java.lang.Throwable -> L96
            int r11 = r8.length     // Catch: java.lang.Throwable -> L96
            int r11 = r11 + (-2)
            if (r11 < 0) goto L26
            r12 = 0
        L35:
            r13 = r8[r12]     // Catch: java.lang.Throwable -> L96
            r16 = r5
            long r4 = ~r13     // Catch: java.lang.Throwable -> L96
            r17 = 7
            long r4 = r4 << r17
            long r4 = r4 & r13
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r17
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 == 0) goto L79
            int r4 = r12 - r11
            int r4 = ~r4     // Catch: java.lang.Throwable -> L96
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r15 = 0
        L54:
            if (r15 >= r4) goto L77
            r18 = 255(0xff, double:1.26E-321)
            long r18 = r13 & r18
            r20 = 128(0x80, double:6.32E-322)
            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r18 >= 0) goto L6e
            int r18 = r12 << 3
            int r18 = r18 + r15
            r19 = r5
            r5 = r9[r18]     // Catch: java.lang.Throwable -> L96
            r18 = r10[r18]     // Catch: java.lang.Throwable -> L96
            r7.m32495c(r1, r5)     // Catch: java.lang.Throwable -> L96
            goto L70
        L6e:
            r19 = r5
        L70:
            long r13 = r13 >> r19
            int r15 = r15 + 1
            r5 = r19
            goto L54
        L77:
            if (r4 != r5) goto L80
        L79:
            if (r12 == r11) goto L80
            int r12 = r12 + 1
            r5 = r16
            goto L35
        L80:
            O31 r4 = r7.f52543f     // Catch: java.lang.Throwable -> L96
            boolean r4 = r4.m5138j()     // Catch: java.lang.Throwable -> L96
            if (r4 != 0) goto L8b
            int r6 = r6 + 1
            goto L98
        L8b:
            if (r6 <= 0) goto L98
            java.lang.Object[] r4 = r0.f17378a     // Catch: java.lang.Throwable -> L96
            int r5 = r16 - r6
            r7 = r4[r16]     // Catch: java.lang.Throwable -> L96
            r4[r5] = r7     // Catch: java.lang.Throwable -> L96
            goto L98
        L96:
            r0 = move-exception
            goto La8
        L98:
            int r5 = r16 + 1
            goto L14
        L9c:
            java.lang.Object[] r4 = r0.f17378a     // Catch: java.lang.Throwable -> L96
            int r5 = r3 - r6
            r6 = 0
            p000.AbstractC7626li.m32298q0(r5, r3, r6, r4)     // Catch: java.lang.Throwable -> L96
            r0.f17380c = r5     // Catch: java.lang.Throwable -> L96
            monitor-exit(r2)
            return
        La8:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC8515yb.onDetachedFromWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f61260b.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.f61260b;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.f61280v = i;
        this.f61281w = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f61260b.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC13263th0.m34687G(this.f61259a.m35082c(), null, null, new C8313vb(z, this, IK1.m3462J(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.f61260b.isNestedScrollingEnabled()) {
            return false;
        }
        AbstractC13263th0.m34687G(this.f61259a.m35082c(), null, null, new C8378wb(this, IK1.m3462J(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Function1 function1 = this.f61275q;
        if (function1 == null) {
            return true;
        }
        function1.invoke(rect != null ? AbstractC10369bv2.m10775N(rect) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Function1 function1 = this.f61278t;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(InterfaceC2015cR interfaceC2015cR) {
        if (interfaceC2015cR != this.f61268j) {
            this.f61268j = interfaceC2015cR;
            Function1 function1 = this.f61269k;
            if (function1 != null) {
                function1.invoke(interfaceC2015cR);
            }
        }
    }

    public final void setLifecycleOwner(XN0 xn0) {
        if (xn0 != this.f61270l) {
            this.f61270l = xn0;
            Yo2.m8700g(this, xn0);
        }
    }

    public final void setModifier(InterfaceC11202h11 interfaceC11202h11) {
        if (interfaceC11202h11 != this.f61266h) {
            this.f61266h = interfaceC11202h11;
            Function1 function1 = this.f61267i;
            if (function1 != null) {
                function1.invoke(interfaceC11202h11);
            }
        }
    }

    public final void setOnDensityChanged$ui(Function1 function1) {
        this.f61269k = function1;
    }

    public final void setOnModifierChanged$ui(Function1 function1) {
        this.f61267i = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(Function1 function1) {
        this.f61278t = function1;
    }

    public final void setRelease(InterfaceC13254te0 interfaceC13254te0) {
        this.f61265g = interfaceC13254te0;
    }

    public final void setReset(InterfaceC13254te0 interfaceC13254te0) {
        this.f61264f = interfaceC13254te0;
    }

    public final void setSavedStateRegistryOwner(HL1 hl1) {
        if (hl1 != this.f61271m) {
            this.f61271m = hl1;
            Zo2.m9068c(this, hl1);
        }
    }

    public final void setUpdate(InterfaceC13254te0 interfaceC13254te0) {
        this.f61262d = interfaceC13254te0;
        this.f61263e = true;
        this.f61276r.invoke();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
