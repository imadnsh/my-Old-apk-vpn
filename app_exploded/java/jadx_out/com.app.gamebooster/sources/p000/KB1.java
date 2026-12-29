package p000;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class KB1 extends ScrollView implements InterfaceC10217az1, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, InterfaceC13804wy1, InterfaceC11884lB1, TB1, VB1, RB1, SB1, UB1 {

    /* renamed from: J */
    public static Field f7730J;

    /* renamed from: K */
    public static boolean f7731K;

    /* renamed from: A */
    public InterfaceC13159t02 f7732A;

    /* renamed from: B */
    public final YB1 f7733B;

    /* renamed from: C */
    public final ObjectAnimator f7734C;

    /* renamed from: D */
    public EnumC9441Op1 f7735D;

    /* renamed from: E */
    public long f7736E;

    /* renamed from: F */
    public int f7737F;

    /* renamed from: G */
    public C12743qV0 f7738G;

    /* renamed from: H */
    public int f7739H;

    /* renamed from: I */
    public int f7740I;

    /* renamed from: a */
    public final C11459ie1 f7741a;

    /* renamed from: b */
    public final OverScroller f7742b;

    /* renamed from: c */
    public final C13443um2 f7743c;

    /* renamed from: d */
    public final Rect f7744d;

    /* renamed from: e */
    public final Rect f7745e;

    /* renamed from: f */
    public boolean f7746f;

    /* renamed from: g */
    public Rect f7747g;

    /* renamed from: h */
    public EnumC9749Uh1 f7748h;

    /* renamed from: i */
    public boolean f7749i;

    /* renamed from: j */
    public boolean f7750j;

    /* renamed from: k */
    public RunnableC8813Cz1 f7751k;

    /* renamed from: l */
    public boolean f7752l;

    /* renamed from: m */
    public boolean f7753m;

    /* renamed from: n */
    public boolean f7754n;

    /* renamed from: o */
    public ColorDrawable f7755o;

    /* renamed from: p */
    public int f7756p;

    /* renamed from: q */
    public boolean f7757q;

    /* renamed from: r */
    public int f7758r;

    /* renamed from: s */
    public List f7759s;

    /* renamed from: t */
    public boolean f7760t;

    /* renamed from: u */
    public boolean f7761u;

    /* renamed from: v */
    public int f7762v;

    /* renamed from: w */
    public View f7763w;

    /* renamed from: x */
    public ReadableMap f7764x;

    /* renamed from: y */
    public int f7765y;

    /* renamed from: z */
    public int f7766z;

    public KB1(S92 s92) {
        super(s92);
        this.f7741a = new C11459ie1();
        this.f7743c = new C13443um2();
        this.f7744d = new Rect();
        this.f7745e = new Rect();
        this.f7748h = EnumC9749Uh1.f15651d;
        this.f7750j = false;
        this.f7753m = true;
        this.f7756p = 0;
        this.f7757q = false;
        this.f7758r = 0;
        this.f7760t = true;
        this.f7761u = true;
        this.f7762v = 0;
        this.f7764x = null;
        this.f7765y = -1;
        this.f7766z = -1;
        this.f7732A = null;
        this.f7733B = new YB1();
        this.f7734C = ObjectAnimator.ofInt(this, "scrollY", 0, 0);
        this.f7735D = EnumC9441Op1.f11162e;
        this.f7736E = 0L;
        this.f7737F = 0;
        this.f7738G = null;
        this.f7739H = 0;
        this.f7740I = 0;
        this.f7742b = getOverScrollerFromParent();
        setOnHierarchyChangeListener(this);
        setScrollBarStyle(33554432);
        setClipChildren(false);
        AbstractC13935xn2.m35857q(this, new LB1());
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private int getMaxScrollY() {
        View view = this.f7763w;
        return Math.max(0, (view == null ? 0 : view.getHeight()) - ((getHeight() - getPaddingBottom()) - getPaddingTop()));
    }

    private int getSnapInterval() {
        int i = this.f7758r;
        return i != 0 ? i : getHeight();
    }

    @Override // p000.UB1
    /* renamed from: a */
    public final void mo1679a(int i, int i2) {
        scrollTo(i, i2);
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f7742b;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currY = overScroller.getCurrY();
        boolean computeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!computeScrollOffset) {
            scrollTo(getScrollX(), (overScroller.getCurrX() - currY) + i2);
            return;
        }
        this.f7742b.fling(getScrollX(), i2, 0, (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalY() - overScroller.getStartY())), 0, 0, 0, Integer.MAX_VALUE);
    }

    @Override // p000.UB1
    /* renamed from: b */
    public final void mo1680b(int i, int i2) {
        AbstractC10256bC1.m10627k(this, i, i2);
        if (m4089i()) {
            this.f7765y = -1;
            this.f7766z = -1;
        } else {
            this.f7765y = i;
            this.f7766z = i2;
        }
    }

    @Override // p000.InterfaceC13804wy1
    /* renamed from: c */
    public final boolean mo1681c(View view) {
        Rect rect = this.f7744d;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        view.getDrawingRect(rect);
        return computeScrollDeltaToGetChildRectOnScreen != 0 && Math.abs(computeScrollDeltaToGetChildRectOnScreen) < rect.width();
    }

    @Override // p000.RB1
    /* renamed from: d */
    public final void mo1682d(int i, int i2) {
        ObjectAnimator objectAnimator = this.f7734C;
        objectAnimator.cancel();
        int m10622f = AbstractC10256bC1.m10622f(getContext());
        objectAnimator.setDuration(m10622f).setIntValues(i, i2);
        objectAnimator.start();
        if (this.f7754n) {
            AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59027e, 0, m10622f > 0 ? (i2 - i) / m10622f : 0);
            getFlingAnimator().addListener(new C10093aC1(this, 0));
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        EnumC9441Op1 enumC9441Op1 = this.f7735D;
        EnumC9441Op1.f11158a.getClass();
        if (C13916xh1.m35822b(enumC9441Op1)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.f7756p != 0) {
            View contentView = getContentView();
            if (this.f7755o != null && contentView != null && contentView.getBottom() < getHeight()) {
                this.f7755o.setBounds(0, contentView.getBottom(), getWidth(), getHeight());
                this.f7755o.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    /* renamed from: e */
    public final void m4085e() {
        awakenScrollBars();
    }

    @Override // android.widget.ScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f7753m || !(keyCode == 19 || keyCode == 20)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    /* renamed from: f */
    public final void m4086f(int i) {
        int floor;
        int min;
        int i2;
        int i3;
        int top;
        int top2;
        int height;
        OverScroller overScroller;
        int i4 = i;
        if (getChildCount() <= 0) {
            return;
        }
        int i5 = 1;
        if (this.f7758r == 0 && this.f7759s == null && this.f7762v == 0) {
            double snapInterval = getSnapInterval();
            double m10623g = AbstractC10256bC1.m10623g(this, getScrollY(), getReactScrollViewScrollState().f18339a.y, i4);
            double m4090j = m4090j(i);
            double d = m10623g / snapInterval;
            int floor2 = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            int round = (int) Math.round(d);
            int round2 = (int) Math.round(m4090j / snapInterval);
            if (i4 > 0 && ceil == floor2) {
                ceil++;
            } else if (i4 < 0 && floor2 == ceil) {
                floor2--;
            }
            if (i4 > 0 && round < ceil && round2 > floor2) {
                round = ceil;
            } else if (i4 < 0 && round > floor2 && round2 < ceil) {
                round = floor2;
            }
            double d2 = round * snapInterval;
            if (d2 != m10623g) {
                this.f7746f = true;
                mo1680b(getScrollX(), (int) d2);
                return;
            }
            return;
        }
        boolean z = getFlingAnimator() != this.f7734C;
        int maxScrollY = getMaxScrollY();
        int m4090j2 = m4090j(i);
        if (this.f7757q) {
            m4090j2 = getScrollY();
        }
        int height2 = (getHeight() - getPaddingBottom()) - getPaddingTop();
        List list = this.f7759s;
        if (list != null) {
            i3 = ((Integer) list.get(0)).intValue();
            i2 = ((Integer) AbstractC8323vk.m35197h(1, this.f7759s)).intValue();
            min = maxScrollY;
            floor = 0;
            for (int i6 = 0; i6 < this.f7759s.size(); i6++) {
                int intValue = ((Integer) this.f7759s.get(i6)).intValue();
                if (intValue <= m4090j2 && m4090j2 - intValue < m4090j2 - floor) {
                    floor = intValue;
                }
                if (intValue >= m4090j2 && intValue - m4090j2 < min - m4090j2) {
                    min = intValue;
                }
            }
        } else {
            int i7 = this.f7762v;
            if (i7 != 0) {
                int i8 = this.f7758r;
                if (i8 > 0) {
                    double d3 = m4090j2 / i8;
                    double floor3 = Math.floor(d3);
                    int i9 = this.f7758r;
                    floor = Math.max(m4087g(i7, (int) (floor3 * i9), i9, height2), 0);
                    int i10 = this.f7762v;
                    double ceil2 = Math.ceil(d3);
                    int i11 = this.f7758r;
                    min = Math.min(m4087g(i10, (int) (ceil2 * i11), i11, height2), maxScrollY);
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int i12 = maxScrollY;
                    int i13 = i12;
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    while (i14 < viewGroup.getChildCount()) {
                        View childAt = viewGroup.getChildAt(i14);
                        int i17 = this.f7762v;
                        if (i17 != i5) {
                            if (i17 == 2) {
                                top2 = childAt.getTop();
                                height = (height2 - childAt.getHeight()) / 2;
                            } else {
                                if (i17 != 3) {
                                    throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f7762v);
                                }
                                top2 = childAt.getTop();
                                height = height2 - childAt.getHeight();
                            }
                            top = top2 - height;
                        } else {
                            top = childAt.getTop();
                        }
                        if (top <= m4090j2 && m4090j2 - top < m4090j2 - i15) {
                            i15 = top;
                        }
                        if (top >= m4090j2 && top - m4090j2 < i13 - m4090j2) {
                            i13 = top;
                        }
                        i12 = Math.min(i12, top);
                        i16 = Math.max(i16, top);
                        i14++;
                        i5 = 1;
                    }
                    int max = Math.max(i15, i12);
                    min = Math.min(i13, i16);
                    floor = max;
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = m4090j2 / snapInterval2;
                floor = (int) (Math.floor(d4) * snapInterval2);
                min = Math.min((int) (Math.ceil(d4) * snapInterval2), maxScrollY);
            }
            i2 = maxScrollY;
            i3 = 0;
        }
        int i18 = m4090j2 - floor;
        int i19 = min - m4090j2;
        int i20 = Math.abs(i18) < Math.abs(i19) ? floor : min;
        if (this.f7761u || m4090j2 < i2) {
            if (this.f7760t || m4090j2 > i3) {
                if (i4 > 0) {
                    if (!z) {
                        i4 += (int) (i19 * 10.0d);
                    }
                    m4090j2 = min;
                } else if (i4 < 0) {
                    if (!z) {
                        i4 -= (int) (i18 * 10.0d);
                    }
                    m4090j2 = floor;
                } else {
                    m4090j2 = i20;
                }
            } else if (getScrollY() > i3) {
                m4090j2 = i3;
            }
        } else if (getScrollY() < i2) {
            m4090j2 = i2;
        }
        int min2 = Math.min(Math.max(0, m4090j2), maxScrollY);
        if (z || (overScroller = this.f7742b) == null) {
            mo1680b(getScrollX(), min2);
            return;
        }
        this.f7746f = true;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (i4 == 0) {
            i4 = min2 - getScrollY();
        }
        overScroller.fling(scrollX, scrollY, 0, i4, 0, 0, min2, min2, 0, (min2 == 0 || min2 == maxScrollY) ? height2 / 2 : 0);
        postInvalidateOnAnimation();
    }

    @Override // android.widget.ScrollView
    public final void fling(int i) {
        if (Build.VERSION.SDK_INT == 28) {
            float signum = Math.signum(this.f7741a.f47222d);
            if (signum == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                signum = Math.signum(i);
            }
            i = (int) (Math.abs(i) * signum);
        }
        int i2 = i;
        if (this.f7750j) {
            m4086f(i2);
        } else if (this.f7742b != null) {
            this.f7742b.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, 0, Integer.MAX_VALUE, 0, ((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            postInvalidateOnAnimation();
        } else {
            super.fling(i2);
        }
        m4088h(0, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View m10620d;
        View focusSearch = super.focusSearch(view, i);
        return (!((JA1) AbstractC1676ZI.f19141f).enableCustomFocusSearchOnClippedElementsAndroid() || !(focusSearch == null || findViewById(focusSearch.getId()) == null) || (m10620d = AbstractC10256bC1.m10620d(this, view, i)) == null) ? focusSearch : m10620d;
    }

    /* renamed from: g */
    public final int m4087g(int i, int i2, int i3, int i4) {
        int i5;
        if (i == 1) {
            return i2;
        }
        if (i == 2) {
            i5 = (i4 - i3) / 2;
        } else {
            if (i != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f7762v);
            }
            i5 = i4 - i3;
        }
        return i2 - i5;
    }

    @Override // android.widget.ScrollView, android.view.View
    public float getBottomFadingEdgeStrength() {
        return this.f7740I / Math.max(this.f7739H, this.f7740I);
    }

    @Override // p000.InterfaceC10217az1
    public final void getClippingRect(Rect rect) {
        Rect rect2 = this.f7747g;
        R81.m6236m(rect2);
        rect.set(rect2);
    }

    public int getFadingEdgeLengthEnd() {
        return this.f7740I;
    }

    public int getFadingEdgeLengthStart() {
        return this.f7739H;
    }

    @Override // p000.RB1
    public ValueAnimator getFlingAnimator() {
        return this.f7734C;
    }

    @Override // p000.SB1
    public long getLastScrollDispatchTime() {
        return this.f7736E;
    }

    public OverScroller getOverScrollerFromParent() {
        if (!f7731K) {
            f7731K = true;
            try {
                Field declaredField = ScrollView.class.getDeclaredField("mScroller");
                f7730J = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                AbstractC13498v50.m35073s("ReactNative", "Failed to get mScroller field for ScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f7730J;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    AbstractC13498v50.m35073s("ReactNative", "Failed to cast mScroller field in ScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Failed to get mScroller from ScrollView!", e);
            }
        }
        return overScroller;
    }

    @Override // p000.InterfaceC11884lB1
    public String getOverflow() {
        int ordinal = this.f7748h.ordinal();
        if (ordinal == 0) {
            return "visible";
        }
        if (ordinal == 1) {
            return "hidden";
        }
        if (ordinal != 2) {
            return null;
        }
        return "scroll";
    }

    @Override // p000.InterfaceC11884lB1
    public Rect getOverflowInset() {
        return this.f7745e;
    }

    public EnumC9441Op1 getPointerEvents() {
        return this.f7735D;
    }

    @Override // p000.TB1
    public YB1 getReactScrollViewScrollState() {
        return this.f7733B;
    }

    @Override // p000.InterfaceC10217az1
    public boolean getRemoveClippedSubviews() {
        return this.f7752l;
    }

    @Override // p000.InterfaceC13804wy1
    public boolean getScrollEnabled() {
        return this.f7753m;
    }

    @Override // p000.SB1
    public int getScrollEventThrottle() {
        return this.f7737F;
    }

    @Override // p000.VB1
    public InterfaceC13159t02 getStateWrapper() {
        return this.f7732A;
    }

    @Override // android.widget.ScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return this.f7739H / Math.max(this.f7739H, this.f7740I);
    }

    /* renamed from: h */
    public final void m4088h(int i, int i2) {
        if (this.f7751k != null) {
            return;
        }
        if (this.f7754n) {
            CopyOnWriteArrayList copyOnWriteArrayList = AbstractC10256bC1.f21702a;
            AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59027e, i, i2);
        }
        this.f7746f = false;
        RunnableC8813Cz1 runnableC8813Cz1 = new RunnableC8813Cz1(this, 1);
        this.f7751k = runnableC8813Cz1;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        postOnAnimationDelayed(runnableC8813Cz1, 20L);
    }

    /* renamed from: i */
    public final boolean m4089i() {
        View contentView = getContentView();
        return (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) ? false : true;
    }

    /* renamed from: j */
    public final int m4090j(int i) {
        return getFlingAnimator() == this.f7734C ? AbstractC10256bC1.m10626j(this, 0, i, 0, getMaxScrollY()).y : AbstractC10256bC1.m10623g(this, getScrollY(), getReactScrollViewScrollState().f18339a.y, i) + AbstractC10256bC1.m10626j(this, 0, i, 0, getMaxScrollY()).y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7752l) {
            updateClippingRect(null);
        }
        C12743qV0 c12743qV0 = this.f7738G;
        if (c12743qV0 != null) {
            c12743qV0.m33540c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        this.f7763w = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        View view3 = this.f7763w;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
            this.f7763w = null;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C12743qV0 c12743qV0 = this.f7738G;
        if (c12743qV0 != null) {
            c12743qV0.m33541d();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f7748h != EnumC9749Uh1.f15649b) {
            AbstractC8978Ga2.m2712p(this, canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str = (String) getTag(2131362458);
        if (str != null) {
            accessibilityNodeInfo.setViewIdResourceName(str);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f7753m) {
            EnumC9441Op1 enumC9441Op1 = this.f7735D;
            EnumC9441Op1.f11158a.getClass();
            if (!C13916xh1.m35822b(enumC9441Op1)) {
                return true;
            }
            try {
                if (super.onInterceptTouchEvent(motionEvent)) {
                    Uv2.m7489X(this, motionEvent);
                    CopyOnWriteArrayList copyOnWriteArrayList = AbstractC10256bC1.f21702a;
                    AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59024b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.f7749i = true;
                    getFlingAnimator().cancel();
                    return true;
                }
            } catch (IllegalArgumentException e) {
                AbstractC13498v50.m35074t("ReactNative", "Error intercepting touch event.", e);
                return false;
            }
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (m4089i()) {
            int i5 = this.f7765y;
            if (i5 == -1) {
                i5 = getScrollX();
            }
            int i6 = this.f7766z;
            if (i6 == -1) {
                i6 = getScrollY();
            }
            scrollTo(i5, i6);
        }
        AbstractC10256bC1.m10618b(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.f7763w == null) {
            return;
        }
        C12743qV0 c12743qV0 = this.f7738G;
        if (c12743qV0 != null && AbstractC10351bp2.m10729a(c12743qV0.f55621a.getId()) != 2) {
            c12743qV0.m33542e();
        }
        if (isShown() && m4089i()) {
            int scrollY = getScrollY();
            int maxScrollY = getMaxScrollY();
            if (scrollY > maxScrollY) {
                scrollTo(getScrollX(), maxScrollY);
            }
        }
        AbstractC10256bC1.m10617a(this);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        AbstractC13100sh0.m34367o(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int maxScrollY;
        OverScroller overScroller = this.f7742b;
        if (overScroller != null && this.f7763w != null && !overScroller.isFinished() && overScroller.getCurrY() != overScroller.getFinalY() && i2 >= (maxScrollY = getMaxScrollY())) {
            overScroller.abortAnimation();
            i2 = maxScrollY;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        C11459ie1 c11459ie1 = this.f7741a;
        AbstractC13263th0.m34717h("ReactScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i, i2, i3, i4);
            this.f7746f = true;
            if (c11459ie1.m30350a(i, i2)) {
                if (this.f7752l) {
                    updateClippingRect(null);
                }
                float f = c11459ie1.f47221c;
                float f2 = c11459ie1.f47222d;
                CopyOnWriteArrayList copyOnWriteArrayList = AbstractC10256bC1.f21702a;
                AbstractC10256bC1.m10629m(this, getScrollX(), getScrollY());
                AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59026d, f, f2);
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f7752l) {
            updateClippingRect(null);
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RunnableC8813Cz1 runnableC8813Cz1;
        if (this.f7753m) {
            EnumC9441Op1 enumC9441Op1 = this.f7735D;
            EnumC9441Op1.f11158a.getClass();
            if (C13916xh1.m35821a(enumC9441Op1)) {
                C13443um2 c13443um2 = this.f7743c;
                c13443um2.m34988a(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 && this.f7749i) {
                    AbstractC10256bC1.m10628l(this);
                    float f = c13443um2.f58649b;
                    float f2 = c13443um2.f58650c;
                    AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59025c, f, f2);
                    Uv2.m7488W(this, motionEvent);
                    this.f7749i = false;
                    m4088h(Math.round(f), Math.round(f2));
                }
                if (actionMasked == 0 && (runnableC8813Cz1 = this.f7751k) != null) {
                    removeCallbacks(runnableC8813Cz1);
                    this.f7751k = null;
                    getFlingAnimator().cancel();
                }
                return super.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (view2 != null) {
            Rect rect = new Rect();
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int computeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
            if (computeScrollDeltaToGetChildRectOnScreen != 0) {
                scrollBy(0, computeScrollDeltaToGetChildRectOnScreen);
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        AbstractC10256bC1.m10628l(this);
        if (m4089i()) {
            this.f7765y = -1;
            this.f7766z = -1;
        } else {
            this.f7765y = i;
            this.f7766z = i2;
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        AbstractC8978Ga2.m2699h0(this, Integer.valueOf(i));
    }

    public void setBorderRadius(float f) {
        EnumC0252Dp enumC0252Dp = EnumC0252Dp.f2938a;
        AbstractC8978Ga2.m2703k0(this, EnumC0252Dp.values()[0], Float.isNaN(f) ? null : new C11257hN0(AbstractC13263th0.m34702W(f), EnumC11420iN0.f47086a));
    }

    public void setBorderStyle(String str) {
        EnumC0452Gp m7857l;
        if (str == null) {
            m7857l = null;
        } else {
            EnumC0452Gp.f5279a.getClass();
            m7857l = W81.m7857l(str);
        }
        AbstractC8978Ga2.m2705l0(this, m7857l);
    }

    public void setContentOffset(ReadableMap readableMap) {
        ReadableMap readableMap2 = this.f7764x;
        if (readableMap2 == null || !readableMap2.equals(readableMap)) {
            this.f7764x = readableMap;
            if (readableMap == null) {
                scrollTo(0, 0);
                return;
            }
            boolean hasKey = readableMap.hasKey("x");
            double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double d2 = hasKey ? readableMap.getDouble("x") : 0.0d;
            if (readableMap.hasKey("y")) {
                d = readableMap.getDouble("y");
            }
            scrollTo((int) AbstractC13263th0.m34703X((float) d2), (int) AbstractC13263th0.m34703X((float) d));
        }
    }

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().f18344f = f;
        OverScroller overScroller = this.f7742b;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.f7757q = z;
    }

    public void setEndFillColor(int i) {
        if (i != this.f7756p) {
            this.f7756p = i;
            this.f7755o = new ColorDrawable(this.f7756p);
        }
    }

    public void setFadingEdgeLengthEnd(int i) {
        this.f7740I = i;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i) {
        this.f7739H = i;
        invalidate();
    }

    @Override // p000.SB1
    public void setLastScrollDispatchTime(long j) {
        this.f7736E = j;
    }

    public void setMaintainVisibleContentPosition(C12580pV0 c12580pV0) {
        C12743qV0 c12743qV0;
        if (c12580pV0 != null && this.f7738G == null) {
            C12743qV0 c12743qV02 = new C12743qV0(this, false);
            this.f7738G = c12743qV02;
            c12743qV02.m33540c();
        } else if (c12580pV0 == null && (c12743qV0 = this.f7738G) != null) {
            c12743qV0.m33541d();
            this.f7738G = null;
        }
        C12743qV0 c12743qV03 = this.f7738G;
        if (c12743qV03 != null) {
            c12743qV03.f55623c = c12580pV0;
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f7748h = EnumC9749Uh1.f15651d;
        } else {
            EnumC9749Uh1.f15648a.getClass();
            EnumC9749Uh1 m7067d = C9695Th1.m7067d(str);
            if (m7067d == null) {
                m7067d = EnumC9749Uh1.f15651d;
            }
            this.f7748h = m7067d;
        }
        invalidate();
    }

    @Override // p000.InterfaceC11884lB1
    public final void setOverflowInset(int i, int i2, int i3, int i4) {
        this.f7745e.set(i, i2, i3, i4);
    }

    public void setPagingEnabled(boolean z) {
        this.f7750j = z;
    }

    public void setPointerEvents(EnumC9441Op1 enumC9441Op1) {
        this.f7735D = enumC9441Op1;
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (z && this.f7747g == null) {
            this.f7747g = new Rect();
        }
        this.f7752l = z;
        updateClippingRect(null);
    }

    public void setScrollAwayTopPaddingEnabledUnstable(int i) {
        int childCount = getChildCount();
        R81.m6235l(childCount <= 1, "React Native ScrollView should not have more than one child, it should have exactly 1 child; a content View");
        if (childCount > 0) {
            for (int i2 = 0; i2 < childCount; i2++) {
                getChildAt(i2).setTranslationY(i);
            }
            setPadding(0, 0, 0, i);
        }
        getReactScrollViewScrollState().f18340b = i;
        AbstractC10256bC1.m10621e(this);
        setRemoveClippedSubviews(this.f7752l);
    }

    public void setScrollEnabled(boolean z) {
        this.f7753m = z;
    }

    public void setScrollEventThrottle(int i) {
        this.f7737F = i;
    }

    public void setScrollPerfTag(String str) {
    }

    public void setSendMomentumEvents(boolean z) {
        this.f7754n = z;
    }

    public void setSnapInterval(int i) {
        this.f7758r = i;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f7759s = list;
    }

    public void setSnapToAlignment(int i) {
        this.f7762v = i;
    }

    public void setSnapToEnd(boolean z) {
        this.f7761u = z;
    }

    public void setSnapToStart(boolean z) {
        this.f7760t = z;
    }

    public void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f7732A = interfaceC13159t02;
    }

    @Override // p000.InterfaceC10217az1
    public final void updateClippingRect(Set set) {
        if (this.f7752l) {
            AbstractC13263th0.m34717h("ReactScrollView.updateClippingRect");
            try {
                R81.m6236m(this.f7747g);
                AbstractC10380bz1.m10875a(this, this.f7747g);
                KeyEvent.Callback contentView = getContentView();
                if (contentView instanceof InterfaceC10217az1) {
                    ((InterfaceC10217az1) contentView).updateClippingRect(set);
                }
            } finally {
                Trace.endSection();
            }
        }
    }
}
