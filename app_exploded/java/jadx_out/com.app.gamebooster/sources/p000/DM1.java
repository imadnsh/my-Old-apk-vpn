package p000;

import android.app.Activity;
import android.graphics.Paint;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DM1 extends AbstractC13987y50 implements JM1, InterfaceC13088sd0 {

    /* renamed from: A */
    public boolean f2599A;

    /* renamed from: B */
    public boolean f2600B;

    /* renamed from: C */
    public NM1 f2601C;

    /* renamed from: D */
    public String f2602D;

    /* renamed from: E */
    public Boolean f2603E;

    /* renamed from: F */
    public Boolean f2604F;

    /* renamed from: G */
    public boolean f2605G;

    /* renamed from: e */
    public final S92 f2606e;

    /* renamed from: f */
    public boolean f2607f;

    /* renamed from: g */
    public SM1 f2608g;

    /* renamed from: h */
    public HM1 f2609h;

    /* renamed from: i */
    public EnumC14029yM1 f2610i;

    /* renamed from: j */
    public boolean f2611j;

    /* renamed from: k */
    public BM1 f2612k;

    /* renamed from: l */
    public EnumC14191zM1 f2613l;

    /* renamed from: m */
    public AM1 f2614m;

    /* renamed from: n */
    public Integer f2615n;

    /* renamed from: o */
    public String f2616o;

    /* renamed from: p */
    public Boolean f2617p;

    /* renamed from: q */
    public boolean f2618q;

    /* renamed from: r */
    public boolean f2619r;

    /* renamed from: s */
    public float f2620s;

    /* renamed from: t */
    public boolean f2621t;

    /* renamed from: u */
    public MT1 f2622u;

    /* renamed from: v */
    public int f2623v;

    /* renamed from: w */
    public int f2624w;

    /* renamed from: x */
    public boolean f2625x;

    /* renamed from: y */
    public float f2626y;

    /* renamed from: z */
    public boolean f2627z;

    public DM1(S92 s92) {
        super(s92);
        this.f2606e = s92;
        this.f2612k = BM1.f1005a;
        this.f2613l = EnumC14191zM1.f61798b;
        this.f2614m = AM1.f193a;
        this.f2621t = true;
        this.f2622u = new MT1(Uv2.m7483R(Double.valueOf(1.0d)));
        this.f2623v = -1;
        this.f2625x = true;
        this.f2626y = 24.0f;
        this.f2599A = true;
        setLayoutParams(new WindowManager.LayoutParams(2));
        this.f2605G = true;
    }

    /* renamed from: b */
    public static void m1503b(ViewGroup viewGroup) {
        int i = 0;
        while (true) {
            if (!(i < viewGroup.getChildCount())) {
                return;
            }
            int i2 = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            viewGroup.endViewTransition(childAt);
            if (childAt instanceof C10442cN1) {
                m1503b(((C10442cN1) childAt).getToolbar());
            }
            if (childAt instanceof ViewGroup) {
                m1503b((ViewGroup) childAt);
            }
            i = i2;
        }
    }

    /* renamed from: c */
    public static boolean m1504c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof WebView) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && m1504c((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final void m1505d(boolean z) {
        if (Cg2.m1347s0(this) && (this.f2609h instanceof WM1)) {
            if (Cg2.m1316c0(this)) {
                requestLayout();
            }
            if (z) {
                m35981a(getWidth(), getHeight(), getTop());
            }
            NM1 nm1 = this.f2601C;
            if (nm1 != null) {
                getLeft();
                getTop();
                getRight();
                getBottom();
                HM1 hm1 = this.f2609h;
                AbstractC10379bz0.m10862n(hm1);
                nm1.m4967m(hm1.getHeight());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        AbstractC10379bz0.m10865q(sparseArray, "container");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        AbstractC10379bz0.m10865q(sparseArray, "container");
    }

    /* renamed from: e */
    public final void m1506e() {
        m35981a(getWidth(), getHeight(), getTop() + ((int) getTranslationY()));
    }

    /* renamed from: f */
    public final int m1507f(float f, int i) {
        KT1 kt1;
        Integer m4131e;
        int intValue;
        AbstractComponentCallbacksC1822o fragment = getFragment();
        return (fragment == null || (kt1 = ((C10116aN1) fragment).f20004r) == null || (m4131e = kt1.m4131e()) == null || i <= (intValue = (int) (((float) m4131e.intValue()) + f))) ? i : intValue;
    }

    /* renamed from: g */
    public final void m1508g(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if ((viewGroup instanceof AbstractC11375i42) && (childAt instanceof ImageView)) {
                    viewGroup.addView(new View(getContext()), i);
                } else if (childAt != null) {
                    viewGroup.startViewTransition(childAt);
                }
                if (childAt instanceof C10442cN1) {
                    m1508g(((C10442cN1) childAt).getToolbar());
                }
                if (childAt instanceof ViewGroup) {
                    m1508g((ViewGroup) childAt);
                }
            }
        }
    }

    public final EnumC14029yM1 getActivityState() {
        return this.f2610i;
    }

    @Override // p000.InterfaceC13088sd0
    public AbstractComponentCallbacksC1822o getAssociatedFragment() {
        return getFragment();
    }

    public final HM1 getContainer() {
        return this.f2609h;
    }

    public final KM1 getContentWrapper() {
        Object obj;
        C6732i1 c6732i1 = new C6732i1(this, 10);
        while (true) {
            if (!c6732i1.hasNext()) {
                obj = null;
                break;
            }
            obj = c6732i1.next();
            if (((View) obj) instanceof KM1) {
                break;
            }
        }
        if (obj instanceof KM1) {
            return (KM1) obj;
        }
        return null;
    }

    public final NM1 getFooter() {
        return this.f2601C;
    }

    public final AbstractComponentCallbacksC1822o getFragment() {
        SM1 sm1 = this.f2608g;
        if (sm1 != null) {
            return (RM1) sm1;
        }
        return null;
    }

    public final SM1 getFragmentWrapper() {
        return this.f2608g;
    }

    public final C10442cN1 getHeaderConfig() {
        Object obj;
        C6732i1 c6732i1 = new C6732i1(this, 10);
        while (true) {
            if (!c6732i1.hasNext()) {
                obj = null;
                break;
            }
            obj = c6732i1.next();
            if (((View) obj) instanceof C10442cN1) {
                break;
            }
        }
        if (obj instanceof C10442cN1) {
            return (C10442cN1) obj;
        }
        return null;
    }

    public final boolean getInsetsApplied() {
        return this.f2607f;
    }

    public final boolean getNativeBackButtonDismissalEnabled() {
        return this.f2605G;
    }

    public final S92 getReactContext() {
        return this.f2606e;
    }

    public final EventDispatcher getReactEventDispatcher() {
        return LV1.m4412z(this.f2606e, getId());
    }

    public final EnumC14191zM1 getReplaceAnimation() {
        return this.f2613l;
    }

    public final String getScreenId() {
        return this.f2616o;
    }

    public final Integer getScreenOrientation() {
        return this.f2615n;
    }

    public final BottomSheetBehavior<DM1> getSheetBehavior() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        C1017PF c1017pf = layoutParams instanceof C1017PF ? (C1017PF) layoutParams : null;
        AbstractC0822MF abstractC0822MF = c1017pf != null ? c1017pf.f11431a : null;
        if (abstractC0822MF instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) abstractC0822MF;
        }
        return null;
    }

    public final boolean getSheetClosesOnTouchOutside() {
        return this.f2625x;
    }

    public final float getSheetCornerRadius() {
        return this.f2620s;
    }

    public final boolean getSheetDefaultResizeAnimationEnabled() {
        return this.f2599A;
    }

    public final MT1 getSheetDetents() {
        return this.f2622u;
    }

    public final float getSheetElevation() {
        return this.f2626y;
    }

    public final boolean getSheetExpandsWhenScrolledToEdge() {
        return this.f2621t;
    }

    public final int getSheetInitialDetentIndex() {
        return this.f2624w;
    }

    public final int getSheetLargestUndimmedDetentIndex() {
        return this.f2623v;
    }

    public final boolean getSheetShouldOverflowTopInset() {
        return this.f2627z;
    }

    public final boolean getShouldTriggerPostponedTransitionAfterLayout() {
        return this.f2600B;
    }

    public final AM1 getStackAnimation() {
        return this.f2614m;
    }

    public final BM1 getStackPresentation() {
        return this.f2612k;
    }

    public final String getStatusBarStyle() {
        return this.f2602D;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.f2607f = true;
        return super.onApplyWindowInsets(windowInsets);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        AbstractComponentCallbacksC1822o fragment;
        KT1 kt1;
        super.onAttachedToWindow();
        if (!Cg2.m1347s0(this) || (fragment = getFragment()) == null || (kt1 = ((C10116aN1) fragment).f20004r) == null) {
            return;
        }
        C9994Yw0 c9994Yw0 = C9994Yw0.f18916a;
        C9994Yw0.f18917b.add(kt1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C10442cN1 headerConfig;
        C10442cN1 headerConfig2;
        Window window;
        if (z && (this.f2609h instanceof WM1) && !Cg2.m1347s0(this)) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.f2607f || (headerConfig = getHeaderConfig()) == null || headerConfig.f22456i || (headerConfig2 = getHeaderConfig()) == null || headerConfig2.f22457j) {
                m35981a(i5, i6, i2);
                return;
            }
            Activity currentActivity = this.f2606e.f13719a.getCurrentActivity();
            View decorView = (currentActivity == null || (window = currentActivity.getWindow()) == null) ? null : window.getDecorView();
            if (decorView == null) {
                throw new IllegalArgumentException("[RNScreens] DecorView is required for applying inset correction, but was null.");
            }
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            Qt2 m33688a = AbstractC12794qn2.m33688a(decorView);
            int i7 = m33688a == null ? 0 : m33688a.f12764a.mo2445g(647).f14253b;
            m35981a(i5, i6 - i7, i2 + i7);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Cg2.m1347s0(this)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setActivityState(EnumC14029yM1 enumC14029yM1) {
        AbstractC10379bz0.m10865q(enumC14029yM1, "activityState");
        EnumC14029yM1 enumC14029yM12 = this.f2610i;
        if (enumC14029yM1 == enumC14029yM12) {
            return;
        }
        if ((this.f2609h instanceof WM1) && enumC14029yM12 != null && enumC14029yM1.compareTo(enumC14029yM12) < 0) {
            throw new IllegalStateException("[RNScreens] activityState can only progress in NativeStack");
        }
        this.f2610i = enumC14029yM1;
        HM1 hm1 = this.f2609h;
        if (hm1 != null) {
            hm1.f5673d = true;
            hm1.m3075g();
        }
    }

    public final void setBeingRemoved(boolean z) {
        this.f2618q = z;
    }

    public final void setContainer(HM1 hm1) {
        this.f2609h = hm1;
    }

    public final void setFooter(NM1 nm1) {
        BottomSheetBehavior<DM1> sheetBehavior;
        if (nm1 == null && this.f2601C != null) {
            BottomSheetBehavior<DM1> sheetBehavior2 = getSheetBehavior();
            if (sheetBehavior2 != null) {
                NM1 nm12 = this.f2601C;
                AbstractC10379bz0.m10862n(nm12);
                if (nm12.f10091f) {
                    sheetBehavior2.f26995Z.remove(nm12.f10092g);
                    nm12.f10091f = false;
                }
            }
        } else if (nm1 != null && (sheetBehavior = getSheetBehavior()) != null) {
            nm1.m4968n(sheetBehavior);
        }
        this.f2601C = nm1;
    }

    public final void setFragmentWrapper(SM1 sm1) {
        this.f2608g = sm1;
    }

    public final void setGestureEnabled(boolean z) {
    }

    public final void setInsetsApplied(boolean z) {
        this.f2607f = z;
    }

    @Override // android.view.View
    public final void setLayerType(int i, Paint paint) {
    }

    public final void setNativeBackButtonDismissalEnabled(boolean z) {
        this.f2605G = z;
    }

    public final void setNavigationBarHidden(Boolean bool) {
        if (bool != null) {
            AbstractC0677K8.f7693v = true;
        }
        this.f2604F = bool;
        SM1 sm1 = this.f2608g;
        if (sm1 != null) {
            AbstractC0677K8.m4041p0(this, ((RM1) sm1).m6352l());
        }
    }

    public final void setReplaceAnimation(EnumC14191zM1 enumC14191zM1) {
        AbstractC10379bz0.m10865q(enumC14191zM1, "<set-?>");
        this.f2613l = enumC14191zM1;
    }

    public final void setScreenId(String str) {
        this.f2616o = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002f, code lost:
    
        if (r4.equals("portrait_up") == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setScreenOrientation(java.lang.String r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L6
            r4 = 0
            r3.f2615n = r4
            return
        L6:
            r0 = 1
            p000.AbstractC0677K8.f7691t = r0
            int r1 = r4.hashCode()
            r2 = -1
            switch(r1) {
                case -1894896954: goto L54;
                case 96673: goto L48;
                case 729267099: goto L3d;
                case 1430647483: goto L32;
                case 1651658175: goto L29;
                case 1730732811: goto L1d;
                case 2118770584: goto L12;
                default: goto L11;
            }
        L11:
            goto L5c
        L12:
            java.lang.String r0 = "landscape_right"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L1b
            goto L5c
        L1b:
            r0 = 0
            goto L60
        L1d:
            java.lang.String r0 = "landscape_left"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L26
            goto L5c
        L26:
            r0 = 8
            goto L60
        L29:
            java.lang.String r1 = "portrait_up"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L60
            goto L5c
        L32:
            java.lang.String r0 = "landscape"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L3b
            goto L5c
        L3b:
            r0 = 6
            goto L60
        L3d:
            java.lang.String r0 = "portrait"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L46
            goto L5c
        L46:
            r0 = 7
            goto L60
        L48:
            java.lang.String r0 = "all"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L51
            goto L5c
        L51:
            r0 = 10
            goto L60
        L54:
            java.lang.String r0 = "portrait_down"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L5e
        L5c:
            r0 = r2
            goto L60
        L5e:
            r0 = 9
        L60:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            r3.f2615n = r4
            SM1 r4 = r3.f2608g
            if (r4 == 0) goto L88
            RM1 r4 = (p000.RM1) r4
            android.app.Activity r4 = r4.m6352l()
            if (r4 != 0) goto L73
            goto L88
        L73:
            CM1 r0 = p000.CM1.f1818a
            DM1 r0 = p000.AbstractC0677K8.m4005C(r3, r0)
            if (r0 == 0) goto L85
            java.lang.Integer r0 = r0.getScreenOrientation()
            if (r0 == 0) goto L85
            int r2 = r0.intValue()
        L85:
            r4.setRequestedOrientation(r2)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.DM1.setScreenOrientation(java.lang.String):void");
    }

    public final void setSheetClosesOnTouchOutside(boolean z) {
        this.f2625x = z;
    }

    public final void setSheetCornerRadius(float f) {
        if (this.f2620s == f) {
            return;
        }
        this.f2620s = f;
        this.f2619r = true;
    }

    public final void setSheetDefaultResizeAnimationEnabled(boolean z) {
        this.f2599A = z;
    }

    public final void setSheetDetents(MT1 mt1) {
        AbstractC10379bz0.m10865q(mt1, "<set-?>");
        this.f2622u = mt1;
    }

    public final void setSheetElevation(float f) {
        this.f2626y = f;
    }

    public final void setSheetExpandsWhenScrolledToEdge(boolean z) {
        this.f2621t = z;
    }

    public final void setSheetGrabberVisible(boolean z) {
    }

    public final void setSheetInitialDetentIndex(int i) {
        this.f2624w = i;
    }

    public final void setSheetLargestUndimmedDetentIndex(int i) {
        this.f2623v = i;
    }

    public final void setSheetShouldOverflowTopInset(boolean z) {
        this.f2627z = z;
    }

    public final void setShouldTriggerPostponedTransitionAfterLayout(boolean z) {
        this.f2600B = z;
    }

    public final void setStackAnimation(AM1 am1) {
        AbstractC10379bz0.m10865q(am1, "<set-?>");
        this.f2614m = am1;
    }

    public final void setStackPresentation(BM1 bm1) {
        AbstractC10379bz0.m10865q(bm1, "<set-?>");
        this.f2612k = bm1;
    }

    public final void setStatusBarAnimated(Boolean bool) {
        this.f2617p = bool;
    }

    public final void setStatusBarHidden(Boolean bool) {
        if (bool != null) {
            AbstractC0677K8.f7692u = true;
        }
        this.f2603E = bool;
        SM1 sm1 = this.f2608g;
        if (sm1 != null) {
            AbstractC0677K8.m4038n0(this, ((RM1) sm1).m6352l());
        }
    }

    public final void setStatusBarStyle(String str) {
        if (str != null) {
            AbstractC0677K8.f7692u = true;
        }
        this.f2602D = str;
        SM1 sm1 = this.f2608g;
        if (sm1 != null) {
            RM1 rm1 = (RM1) sm1;
            AbstractC0677K8.m4045s0(this, rm1.m6352l(), rm1.m6353m());
        }
    }

    public final void setTransitioning(boolean z) {
        if (this.f2611j == z) {
            return;
        }
        this.f2611j = z;
        boolean m1504c = m1504c(this);
        if (!m1504c || getLayerType() == 2) {
            super.setLayerType((!z || m1504c) ? 0 : 2, null);
        }
    }
}
