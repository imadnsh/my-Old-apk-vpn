package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p000.AbstractC0822MF;
import p000.AbstractC12302nn2;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.AbstractC9831Vv1;
import p000.C0716Ke;
import p000.C0977Oe;
import p000.C1017PF;
import p000.C10456cU1;
import p000.C1152RF;
import p000.C12101mb0;
import p000.C1320Ts;
import p000.C13454uq1;
import p000.C8189ti;
import p000.F71;
import p000.G71;
import p000.In2;
import p000.InterfaceC0755LF;
import p000.InterfaceC0886NF;
import p000.Qt2;
import p000.ViewGroupOnHierarchyChangeListenerC0951OF;
import p000.ViewTreeObserverOnPreDrawListenerC1084QF;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class CoordinatorLayout extends ViewGroup implements F71, G71 {

    /* renamed from: s */
    public static final String f20800s;

    /* renamed from: t */
    public static final Class[] f20801t;

    /* renamed from: u */
    public static final ThreadLocal f20802u;

    /* renamed from: v */
    public static final C12101mb0 f20803v;

    /* renamed from: w */
    public static final C13454uq1 f20804w;

    /* renamed from: a */
    public final ArrayList f20805a;

    /* renamed from: b */
    public final C1320Ts f20806b;

    /* renamed from: c */
    public final ArrayList f20807c;

    /* renamed from: d */
    public final int[] f20808d;

    /* renamed from: e */
    public final int[] f20809e;

    /* renamed from: f */
    public boolean f20810f;

    /* renamed from: g */
    public boolean f20811g;

    /* renamed from: h */
    public final int[] f20812h;

    /* renamed from: i */
    public View f20813i;

    /* renamed from: j */
    public View f20814j;

    /* renamed from: k */
    public ViewTreeObserverOnPreDrawListenerC1084QF f20815k;

    /* renamed from: l */
    public boolean f20816l;

    /* renamed from: m */
    public Qt2 f20817m;

    /* renamed from: n */
    public boolean f20818n;

    /* renamed from: o */
    public Drawable f20819o;

    /* renamed from: p */
    public ViewGroup.OnHierarchyChangeListener f20820p;

    /* renamed from: q */
    public C0716Ke f20821q;

    /* renamed from: r */
    public final C8189ti f20822r;

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f20800s = r0 != null ? r0.getName() : null;
        f20803v = new C12101mb0(11);
        f20801t = new Class[]{Context.class, AttributeSet.class};
        f20802u = new ThreadLocal();
        f20804w = new C13454uq1(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968984);
        this.f20805a = new ArrayList();
        this.f20806b = new C1320Ts(15);
        this.f20807c = new ArrayList();
        this.f20808d = new int[2];
        this.f20809e = new int[2];
        this.f20822r = new C8189ti();
        int[] iArr = AbstractC9831Vv1.f16579a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 2130968984, 0);
        AbstractC13935xn2.m35856p(this, context, iArr, attributeSet, obtainStyledAttributes, 2130968984, 0);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f20812h = intArray;
            float f = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i = 0; i < length; i++) {
                this.f20812h[i] = (int) (r1[i] * f);
            }
        }
        this.f20819o = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        m9574y();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0951OF(this));
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* renamed from: a */
    public static Rect m9556a() {
        Rect rect = (Rect) f20804w.mo3940b();
        return rect == null ? new Rect() : rect;
    }

    /* renamed from: l */
    public static void m9557l(int i, Rect rect, Rect rect2, C1017PF c1017pf, int i2, int i3) {
        int i4 = c1017pf.f11433c;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = c1017pf.f11434d;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & 112) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        int width = i8 != 1 ? i8 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i9 != 16 ? i9 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i6 == 1) {
            width -= i2 / 2;
        } else if (i6 != 5) {
            width -= i2;
        }
        if (i7 == 16) {
            height -= i3 / 2;
        } else if (i7 != 80) {
            height -= i3;
        }
        rect2.set(width, height, i2 + width, i3 + height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static C1017PF m9558n(View view) {
        C1017PF c1017pf = (C1017PF) view.getLayoutParams();
        if (!c1017pf.f11432b) {
            if (view instanceof InterfaceC0755LF) {
                AbstractC0822MF behavior = ((C0977Oe) ((InterfaceC0755LF) view)).getBehavior();
                if (behavior == null) {
                    AbstractC6925S.m30751h("CoordinatorLayout", "Attached behavior class is null");
                }
                c1017pf.m5563b(behavior);
                c1017pf.f11432b = true;
                return c1017pf;
            }
            InterfaceC0886NF interfaceC0886NF = null;
            for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                interfaceC0886NF = (InterfaceC0886NF) cls.getAnnotation(InterfaceC0886NF.class);
                if (interfaceC0886NF != null) {
                    break;
                }
            }
            if (interfaceC0886NF != null) {
                try {
                    c1017pf.m5563b((AbstractC0822MF) interfaceC0886NF.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e) {
                    AbstractC6925S.m30752i("CoordinatorLayout", "Default behavior class " + interfaceC0886NF.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                }
            }
            c1017pf.f11432b = true;
        }
        return c1017pf;
    }

    /* renamed from: w */
    public static void m9559w(int i, View view) {
        C1017PF c1017pf = (C1017PF) view.getLayoutParams();
        int i2 = c1017pf.f11439i;
        if (i2 != i) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            view.offsetLeftAndRight(i - i2);
            c1017pf.f11439i = i;
        }
    }

    /* renamed from: x */
    public static void m9560x(int i, View view) {
        C1017PF c1017pf = (C1017PF) view.getLayoutParams();
        int i2 = c1017pf.f11440j;
        if (i2 != i) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            view.offsetTopAndBottom(i - i2);
            c1017pf.f11440j = i;
        }
    }

    @Override // p000.F71
    /* renamed from: b */
    public final void mo2110b(int i, View view) {
        C8189ti c8189ti = this.f20822r;
        if (i == 1) {
            c8189ti.f57947b = 0;
        } else {
            c8189ti.f57946a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C1017PF c1017pf = (C1017PF) childAt.getLayoutParams();
            if (c1017pf.m5562a(i)) {
                AbstractC0822MF abstractC0822MF = c1017pf.f11431a;
                if (abstractC0822MF != null) {
                    abstractC0822MF.mo4700q(this, childAt, view, i);
                }
                if (i == 0) {
                    c1017pf.f11443m = false;
                } else if (i == 1) {
                    c1017pf.f11444n = false;
                }
                c1017pf.f11445o = false;
            }
        }
        this.f20814j = null;
    }

    @Override // p000.F71
    /* renamed from: c */
    public final void mo2111c(View view, View view2, int i, int i2) {
        C8189ti c8189ti = this.f20822r;
        if (i2 == 1) {
            c8189ti.f57947b = i;
        } else {
            c8189ti.f57946a = i;
        }
        this.f20814j = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((C1017PF) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1017PF) && super.checkLayoutParams(layoutParams);
    }

    @Override // p000.F71
    /* renamed from: d */
    public final void mo2112d(View view, int i, int i2, int[] iArr, int i3) {
        AbstractC0822MF abstractC0822MF;
        int childCount = getChildCount();
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C1017PF c1017pf = (C1017PF) childAt.getLayoutParams();
                if (c1017pf.m5562a(i3) && (abstractC0822MF = c1017pf.f11431a) != null) {
                    int[] iArr2 = this.f20808d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0822MF.mo4694k(this, childAt, view, i, i2, iArr2, i3);
                    i4 = i > 0 ? Math.max(i4, iArr2[0]) : Math.min(i4, iArr2[0]);
                    i5 = i2 > 0 ? Math.max(i5, iArr2[1]) : Math.min(i5, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z) {
            m9567p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        AbstractC0822MF abstractC0822MF = ((C1017PF) view.getLayoutParams()).f11431a;
        if (abstractC0822MF != null) {
            abstractC0822MF.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f20819o;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m9561e(C1017PF c1017pf, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1017pf).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) c1017pf).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1017pf).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) c1017pf).bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: f */
    public final void m9562f(View view, Rect rect, boolean z) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m9564k(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @Override // p000.G71
    /* renamed from: g */
    public final void mo2491g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        AbstractC0822MF abstractC0822MF;
        int childCount = getChildCount();
        int i6 = 0;
        int i7 = 0;
        boolean z = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C1017PF c1017pf = (C1017PF) childAt.getLayoutParams();
                if (c1017pf.m5562a(i5) && (abstractC0822MF = c1017pf.f11431a) != null) {
                    int[] iArr2 = this.f20808d;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0822MF.mo4695l(this, childAt, i2, i3, i4, iArr2);
                    i6 = i3 > 0 ? Math.max(i6, iArr2[0]) : Math.min(i6, iArr2[0]);
                    i7 = i4 > 0 ? Math.max(i7, iArr2[1]) : Math.min(i7, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + i6;
        iArr[1] = iArr[1] + i7;
        if (z) {
            m9567p(1);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1017PF(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1017PF(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        m9572u();
        return Collections.unmodifiableList(this.f20805a);
    }

    public final Qt2 getLastWindowInsets() {
        return this.f20817m;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C8189ti c8189ti = this.f20822r;
        return c8189ti.f57947b | c8189ti.f57946a;
    }

    public Drawable getStatusBarBackground() {
        return this.f20819o;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // p000.F71
    /* renamed from: h */
    public final void mo2113h(View view, int i, int i2, int i3, int i4, int i5) {
        mo2491g(view, i, i2, i3, i4, 0, this.f20809e);
    }

    @Override // p000.F71
    /* renamed from: i */
    public final boolean mo2114i(View view, View view2, int i, int i2) {
        View view3;
        int i3;
        int i4;
        int childCount = getChildCount();
        int i5 = 0;
        boolean z = false;
        while (i5 < childCount) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 8) {
                view3 = view;
                i3 = i;
                i4 = i2;
            } else {
                C1017PF c1017pf = (C1017PF) childAt.getLayoutParams();
                AbstractC0822MF abstractC0822MF = c1017pf.f11431a;
                if (abstractC0822MF != null) {
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    boolean mo4699p = abstractC0822MF.mo4699p(this, childAt, view3, i3, i4);
                    z |= mo4699p;
                    if (i4 == 0) {
                        c1017pf.f11443m = mo4699p;
                    } else if (i4 == 1) {
                        c1017pf.f11444n = mo4699p;
                    }
                } else {
                    view3 = view;
                    i3 = i;
                    i4 = i2;
                    if (i4 == 0) {
                        c1017pf.f11443m = false;
                    } else if (i4 == 1) {
                        c1017pf.f11444n = false;
                    }
                }
            }
            i5++;
            view = view3;
            i = i3;
            i2 = i4;
        }
        return z;
    }

    /* renamed from: j */
    public final List m9563j(View view) {
        C10456cU1 c10456cU1 = (C10456cU1) this.f20806b.f15039c;
        int i = c10456cU1.f22544c;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) c10456cU1.m11055j(i2);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c10456cU1.m11054f(i2));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    /* renamed from: k */
    public final void m9564k(View view, Rect rect) {
        ThreadLocal threadLocal = In2.f6610a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = In2.f6610a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        In2.m3675a(this, view, matrix);
        ThreadLocal threadLocal3 = In2.f6611b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    /* renamed from: m */
    public final int m9565m(int i) {
        int[] iArr = this.f20812h;
        if (iArr == null) {
            AbstractC6925S.m30751h("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        AbstractC6925S.m30751h("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    /* renamed from: o */
    public final boolean m9566o(View view, int i, int i2) {
        C13454uq1 c13454uq1 = f20804w;
        Rect m9556a = m9556a();
        m9564k(view, m9556a);
        try {
            return m9556a.contains(i, i2);
        } finally {
            m9556a.setEmpty();
            c13454uq1.mo3939a(m9556a);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m9573v();
        if (this.f20816l) {
            if (this.f20815k == null) {
                this.f20815k = new ViewTreeObserverOnPreDrawListenerC1084QF(this, 0);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f20815k);
        }
        if (this.f20817m == null) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            if (getFitsSystemWindows()) {
                AbstractC12302nn2.m32815c(this);
            }
        }
        this.f20811g = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m9573v();
        if (this.f20816l && this.f20815k != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f20815k);
        }
        View view = this.f20814j;
        if (view != null) {
            mo2110b(0, view);
        }
        this.f20811g = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f20818n || this.f20819o == null) {
            return;
        }
        Qt2 qt2 = this.f20817m;
        int m6117d = qt2 != null ? qt2.m6117d() : 0;
        if (m6117d > 0) {
            this.f20819o.setBounds(0, 0, getWidth(), m6117d);
            this.f20819o.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m9573v();
        }
        boolean m9571t = m9571t(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return m9571t;
        }
        this.f20813i = null;
        m9573v();
        return m9571t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        AbstractC0822MF abstractC0822MF;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList = this.f20805a;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) arrayList.get(i5);
            if (view.getVisibility() != 8 && ((abstractC0822MF = ((C1017PF) view.getLayoutParams()).f11431a) == null || !abstractC0822MF.mo4691h(this, view, layoutDirection))) {
                m9568q(layoutDirection, view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r27, int r28) {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C1017PF c1017pf = (C1017PF) childAt.getLayoutParams();
                if (c1017pf.m5562a(0)) {
                    AbstractC0822MF abstractC0822MF = c1017pf.f11431a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        AbstractC0822MF abstractC0822MF;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                C1017PF c1017pf = (C1017PF) childAt.getLayoutParams();
                if (c1017pf.m5562a(0) && (abstractC0822MF = c1017pf.f11431a) != null) {
                    z |= abstractC0822MF.mo4693j(view);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo2112d(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo2113h(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        mo2111c(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C1152RF)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C1152RF c1152rf = (C1152RF) parcelable;
        super.onRestoreInstanceState(c1152rf.f58132a);
        SparseArray sparseArray = c1152rf.f12965c;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0822MF abstractC0822MF = m9558n(childAt).f11431a;
            if (id != -1 && abstractC0822MF != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                abstractC0822MF.mo4697n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable mo4698o;
        C1152RF c1152rf = new C1152RF(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            AbstractC0822MF abstractC0822MF = ((C1017PF) childAt.getLayoutParams()).f11431a;
            if (id != -1 && abstractC0822MF != null && (mo4698o = abstractC0822MF.mo4698o(childAt)) != null) {
                sparseArray.append(id, mo4698o);
            }
        }
        c1152rf.f12965c = sparseArray;
        return c1152rf;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return mo2114i(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo2110b(0, view);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean m9571t;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.f20813i;
        boolean z = false;
        if (view != null) {
            AbstractC0822MF abstractC0822MF = ((C1017PF) view.getLayoutParams()).f11431a;
            m9571t = abstractC0822MF != null ? abstractC0822MF.mo4701r(this, this.f20813i, motionEvent) : false;
        } else {
            m9571t = m9571t(motionEvent, 1);
            if (actionMasked != 0 && m9571t) {
                z = true;
            }
        }
        if (this.f20813i == null || actionMasked == 3) {
            m9571t |= super.onTouchEvent(motionEvent);
        } else if (z) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.setAction(3);
            super.onTouchEvent(obtain);
            obtain.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return m9571t;
        }
        this.f20813i = null;
        m9573v();
        return m9571t;
    }

    /* renamed from: p */
    public final void m9567p(int i) {
        int i2;
        Rect rect;
        int i3;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList2;
        C1017PF c1017pf;
        int i10;
        int i11;
        Rect rect2;
        int i12;
        View view;
        AbstractC0822MF abstractC0822MF;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int layoutDirection = getLayoutDirection();
        ArrayList arrayList3 = this.f20805a;
        int size = arrayList3.size();
        Rect m9556a = m9556a();
        Rect m9556a2 = m9556a();
        Rect m9556a3 = m9556a();
        int i13 = 0;
        while (true) {
            C13454uq1 c13454uq1 = f20804w;
            if (i13 >= size) {
                Rect rect3 = m9556a3;
                m9556a.setEmpty();
                c13454uq1.mo3939a(m9556a);
                m9556a2.setEmpty();
                c13454uq1.mo3939a(m9556a2);
                rect3.setEmpty();
                c13454uq1.mo3939a(rect3);
                return;
            }
            View view2 = (View) arrayList3.get(i13);
            C1017PF c1017pf2 = (C1017PF) view2.getLayoutParams();
            if (i != 0 || view2.getVisibility() != 8) {
                int i14 = 0;
                while (i14 < i13) {
                    if (c1017pf2.f11442l == ((View) arrayList3.get(i14))) {
                        C1017PF c1017pf3 = (C1017PF) view2.getLayoutParams();
                        if (c1017pf3.f11441k != null) {
                            Rect m9556a4 = m9556a();
                            Rect m9556a5 = m9556a();
                            C1017PF c1017pf4 = c1017pf2;
                            Rect m9556a6 = m9556a();
                            m9564k(c1017pf3.f11441k, m9556a4);
                            m9562f(view2, m9556a5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            View view3 = view2;
                            int measuredHeight = view3.getMeasuredHeight();
                            arrayList2 = arrayList3;
                            c1017pf = c1017pf4;
                            i10 = i14;
                            layoutDirection = layoutDirection;
                            i12 = i13;
                            view = view3;
                            m9557l(layoutDirection, m9556a4, m9556a6, c1017pf3, measuredWidth, measuredHeight);
                            i11 = size;
                            rect2 = m9556a3;
                            boolean z4 = (m9556a6.left == m9556a5.left && m9556a6.top == m9556a5.top) ? false : true;
                            m9561e(c1017pf3, m9556a6, measuredWidth, measuredHeight);
                            int i15 = m9556a6.left - m9556a5.left;
                            int i16 = m9556a6.top - m9556a5.top;
                            if (i15 != 0) {
                                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                                view.offsetLeftAndRight(i15);
                            }
                            if (i16 != 0) {
                                WeakHashMap weakHashMap3 = AbstractC13935xn2.f60606a;
                                view.offsetTopAndBottom(i16);
                            }
                            if (z4 && (abstractC0822MF = c1017pf3.f11431a) != null) {
                                abstractC0822MF.mo4687d(this, view, c1017pf3.f11441k);
                            }
                            m9556a4.setEmpty();
                            c13454uq1.mo3939a(m9556a4);
                            m9556a5.setEmpty();
                            c13454uq1.mo3939a(m9556a5);
                            m9556a6.setEmpty();
                            c13454uq1.mo3939a(m9556a6);
                            i14 = i10 + 1;
                            c1017pf2 = c1017pf;
                            view2 = view;
                            arrayList3 = arrayList2;
                            size = i11;
                            i13 = i12;
                            m9556a3 = rect2;
                        }
                    }
                    arrayList2 = arrayList3;
                    c1017pf = c1017pf2;
                    i10 = i14;
                    i11 = size;
                    rect2 = m9556a3;
                    i12 = i13;
                    view = view2;
                    i14 = i10 + 1;
                    c1017pf2 = c1017pf;
                    view2 = view;
                    arrayList3 = arrayList2;
                    size = i11;
                    i13 = i12;
                    m9556a3 = rect2;
                }
                ArrayList arrayList4 = arrayList3;
                C1017PF c1017pf5 = c1017pf2;
                int i17 = size;
                Rect rect4 = m9556a3;
                i2 = i13;
                View view4 = view2;
                m9562f(view4, m9556a2, true);
                if (c1017pf5.f11437g != 0 && !m9556a2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(c1017pf5.f11437g, layoutDirection);
                    int i18 = absoluteGravity & 112;
                    if (i18 == 48) {
                        m9556a.top = Math.max(m9556a.top, m9556a2.bottom);
                    } else if (i18 == 80) {
                        m9556a.bottom = Math.max(m9556a.bottom, getHeight() - m9556a2.top);
                    }
                    int i19 = absoluteGravity & 7;
                    if (i19 == 3) {
                        m9556a.left = Math.max(m9556a.left, m9556a2.right);
                    } else if (i19 == 5) {
                        m9556a.right = Math.max(m9556a.right, getWidth() - m9556a2.left);
                    }
                }
                if (c1017pf5.f11438h != 0 && view4.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = AbstractC13935xn2.f60606a;
                    if (view4.isLaidOut() && view4.getWidth() > 0 && view4.getHeight() > 0) {
                        C1017PF c1017pf6 = (C1017PF) view4.getLayoutParams();
                        AbstractC0822MF abstractC0822MF2 = c1017pf6.f11431a;
                        Rect m9556a7 = m9556a();
                        Rect m9556a8 = m9556a();
                        m9556a8.set(view4.getLeft(), view4.getTop(), view4.getRight(), view4.getBottom());
                        if (abstractC0822MF2 == null || !abstractC0822MF2.mo4684a(view4)) {
                            m9556a7.set(m9556a8);
                        } else if (!m9556a8.contains(m9556a7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + m9556a7.toShortString() + " | Bounds:" + m9556a8.toShortString());
                        }
                        m9556a8.setEmpty();
                        c13454uq1.mo3939a(m9556a8);
                        if (m9556a7.isEmpty()) {
                            m9556a7.setEmpty();
                            c13454uq1.mo3939a(m9556a7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(c1017pf6.f11438h, layoutDirection);
                            if ((absoluteGravity2 & 48) != 48 || (i8 = (m9556a7.top - ((ViewGroup.MarginLayoutParams) c1017pf6).topMargin) - c1017pf6.f11440j) >= (i9 = m9556a.top)) {
                                z2 = false;
                            } else {
                                m9560x(i9 - i8, view4);
                                z2 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - m9556a7.bottom) - ((ViewGroup.MarginLayoutParams) c1017pf6).bottomMargin) + c1017pf6.f11440j) < (i7 = m9556a.bottom)) {
                                m9560x(height - i7, view4);
                                z2 = true;
                            }
                            if (!z2) {
                                m9560x(0, view4);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i5 = (m9556a7.left - ((ViewGroup.MarginLayoutParams) c1017pf6).leftMargin) - c1017pf6.f11439i) >= (i6 = m9556a.left)) {
                                z3 = false;
                            } else {
                                m9559w(i6 - i5, view4);
                                z3 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - m9556a7.right) - ((ViewGroup.MarginLayoutParams) c1017pf6).rightMargin) + c1017pf6.f11439i) < (i4 = m9556a.right)) {
                                m9559w(width - i4, view4);
                                z3 = true;
                            }
                            if (!z3) {
                                m9559w(0, view4);
                            }
                            m9556a7.setEmpty();
                            c13454uq1.mo3939a(m9556a7);
                        }
                    }
                }
                if (i != 2) {
                    rect = rect4;
                    rect.set(((C1017PF) view4.getLayoutParams()).f11446p);
                    if (rect.equals(m9556a2)) {
                        arrayList = arrayList4;
                        i3 = i17;
                    } else {
                        ((C1017PF) view4.getLayoutParams()).f11446p.set(m9556a2);
                    }
                } else {
                    rect = rect4;
                }
                int i20 = i2 + 1;
                i3 = i17;
                while (true) {
                    arrayList = arrayList4;
                    if (i20 >= i3) {
                        break;
                    }
                    View view5 = (View) arrayList.get(i20);
                    C1017PF c1017pf7 = (C1017PF) view5.getLayoutParams();
                    AbstractC0822MF abstractC0822MF3 = c1017pf7.f11431a;
                    if (abstractC0822MF3 != null && abstractC0822MF3.mo4685b(view5, view4)) {
                        if (i == 0 && c1017pf7.f11445o) {
                            c1017pf7.f11445o = false;
                        } else {
                            if (i != 2) {
                                z = abstractC0822MF3.mo4687d(this, view5, view4);
                            } else {
                                abstractC0822MF3.mo4688e(this, view4);
                                z = true;
                            }
                            if (i == 1) {
                                c1017pf7.f11445o = z;
                            }
                        }
                    }
                    i20++;
                    arrayList4 = arrayList;
                }
            } else {
                arrayList = arrayList3;
                i3 = size;
                rect = m9556a3;
                i2 = i13;
            }
            i13 = i2 + 1;
            m9556a3 = rect;
            size = i3;
            arrayList3 = arrayList;
        }
    }

    /* renamed from: q */
    public final void m9568q(int i, View view) {
        Rect m9556a;
        Rect m9556a2;
        C1017PF c1017pf = (C1017PF) view.getLayoutParams();
        View view2 = c1017pf.f11441k;
        if (view2 == null && c1017pf.f11436f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        C13454uq1 c13454uq1 = f20804w;
        if (view2 != null) {
            m9556a = m9556a();
            m9556a2 = m9556a();
            try {
                m9564k(view2, m9556a);
                C1017PF c1017pf2 = (C1017PF) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                m9557l(i, m9556a, m9556a2, c1017pf2, measuredWidth, measuredHeight);
                m9561e(c1017pf2, m9556a2, measuredWidth, measuredHeight);
                view.layout(m9556a2.left, m9556a2.top, m9556a2.right, m9556a2.bottom);
                return;
            } finally {
                m9556a.setEmpty();
                c13454uq1.mo3939a(m9556a);
                m9556a2.setEmpty();
                c13454uq1.mo3939a(m9556a2);
            }
        }
        int i2 = c1017pf.f11435e;
        if (i2 < 0) {
            C1017PF c1017pf3 = (C1017PF) view.getLayoutParams();
            m9556a = m9556a();
            m9556a.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1017pf3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1017pf3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1017pf3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c1017pf3).bottomMargin);
            if (this.f20817m != null) {
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    m9556a.left = this.f20817m.m6115b() + m9556a.left;
                    m9556a.top = this.f20817m.m6117d() + m9556a.top;
                    m9556a.right -= this.f20817m.m6116c();
                    m9556a.bottom -= this.f20817m.m6114a();
                }
            }
            m9556a2 = m9556a();
            int i3 = c1017pf3.f11433c;
            if ((i3 & 7) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & 112) == 0) {
                i3 |= 48;
            }
            Gravity.apply(i3, view.getMeasuredWidth(), view.getMeasuredHeight(), m9556a, m9556a2, i);
            view.layout(m9556a2.left, m9556a2.top, m9556a2.right, m9556a2.bottom);
            return;
        }
        C1017PF c1017pf4 = (C1017PF) view.getLayoutParams();
        int i4 = c1017pf4.f11433c;
        if (i4 == 0) {
            i4 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = absoluteGravity & 7;
        int i6 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i == 1) {
            i2 = width - i2;
        }
        int m9565m = m9565m(i2) - measuredWidth2;
        if (i5 == 1) {
            m9565m += measuredWidth2 / 2;
        } else if (i5 == 5) {
            m9565m += measuredWidth2;
        }
        int i7 = i6 != 16 ? i6 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1017pf4).leftMargin, Math.min(m9565m, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) c1017pf4).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c1017pf4).topMargin, Math.min(i7, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) c1017pf4).bottomMargin));
        view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
    }

    /* renamed from: r */
    public final void m9569r(View view, int i, int i2, int i3) {
        measureChildWithMargins(view, i, i2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        AbstractC0822MF abstractC0822MF = ((C1017PF) view.getLayoutParams()).f11431a;
        if (abstractC0822MF == null || !abstractC0822MF.mo4696m(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.f20810f) {
            return;
        }
        if (this.f20813i == null) {
            int childCount = getChildCount();
            MotionEvent motionEvent = null;
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                AbstractC0822MF abstractC0822MF = ((C1017PF) childAt.getLayoutParams()).f11431a;
                if (abstractC0822MF != null) {
                    if (motionEvent == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                    }
                    abstractC0822MF.mo4690g(this, childAt, motionEvent);
                }
            }
            if (motionEvent != null) {
                motionEvent.recycle();
            }
        }
        m9573v();
        this.f20810f = true;
    }

    /* renamed from: s */
    public final boolean m9570s(AbstractC0822MF abstractC0822MF, View view, MotionEvent motionEvent, int i) {
        if (i == 0) {
            return abstractC0822MF.mo4690g(this, view, motionEvent);
        }
        if (i == 1) {
            return abstractC0822MF.mo4701r(this, view, motionEvent);
        }
        throw new IllegalArgumentException();
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m9574y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f20820p = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f20819o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.f20819o = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.f20819o.setState(getDrawableState());
                }
                Drawable drawable3 = this.f20819o;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                drawable3.setLayoutDirection(getLayoutDirection());
                this.f20819o.setVisible(getVisibility() == 0, false);
                this.f20819o.setCallback(this);
            }
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        setStatusBarBackground(i != 0 ? getContext().getDrawable(i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f20819o;
        if (drawable == null || drawable.isVisible() == z) {
            return;
        }
        this.f20819o.setVisible(z, false);
    }

    /* renamed from: t */
    public final boolean m9571t(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f20807c;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            arrayList.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        C12101mb0 c12101mb0 = f20803v;
        if (c12101mb0 != null) {
            Collections.sort(arrayList, c12101mb0);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList.get(i3);
            AbstractC0822MF abstractC0822MF = ((C1017PF) view.getLayoutParams()).f11431a;
            if (z && actionMasked != 0) {
                if (abstractC0822MF != null) {
                    if (motionEvent2 == null) {
                        motionEvent2 = MotionEvent.obtain(motionEvent);
                        motionEvent2.setAction(3);
                    }
                    m9570s(abstractC0822MF, view, motionEvent2, i);
                }
            } else if (!z && abstractC0822MF != null && (z = m9570s(abstractC0822MF, view, motionEvent, i))) {
                this.f20813i = view;
                if (actionMasked != 3 && actionMasked != 1) {
                    for (int i4 = 0; i4 < i3; i4++) {
                        View view2 = (View) arrayList.get(i4);
                        AbstractC0822MF abstractC0822MF2 = ((C1017PF) view2.getLayoutParams()).f11431a;
                        if (abstractC0822MF2 != null) {
                            if (motionEvent2 == null) {
                                motionEvent2 = MotionEvent.obtain(motionEvent);
                                motionEvent2.setAction(3);
                            }
                            m9570s(abstractC0822MF2, view2, motionEvent2, i);
                        }
                    }
                }
            }
        }
        arrayList.clear();
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00f9, code lost:
    
        if ((android.view.Gravity.getAbsoluteGravity(r8.f11438h, r12) & r13) == r13) goto L72;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9572u() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m9572u():void");
    }

    /* renamed from: v */
    public final void m9573v() {
        View view = this.f20813i;
        if (view != null) {
            AbstractC0822MF abstractC0822MF = ((C1017PF) view.getLayoutParams()).f11431a;
            if (abstractC0822MF != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                abstractC0822MF.mo4701r(this, this.f20813i, obtain);
                obtain.recycle();
            }
            this.f20813i = null;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ((C1017PF) getChildAt(i).getLayoutParams()).getClass();
        }
        this.f20810f = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f20819o;
    }

    /* renamed from: y */
    public final void m9574y() {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        if (!getFitsSystemWindows()) {
            AbstractC12631pn2.m33424m(this, null);
            return;
        }
        if (this.f20821q == null) {
            this.f20821q = new C0716Ke(this, 3);
        }
        AbstractC12631pn2.m33424m(this, this.f20821q);
        setSystemUiVisibility(1280);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C1017PF ? new C1017PF((C1017PF) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1017PF((ViewGroup.MarginLayoutParams) layoutParams) : new C1017PF(layoutParams);
    }
}
