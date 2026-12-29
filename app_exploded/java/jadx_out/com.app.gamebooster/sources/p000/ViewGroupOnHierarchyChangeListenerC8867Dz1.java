package p000;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Trace;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: Dz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewGroupOnHierarchyChangeListenerC8867Dz1 extends HorizontalScrollView implements InterfaceC10217az1, ViewGroup.OnHierarchyChangeListener, View.OnLayoutChangeListener, InterfaceC13804wy1, InterfaceC11884lB1, TB1, VB1, RB1, SB1, UB1 {

    /* renamed from: K */
    public static Field f3048K;

    /* renamed from: L */
    public static boolean f3049L;

    /* renamed from: A */
    public final YB1 f3050A;

    /* renamed from: B */
    public final ObjectAnimator f3051B;

    /* renamed from: C */
    public EnumC9441Op1 f3052C;

    /* renamed from: D */
    public long f3053D;

    /* renamed from: E */
    public int f3054E;

    /* renamed from: F */
    public View f3055F;

    /* renamed from: G */
    public C12743qV0 f3056G;

    /* renamed from: H */
    public int f3057H;

    /* renamed from: I */
    public int f3058I;

    /* renamed from: J */
    public final Rect f3059J;

    /* renamed from: a */
    public int f3060a;

    /* renamed from: b */
    public final C11459ie1 f3061b;

    /* renamed from: c */
    public final OverScroller f3062c;

    /* renamed from: d */
    public final C13443um2 f3063d;

    /* renamed from: e */
    public final Rect f3064e;

    /* renamed from: f */
    public boolean f3065f;

    /* renamed from: g */
    public Rect f3066g;

    /* renamed from: h */
    public EnumC9749Uh1 f3067h;

    /* renamed from: i */
    public boolean f3068i;

    /* renamed from: j */
    public boolean f3069j;

    /* renamed from: k */
    public RunnableC8813Cz1 f3070k;

    /* renamed from: l */
    public boolean f3071l;

    /* renamed from: m */
    public boolean f3072m;

    /* renamed from: n */
    public boolean f3073n;

    /* renamed from: o */
    public ColorDrawable f3074o;

    /* renamed from: p */
    public int f3075p;

    /* renamed from: q */
    public boolean f3076q;

    /* renamed from: r */
    public int f3077r;

    /* renamed from: s */
    public List f3078s;

    /* renamed from: t */
    public boolean f3079t;

    /* renamed from: u */
    public boolean f3080u;

    /* renamed from: v */
    public int f3081v;

    /* renamed from: w */
    public boolean f3082w;

    /* renamed from: x */
    public int f3083x;

    /* renamed from: y */
    public int f3084y;

    /* renamed from: z */
    public InterfaceC13159t02 f3085z;

    public ViewGroupOnHierarchyChangeListenerC8867Dz1(S92 s92) {
        super(s92);
        this.f3060a = Integer.MIN_VALUE;
        this.f3061b = new C11459ie1();
        this.f3063d = new C13443um2();
        this.f3064e = new Rect();
        this.f3067h = EnumC9749Uh1.f15651d;
        this.f3069j = false;
        this.f3072m = true;
        this.f3075p = 0;
        this.f3076q = false;
        this.f3077r = 0;
        this.f3079t = true;
        this.f3080u = true;
        this.f3081v = 0;
        this.f3082w = false;
        this.f3083x = -1;
        this.f3084y = -1;
        this.f3085z = null;
        this.f3051B = ObjectAnimator.ofInt(this, "scrollX", 0, 0);
        this.f3052C = EnumC9441Op1.f11162e;
        this.f3053D = 0L;
        this.f3054E = 0;
        this.f3057H = 0;
        this.f3058I = 0;
        this.f3059J = new Rect();
        AbstractC13935xn2.m35857q(this, new LB1());
        this.f3062c = getOverScrollerFromParent();
        this.f3050A = new YB1();
        setOnHierarchyChangeListener(this);
        setClipChildren(false);
    }

    /* renamed from: e */
    public static HorizontalScrollView m1678e(View view, MotionEvent motionEvent, boolean z) {
        if (view == null) {
            return null;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return null;
        }
        if (!z && (view instanceof HorizontalScrollView)) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            if (AbstractC12631pn2.m33419h(view) && (view instanceof ViewGroupOnHierarchyChangeListenerC8867Dz1) && ((ViewGroupOnHierarchyChangeListenerC8867Dz1) view).f3072m) {
                return (HorizontalScrollView) view;
            }
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return null;
            }
            HorizontalScrollView m1678e = m1678e(viewGroup.getChildAt(i), motionEvent, false);
            if (m1678e != null) {
                return m1678e;
            }
            i++;
        }
    }

    private View getContentView() {
        return getChildAt(0);
    }

    private OverScroller getOverScrollerFromParent() {
        if (!f3049L) {
            f3049L = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                f3048K = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                AbstractC13498v50.m35073s("Dz1", "Failed to get mScroller field for HorizontalScrollView! This app will exhibit the bounce-back scrolling bug :(");
            }
        }
        Field field = f3048K;
        OverScroller overScroller = null;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (obj instanceof OverScroller) {
                    overScroller = (OverScroller) obj;
                } else {
                    AbstractC13498v50.m35073s("Dz1", "Failed to cast mScroller field in HorizontalScrollView (probably due to OEM changes to AOSP)! This app will exhibit the bounce-back scrolling bug :(");
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Failed to get mScroller from HorizontalScrollView!", e);
            }
        }
        return overScroller;
    }

    private int getSnapInterval() {
        int i = this.f3077r;
        return i != 0 ? i : getWidth();
    }

    @Override // p000.UB1
    /* renamed from: a */
    public final void mo1679a(int i, int i2) {
        scrollTo(i, i2);
        m1689l(i, Integer.MAX_VALUE);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        if (!this.f3069j || this.f3082w) {
            super.addFocusables(arrayList, i, i2);
            return;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        super.addFocusables(arrayList2, i, i2);
        Iterator<View> it = arrayList2.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (m1686i(next) == 0 || mo1681c(next) || next.isFocused()) {
                arrayList.add(next);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean arrowScroll(int i) {
        if (!this.f3069j) {
            return super.arrowScroll(i);
        }
        boolean z = true;
        this.f3082w = true;
        if (getChildCount() > 0) {
            View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus(), i);
            View contentView = getContentView();
            if (contentView == null || findNextFocus == null || findNextFocus.getParent() != contentView) {
                m1690m(i);
            } else {
                if (m1686i(findNextFocus) != 0) {
                    int m1686i = m1686i(findNextFocus);
                    Rect rect = this.f3059J;
                    findNextFocus.getDrawingRect(rect);
                    if (m1686i == 0 || Math.abs(m1686i) >= rect.width() / 2) {
                        m1690m(i);
                    }
                }
                findNextFocus.requestFocus();
            }
        } else {
            z = false;
        }
        this.f3082w = false;
        return z;
    }

    @Override // p000.UB1
    /* renamed from: b */
    public final void mo1680b(int i, int i2) {
        AbstractC10256bC1.m10627k(this, i, i2);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.f3083x = i;
            this.f3084y = i2;
        } else {
            this.f3083x = -1;
            this.f3084y = -1;
        }
    }

    @Override // p000.InterfaceC13804wy1
    /* renamed from: c */
    public final boolean mo1681c(View view) {
        int m1686i = m1686i(view);
        Rect rect = this.f3059J;
        view.getDrawingRect(rect);
        return m1686i != 0 && Math.abs(m1686i) < rect.width();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.f3072m && super.canScrollHorizontally(i);
    }

    @Override // p000.RB1
    /* renamed from: d */
    public final void mo1682d(int i, int i2) {
        ObjectAnimator objectAnimator = this.f3051B;
        objectAnimator.cancel();
        int m10622f = AbstractC10256bC1.m10622f(getContext());
        objectAnimator.setDuration(m10622f).setIntValues(i, i2);
        objectAnimator.start();
        if (this.f3073n) {
            AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59027e, m10622f > 0 ? (i2 - i) / m10622f : 0, 0);
            getFlingAnimator().addListener(new C10093aC1(this, 0));
        }
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        EnumC9441Op1 enumC9441Op1 = this.f3052C;
        EnumC9441Op1.f11158a.getClass();
        if (C13916xh1.m35822b(enumC9441Op1)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.f3075p != 0) {
            View contentView = getContentView();
            if (this.f3074o != null && contentView != null && contentView.getRight() < getWidth()) {
                this.f3074o.setBounds(contentView.getRight(), 0, getWidth(), getHeight());
                this.f3074o.draw(canvas);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean executeKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (this.f3072m || !(keyCode == 21 || keyCode == 22)) {
            return super.executeKeyEvent(keyEvent);
        }
        return false;
    }

    /* renamed from: f */
    public final void m1683f() {
        awakenScrollBars();
    }

    @Override // android.widget.HorizontalScrollView
    public final void fling(int i) {
        if (Build.VERSION.SDK_INT == 28) {
            i = (int) (Math.signum(this.f3061b.f47221c) * Math.abs(i));
        }
        int i2 = i;
        if (this.f3069j) {
            m1684g(i2);
        } else if (this.f3062c != null) {
            int width = getWidth();
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            this.f3062c.fling(getScrollX(), getScrollY(), i2, 0, 0, Integer.MAX_VALUE, 0, 0, ((width - getPaddingStart()) - getPaddingEnd()) / 2, 0);
            postInvalidateOnAnimation();
        } else {
            super.fling(i2);
        }
        m1687j(i2, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View m10620d;
        View focusSearch = super.focusSearch(view, i);
        return (!((JA1) AbstractC1676ZI.f19141f).enableCustomFocusSearchOnClippedElementsAndroid() || !(focusSearch == null || findViewById(focusSearch.getId()) == null) || (m10620d = AbstractC10256bC1.m10620d(this, view, i)) == null) ? focusSearch : m10620d;
    }

    /* renamed from: g */
    public final void m1684g(int i) {
        int min;
        int i2;
        int i3;
        int i4;
        OverScroller overScroller;
        int i5 = i;
        if (getChildCount() <= 0) {
            return;
        }
        if (this.f3077r == 0 && this.f3078s == null && this.f3081v == 0) {
            double snapInterval = getSnapInterval();
            double m10623g = AbstractC10256bC1.m10623g(this, getScrollX(), getReactScrollViewScrollState().f18339a.x, i5);
            double m1688k = m1688k(i);
            double d = m10623g / snapInterval;
            int floor = (int) Math.floor(d);
            int ceil = (int) Math.ceil(d);
            int round = (int) Math.round(d);
            int round2 = (int) Math.round(m1688k / snapInterval);
            if (i5 > 0 && ceil == floor) {
                ceil++;
            } else if (i5 < 0 && floor == ceil) {
                floor--;
            }
            if (i5 > 0 && round < ceil && round2 > floor) {
                round = ceil;
            } else if (i5 < 0 && round > floor && round2 < ceil) {
                round = floor;
            }
            double d2 = round * snapInterval;
            if (d2 != m10623g) {
                this.f3065f = true;
                mo1680b((int) d2, getScrollY());
                return;
            }
            return;
        }
        boolean z = getFlingAnimator() != this.f3051B;
        int max = Math.max(0, computeHorizontalScrollRange() - getWidth());
        int m1688k2 = m1688k(i);
        if (this.f3076q) {
            m1688k2 = getScrollX();
        }
        int width = getWidth();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int paddingStart = (width - getPaddingStart()) - getPaddingEnd();
        if (getLayoutDirection() == 1) {
            m1688k2 = max - m1688k2;
            i5 = -i5;
        }
        List list = this.f3078s;
        if (list == null || list.isEmpty()) {
            int i6 = this.f3081v;
            if (i6 != 0) {
                int i7 = this.f3077r;
                if (i7 > 0) {
                    double d3 = m1688k2 / i7;
                    double floor2 = Math.floor(d3);
                    int i8 = this.f3077r;
                    int max2 = Math.max(m1685h(i6, (int) (floor2 * i8), i8, paddingStart), 0);
                    int i9 = this.f3081v;
                    double ceil2 = Math.ceil(d3);
                    int i10 = this.f3077r;
                    min = Math.min(m1685h(i9, (int) (ceil2 * i10), i10, paddingStart), max);
                    i2 = max;
                    i3 = max2;
                    i4 = 0;
                } else {
                    ViewGroup viewGroup = (ViewGroup) getContentView();
                    int i11 = max;
                    int i12 = i11;
                    int i13 = 0;
                    int i14 = 0;
                    for (int i15 = 0; i15 < viewGroup.getChildCount(); i15++) {
                        View childAt = viewGroup.getChildAt(i15);
                        int m1685h = m1685h(this.f3081v, childAt.getLeft(), childAt.getWidth(), paddingStart);
                        if (m1685h <= m1688k2 && m1688k2 - m1685h < m1688k2 - i13) {
                            i13 = m1685h;
                        }
                        if (m1685h >= m1688k2 && m1685h - m1688k2 < i12 - m1688k2) {
                            i12 = m1685h;
                        }
                        i11 = Math.min(i11, m1685h);
                        i14 = Math.max(i14, m1685h);
                    }
                    i3 = Math.max(i13, i11);
                    min = Math.min(i12, i14);
                    i2 = max;
                }
            } else {
                double snapInterval2 = getSnapInterval();
                double d4 = m1688k2 / snapInterval2;
                int floor3 = (int) (Math.floor(d4) * snapInterval2);
                min = Math.min((int) (Math.ceil(d4) * snapInterval2), max);
                i2 = max;
                i3 = floor3;
            }
            i4 = 0;
        } else {
            i4 = ((Integer) this.f3078s.get(0)).intValue();
            i2 = ((Integer) AbstractC8323vk.m35197h(1, this.f3078s)).intValue();
            min = max;
            i3 = 0;
            for (int i16 = 0; i16 < this.f3078s.size(); i16++) {
                int intValue = ((Integer) this.f3078s.get(i16)).intValue();
                if (intValue <= m1688k2 && m1688k2 - intValue < m1688k2 - i3) {
                    i3 = intValue;
                }
                if (intValue >= m1688k2 && intValue - m1688k2 < min - m1688k2) {
                    min = intValue;
                }
            }
        }
        int i17 = m1688k2 - i3;
        int i18 = min - m1688k2;
        int i19 = Math.abs(i17) < Math.abs(i18) ? i3 : min;
        int scrollX = getScrollX();
        if (getLayoutDirection() == 1) {
            scrollX = max - scrollX;
        }
        if (this.f3080u || m1688k2 < i2) {
            if (this.f3079t || m1688k2 > i4) {
                if (i5 > 0) {
                    if (!z) {
                        i5 += (int) (i18 * 10.0d);
                    }
                    m1688k2 = min;
                } else if (i5 < 0) {
                    if (!z) {
                        i5 -= (int) (i17 * 10.0d);
                    }
                    m1688k2 = i3;
                } else {
                    m1688k2 = i19;
                }
            } else if (scrollX > i4) {
                m1688k2 = i4;
            }
        } else if (scrollX < i2) {
            m1688k2 = i2;
        }
        int min2 = Math.min(Math.max(0, m1688k2), max);
        if (getLayoutDirection() == 1) {
            min2 = max - min2;
            i5 = -i5;
        }
        int i20 = min2;
        if (z || (overScroller = this.f3062c) == null) {
            mo1680b(i20, getScrollY());
            return;
        }
        this.f3065f = true;
        int scrollX2 = getScrollX();
        int scrollY = getScrollY();
        if (i5 == 0) {
            i5 = i20 - getScrollX();
        }
        overScroller.fling(scrollX2, scrollY, i5, 0, i20, i20, 0, 0, (i20 == 0 || i20 == max) ? paddingStart / 2 : 0, 0);
        postInvalidateOnAnimation();
    }

    @Override // p000.InterfaceC10217az1
    public final void getClippingRect(Rect rect) {
        Rect rect2 = this.f3066g;
        R81.m6236m(rect2);
        rect.set(rect2);
    }

    public int getFadingEdgeLengthEnd() {
        return this.f3058I;
    }

    public int getFadingEdgeLengthStart() {
        return this.f3057H;
    }

    @Override // p000.RB1
    public ValueAnimator getFlingAnimator() {
        return this.f3051B;
    }

    @Override // p000.SB1
    public long getLastScrollDispatchTime() {
        return this.f3053D;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getLeftFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.f3058I : this.f3057H) / Math.max(this.f3057H, this.f3058I);
    }

    @Override // p000.InterfaceC11884lB1
    public String getOverflow() {
        int ordinal = this.f3067h.ordinal();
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
        return this.f3064e;
    }

    public EnumC9441Op1 getPointerEvents() {
        return this.f3052C;
    }

    @Override // p000.TB1
    public YB1 getReactScrollViewScrollState() {
        return this.f3050A;
    }

    @Override // p000.InterfaceC10217az1
    public boolean getRemoveClippedSubviews() {
        return this.f3071l;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public float getRightFadingEdgeStrength() {
        return (getLayoutDirection() == 1 ? this.f3057H : this.f3058I) / Math.max(this.f3057H, this.f3058I);
    }

    @Override // p000.InterfaceC13804wy1
    public boolean getScrollEnabled() {
        return this.f3072m;
    }

    @Override // p000.SB1
    public int getScrollEventThrottle() {
        return this.f3054E;
    }

    @Override // p000.VB1
    public InterfaceC13159t02 getStateWrapper() {
        return this.f3085z;
    }

    /* renamed from: h */
    public final int m1685h(int i, int i2, int i3, int i4) {
        int i5;
        if (i == 1) {
            return i2;
        }
        if (i == 2) {
            i5 = (i4 - i3) / 2;
        } else {
            if (i != 3) {
                throw new IllegalStateException("Invalid SnapToAlignment value: " + this.f3081v);
            }
            i5 = i4 - i3;
        }
        return i2 - i5;
    }

    /* renamed from: i */
    public final int m1686i(View view) {
        Rect rect = this.f3059J;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return computeScrollDeltaToGetChildRectOnScreen(rect);
    }

    /* renamed from: j */
    public final void m1687j(int i, int i2) {
        if (this.f3070k != null) {
            return;
        }
        if (this.f3073n) {
            CopyOnWriteArrayList copyOnWriteArrayList = AbstractC10256bC1.f21702a;
            AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59027e, i, i2);
        }
        this.f3065f = false;
        RunnableC8813Cz1 runnableC8813Cz1 = new RunnableC8813Cz1(this, 0);
        this.f3070k = runnableC8813Cz1;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        postOnAnimationDelayed(runnableC8813Cz1, 20L);
    }

    /* renamed from: k */
    public final int m1688k(int i) {
        return getFlingAnimator() == this.f3051B ? AbstractC10256bC1.m10626j(this, i, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x : AbstractC10256bC1.m10623g(this, getScrollX(), getReactScrollViewScrollState().f18339a.x, i) + AbstractC10256bC1.m10626j(this, i, 0, Math.max(0, computeHorizontalScrollRange() - getWidth()), 0).x;
    }

    /* renamed from: l */
    public final void m1689l(int i, int i2) {
        if (getFlingAnimator().isRunning()) {
            getFlingAnimator().cancel();
        }
        OverScroller overScroller = this.f3062c;
        if (overScroller == null || overScroller.isFinished()) {
            return;
        }
        int currX = overScroller.getCurrX();
        boolean computeScrollOffset = overScroller.computeScrollOffset();
        overScroller.forceFinished(true);
        if (!computeScrollOffset) {
            scrollTo((overScroller.getCurrX() - currX) + i, getScrollY());
            return;
        }
        this.f3062c.fling(i, getScrollY(), (int) (overScroller.getCurrVelocity() * Math.signum(overScroller.getFinalX() - overScroller.getStartX())), 0, 0, i2, 0, 0);
    }

    /* renamed from: m */
    public final void m1690m(int i) {
        int width = getWidth();
        int scrollX = getScrollX();
        int i2 = scrollX / width;
        if (scrollX % width != 0) {
            i2++;
        }
        int i3 = i == 17 ? i2 - 1 : i2 + 1;
        if (i3 < 0) {
            i3 = 0;
        }
        mo1680b(i3 * width, getScrollY());
        m1687j(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3071l) {
            updateClippingRect(null);
        }
        C12743qV0 c12743qV0 = this.f3056G;
        if (c12743qV0 != null) {
            c12743qV0.m33540c();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        this.f3055F = view2;
        view2.addOnLayoutChangeListener(this);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        View view3 = this.f3055F;
        if (view3 != null) {
            view3.removeOnLayoutChangeListener(this);
        }
        this.f3055F = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C12743qV0 c12743qV0 = this.f3056G;
        if (c12743qV0 != null) {
            c12743qV0.m33541d();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f3067h != EnumC9749Uh1.f15649b) {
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

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f3072m && (motionEvent.getAction() != 0 || m1678e(this, motionEvent, true) == null)) {
            EnumC9441Op1 enumC9441Op1 = this.f3052C;
            EnumC9441Op1.f11158a.getClass();
            if (!C13916xh1.m35822b(enumC9441Op1)) {
                return true;
            }
            try {
                if (super.onInterceptTouchEvent(motionEvent)) {
                    Uv2.m7489X(this, motionEvent);
                    CopyOnWriteArrayList copyOnWriteArrayList = AbstractC10256bC1.f21702a;
                    AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59024b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    this.f3068i = true;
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

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        OverScroller overScroller;
        int i5 = this.f3060a;
        if (i5 != Integer.MIN_VALUE && (overScroller = this.f3062c) != null && i5 != overScroller.getFinalX() && !overScroller.isFinished()) {
            overScroller.startScroll(this.f3060a, overScroller.getFinalY(), 0, 0);
            overScroller.forceFinished(true);
            this.f3060a = Integer.MIN_VALUE;
        }
        View contentView = getContentView();
        if (contentView != null && contentView.getWidth() != 0 && contentView.getHeight() != 0) {
            int i6 = this.f3083x;
            if (i6 == -1) {
                i6 = getScrollX();
            }
            int i7 = this.f3084y;
            if (i7 == -1) {
                i7 = getScrollY();
            }
            scrollTo(i6, i7);
        }
        AbstractC10256bC1.m10618b(this);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.f3055F == null) {
            return;
        }
        if (view.getLayoutDirection() == 1) {
            if (getFlingAnimator().isRunning()) {
                getFlingAnimator().end();
            }
            int i9 = i3 - i;
            int scrollX = i9 - (i7 - getScrollX());
            scrollTo(scrollX, getScrollY());
            m1689l(scrollX, i9 - getWidth());
        } else {
            C12743qV0 c12743qV0 = this.f3056G;
            if (c12743qV0 != null && AbstractC10351bp2.m10729a(c12743qV0.f55621a.getId()) != 2) {
                c12743qV0.m33542e();
            }
        }
        AbstractC10256bC1.m10617a(this);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        OverScroller overScroller;
        AbstractC13100sh0.m34367o(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        boolean z = getMeasuredHeight() != size2;
        setMeasuredDimension(size, size2);
        if (!z || (overScroller = this.f3062c) == null) {
            return;
        }
        this.f3060a = overScroller.getCurrX();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        int max;
        OverScroller overScroller = this.f3062c;
        if (overScroller != null && !overScroller.isFinished() && overScroller.getCurrX() != overScroller.getFinalX() && i >= (max = Math.max(computeHorizontalScrollRange() - getWidth(), 0))) {
            overScroller.abortAnimation();
            i = max;
        }
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        C11459ie1 c11459ie1 = this.f3061b;
        AbstractC13263th0.m34717h("ReactHorizontalScrollView.onScrollChanged");
        try {
            super.onScrollChanged(i, i2, i3, i4);
            this.f3065f = true;
            if (c11459ie1.m30350a(i, i2)) {
                if (this.f3071l) {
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

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f3071l) {
            updateClippingRect(null);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RunnableC8813Cz1 runnableC8813Cz1;
        if (this.f3072m) {
            EnumC9441Op1 enumC9441Op1 = this.f3052C;
            EnumC9441Op1.f11158a.getClass();
            if (C13916xh1.m35821a(enumC9441Op1)) {
                C13443um2 c13443um2 = this.f3063d;
                c13443um2.m34988a(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 1 && this.f3068i) {
                    AbstractC10256bC1.m10628l(this);
                    float f = c13443um2.f58649b;
                    float f2 = c13443um2.f58650c;
                    AbstractC10256bC1.m10619c(this, EnumC13543vN1.f59025c, f, f2);
                    Uv2.m7488W(this, motionEvent);
                    this.f3068i = false;
                    m1687j(Math.round(f), Math.round(f2));
                }
                if (actionMasked == 0 && (runnableC8813Cz1 = this.f3070k) != null) {
                    removeCallbacks(runnableC8813Cz1);
                    this.f3070k = null;
                    getFlingAnimator().cancel();
                }
                return super.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView
    public final boolean pageScroll(int i) {
        boolean pageScroll = super.pageScroll(i);
        if (this.f3069j && pageScroll) {
            m1687j(0, 0);
        }
        return pageScroll;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        int m1686i;
        if (view2 != null && !this.f3069j && (m1686i = m1686i(view2)) != 0) {
            scrollBy(m1686i, 0);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        AbstractC10256bC1.m10628l(this);
        View contentView = getContentView();
        if (contentView == null || contentView.getWidth() == 0 || contentView.getHeight() == 0) {
            this.f3083x = i;
            this.f3084y = i2;
        } else {
            this.f3083x = -1;
            this.f3084y = -1;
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

    public void setDecelerationRate(float f) {
        getReactScrollViewScrollState().f18344f = f;
        OverScroller overScroller = this.f3062c;
        if (overScroller != null) {
            overScroller.setFriction(1.0f - f);
        }
    }

    public void setDisableIntervalMomentum(boolean z) {
        this.f3076q = z;
    }

    public void setEndFillColor(int i) {
        if (i != this.f3075p) {
            this.f3075p = i;
            this.f3074o = new ColorDrawable(this.f3075p);
        }
    }

    public void setFadingEdgeLengthEnd(int i) {
        this.f3058I = i;
        invalidate();
    }

    public void setFadingEdgeLengthStart(int i) {
        this.f3057H = i;
        invalidate();
    }

    @Override // p000.SB1
    public void setLastScrollDispatchTime(long j) {
        this.f3053D = j;
    }

    public void setMaintainVisibleContentPosition(C12580pV0 c12580pV0) {
        C12743qV0 c12743qV0;
        if (c12580pV0 != null && this.f3056G == null) {
            C12743qV0 c12743qV02 = new C12743qV0(this, true);
            this.f3056G = c12743qV02;
            c12743qV02.m33540c();
        } else if (c12580pV0 == null && (c12743qV0 = this.f3056G) != null) {
            c12743qV0.m33541d();
            this.f3056G = null;
        }
        C12743qV0 c12743qV03 = this.f3056G;
        if (c12743qV03 != null) {
            c12743qV03.f55623c = c12580pV0;
        }
    }

    public void setOverflow(String str) {
        if (str == null) {
            this.f3067h = EnumC9749Uh1.f15651d;
        } else {
            EnumC9749Uh1.f15648a.getClass();
            EnumC9749Uh1 m7067d = C9695Th1.m7067d(str);
            if (m7067d == null) {
                m7067d = EnumC9749Uh1.f15651d;
            }
            this.f3067h = m7067d;
        }
        invalidate();
    }

    @Override // p000.InterfaceC11884lB1
    public final void setOverflowInset(int i, int i2, int i3, int i4) {
        this.f3064e.set(i, i2, i3, i4);
    }

    public void setPagingEnabled(boolean z) {
        this.f3069j = z;
    }

    public void setPointerEvents(EnumC9441Op1 enumC9441Op1) {
        this.f3052C = enumC9441Op1;
    }

    public void setRemoveClippedSubviews(boolean z) {
        if (z && this.f3066g == null) {
            this.f3066g = new Rect();
        }
        this.f3071l = z;
        updateClippingRect(null);
    }

    public void setScrollEnabled(boolean z) {
        this.f3072m = z;
    }

    public void setScrollEventThrottle(int i) {
        this.f3054E = i;
    }

    public void setScrollPerfTag(String str) {
    }

    public void setSendMomentumEvents(boolean z) {
        this.f3073n = z;
    }

    public void setSnapInterval(int i) {
        this.f3077r = i;
    }

    public void setSnapOffsets(List<Integer> list) {
        this.f3078s = list;
    }

    public void setSnapToAlignment(int i) {
        this.f3081v = i;
    }

    public void setSnapToEnd(boolean z) {
        this.f3080u = z;
    }

    public void setSnapToStart(boolean z) {
        this.f3079t = z;
    }

    public void setStateWrapper(InterfaceC13159t02 interfaceC13159t02) {
        this.f3085z = interfaceC13159t02;
    }

    @Override // p000.InterfaceC10217az1
    public final void updateClippingRect(Set set) {
        if (this.f3071l) {
            AbstractC13263th0.m34717h("ReactHorizontalScrollView.updateClippingRect");
            try {
                R81.m6236m(this.f3066g);
                AbstractC10380bz1.m10875a(this, this.f3066g);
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
