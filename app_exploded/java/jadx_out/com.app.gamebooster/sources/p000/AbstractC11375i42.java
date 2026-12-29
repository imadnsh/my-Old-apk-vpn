package p000;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.WeakHashMap;

/* renamed from: i42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11375i42 extends ViewGroup implements G71, F71, D71 {

    /* renamed from: K */
    public static final int[] f46866K = {R.attr.enabled};

    /* renamed from: A */
    public C10396c42 f46867A;

    /* renamed from: B */
    public C10396c42 f46868B;

    /* renamed from: C */
    public C10560d42 f46869C;

    /* renamed from: D */
    public C10560d42 f46870D;

    /* renamed from: E */
    public boolean f46871E;

    /* renamed from: F */
    public int f46872F;

    /* renamed from: G */
    public boolean f46873G;

    /* renamed from: H */
    public final PI0 f46874H;

    /* renamed from: I */
    public final C10723e42 f46875I;

    /* renamed from: J */
    public final C10723e42 f46876J;

    /* renamed from: a */
    public View f46877a;

    /* renamed from: b */
    public InterfaceC11049g42 f46878b;

    /* renamed from: c */
    public boolean f46879c;

    /* renamed from: d */
    public final int f46880d;

    /* renamed from: e */
    public float f46881e;

    /* renamed from: f */
    public float f46882f;

    /* renamed from: g */
    public final C8189ti f46883g;

    /* renamed from: h */
    public final E71 f46884h;

    /* renamed from: i */
    public final int[] f46885i;

    /* renamed from: j */
    public final int[] f46886j;

    /* renamed from: k */
    public final int[] f46887k;

    /* renamed from: l */
    public boolean f46888l;

    /* renamed from: m */
    public final int f46889m;

    /* renamed from: n */
    public int f46890n;

    /* renamed from: o */
    public float f46891o;

    /* renamed from: p */
    public float f46892p;

    /* renamed from: q */
    public boolean f46893q;

    /* renamed from: r */
    public int f46894r;

    /* renamed from: s */
    public final DecelerateInterpolator f46895s;

    /* renamed from: t */
    public final C0801Lw f46896t;

    /* renamed from: u */
    public int f46897u;

    /* renamed from: v */
    public int f46898v;

    /* renamed from: w */
    public int f46899w;

    /* renamed from: x */
    public int f46900x;

    /* renamed from: y */
    public int f46901y;

    /* renamed from: z */
    public final C1260Sw f46902z;

    public AbstractC11375i42(S92 s92) {
        super(s92, null);
        this.f46879c = false;
        this.f46881e = -1.0f;
        this.f46885i = new int[2];
        this.f46886j = new int[2];
        this.f46887k = new int[2];
        this.f46894r = -1;
        this.f46897u = -1;
        C12213nC1 c12213nC1 = (C12213nC1) this;
        this.f46874H = new PI0(c12213nC1, 2);
        this.f46875I = new C10723e42(c12213nC1, 0);
        this.f46876J = new C10723e42(c12213nC1, 1);
        this.f46880d = ViewConfiguration.get(s92).getScaledTouchSlop();
        this.f46889m = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f46895s = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f46872F = (int) (displayMetrics.density * 40.0f);
        C0801Lw c0801Lw = new C0801Lw(getContext());
        float f = c0801Lw.getContext().getResources().getDisplayMetrics().density;
        TypedArray obtainStyledAttributes = c0801Lw.getContext().obtainStyledAttributes(AbstractC10371bw1.f22163a);
        c0801Lw.f9027b = obtainStyledAttributes.getColor(0, -328966);
        obtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33422k(c0801Lw, f * 4.0f);
        shapeDrawable.getPaint().setColor(c0801Lw.f9027b);
        c0801Lw.setBackground(shapeDrawable);
        this.f46896t = c0801Lw;
        C1260Sw c1260Sw = new C1260Sw(getContext());
        this.f46902z = c1260Sw;
        c1260Sw.m6810c(1);
        this.f46896t.setImageDrawable(this.f46902z);
        this.f46896t.setVisibility(8);
        addView(this.f46896t);
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.f46900x = i;
        this.f46881e = i;
        this.f46883g = new C8189ti();
        this.f46884h = new E71(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.f46872F;
        this.f46890n = i2;
        this.f46899w = i2;
        m30176k(1.0f);
        TypedArray obtainStyledAttributes2 = s92.obtainStyledAttributes((AttributeSet) null, f46866K);
        setEnabled(obtainStyledAttributes2.getBoolean(0, true));
        obtainStyledAttributes2.recycle();
    }

    private void setColorViewAlpha(int i) {
        this.f46896t.getBackground().setAlpha(i);
        this.f46902z.setAlpha(i);
    }

    /* renamed from: a */
    public abstract boolean mo30172a();

    @Override // p000.F71
    /* renamed from: b */
    public final void mo2110b(int i, View view) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p000.F71
    /* renamed from: c */
    public final void mo2111c(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p000.F71
    /* renamed from: d */
    public final void mo2112d(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.f46884h.m1784a(f, f2, z);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f2) {
        return this.f46884h.m1785b(f, f2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.f46884h.m1786c(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.f46884h.m1787d(i, i2, i3, i4, iArr, 0, null);
    }

    /* renamed from: e */
    public final void m30173e() {
        if (this.f46877a == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.f46896t)) {
                    this.f46877a = childAt;
                    return;
                }
            }
        }
    }

    /* renamed from: f */
    public final void m30174f(float f) {
        if (f > this.f46881e) {
            m30178m(true, true);
            return;
        }
        this.f46879c = false;
        C1260Sw c1260Sw = this.f46902z;
        C1197Rw c1197Rw = c1260Sw.f14245a;
        c1197Rw.f13514e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw.f13515f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1260Sw.invalidateSelf();
        PI0 pi0 = new PI0(this, 3);
        this.f46898v = this.f46890n;
        C10723e42 c10723e42 = this.f46876J;
        c10723e42.reset();
        c10723e42.setDuration(200L);
        c10723e42.setInterpolator(this.f46895s);
        this.f46896t.f9026a = pi0;
        this.f46896t.clearAnimation();
        this.f46896t.startAnimation(c10723e42);
        C1260Sw c1260Sw2 = this.f46902z;
        C1197Rw c1197Rw2 = c1260Sw2.f14245a;
        if (c1197Rw2.f13523n) {
            c1197Rw2.f13523n = false;
        }
        c1260Sw2.invalidateSelf();
    }

    @Override // p000.G71
    /* renamed from: g */
    public final void mo2491g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i5 != 0) {
            return;
        }
        int i6 = iArr[1];
        if (i5 == 0) {
            this.f46884h.m1787d(i, i2, i3, i4, this.f46886j, i5, iArr);
        }
        int i7 = i4 - (iArr[1] - i6);
        if ((i7 == 0 ? i4 + this.f46886j[1] : i7) >= 0 || mo30172a()) {
            return;
        }
        float abs = this.f46882f + Math.abs(r14);
        this.f46882f = abs;
        m30175j(abs);
        iArr[1] = iArr[1] + i7;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        int i3 = this.f46897u;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C8189ti c8189ti = this.f46883g;
        return c8189ti.f57947b | c8189ti.f57946a;
    }

    public int getProgressCircleDiameter() {
        return this.f46872F;
    }

    public int getProgressViewEndOffset() {
        return this.f46900x;
    }

    public int getProgressViewStartOffset() {
        return this.f46899w;
    }

    @Override // p000.F71
    /* renamed from: h */
    public final void mo2113h(View view, int i, int i2, int i3, int i4, int i5) {
        mo2491g(view, i, i2, i3, i4, i5, this.f46887k);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.f46884h.m1789f(0);
    }

    @Override // p000.F71
    /* renamed from: i */
    public final boolean mo2114i(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            return onStartNestedScroll(view, view2, i);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f46884h.f3146d;
    }

    /* renamed from: j */
    public final void m30175j(float f) {
        C10560d42 c10560d42;
        C10560d42 c10560d422;
        C1260Sw c1260Sw = this.f46902z;
        C1197Rw c1197Rw = c1260Sw.f14245a;
        if (!c1197Rw.f13523n) {
            c1197Rw.f13523n = true;
        }
        c1260Sw.invalidateSelf();
        float min = Math.min(1.0f, Math.abs(f / this.f46881e));
        float max = (((float) Math.max(min - 0.4d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) * 5.0f) / 3.0f;
        float abs = Math.abs(f) - this.f46881e;
        int i = this.f46901y;
        if (i <= 0) {
            i = this.f46873G ? this.f46900x - this.f46899w : this.f46900x;
        }
        float f2 = i;
        double max2 = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i2 = this.f46899w + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
        if (this.f46896t.getVisibility() != 0) {
            this.f46896t.setVisibility(0);
        }
        this.f46896t.setScaleX(1.0f);
        this.f46896t.setScaleY(1.0f);
        if (f < this.f46881e) {
            if (this.f46902z.f14245a.f13529t > 76 && ((c10560d422 = this.f46869C) == null || !c10560d422.hasStarted() || c10560d422.hasEnded())) {
                C10560d42 c10560d423 = new C10560d42(this, this.f46902z.f14245a.f13529t, 76);
                c10560d423.setDuration(300L);
                C0801Lw c0801Lw = this.f46896t;
                c0801Lw.f9026a = null;
                c0801Lw.clearAnimation();
                this.f46896t.startAnimation(c10560d423);
                this.f46869C = c10560d423;
            }
        } else if (this.f46902z.f14245a.f13529t < 255 && ((c10560d42 = this.f46870D) == null || !c10560d42.hasStarted() || c10560d42.hasEnded())) {
            C10560d42 c10560d424 = new C10560d42(this, this.f46902z.f14245a.f13529t, 255);
            c10560d424.setDuration(300L);
            C0801Lw c0801Lw2 = this.f46896t;
            c0801Lw2.f9026a = null;
            c0801Lw2.clearAnimation();
            this.f46896t.startAnimation(c10560d424);
            this.f46870D = c10560d424;
        }
        float min2 = Math.min(0.8f, max * 0.8f);
        C1260Sw c1260Sw2 = this.f46902z;
        C1197Rw c1197Rw2 = c1260Sw2.f14245a;
        c1197Rw2.f13514e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c1197Rw2.f13515f = min2;
        c1260Sw2.invalidateSelf();
        float min3 = Math.min(1.0f, max);
        C1260Sw c1260Sw3 = this.f46902z;
        C1197Rw c1197Rw3 = c1260Sw3.f14245a;
        if (min3 != c1197Rw3.f13525p) {
            c1197Rw3.f13525p = min3;
        }
        c1260Sw3.invalidateSelf();
        C1260Sw c1260Sw4 = this.f46902z;
        c1260Sw4.f14245a.f13516g = ((pow * 2.0f) + ((max * 0.4f) - 0.25f)) * 0.5f;
        c1260Sw4.invalidateSelf();
        setTargetOffsetTopAndBottom(i2 - this.f46890n);
    }

    /* renamed from: k */
    public final void m30176k(float f) {
        setTargetOffsetTopAndBottom((this.f46898v + ((int) ((this.f46899w - r0) * f))) - this.f46896t.getTop());
    }

    /* renamed from: l */
    public final void m30177l() {
        this.f46896t.clearAnimation();
        this.f46902z.stop();
        this.f46896t.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.f46899w - this.f46890n);
        this.f46890n = this.f46896t.getTop();
    }

    /* renamed from: m */
    public final void m30178m(boolean z, boolean z2) {
        if (this.f46879c != z) {
            this.f46871E = z2;
            m30173e();
            this.f46879c = z;
            PI0 pi0 = this.f46874H;
            if (!z) {
                C10396c42 c10396c42 = new C10396c42(this, 1);
                this.f46868B = c10396c42;
                c10396c42.setDuration(150L);
                C0801Lw c0801Lw = this.f46896t;
                c0801Lw.f9026a = pi0;
                c0801Lw.clearAnimation();
                this.f46896t.startAnimation(this.f46868B);
                return;
            }
            this.f46898v = this.f46890n;
            C10723e42 c10723e42 = this.f46875I;
            c10723e42.reset();
            c10723e42.setDuration(200L);
            c10723e42.setInterpolator(this.f46895s);
            if (pi0 != null) {
                this.f46896t.f9026a = pi0;
            }
            this.f46896t.clearAnimation();
            this.f46896t.startAnimation(c10723e42);
        }
    }

    /* renamed from: n */
    public final void m30179n(float f) {
        float f2 = this.f46892p;
        float f3 = f - f2;
        float f4 = this.f46880d;
        if (f3 <= f4 || this.f46893q) {
            return;
        }
        this.f46891o = f2 + f4;
        this.f46893q = true;
        this.f46902z.setAlpha(76);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m30177l();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m30173e();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !mo30172a() && !this.f46879c && !this.f46888l) {
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        int i = this.f46894r;
                        if (i == -1) {
                            AbstractC6925S.m30751h("i42", "Got ACTION_MOVE event but don't have an active pointer id.");
                            return false;
                        }
                        int findPointerIndex = motionEvent.findPointerIndex(i);
                        if (findPointerIndex >= 0) {
                            m30179n(motionEvent.getY(findPointerIndex));
                        }
                    } else if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == this.f46894r) {
                                this.f46894r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            }
                        }
                    }
                    return this.f46893q;
                }
                this.f46893q = false;
                this.f46894r = -1;
                return this.f46893q;
            }
            setTargetOffsetTopAndBottom(this.f46899w - this.f46896t.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f46894r = pointerId;
            this.f46893q = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 >= 0) {
                this.f46892p = motionEvent.getY(findPointerIndex2);
                return this.f46893q;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f46877a == null) {
            m30173e();
        }
        View view = this.f46877a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f46896t.getMeasuredWidth();
        int measuredHeight2 = this.f46896t.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.f46890n;
        this.f46896t.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f46877a == null) {
            m30173e();
        }
        View view = this.f46877a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f46896t.measure(View.MeasureSpec.makeMeasureSpec(this.f46872F, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f46872F, 1073741824));
        this.f46897u = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.f46896t) {
                this.f46897u = i3;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.f46884h.m1784a(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return this.f46884h.m1785b(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.f46882f;
            if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = (int) f;
                    this.f46882f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                } else {
                    this.f46882f = f - f2;
                    iArr[1] = i2;
                }
                m30175j(this.f46882f);
            }
        }
        if (this.f46873G && i2 > 0 && this.f46882f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && Math.abs(i2 - iArr[1]) > 0) {
            this.f46896t.setVisibility(8);
        }
        int i3 = i - iArr[0];
        int i4 = i2 - iArr[1];
        int[] iArr2 = this.f46885i;
        if (dispatchNestedPreScroll(i3, i4, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo2491g(view, i, i2, i3, i4, 0, this.f46887k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.f46883g.f57946a = i;
        startNestedScroll(i & 2);
        this.f46882f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f46888l = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        C11212h42 c11212h42 = (C11212h42) parcelable;
        super.onRestoreInstanceState(c11212h42.getSuperState());
        setRefreshing(c11212h42.f46035a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new C11212h42(super.onSaveInstanceState(), this.f46879c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.f46879c || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f46883g.f57946a = 0;
        this.f46888l = false;
        float f = this.f46882f;
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            m30174f(f);
            this.f46882f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled() && !mo30172a() && !this.f46879c && !this.f46888l) {
            if (actionMasked == 0) {
                this.f46894r = motionEvent.getPointerId(0);
                this.f46893q = false;
                return true;
            }
            if (actionMasked == 1) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f46894r);
                if (findPointerIndex < 0) {
                    AbstractC6925S.m30751h("i42", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f46893q) {
                    float y = (motionEvent.getY(findPointerIndex) - this.f46891o) * 0.5f;
                    this.f46893q = false;
                    m30174f(y);
                }
                this.f46894r = -1;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f46894r);
                if (findPointerIndex2 < 0) {
                    AbstractC6925S.m30751h("i42", "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(findPointerIndex2);
                m30179n(y2);
                if (this.f46893q) {
                    float f = (y2 - this.f46891o) * 0.5f;
                    if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        m30175j(f);
                    }
                }
                return true;
            }
            if (actionMasked != 3) {
                if (actionMasked != 5) {
                    if (actionMasked == 6) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex) == this.f46894r) {
                            this.f46894r = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
                            return true;
                        }
                    }
                    return true;
                }
                int actionIndex2 = motionEvent.getActionIndex();
                if (actionIndex2 < 0) {
                    AbstractC6925S.m30751h("i42", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.f46894r = motionEvent.getPointerId(actionIndex2);
                return true;
            }
        }
        return false;
    }

    public void setAnimationProgress(float f) {
        this.f46896t.setScaleX(f);
        this.f46896t.setScaleY(f);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        m30173e();
        C1260Sw c1260Sw = this.f46902z;
        C1197Rw c1197Rw = c1260Sw.f14245a;
        c1197Rw.f13518i = iArr;
        c1197Rw.m6502a(0);
        c1197Rw.m6502a(0);
        c1260Sw.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = context.getColor(iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i) {
        this.f46881e = i;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        m30177l();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z) {
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        E71 e71 = this.f46884h;
        if (e71.f3146d) {
            ViewGroup viewGroup = e71.f3145c;
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            AbstractC12631pn2.m33426o(viewGroup);
        }
        e71.f3146d = z;
    }

    public void setOnChildScrollUpCallback(InterfaceC10886f42 interfaceC10886f42) {
    }

    public void setOnRefreshListener(InterfaceC11049g42 interfaceC11049g42) {
        this.f46878b = interfaceC11049g42;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.f46896t.setBackgroundColor(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(getContext().getColor(i));
    }

    public void setRefreshing(boolean z) {
        if (!z || this.f46879c == z) {
            m30178m(z, false);
            return;
        }
        this.f46879c = z;
        setTargetOffsetTopAndBottom((!this.f46873G ? this.f46900x + this.f46899w : this.f46900x) - this.f46890n);
        this.f46871E = false;
        this.f46896t.setVisibility(0);
        this.f46902z.setAlpha(255);
        C10396c42 c10396c42 = new C10396c42(this, 0);
        this.f46867A = c10396c42;
        c10396c42.setDuration(this.f46889m);
        PI0 pi0 = this.f46874H;
        if (pi0 != null) {
            this.f46896t.f9026a = pi0;
        }
        this.f46896t.clearAnimation();
        this.f46896t.startAnimation(this.f46867A);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.f46872F = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f46872F = (int) (displayMetrics.density * 40.0f);
            }
            this.f46896t.setImageDrawable(null);
            this.f46902z.m6810c(i);
            this.f46896t.setImageDrawable(this.f46902z);
        }
    }

    public void setSlingshotDistance(int i) {
        this.f46901y = i;
    }

    public void setTargetOffsetTopAndBottom(int i) {
        C0801Lw c0801Lw = this.f46896t;
        c0801Lw.bringToFront();
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        c0801Lw.offsetTopAndBottom(i);
        this.f46890n = c0801Lw.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i) {
        return this.f46884h.m1790g(i, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f46884h.m1791h(0);
    }
}
