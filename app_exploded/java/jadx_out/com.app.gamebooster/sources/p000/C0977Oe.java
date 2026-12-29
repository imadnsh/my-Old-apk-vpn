package p000;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.google.android.material.appbar.AppBarLayout$Behavior;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* renamed from: Oe */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C0977Oe extends LinearLayout implements InterfaceC0755LF {

    /* renamed from: a */
    public int f11012a;

    /* renamed from: b */
    public int f11013b;

    /* renamed from: c */
    public int f11014c;

    /* renamed from: d */
    public int f11015d;

    /* renamed from: e */
    public boolean f11016e;

    /* renamed from: f */
    public int f11017f;

    /* renamed from: g */
    public Qt2 f11018g;

    /* renamed from: h */
    public boolean f11019h;

    /* renamed from: i */
    public boolean f11020i;

    /* renamed from: j */
    public boolean f11021j;

    /* renamed from: k */
    public boolean f11022k;

    /* renamed from: l */
    public ColorStateList f11023l;

    /* renamed from: m */
    public int f11024m;

    /* renamed from: n */
    public WeakReference f11025n;

    /* renamed from: o */
    public ValueAnimator f11026o;

    /* renamed from: p */
    public ValueAnimator.AnimatorUpdateListener f11027p;

    /* renamed from: q */
    public final ArrayList f11028q;

    /* renamed from: r */
    public final LinkedHashSet f11029r;

    /* renamed from: s */
    public final long f11030s;

    /* renamed from: t */
    public final TimeInterpolator f11031t;

    /* renamed from: u */
    public int[] f11032u;

    /* renamed from: v */
    public int f11033v;

    /* renamed from: w */
    public Drawable f11034w;

    /* renamed from: x */
    public Integer f11035x;

    /* renamed from: y */
    public final float f11036y;

    /* renamed from: z */
    public AppBarLayout$Behavior f11037z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0977Oe(Context context) {
        super(AbstractC13426uh0.m34958W(2130968645, 2132018302, context, null, new int[0]), null, 2130968645);
        int i = 0;
        this.f11013b = -1;
        this.f11014c = -1;
        this.f11015d = -1;
        this.f11017f = 0;
        this.f11028q = new ArrayList();
        this.f11029r = new LinkedHashSet();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context3, null, AbstractC10379bz0.f22187i, 2130968645, 2132018302, new int[0]);
        try {
            if (m29064g0.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, m29064g0.getResourceId(0, 0)));
            }
            m29064g0.recycle();
            TypedArray m29064g02 = AbstractC6490eM.m29064g0(context2, null, AbstractC9615Rv1.f13480a, 2130968645, 2132018302, new int[0]);
            this.f11023l = AbstractC1609YI.m8529k(context2, m29064g02, 6);
            this.f11030s = AbstractC8978Ga2.m2691d0(context2, 2130969594, getResources().getInteger(2131427331));
            this.f11031t = AbstractC8978Ga2.m2693e0(context2, 2130969612, AbstractC7547kd.f51027a);
            if (m29064g02.hasValue(4)) {
                m5301d(m29064g02.getBoolean(4, false), false, false);
            }
            if (m29064g02.hasValue(3)) {
                AbstractC10379bz0.m10841X(this, m29064g02.getDimensionPixelSize(3, 0));
            }
            setBackground(m29064g02.getDrawable(0));
            if (m29064g02.hasValue(2)) {
                setKeyboardNavigationCluster(m29064g02.getBoolean(2, false));
            }
            if (m29064g02.hasValue(1)) {
                setTouchscreenBlocksFocus(m29064g02.getBoolean(1, false));
            }
            this.f11036y = getResources().getDimension(2131165292);
            this.f11022k = m29064g02.getBoolean(5, false);
            this.f11024m = m29064g02.getResourceId(7, -1);
            setStatusBarForeground(m29064g02.getDrawable(8));
            m29064g02.recycle();
            C0716Ke c0716Ke = new C0716Ke(this, i);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33424m(this, c0716Ke);
        } catch (Throwable th) {
            m29064g0.recycle();
            throw th;
        }
    }

    /* renamed from: b */
    public static C0912Ne m5298b(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            C0912Ne c0912Ne = new C0912Ne((LinearLayout.LayoutParams) layoutParams);
            c0912Ne.f10349a = 1;
            return c0912Ne;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C0912Ne c0912Ne2 = new C0912Ne((ViewGroup.MarginLayoutParams) layoutParams);
            c0912Ne2.f10349a = 1;
            return c0912Ne2;
        }
        C0912Ne c0912Ne3 = new C0912Ne(layoutParams);
        c0912Ne3.f10349a = 1;
        return c0912Ne3;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0912Ne generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C0912Ne c0912Ne = new C0912Ne(context, attributeSet);
        c0912Ne.f10349a = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13481b);
        c0912Ne.f10349a = obtainStyledAttributes.getInt(1, 0);
        c0912Ne.f10350b = obtainStyledAttributes.getInt(0, 0) != 1 ? null : new C9568Qz0(4);
        if (obtainStyledAttributes.hasValue(2)) {
            c0912Ne.f10351c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(2, 0));
        }
        obtainStyledAttributes.recycle();
        return c0912Ne;
    }

    /* renamed from: c */
    public final void m5300c() {
        AppBarLayout$Behavior appBarLayout$Behavior = this.f11037z;
        C0847Me m16370z = (appBarLayout$Behavior == null || this.f11013b == -1 || this.f11017f != 0) ? null : appBarLayout$Behavior.m16370z(AbstractC8208u.f58131b, this);
        this.f11013b = -1;
        this.f11014c = -1;
        this.f11015d = -1;
        if (m16370z != null) {
            AppBarLayout$Behavior appBarLayout$Behavior2 = this.f11037z;
            if (appBarLayout$Behavior2.f26929m != null) {
                return;
            }
            appBarLayout$Behavior2.f26929m = m16370z;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0912Ne;
    }

    /* renamed from: d */
    public final void m5301d(boolean z, boolean z2, boolean z3) {
        this.f11017f = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f11034w == null || getTopInset() <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -this.f11012a);
        this.f11034w.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f11034w;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* renamed from: e */
    public final boolean m5302e(boolean z) {
        if (this.f11019h || this.f11021j == z) {
            return false;
        }
        this.f11021j = z;
        refreshDrawableState();
        if (!(getBackground() instanceof RW0)) {
            return true;
        }
        ColorStateList colorStateList = this.f11023l;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (colorStateList != null) {
            float f2 = z ? 0.0f : 1.0f;
            if (z) {
                f = 1.0f;
            }
            m5304g(f2, f);
            return true;
        }
        if (!this.f11022k) {
            return true;
        }
        float f3 = this.f11036y;
        float f4 = z ? 0.0f : f3;
        if (z) {
            f = f3;
        }
        m5304g(f4, f);
        return true;
    }

    /* renamed from: f */
    public final boolean m5303f(View view) {
        int i;
        if (this.f11025n == null && (i = this.f11024m) != -1) {
            View findViewById = view != null ? view.findViewById(i) : null;
            if (findViewById == null && (getParent() instanceof ViewGroup)) {
                findViewById = ((ViewGroup) getParent()).findViewById(this.f11024m);
            }
            if (findViewById != null) {
                this.f11025n = new WeakReference(findViewById);
            }
        }
        WeakReference weakReference = this.f11025n;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* renamed from: g */
    public final void m5304g(float f, float f2) {
        ValueAnimator valueAnimator = this.f11026o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        this.f11026o = ofFloat;
        ofFloat.setDuration(this.f11030s);
        this.f11026o.setInterpolator(this.f11031t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f11027p;
        if (animatorUpdateListener != null) {
            this.f11026o.addUpdateListener(animatorUpdateListener);
        }
        this.f11026o.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0912Ne();
    }

    public AbstractC0822MF getBehavior() {
        AppBarLayout$Behavior appBarLayout$Behavior = new AppBarLayout$Behavior();
        this.f11037z = appBarLayout$Behavior;
        return appBarLayout$Behavior;
    }

    public int getDownNestedPreScrollRange() {
        int i;
        int minimumHeight;
        int i2 = this.f11014c;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                C0912Ne c0912Ne = (C0912Ne) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = c0912Ne.f10349a;
                if ((i4 & 5) != 5) {
                    if (i3 > 0) {
                        break;
                    }
                } else {
                    int i5 = ((LinearLayout.LayoutParams) c0912Ne).topMargin + ((LinearLayout.LayoutParams) c0912Ne).bottomMargin;
                    if ((i4 & 8) != 0) {
                        minimumHeight = childAt.getMinimumHeight();
                    } else if ((i4 & 2) != 0) {
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        i = i5 + measuredHeight;
                        if (childCount == 0 && childAt.getFitsSystemWindows()) {
                            i = Math.min(i, measuredHeight - getTopInset());
                        }
                        i3 += i;
                    }
                    i = minimumHeight + i5;
                    if (childCount == 0) {
                        i = Math.min(i, measuredHeight - getTopInset());
                    }
                    i3 += i;
                }
            }
        }
        int max = Math.max(0, i3);
        this.f11014c = max;
        return max;
    }

    public int getDownNestedScrollRange() {
        int i = this.f11015d;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                C0912Ne c0912Ne = (C0912Ne) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) c0912Ne).topMargin + ((LinearLayout.LayoutParams) c0912Ne).bottomMargin + childAt.getMeasuredHeight();
                int i4 = c0912Ne.f10349a;
                if ((i4 & 1) == 0) {
                    break;
                }
                i3 += measuredHeight;
                if ((i4 & 2) != 0) {
                    i3 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f11015d = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f11024m;
    }

    public RW0 getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof RW0) {
            return (RW0) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int minimumHeight = getMinimumHeight();
        if (minimumHeight != 0) {
            int i = (minimumHeight * 2) + topInset;
            return i < getHeight() ? i : minimumHeight + topInset;
        }
        int childCount = getChildCount();
        int minimumHeight2 = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
        if (minimumHeight2 == 0) {
            return getHeight() / 3;
        }
        int i2 = (minimumHeight2 * 2) + topInset;
        return i2 < getHeight() ? i2 : minimumHeight2 + topInset;
    }

    public int getPendingAction() {
        return this.f11017f;
    }

    public Drawable getStatusBarForeground() {
        return this.f11034w;
    }

    @Deprecated
    public float getTargetElevation() {
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final int getTopInset() {
        Qt2 qt2 = this.f11018g;
        if (qt2 != null) {
            return qt2.m6117d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.f11013b;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                C0912Ne c0912Ne = (C0912Ne) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i4 = c0912Ne.f10349a;
                if ((i4 & 1) == 0) {
                    break;
                }
                int i5 = measuredHeight + ((LinearLayout.LayoutParams) c0912Ne).topMargin + ((LinearLayout.LayoutParams) c0912Ne).bottomMargin + i3;
                if (i2 == 0 && childAt.getFitsSystemWindows()) {
                    i5 -= getTopInset();
                }
                i3 = i5;
                if ((i4 & 2) != 0) {
                    i3 -= childAt.getMinimumHeight();
                    break;
                }
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f11013b = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof RW0) {
            AbstractC1676ZI.m8916P(this, (RW0) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (this.f11032u == null) {
            this.f11032u = new int[4];
        }
        int[] iArr = this.f11032u;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.f11020i;
        iArr[0] = z ? 2130969911 : -2130969911;
        iArr[1] = (z && this.f11021j) ? 2130969912 : -2130969912;
        iArr[2] = z ? 2130969907 : -2130969907;
        iArr[3] = (z && this.f11021j) ? 2130969906 : -2130969906;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f11025n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f11025n = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt2 = getChildAt(childCount);
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    childAt2.offsetTopAndBottom(topInset);
                }
            }
        }
        m5300c();
        this.f11016e = false;
        int childCount2 = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount2) {
                break;
            }
            if (((C0912Ne) getChildAt(i5).getLayoutParams()).f10351c != null) {
                this.f11016e = true;
                break;
            }
            i5++;
        }
        Drawable drawable = this.f11034w;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f11019h) {
            return;
        }
        if (!this.f11022k) {
            int childCount3 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount3) {
                    z2 = false;
                    break;
                }
                int i7 = ((C0912Ne) getChildAt(i6).getLayoutParams()).f10349a;
                if ((i7 & 1) == 1 && (i7 & 10) != 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        if (this.f11020i != z2) {
            this.f11020i = z2;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && getFitsSystemWindows() && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !childAt.getFitsSystemWindows()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = C90.m1104q(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i2));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        m5300c();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        final RW0 rw0;
        ColorStateList colorStateList;
        Context context = getContext();
        if (drawable instanceof RW0) {
            rw0 = (RW0) drawable;
        } else {
            ColorStateList m29538K = C10987fk0.m29538K(drawable);
            if (m29538K == null) {
                rw0 = null;
            } else {
                RW0 rw02 = new RW0();
                rw02.m6417q(m29538K);
                rw0 = rw02;
            }
        }
        if (rw0 != null && (colorStateList = rw0.f13172b.f11615c) != null) {
            this.f11033v = colorStateList.getDefaultColor();
            final ColorStateList colorStateList2 = this.f11023l;
            if (colorStateList2 != null) {
                Context context2 = getContext();
                TypedValue m4026f0 = AbstractC0677K8.m4026f0(2130968922, context2);
                final Integer valueOf = m4026f0 != null ? Integer.valueOf(LV1.m4369Y(context2, m4026f0)) : null;
                this.f11027p = new ValueAnimator.AnimatorUpdateListener() { // from class: Ie
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Integer num;
                        C0977Oe c0977Oe = C0977Oe.this;
                        LinkedHashSet linkedHashSet = c0977Oe.f11029r;
                        ArrayList arrayList = c0977Oe.f11028q;
                        int m4357M = LV1.m4357M(((Float) valueAnimator.getAnimatedValue()).floatValue(), c0977Oe.f11033v, colorStateList2.getDefaultColor());
                        ColorStateList valueOf2 = ColorStateList.valueOf(m4357M);
                        RW0 rw03 = rw0;
                        rw03.m6417q(valueOf2);
                        if (c0977Oe.f11034w != null && (num = c0977Oe.f11035x) != null && num.equals(valueOf)) {
                            c0977Oe.f11034w.setTint(m4357M);
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (it.next() != null) {
                                    throw new ClassCastException();
                                }
                                if (rw03.f13172b.f11615c != null) {
                                    throw null;
                                }
                            }
                        }
                        if (linkedHashSet.isEmpty()) {
                            return;
                        }
                        Iterator it2 = linkedHashSet.iterator();
                        if (it2.hasNext()) {
                            throw GD0.m2522d(it2);
                        }
                    }
                };
            } else {
                rw0.m6413m(context);
                this.f11027p = new C0634Je(0, this, rw0);
            }
            drawable = rw0;
        }
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof RW0) {
            ((RW0) background).m6416p(f);
        }
    }

    public void setExpanded(boolean z) {
        m5301d(z, isLaidOut(), true);
    }

    public void setLiftOnScroll(boolean z) {
        this.f11022k = z;
    }

    public void setLiftOnScrollColor(ColorStateList colorStateList) {
        if (this.f11023l != colorStateList) {
            this.f11023l = colorStateList;
            setBackground(getBackground());
        }
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f11024m = -1;
        if (view != null) {
            this.f11025n = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.f11025n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f11025n = null;
    }

    public void setLiftOnScrollTargetViewId(int i) {
        this.f11024m = i;
        WeakReference weakReference = this.f11025n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f11025n = null;
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.f11019h = z;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setPendingAction(int i) {
        this.f11017f = i;
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f11034w;
        if (drawable2 != drawable) {
            Integer num = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f11034w = mutate;
            if (mutate instanceof RW0) {
                num = Integer.valueOf(((RW0) mutate).f13192v);
            } else {
                ColorStateList m29538K = C10987fk0.m29538K(mutate);
                if (m29538K != null) {
                    num = Integer.valueOf(m29538K.getDefaultColor());
                }
            }
            this.f11035x = num;
            Drawable drawable3 = this.f11034w;
            boolean z = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f11034w.setState(getDrawableState());
                }
                this.f11034w.setLayoutDirection(getLayoutDirection());
                this.f11034w.setVisible(getVisibility() == 0, false);
                this.f11034w.setCallback(this);
            }
            if (this.f11034w != null && getTopInset() > 0) {
                z = true;
            }
            setWillNotDraw(!z);
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(int i) {
        setStatusBarForeground(AbstractC12602pe0.m33386y(i, getContext()));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        AbstractC10379bz0.m10841X(this, f);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f11034w;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f11034w;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new C0912Ne();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m5298b(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m5298b(layoutParams);
    }
}
