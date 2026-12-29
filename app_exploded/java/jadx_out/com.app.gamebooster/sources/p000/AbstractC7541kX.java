package p000;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: kX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7541kX extends ViewGroup {

    /* renamed from: D */
    public static final int[] f50896D = {R.attr.colorPrimaryDark};

    /* renamed from: E */
    public static final int[] f50897E = {R.attr.layout_gravity};

    /* renamed from: F */
    public static final boolean f50898F;

    /* renamed from: G */
    public static final boolean f50899G;

    /* renamed from: H */
    public static final boolean f50900H;

    /* renamed from: A */
    public Rect f50901A;

    /* renamed from: B */
    public Matrix f50902B;

    /* renamed from: C */
    public final T41 f50903C;

    /* renamed from: a */
    public final C6570fX f50904a;

    /* renamed from: b */
    public float f50905b;

    /* renamed from: c */
    public final int f50906c;

    /* renamed from: d */
    public int f50907d;

    /* renamed from: e */
    public float f50908e;

    /* renamed from: f */
    public final Paint f50909f;

    /* renamed from: g */
    public final Dn2 f50910g;

    /* renamed from: h */
    public final Dn2 f50911h;

    /* renamed from: i */
    public final C7476jX f50912i;

    /* renamed from: j */
    public final C7476jX f50913j;

    /* renamed from: k */
    public int f50914k;

    /* renamed from: l */
    public boolean f50915l;

    /* renamed from: m */
    public boolean f50916m;

    /* renamed from: n */
    public int f50917n;

    /* renamed from: o */
    public int f50918o;

    /* renamed from: p */
    public int f50919p;

    /* renamed from: q */
    public int f50920q;

    /* renamed from: r */
    public boolean f50921r;

    /* renamed from: s */
    public InterfaceC6634gX f50922s;

    /* renamed from: t */
    public ArrayList f50923t;

    /* renamed from: u */
    public float f50924u;

    /* renamed from: v */
    public float f50925v;

    /* renamed from: w */
    public Drawable f50926w;

    /* renamed from: x */
    public WindowInsets f50927x;

    /* renamed from: y */
    public boolean f50928y;

    /* renamed from: z */
    public final ArrayList f50929z;

    static {
        int i = Build.VERSION.SDK_INT;
        f50898F = true;
        f50899G = true;
        f50900H = i >= 29;
    }

    public AbstractC7541kX(S92 s92) {
        super(s92, null, 2130969065);
        this.f50904a = new C6570fX(0);
        this.f50907d = -1728053248;
        this.f50909f = new Paint();
        this.f50916m = true;
        this.f50917n = 3;
        this.f50918o = 3;
        this.f50919p = 3;
        this.f50920q = 3;
        this.f50903C = new T41(this, 13);
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.f50906c = (int) ((64.0f * f) + 0.5f);
        float f2 = f * 400.0f;
        C7476jX c7476jX = new C7476jX(this, 3);
        this.f50912i = c7476jX;
        C7476jX c7476jX2 = new C7476jX(this, 5);
        this.f50913j = c7476jX2;
        Dn2 dn2 = new Dn2(getContext(), this, c7476jX);
        dn2.f2912b = (int) (dn2.f2912b * 1.0f);
        this.f50910g = dn2;
        dn2.f2927q = 1;
        dn2.f2924n = f2;
        c7476jX.f50069e = dn2;
        Dn2 dn22 = new Dn2(getContext(), this, c7476jX2);
        dn22.f2912b = (int) (1.0f * dn22.f2912b);
        this.f50911h = dn22;
        dn22.f2927q = 2;
        dn22.f2924n = f2;
        c7476jX2.f50069e = dn22;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        setImportantForAccessibility(1);
        AbstractC13935xn2.m35857q(this, new C6503eX(this));
        setMotionEventSplittingEnabled(false);
        if (getFitsSystemWindows()) {
            setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC6438dX());
            setSystemUiVisibility(1280);
            TypedArray obtainStyledAttributes = s92.obtainStyledAttributes(f50896D);
            try {
                this.f50926w = obtainStyledAttributes.getDrawable(0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        TypedArray obtainStyledAttributes2 = s92.obtainStyledAttributes(null, AbstractC9939Xv1.f18112a, 2130969065, 0);
        try {
            if (obtainStyledAttributes2.hasValue(0)) {
                this.f50905b = obtainStyledAttributes2.getDimension(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            } else {
                this.f50905b = getResources().getDimension(2131165288);
            }
            obtainStyledAttributes2.recycle();
            this.f50929z = new ArrayList();
        } catch (Throwable th) {
            obtainStyledAttributes2.recycle();
            throw th;
        }
    }

    /* renamed from: h */
    public static String m31969h(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    /* renamed from: i */
    public static boolean m31970i(View view) {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        return (view.getImportantForAccessibility() == 4 || view.getImportantForAccessibility() == 2) ? false : true;
    }

    /* renamed from: j */
    public static boolean m31971j(View view) {
        return ((C6700hX) view.getLayoutParams()).f46334a == 0;
    }

    /* renamed from: k */
    public static boolean m31972k(View view) {
        if (m31973l(view)) {
            return (((C6700hX) view.getLayoutParams()).f46337d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: l */
    public static boolean m31973l(View view) {
        int i = ((C6700hX) view.getLayoutParams()).f46334a;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    /* renamed from: a */
    public final boolean m31974a(int i, View view) {
        return (m31980g(view) & i) == i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i3 = 0;
        boolean z = false;
        while (true) {
            arrayList2 = this.f50929z;
            if (i3 >= childCount) {
                break;
            }
            View childAt = getChildAt(i3);
            if (!m31973l(childAt)) {
                arrayList2.add(childAt);
            } else if (m31972k(childAt)) {
                childAt.addFocusables(arrayList, i, i2);
                z = true;
            }
            i3++;
        }
        if (!z) {
            int size = arrayList2.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) arrayList2.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        View view2;
        super.addView(view, i, layoutParams);
        int childCount = getChildCount();
        int i2 = 0;
        while (true) {
            if (i2 >= childCount) {
                view2 = null;
                break;
            }
            view2 = getChildAt(i2);
            if ((((C6700hX) view2.getLayoutParams()).f46337d & 1) == 1) {
                break;
            } else {
                i2++;
            }
        }
        if (view2 != null || m31973l(view)) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            view.setImportantForAccessibility(4);
        } else {
            WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
            view.setImportantForAccessibility(1);
        }
        if (f50898F) {
            return;
        }
        AbstractC13935xn2.m35857q(view, this.f50904a);
    }

    /* renamed from: b */
    public final void m31975b(View view) {
        if (!m31973l(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C6700hX c6700hX = (C6700hX) view.getLayoutParams();
        if (this.f50916m) {
            c6700hX.f46335b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            c6700hX.f46337d = 0;
        } else {
            c6700hX.f46337d |= 4;
            if (m31974a(3, view)) {
                this.f50910g.m1640r(view, -view.getWidth(), view.getTop());
            } else {
                this.f50911h.m1640r(view, getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    /* renamed from: c */
    public final void m31976c(boolean z) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C6700hX c6700hX = (C6700hX) childAt.getLayoutParams();
            if (m31973l(childAt) && (!z || c6700hX.f46336c)) {
                z2 |= m31974a(3, childAt) ? this.f50910g.m1640r(childAt, -childAt.getWidth(), childAt.getTop()) : this.f50911h.m1640r(childAt, getWidth(), childAt.getTop());
                c6700hX.f46336c = false;
            }
        }
        C7476jX c7476jX = this.f50912i;
        c7476jX.f50071g.removeCallbacks(c7476jX.f50070f);
        C7476jX c7476jX2 = this.f50913j;
        c7476jX2.f50071g.removeCallbacks(c7476jX2.f50070f);
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C6700hX) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        for (int i = 0; i < childCount; i++) {
            f = Math.max(f, ((C6700hX) getChildAt(i).getLayoutParams()).f46335b);
        }
        this.f50908e = f;
        boolean m1629g = this.f50910g.m1629g();
        boolean m1629g2 = this.f50911h.m1629g();
        if (m1629g || m1629g2) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            postInvalidateOnAnimation();
        }
    }

    /* renamed from: d */
    public final View m31977d(int i) {
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection()) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((m31980g(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean dispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f50908e <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (this.f50901A == null) {
                this.f50901A = new Rect();
            }
            childAt.getHitRect(this.f50901A);
            if (this.f50901A.contains((int) x, (int) y) && !m31971j(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.f50902B == null) {
                            this.f50902B = new Matrix();
                        }
                        matrix.invert(this.f50902B);
                        obtain.transform(this.f50902B);
                    }
                    dispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(obtain);
                    obtain.recycle();
                }
                if (dispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Drawable background;
        int height = getHeight();
        boolean m31971j = m31971j(view);
        int width = getWidth();
        int save = canvas.save();
        int i = 0;
        if (m31971j) {
            int childCount = getChildCount();
            int i2 = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && m31973l(childAt) && childAt.getHeight() >= height) {
                    if (m31974a(3, childAt)) {
                        int right = childAt.getRight();
                        if (right > i2) {
                            i2 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i2, 0, width, getHeight());
            i = i2;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f = this.f50908e;
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && m31971j) {
            int i4 = this.f50907d;
            Paint paint = this.f50909f;
            paint.setColor((((int) ((((-16777216) & i4) >>> 24) * f)) << 24) | (i4 & 16777215));
            canvas.drawRect(i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, width, getHeight(), paint);
        }
        return drawChild;
    }

    /* renamed from: e */
    public final View m31978e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (m31973l(childAt)) {
                if (!m31973l(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((C6700hX) childAt.getLayoutParams()).f46335b > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    return childAt;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public final int m31979f(View view) {
        if (!m31973l(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i = ((C6700hX) view.getLayoutParams()).f46334a;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int layoutDirection = getLayoutDirection();
        if (i == 3) {
            int i2 = this.f50917n;
            if (i2 != 3) {
                return i2;
            }
            int i3 = layoutDirection == 0 ? this.f50919p : this.f50920q;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.f50918o;
            if (i4 != 3) {
                return i4;
            }
            int i5 = layoutDirection == 0 ? this.f50920q : this.f50919p;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.f50919p;
            if (i6 != 3) {
                return i6;
            }
            int i7 = layoutDirection == 0 ? this.f50917n : this.f50918o;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.f50920q;
        if (i8 != 3) {
            return i8;
        }
        int i9 = layoutDirection == 0 ? this.f50918o : this.f50917n;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    /* renamed from: g */
    public final int m31980g(View view) {
        int i = ((C6700hX) view.getLayoutParams()).f46334a;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        return Gravity.getAbsoluteGravity(i, getLayoutDirection());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C6700hX c6700hX = new C6700hX(-1, -1);
        c6700hX.f46334a = 0;
        return c6700hX;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C6700hX) {
            C6700hX c6700hX = (C6700hX) layoutParams;
            C6700hX c6700hX2 = new C6700hX(c6700hX);
            c6700hX2.f46334a = 0;
            c6700hX2.f46334a = c6700hX.f46334a;
            return c6700hX2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C6700hX c6700hX3 = new C6700hX((ViewGroup.MarginLayoutParams) layoutParams);
            c6700hX3.f46334a = 0;
            return c6700hX3;
        }
        C6700hX c6700hX4 = new C6700hX(layoutParams);
        c6700hX4.f46334a = 0;
        return c6700hX4;
    }

    public float getDrawerElevation() {
        return f50899G ? this.f50905b : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f50926w;
    }

    /* renamed from: m */
    public final void m31981m(View view) {
        if (!m31973l(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C6700hX c6700hX = (C6700hX) view.getLayoutParams();
        if (this.f50916m) {
            c6700hX.f46335b = 1.0f;
            c6700hX.f46337d = 1;
            m31985q(view, true);
            m31984p(view);
        } else {
            c6700hX.f46337d |= 2;
            if (m31974a(3, view)) {
                this.f50910g.m1640r(view, 0, view.getTop());
            } else {
                this.f50911h.m1640r(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    /* renamed from: n */
    public final void m31982n(int i, int i2) {
        View m31977d;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i2, getLayoutDirection());
        if (i2 == 3) {
            this.f50917n = i;
        } else if (i2 == 5) {
            this.f50918o = i;
        } else if (i2 == 8388611) {
            this.f50919p = i;
        } else if (i2 == 8388613) {
            this.f50920q = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.f50910g : this.f50911h).m1623a();
        }
        if (i != 1) {
            if (i == 2 && (m31977d = m31977d(absoluteGravity)) != null) {
                m31981m(m31977d);
                return;
            }
            return;
        }
        View m31977d2 = m31977d(absoluteGravity);
        if (m31977d2 != null) {
            m31975b(m31977d2);
        }
    }

    /* renamed from: o */
    public final void m31983o(View view, float f) {
        C6700hX c6700hX = (C6700hX) view.getLayoutParams();
        if (f == c6700hX.f46335b) {
            return;
        }
        c6700hX.f46335b = f;
        ArrayList arrayList = this.f50923t;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C12337nz1 c12337nz1 = (C12337nz1) ((InterfaceC6634gX) this.f50923t.get(size));
                c12337nz1.getClass();
                EventDispatcher eventDispatcher = c12337nz1.f53686b;
                AbstractC7541kX abstractC7541kX = c12337nz1.f53685a;
                eventDispatcher.mo85g(new C7615lX(LV1.m4350F(abstractC7541kX), abstractC7541kX.getId(), f));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f50916m = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f50916m = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f50928y || this.f50926w == null) {
            return;
        }
        WindowInsets windowInsets = this.f50927x;
        int systemWindowInsetTop = windowInsets != null ? windowInsets.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f50926w.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f50926w.draw(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 != 3) goto L32;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7541kX.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || m31978e() == null) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View m31978e = m31978e();
        if (m31978e != null && m31979f(m31978e) == 0) {
            m31976c(false);
        }
        return m31978e != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        WindowInsets rootWindowInsets;
        float f;
        int i5;
        boolean z2 = true;
        this.f50915l = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                C6700hX c6700hX = (C6700hX) childAt.getLayoutParams();
                if (m31971j(childAt)) {
                    int i8 = ((ViewGroup.MarginLayoutParams) c6700hX).leftMargin;
                    childAt.layout(i8, ((ViewGroup.MarginLayoutParams) c6700hX).topMargin, childAt.getMeasuredWidth() + i8, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c6700hX).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m31974a(3, childAt)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (c6700hX.f46335b * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        f = (i6 - r11) / f3;
                        i5 = i6 - ((int) (c6700hX.f46335b * f3));
                    }
                    boolean z3 = f != c6700hX.f46335b ? z2 : false;
                    int i9 = c6700hX.f46334a & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        int i12 = ((ViewGroup.MarginLayoutParams) c6700hX).topMargin;
                        if (i11 < i12) {
                            i11 = i12;
                        } else {
                            int i13 = i11 + measuredHeight;
                            int i14 = i10 - ((ViewGroup.MarginLayoutParams) c6700hX).bottomMargin;
                            if (i13 > i14) {
                                i11 = i14 - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        int i15 = ((ViewGroup.MarginLayoutParams) c6700hX).topMargin;
                        childAt.layout(i5, i15, measuredWidth + i5, measuredHeight + i15);
                    } else {
                        int i16 = i4 - i2;
                        childAt.layout(i5, (i16 - ((ViewGroup.MarginLayoutParams) c6700hX).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i16 - ((ViewGroup.MarginLayoutParams) c6700hX).bottomMargin);
                    }
                    if (z3) {
                        m31983o(childAt, f);
                    }
                    int i17 = c6700hX.f46335b > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : 4;
                    if (childAt.getVisibility() != i17) {
                        childAt.setVisibility(i17);
                    }
                }
            }
            i7++;
            z2 = true;
        }
        if (f50900H && (rootWindowInsets = getRootWindowInsets()) != null) {
            C9670Sw0 mo3693k = Qt2.m6113g(null, rootWindowInsets).f12764a.mo3693k();
            Dn2 dn2 = this.f50910g;
            dn2.f2925o = Math.max(dn2.f2926p, mo3693k.f14252a);
            Dn2 dn22 = this.f50911h;
            dn22.f2925o = Math.max(dn22.f2926p, mo3693k.f14254c);
        }
        this.f50915l = false;
        this.f50916m = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7541kX.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View m31977d;
        if (!(parcelable instanceof C6765iX)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C6765iX c6765iX = (C6765iX) parcelable;
        super.onRestoreInstanceState(c6765iX.f58132a);
        int i = c6765iX.f47157c;
        if (i != 0 && (m31977d = m31977d(i)) != null) {
            m31981m(m31977d);
        }
        int i2 = c6765iX.f47158d;
        if (i2 != 3) {
            m31982n(i2, 3);
        }
        int i3 = c6765iX.f47159e;
        if (i3 != 3) {
            m31982n(i3, 5);
        }
        int i4 = c6765iX.f47160f;
        if (i4 != 3) {
            m31982n(i4, 8388611);
        }
        int i5 = c6765iX.f47161g;
        if (i5 != 3) {
            m31982n(i5, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (f50899G) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        getLayoutDirection();
        getLayoutDirection();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C6765iX c6765iX = new C6765iX(super.onSaveInstanceState());
        c6765iX.f47157c = 0;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C6700hX c6700hX = (C6700hX) getChildAt(i).getLayoutParams();
            int i2 = c6700hX.f46337d;
            boolean z = i2 == 1;
            boolean z2 = i2 == 2;
            if (z || z2) {
                c6765iX.f47157c = c6700hX.f46334a;
                break;
            }
        }
        c6765iX.f47158d = this.f50917n;
        c6765iX.f47159e = this.f50918o;
        c6765iX.f47160f = this.f50919p;
        c6765iX.f47161g = this.f50920q;
        return c6765iX;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
    
        if (m31979f(r1) != 2) goto L27;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            Dn2 r0 = r6.f50910g
            r0.m1632j(r7)
            Dn2 r1 = r6.f50911h
            r1.m1632j(r7)
            int r1 = r7.getAction()
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L70
            if (r1 == r3) goto L20
            r7 = 3
            if (r1 == r7) goto L1a
            return r3
        L1a:
            r6.m31976c(r3)
            r6.f50921r = r2
            return r3
        L20:
            float r1 = r7.getX()
            float r7 = r7.getY()
            int r4 = (int) r1
            int r5 = (int) r7
            android.view.View r4 = r0.m1630h(r4, r5)
            if (r4 == 0) goto L6b
            boolean r4 = m31971j(r4)
            if (r4 == 0) goto L6b
            float r4 = r6.f50924u
            float r1 = r1 - r4
            float r4 = r6.f50925v
            float r7 = r7 - r4
            int r0 = r0.f2912b
            float r1 = r1 * r1
            float r7 = r7 * r7
            float r7 = r7 + r1
            int r0 = r0 * r0
            float r0 = (float) r0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L6b
            int r7 = r6.getChildCount()
            r0 = r2
        L4c:
            if (r0 >= r7) goto L61
            android.view.View r1 = r6.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            hX r4 = (p000.C6700hX) r4
            int r4 = r4.f46337d
            r4 = r4 & r3
            if (r4 != r3) goto L5e
            goto L62
        L5e:
            int r0 = r0 + 1
            goto L4c
        L61:
            r1 = 0
        L62:
            if (r1 == 0) goto L6b
            int r7 = r6.m31979f(r1)
            r0 = 2
            if (r7 != r0) goto L6c
        L6b:
            r2 = r3
        L6c:
            r6.m31976c(r2)
            return r3
        L70:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f50924u = r0
            r6.f50925v = r7
            r6.f50921r = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC7541kX.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m31984p(View view) {
        C1267T2 c1267t2 = C1267T2.f14337o;
        AbstractC13935xn2.m35854n(c1267t2.m6904a(), view);
        AbstractC13935xn2.m35850j(0, view);
        if (!m31972k(view) || m31979f(view) == 2) {
            return;
        }
        AbstractC13935xn2.m35855o(view, c1267t2, this.f50903C);
    }

    /* renamed from: q */
    public final void m31985q(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || m31973l(childAt)) && !(z && childAt == view)) {
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                childAt.setImportantForAccessibility(4);
            } else {
                WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
                childAt.setImportantForAccessibility(1);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            m31976c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f50915l) {
            return;
        }
        super.requestLayout();
    }

    public void setDrawerElevation(float f) {
        this.f50905b = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (m31973l(childAt)) {
                float f2 = this.f50905b;
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12631pn2.m33422k(childAt, f2);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC6634gX interfaceC6634gX) {
        ArrayList arrayList;
        InterfaceC6634gX interfaceC6634gX2 = this.f50922s;
        if (interfaceC6634gX2 != null && (arrayList = this.f50923t) != null) {
            arrayList.remove(interfaceC6634gX2);
        }
        if (interfaceC6634gX != null) {
            if (this.f50923t == null) {
                this.f50923t = new ArrayList();
            }
            this.f50923t.add(interfaceC6634gX);
        }
        this.f50922s = interfaceC6634gX;
    }

    public void setDrawerLockMode(int i) {
        m31982n(i, 3);
        m31982n(i, 5);
    }

    public void setScrimColor(int i) {
        this.f50907d = i;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f50926w = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.f50926w = new ColorDrawable(i);
        invalidate();
    }

    public void setStatusBarBackground(int i) {
        this.f50926w = i != 0 ? getContext().getDrawable(i) : null;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C6700hX c6700hX = new C6700hX(context, attributeSet);
        c6700hX.f46334a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f50897E);
        c6700hX.f46334a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        return c6700hX;
    }
}
