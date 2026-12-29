package p000;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class TC1 extends ViewGroup implements InterfaceC12536pA1, InterfaceC10217az1, InterfaceC13354uB1, InterfaceC14294zz1, InterfaceC10422cD1, InterfaceC11884lB1 {
    private static final int ARRAY_CAPACITY_INCREMENT = 12;
    private static final RC1 Companion = new RC1();
    private static final ViewGroup.LayoutParams defaultLayoutParam = new ViewGroup.LayoutParams(0, 0);
    private Gn2 _drawingOrderHelper;
    private EnumC9749Uh1 _overflow;
    private boolean _removeClippedSubviews;
    private AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
    private View[] allChildren;
    private int allChildrenCount;
    private List<String> axOrderList;
    private float backfaceOpacity;
    private boolean backfaceVisible;
    private QC1 childrenLayoutChangeListener;
    private Set<Integer> childrenRemovedWhileTransitioning;
    private Rect clippingRect;
    private Rect hitSlopRect;
    private volatile boolean inSubviewClippingLoop;
    private boolean needsOffscreenAlphaCompositing;
    private InterfaceC10480ce1 onInterceptTouchEventListener;
    private final Rect overflowInset;
    private EnumC9441Op1 pointerEvents;
    private int recycleCount;

    public TC1(Context context) {
        super(context);
        this.overflowInset = new Rect();
        this.pointerEvents = EnumC9441Op1.f11162e;
        m6973e();
    }

    public static final void access$updateSubviewClipStatus(TC1 tc1, View view) {
        if (!tc1._removeClippedSubviews || tc1.getParent() == null) {
            return;
        }
        Rect rect = tc1.clippingRect;
        if (rect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        View[] viewArr = tc1.allChildren;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) != (!tc1.m6974f(view, null))) {
            tc1.inSubviewClippingLoop = true;
            int i = tc1.allChildrenCount;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= i) {
                    break;
                }
                View view2 = viewArr[i2];
                if (view2 == view) {
                    updateSubviewClipStatus$default(tc1, rect, i2, i3, null, 8, null);
                    break;
                } else {
                    if (tc1.m6974f(view2, Integer.valueOf(i2))) {
                        i3++;
                    }
                    i2++;
                }
            }
            tc1.inSubviewClippingLoop = false;
        }
    }

    private final Gn2 getDrawingOrderHelper() {
        if (this._drawingOrderHelper == null) {
            this._drawingOrderHelper = new Gn2(this);
        }
        Gn2 gn2 = this._drawingOrderHelper;
        if (gn2 != null) {
            return gn2;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    public static /* synthetic */ void updateClippingToRect$default(TC1 tc1, Rect rect, Set set, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateClippingToRect");
        }
        if ((i & 2) != 0) {
            set = null;
        }
        tc1.m6975g(rect, set);
    }

    public static /* synthetic */ void updateSubviewClipStatus$default(TC1 tc1, Rect rect, int i, int i2, Set set, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSubviewClipStatus");
        }
        if ((i3 & 8) != 0) {
            set = null;
        }
        tc1.m6976h(rect, i, i2, set);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList<View> arrayList) {
        AbstractC10379bz0.m10865q(arrayList, "outChildren");
        TC1 tc1 = (TC1) getTag(2131361848);
        List<String> list = tc1 != null ? tc1.axOrderList : null;
        List<String> list2 = this.axOrderList;
        int i = 0;
        if (list2 == null) {
            if (list == null) {
                super.addChildrenForAccessibility(arrayList);
                return;
            }
            if (!isFocusable()) {
                super.addChildrenForAccessibility(arrayList);
                return;
            }
            if (!isFocusable() || (getContentDescription() != null && !AbstractC10379bz0.m10859k(getContentDescription(), ""))) {
                if (!isFocusable() || getContentDescription() == null) {
                    return;
                }
                AbstractC10379bz0.m10859k(getContentDescription(), "");
                return;
            }
            super.addChildrenForAccessibility(arrayList);
            int childCount = getChildCount();
            while (i < childCount) {
                View childAt = getChildAt(i);
                AbstractC10379bz0.m10864p(childAt, "getChildAt(...)");
                C8364wN.m35356A(childAt, list);
                i++;
            }
            return;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (this.accessibilityStateChangeListener == null && accessibilityManager != null) {
            AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: PC1
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final void onAccessibilityStateChanged(boolean z) {
                    if (z) {
                        return;
                    }
                    TC1 tc12 = TC1.this;
                    AbstractC10379bz0.m10865q(tc12, "host");
                    int childCount2 = tc12.getChildCount();
                    for (int i2 = 0; i2 < childCount2; i2++) {
                        View childAt2 = tc12.getChildAt(i2);
                        AbstractC10379bz0.m10864p(childAt2, "getChildAt(...)");
                        C8364wN.m35365O(childAt2);
                    }
                }
            };
            accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
            this.accessibilityStateChangeListener = accessibilityStateChangeListener;
        }
        int size = list2.size();
        View[] viewArr = new View[size];
        int childCount2 = getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            C8364wN c8364wN = C8364wN.f59688k;
            View childAt2 = getChildAt(i2);
            AbstractC10379bz0.m10864p(childAt2, "getChildAt(...)");
            c8364wN.m35384o(childAt2, list2, viewArr);
        }
        while (i < size) {
            View view = viewArr[i];
            if (view != null) {
                if (view.isFocusable()) {
                    arrayList.add(view);
                } else {
                    view.addChildrenForAccessibility(arrayList);
                }
            }
            i++;
        }
    }

    public final void addViewWithSubviewClippingEnabled$ReactAndroid_release(View view, int i) {
        AbstractC10379bz0.m10865q(view, "child");
        if (!this._removeClippedSubviews) {
            throw new IllegalStateException("Check failed.");
        }
        Companion.getClass();
        view.setTag(2131362646, Boolean.TRUE);
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i2 = this.allChildrenCount;
        int length = viewArr.length;
        if (i == i2) {
            if (length == i2) {
                View[] viewArr2 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr2, 0, length);
                this.allChildren = viewArr2;
                viewArr = viewArr2;
            }
            int i3 = this.allChildrenCount;
            this.allChildrenCount = i3 + 1;
            viewArr[i3] = view;
        } else {
            if (i >= i2) {
                throw new IndexOutOfBoundsException(GD0.m2524f(i, "index=", i2, " count="));
            }
            if (length == i2) {
                View[] viewArr3 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr3, 0, i);
                System.arraycopy(viewArr, i, viewArr3, i + 1, i2 - i);
                this.allChildren = viewArr3;
                viewArr = viewArr3;
            } else {
                System.arraycopy(viewArr, i, viewArr, i + 1, i2 - i);
            }
            viewArr[i] = view;
            this.allChildrenCount++;
        }
        Rect rect = this.clippingRect;
        if (rect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        View[] viewArr4 = this.allChildren;
        if (viewArr4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.inSubviewClippingLoop = true;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            if (m6974f(viewArr4[i5], Integer.valueOf(i5))) {
                i4++;
            }
        }
        updateSubviewClipStatus$default(this, rect, i, i4, null, 8, null);
        this.inSubviewClippingLoop = false;
        view.addOnLayoutChangeListener(this.childrenLayoutChangeListener);
    }

    /* renamed from: c */
    public final void m6971c(View view, boolean z) {
        if (this.inSubviewClippingLoop) {
            Object tag = view.getTag(2131362646);
            if (!Boolean.valueOf(z).equals(tag)) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ON_VIEW_REMOVED, new ReactNoCrashSoftException("View clipping tag mismatch: tag=" + tag + " expected=" + z));
            }
        }
        if (this._removeClippedSubviews) {
            view.setTag(2131362646, Boolean.valueOf(z));
        } else {
            view.setTag(2131362646, null);
        }
    }

    public final void cleanUpAxOrderListener() {
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
        Object systemService = getContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && (accessibilityStateChangeListener = this.accessibilityStateChangeListener) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
        this.accessibilityStateChangeListener = null;
    }

    /* renamed from: d */
    public final boolean m6972d() {
        return getId() != -1 && AbstractC10351bp2.m10729a(getId()) == 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (this._overflow != EnumC9749Uh1.f15649b || getTag(2131362210) != null) {
            AbstractC8978Ga2.m2712p(this, canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        C13916xh1 c13916xh1 = EnumC9441Op1.f11158a;
        EnumC9441Op1 pointerEvents = getPointerEvents();
        c13916xh1.getClass();
        if (C13916xh1.m35822b(pointerEvents)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(23)
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        AbstractC10379bz0.m10865q(viewStructure, "structure");
        try {
            super.dispatchProvideStructure(viewStructure);
        } catch (NullPointerException e) {
            AbstractC13498v50.m35063i("ReactNative", "NullPointerException when executing dispatchProvideStructure", e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSetPressed(boolean z) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        if (Build.VERSION.SDK_INT < 29 || AbstractC10351bp2.m10730b(this) != 2 || !AbstractC1609YI.m8544z(this)) {
            super.draw(canvas);
            return;
        }
        Rect overflowInset = getOverflowInset();
        canvas.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), null);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean drawChild(android.graphics.Canvas r12, android.view.View r13, long r14) {
        /*
            r11 = this;
            java.lang.String r0 = "canvas"
            p000.AbstractC10379bz0.m10865q(r12, r0)
            java.lang.String r0 = "child"
            p000.AbstractC10379bz0.m10865q(r13, r0)
            float r0 = r13.getElevation()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L17
            r0 = r2
            goto L18
        L17:
            r0 = r1
        L18:
            if (r0 == 0) goto L1d
            p000.AbstractC1676ZI.m8943v(r12, r2)
        L1d:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            r4 = 0
            if (r2 < r3) goto L6d
            int r2 = p000.AbstractC10351bp2.m10730b(r11)
            r3 = 2
            if (r2 != r3) goto L6d
            boolean r2 = p000.AbstractC1609YI.m8544z(r11)
            if (r2 == 0) goto L6d
            r2 = 2131362333(0x7f0a021d, float:1.8344444E38)
            java.lang.Object r2 = r13.getTag(r2)
            boolean r3 = p000.BB1.m462C(r2)
            if (r3 == 0) goto L42
            android.graphics.BlendMode r4 = p000.BB1.m465b(r2)
        L42:
            if (r4 == 0) goto L6d
            android.graphics.Paint r10 = new android.graphics.Paint
            r10.<init>()
            p000.AbstractC14277zt2.m36378j(r10, r4)
            android.graphics.Rect r2 = r11.getOverflowInset()
            int r3 = r2.left
            float r6 = (float) r3
            int r3 = r2.top
            float r7 = (float) r3
            int r3 = r11.getWidth()
            int r5 = r2.right
            int r5 = -r5
            int r3 = r3 + r5
            float r8 = (float) r3
            int r3 = r11.getHeight()
            int r2 = r2.bottom
            int r2 = -r2
            int r3 = r3 + r2
            float r9 = (float) r3
            r5 = r12
            r5.saveLayer(r6, r7, r8, r9, r10)
            goto L6e
        L6d:
            r5 = r12
        L6e:
            boolean r12 = super.drawChild(r5, r13, r14)
            if (r4 == 0) goto L77
            r5.restore()
        L77:
            if (r0 == 0) goto L7c
            p000.AbstractC1676ZI.m8943v(r5, r1)
        L7c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.TC1.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }

    /* renamed from: e */
    public final void m6973e() {
        setClipChildren(false);
        this._removeClippedSubviews = false;
        this.inSubviewClippingLoop = false;
        this.allChildren = null;
        this.allChildrenCount = 0;
        this.clippingRect = null;
        setHitSlopRect(null);
        this._overflow = EnumC9749Uh1.f15649b;
        setPointerEvents(EnumC9441Op1.f11162e);
        this.childrenLayoutChangeListener = null;
        this.onInterceptTouchEventListener = null;
        this.needsOffscreenAlphaCompositing = false;
        this._drawingOrderHelper = null;
        this.backfaceOpacity = 1.0f;
        this.backfaceVisible = true;
        this.childrenRemovedWhileTransitioning = null;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.endViewTransition(view);
        Set<Integer> set = this.childrenRemovedWhileTransitioning;
        if (set != null) {
            set.remove(Integer.valueOf(view.getId()));
        }
    }

    /* renamed from: f */
    public final boolean m6974f(View view, Integer num) {
        if (view == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object tag = view.getTag(2131362646);
        if (tag != null) {
            return ((Boolean) tag).booleanValue();
        }
        ViewParent parent = view.getParent();
        Set<Integer> set = this.childrenRemovedWhileTransitioning;
        boolean z = set != null && set.contains(Integer.valueOf(view.getId()));
        if (num != null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_IS_VIEW_CLIPPED, new ReactNoCrashSoftException("View missing clipping tag: index=" + num + " parentNull=" + (parent == null) + " parentThis=" + (parent == this) + " transitioning=" + z));
        }
        if (parent == null || z) {
            return true;
        }
        if (parent == this) {
            return false;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* renamed from: g */
    public final void m6975g(Rect rect, Set set) {
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.inSubviewClippingLoop = true;
        int i = this.allChildrenCount;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            try {
                m6976h(rect, i3, i2, set);
                if (m6974f(viewArr[i3], Integer.valueOf(i3))) {
                    i2++;
                }
                if (i3 - i2 > getChildCount()) {
                    int childCount = getChildCount();
                    int i4 = this.allChildrenCount;
                    int i5 = this.recycleCount;
                    int size = set != null ? set.size() : 0;
                    StringBuilder m2533o = GD0.m2533o(i3, "Invalid clipping state. i=", i2, " clippedSoFar=", " count=");
                    AbstractC0804Lz.m4601r(childCount, i4, " allChildrenCount=", " recycleCount=", m2533o);
                    m2533o.append(i5);
                    m2533o.append("  excludedViews=");
                    m2533o.append(size);
                    throw new IllegalStateException(m2533o.toString());
                }
            } catch (IndexOutOfBoundsException e) {
                HashSet hashSet = new HashSet();
                int i6 = 0;
                for (int i7 = 0; i7 < i3; i7++) {
                    i6 += m6974f(viewArr[i7], Integer.valueOf(i7)) ? 1 : 0;
                    hashSet.add(viewArr[i7]);
                }
                int childCount2 = getChildCount();
                int i8 = this.allChildrenCount;
                int i9 = this.recycleCount;
                int size2 = hashSet.size();
                int size3 = set != null ? set.size() : 0;
                StringBuilder m2533o2 = GD0.m2533o(i3, "Invalid clipping state. i=", i2, " clippedSoFar=", " count=");
                AbstractC0804Lz.m4601r(childCount2, i8, " allChildrenCount=", " recycleCount=", m2533o2);
                AbstractC0804Lz.m4601r(i9, i6, " realClippedSoFar=", " uniqueViewsCount=", m2533o2);
                m2533o2.append(size2);
                m2533o2.append(" excludedViews=");
                m2533o2.append(size3);
                throw new IllegalStateException(m2533o2.toString(), e);
            }
        }
        this.inSubviewClippingLoop = false;
    }

    public final int getAllChildrenCount$ReactAndroid_release() {
        return this.allChildrenCount;
    }

    public final List<String> getAxOrderList() {
        return this.axOrderList;
    }

    public final View getChildAtWithSubviewClippingEnabled$ReactAndroid_release(int i) {
        if (i < 0 || i >= this.allChildrenCount) {
            return null;
        }
        View[] viewArr = this.allChildren;
        if (viewArr != null) {
            return viewArr[i];
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        UiThreadUtil.assertOnUiThread();
        return !m6972d() ? getDrawingOrderHelper().m2790a(i, i2) : i2;
    }

    @Override // p000.InterfaceC10217az1
    public void getClippingRect(Rect rect) {
        AbstractC10379bz0.m10865q(rect, "outClippingRect");
        Rect rect2 = this.clippingRect;
        if (rect2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        rect.set(rect2);
    }

    @Override // p000.InterfaceC14294zz1
    public Rect getHitSlopRect() {
        return this.hitSlopRect;
    }

    @Override // p000.InterfaceC11884lB1
    public String getOverflow() {
        EnumC9749Uh1 enumC9749Uh1 = this._overflow;
        int i = enumC9749Uh1 == null ? -1 : SC1.f13742a[enumC9749Uh1.ordinal()];
        if (i == 1) {
            return "hidden";
        }
        if (i == 2) {
            return "scroll";
        }
        if (i != 3) {
            return null;
        }
        return "visible";
    }

    @Override // p000.InterfaceC11884lB1
    public Rect getOverflowInset() {
        return this.overflowInset;
    }

    @Override // p000.InterfaceC13354uB1
    public EnumC9441Op1 getPointerEvents() {
        return this.pointerEvents;
    }

    public boolean getRemoveClippedSubviews() {
        return this._removeClippedSubviews;
    }

    @Override // p000.InterfaceC10422cD1
    public int getZIndexMappedChildIndex(int i) {
        UiThreadUtil.assertOnUiThread();
        return (m6972d() || getDrawingOrderHelper().f5246b <= 0) ? i : getDrawingOrderHelper().m2790a(getChildCount(), i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x009f, code lost:
    
        if (r10 != false) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r9v0, types: [TC1, android.view.View, android.view.ViewGroup] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6976h(android.graphics.Rect r10, int r11, int r12, java.util.Set r13) {
        /*
            r9 = this;
            com.facebook.react.bridge.UiThreadUtil.assertOnUiThread()
            android.view.View[] r0 = r9.allChildren
            r1 = 0
            if (r0 == 0) goto Lb
            r0 = r0[r11]
            goto Lc
        Lb:
            r0 = r1
        Lc:
            if (r0 == 0) goto Lbc
            int r2 = r0.getLeft()
            int r3 = r0.getTop()
            int r4 = r0.getRight()
            int r5 = r0.getBottom()
            boolean r10 = r10.intersects(r2, r3, r4, r5)
            android.view.animation.Animation r2 = r0.getAnimation()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            boolean r2 = r2.hasEnded()
            if (r2 != 0) goto L32
            r2 = r4
            goto L33
        L32:
            r2 = r3
        L33:
            if (r13 == 0) goto L45
            int r5 = r0.getId()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r13.contains(r5)
            if (r5 != r4) goto L45
            r5 = r4
            goto L46
        L45:
            r5 = r3
        L46:
            if (r13 == 0) goto L4a
            r6 = r4
            goto L4b
        L4a:
            r6 = r3
        L4b:
            r7 = 2131362646(0x7f0a0356, float:1.8345078E38)
            if (r10 != 0) goto L73
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            boolean r8 = r9.m6974f(r0, r8)
            if (r8 != 0) goto L73
            if (r2 != 0) goto L73
            android.view.View r2 = r9.getFocusedChild()
            if (r0 == r2) goto L73
            if (r5 != 0) goto L73
            RC1 r10 = p000.TC1.Companion
            r10.getClass()
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            r0.setTag(r7, r10)
            r9.removeViewInLayout(r0)
        L71:
            r6 = r4
            goto La2
        L73:
            if (r5 != 0) goto L77
            if (r10 == 0) goto L9f
        L77:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r11)
            boolean r2 = r9.m6974f(r0, r2)
            if (r2 == 0) goto L9f
            int r11 = r11 - r12
            if (r11 < 0) goto L97
            RC1 r10 = p000.TC1.Companion
            r10.getClass()
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r0.setTag(r7, r10)
            android.view.ViewGroup$LayoutParams r10 = p000.TC1.defaultLayoutParam
            r9.addViewInLayout(r0, r11, r10, r4)
            r9.invalidate()
            goto L71
        L97:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Check failed."
            r10.<init>(r11)
            throw r10
        L9f:
            if (r10 == 0) goto La2
            goto L71
        La2:
            if (r6 == 0) goto Lbb
            boolean r10 = r0 instanceof p000.InterfaceC10217az1
            if (r10 == 0) goto Lab
            r1 = r0
            az1 r1 = (p000.InterfaceC10217az1) r1
        Lab:
            if (r1 == 0) goto Lb4
            boolean r10 = r1.getRemoveClippedSubviews()
            if (r10 != r4) goto Lb4
            r3 = r4
        Lb4:
            if (r3 == 0) goto Lbb
            az1 r0 = (p000.InterfaceC10217az1) r0
            r0.updateClippingRect(r13)
        Lbb:
            return
        Lbc:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Required value was null."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.TC1.m6976h(android.graphics.Rect, int, int, java.util.Set):void");
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.needsOffscreenAlphaCompositing;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this._removeClippedSubviews) {
            updateClippingRect();
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        if (!ReactFeatureFlags.dispatchPointerEvents) {
            return super.onHoverEvent(motionEvent);
        }
        C13916xh1 c13916xh1 = EnumC9441Op1.f11158a;
        EnumC9441Op1 pointerEvents = getPointerEvents();
        c13916xh1.getClass();
        return C13916xh1.m35821a(pointerEvents);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        InterfaceC10480ce1 interfaceC10480ce1 = this.onInterceptTouchEventListener;
        if (interfaceC10480ce1 == null || (i = ((C9730Tz0) interfaceC10480ce1).f15104a) == -1 || motionEvent.getAction() == 1 || getId() != i) {
            C13916xh1 c13916xh1 = EnumC9441Op1.f11158a;
            EnumC9441Op1 pointerEvents = getPointerEvents();
            c13916xh1.getClass();
            if (C13916xh1.m35822b(pointerEvents)) {
                return super.onInterceptTouchEvent(motionEvent);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AbstractC13100sh0.m34367o(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this._removeClippedSubviews) {
            updateClippingRect();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "event");
        C13916xh1 c13916xh1 = EnumC9441Op1.f11158a;
        EnumC9441Op1 pointerEvents = getPointerEvents();
        c13916xh1.getClass();
        return C13916xh1.m35821a(pointerEvents);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        AbstractC10379bz0.m10865q(view, "child");
        UiThreadUtil.assertOnUiThread();
        m6971c(view, false);
        if (m6972d()) {
            setChildrenDrawingOrderEnabled(false);
        } else {
            Gn2 drawingOrderHelper = getDrawingOrderHelper();
            drawingOrderHelper.getClass();
            ViewGroupManager.Companion.getClass();
            if (Hn2.m3323a(view) != null) {
                drawingOrderHelper.f5246b++;
            }
            drawingOrderHelper.f5247c = null;
            setChildrenDrawingOrderEnabled(getDrawingOrderHelper().f5246b > 0);
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        AbstractC10379bz0.m10865q(view, "child");
        UiThreadUtil.assertOnUiThread();
        m6971c(view, true);
        if (m6972d()) {
            setChildrenDrawingOrderEnabled(false);
        } else {
            Gn2 drawingOrderHelper = getDrawingOrderHelper();
            drawingOrderHelper.getClass();
            ViewGroupManager.Companion.getClass();
            if (Hn2.m3323a(view) != null) {
                drawingOrderHelper.f5246b--;
            }
            drawingOrderHelper.f5247c = null;
            setChildrenDrawingOrderEnabled(getDrawingOrderHelper().f5246b > 0);
        }
        if (view.getParent() != null) {
            int id = view.getId();
            if (this.childrenRemovedWhileTransitioning == null) {
                this.childrenRemovedWhileTransitioning = new LinkedHashSet();
            }
            Set<Integer> set = this.childrenRemovedWhileTransitioning;
            if (set != null) {
                set.add(Integer.valueOf(id));
            }
        }
        super.onViewRemoved(view);
    }

    public void recycleView$ReactAndroid_release() {
        QC1 qc1;
        this.recycleCount++;
        View[] viewArr = this.allChildren;
        if (viewArr != null && (qc1 = this.childrenLayoutChangeListener) != null) {
            if (qc1 != null) {
                qc1.f12327a = null;
            }
            int i = this.allChildrenCount;
            for (int i2 = 0; i2 < i; i2++) {
                View view = viewArr[i2];
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
                }
            }
        }
        m6973e();
        getOverflowInset().setEmpty();
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            AbstractC10379bz0.m10863o(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
        super.setBackground(null);
        setPointerEvents(EnumC9441Op1.f11162e);
    }

    public final void removeAllViewsWithSubviewClippingEnabled$ReactAndroid_release() {
        if (!this._removeClippedSubviews) {
            throw new IllegalStateException("Check failed.");
        }
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i = this.allChildrenCount;
        for (int i2 = 0; i2 < i; i2++) {
            View view = viewArr[i2];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
            }
        }
        removeAllViewsInLayout();
        this.allChildrenCount = 0;
    }

    public final void removeViewWithSubviewClippingEnabled$ReactAndroid_release(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        UiThreadUtil.assertOnUiThread();
        if (!this._removeClippedSubviews) {
            throw new IllegalStateException("Check failed.");
        }
        View[] viewArr = this.allChildren;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
        int i = this.allChildrenCount;
        View[] viewArr2 = this.allChildren;
        if (viewArr2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                i2 = -1;
                break;
            } else if (viewArr2[i2] == view) {
                break;
            } else {
                i2++;
            }
        }
        if (!m6974f(viewArr[i2], Integer.valueOf(i2))) {
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                if (m6974f(viewArr[i4], Integer.valueOf(i4))) {
                    i3++;
                }
            }
            removeViewsInLayout(i2 - i3, 1);
            invalidate();
        }
        View[] viewArr3 = this.allChildren;
        if (viewArr3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i5 = this.allChildrenCount;
        if (i2 == i5 - 1) {
            int i6 = i5 - 1;
            this.allChildrenCount = i6;
            viewArr3[i6] = null;
        } else {
            if (i2 < 0 || i2 >= i5) {
                throw new IndexOutOfBoundsException();
            }
            System.arraycopy(viewArr3, i2 + 1, viewArr3, i2, (i5 - i2) - 1);
            int i7 = this.allChildrenCount - 1;
            this.allChildrenCount = i7;
            viewArr3[i7] = null;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    @SuppressLint({"MissingSuperCall"})
    public void requestLayout() {
    }

    public final void setAxOrderList(List<String> list) {
        this.axOrderList = list;
    }

    public final void setBackfaceVisibility(String str) {
        AbstractC10379bz0.m10865q(str, "backfaceVisibility");
        this.backfaceVisible = "visible".equals(str);
        setBackfaceVisibilityDependantOpacity();
    }

    public final void setBackfaceVisibilityDependantOpacity() {
        if (this.backfaceVisible) {
            setAlpha(this.backfaceOpacity);
            return;
        }
        float rotationX = getRotationX();
        float rotationY = getRotationY();
        if (rotationX < -90.0f || rotationX >= 90.0f || rotationY < -90.0f || rotationY >= 90.0f) {
            setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            setAlpha(this.backfaceOpacity);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        AbstractC8978Ga2.m2699h0(this, Integer.valueOf(i));
    }

    public final void setBorderColor(int i, Integer num) {
        AbstractC8978Ga2.m2701j0(this, (EnumC10453cT0) EnumC10453cT0.f22529o.get(i), num);
    }

    @InterfaceC7607lR
    public final void setBorderRadius(float f) {
        AbstractC8978Ga2.m2703k0(this, EnumC0252Dp.f2938a, Float.isNaN(f) ? null : new C11257hN0(f, EnumC11420iN0.f47086a));
    }

    public final void setBorderStyle(String str) {
        EnumC0452Gp enumC0452Gp;
        if (str != null) {
            EnumC0452Gp.f5279a.getClass();
            enumC0452Gp = W81.m7857l(str);
        } else {
            enumC0452Gp = null;
        }
        AbstractC8978Ga2.m2705l0(this, enumC0452Gp);
    }

    public final void setBorderWidth(int i, float f) {
        AbstractC8978Ga2.m2707m0(this, (EnumC10453cT0) EnumC10453cT0.f22529o.get(i), Float.valueOf(AbstractC13263th0.m34702W(f)));
    }

    public void setHitSlopRect(Rect rect) {
        this.hitSlopRect = rect;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean z) {
        this.needsOffscreenAlphaCompositing = z;
    }

    @Override // p000.InterfaceC12536pA1
    public void setOnInterceptTouchEventListener(InterfaceC10480ce1 interfaceC10480ce1) {
        AbstractC10379bz0.m10865q(interfaceC10480ce1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onInterceptTouchEventListener = interfaceC10480ce1;
    }

    public final void setOpacityIfPossible(float f) {
        this.backfaceOpacity = f;
        setBackfaceVisibilityDependantOpacity();
    }

    public void setOverflow(String str) {
        EnumC9749Uh1 m7067d;
        if (str == null) {
            m7067d = EnumC9749Uh1.f15649b;
        } else {
            EnumC9749Uh1.f15648a.getClass();
            m7067d = C9695Th1.m7067d(str);
        }
        this._overflow = m7067d;
        invalidate();
    }

    @Override // p000.InterfaceC11884lB1
    public void setOverflowInset(int i, int i2, int i3, int i4) {
        if (AbstractC1609YI.m8544z(this) && (getOverflowInset().left != i || getOverflowInset().top != i2 || getOverflowInset().right != i3 || getOverflowInset().bottom != i4)) {
            invalidate();
        }
        getOverflowInset().set(i, i2, i3, i4);
    }

    public void setPointerEvents(EnumC9441Op1 enumC9441Op1) {
        AbstractC10379bz0.m10865q(enumC9441Op1, "<set-?>");
        this.pointerEvents = enumC9441Op1;
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (z == this._removeClippedSubviews) {
            return;
        }
        this._removeClippedSubviews = z;
        this.childrenRemovedWhileTransitioning = null;
        if (z) {
            Rect rect = new Rect();
            AbstractC10380bz1.m10875a(this, rect);
            this.clippingRect = rect;
            int childCount = getChildCount();
            this.allChildrenCount = childCount;
            View[] viewArr = new View[Math.max(12, childCount)];
            QC1 qc1 = new QC1();
            qc1.f12327a = this;
            this.childrenLayoutChangeListener = qc1;
            int i = this.allChildrenCount;
            for (int i2 = 0; i2 < i; i2++) {
                View childAt = getChildAt(i2);
                viewArr[i2] = childAt;
                childAt.addOnLayoutChangeListener(this.childrenLayoutChangeListener);
                Companion.getClass();
                childAt.setTag(2131362646, Boolean.FALSE);
            }
            this.allChildren = viewArr;
            updateClippingRect();
            return;
        }
        View[] viewArr2 = this.allChildren;
        if (viewArr2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (this.childrenLayoutChangeListener == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i3 = this.allChildrenCount;
        for (int i4 = 0; i4 < i3; i4++) {
            View view = viewArr2[i4];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.childrenLayoutChangeListener);
            }
        }
        Rect rect2 = this.clippingRect;
        if (rect2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        getDrawingRect(rect2);
        updateClippingToRect$default(this, rect2, null, 2, null);
        this.allChildren = null;
        this.clippingRect = null;
        this.allChildrenCount = 0;
        this.childrenLayoutChangeListener = null;
    }

    @InterfaceC7607lR
    public final void setTranslucentBackgroundDrawable(Drawable drawable) {
        AbstractC8978Ga2.m2711o0(this, drawable);
    }

    public void updateClippingRect() {
        updateClippingRect(null);
    }

    @Override // p000.InterfaceC10422cD1
    public void updateDrawingOrder() {
        if (m6972d()) {
            return;
        }
        getDrawingOrderHelper().m2791b();
        setChildrenDrawingOrderEnabled(getDrawingOrderHelper().f5246b > 0);
        invalidate();
    }

    @Override // p000.InterfaceC10217az1
    public void updateClippingRect(Set<Integer> set) {
        if (this._removeClippedSubviews) {
            Rect rect = this.clippingRect;
            if (rect == null) {
                throw new IllegalStateException("Required value was null.");
            }
            AbstractC10380bz1.m10875a(this, rect);
            m6975g(rect, set);
        }
    }

    @InterfaceC7607lR
    public final void setBorderRadius(float f, int i) {
        AbstractC8978Ga2.m2703k0(this, (EnumC0252Dp) EnumC0252Dp.f2944g.get(i), Float.isNaN(f) ? null : new C11257hN0(f, EnumC11420iN0.f47086a));
    }

    public final void setBorderRadius(EnumC0252Dp enumC0252Dp, C11257hN0 c11257hN0) {
        AbstractC10379bz0.m10865q(enumC0252Dp, "property");
        AbstractC8978Ga2.m2703k0(this, enumC0252Dp, c11257hN0);
    }
}
