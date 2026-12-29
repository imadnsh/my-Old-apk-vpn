package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.safedk.android.internal.C5651d;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import org.apache.commons.net.ftp.FTPReply;
import p000.AbstractC0822MF;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.AbstractC1609YI;
import p000.AbstractC8978Ga2;
import p000.AbstractC9327Mm1;
import p000.AbstractC9615Rv1;
import p000.C1017PF;
import p000.C10338bl1;
import p000.C1055Pp;
import p000.C1253Sp;
import p000.C1267T2;
import p000.C8340w;
import p000.CS1;
import p000.DS1;
import p000.Dn2;
import p000.GD0;
import p000.RW0;
import p000.UM0;
import p000.XT1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class SideSheetBehavior<V extends View> extends AbstractC0822MF {

    /* renamed from: a */
    public AbstractC8978Ga2 f27143a;

    /* renamed from: b */
    public final RW0 f27144b;

    /* renamed from: c */
    public final ColorStateList f27145c;

    /* renamed from: d */
    public final DS1 f27146d;

    /* renamed from: e */
    public final C1253Sp f27147e;

    /* renamed from: f */
    public final float f27148f;

    /* renamed from: g */
    public final boolean f27149g;

    /* renamed from: h */
    public int f27150h;

    /* renamed from: i */
    public Dn2 f27151i;

    /* renamed from: j */
    public boolean f27152j;

    /* renamed from: k */
    public final float f27153k;

    /* renamed from: l */
    public int f27154l;

    /* renamed from: m */
    public int f27155m;

    /* renamed from: n */
    public int f27156n;

    /* renamed from: o */
    public int f27157o;

    /* renamed from: p */
    public WeakReference f27158p;

    /* renamed from: q */
    public WeakReference f27159q;

    /* renamed from: r */
    public final int f27160r;

    /* renamed from: s */
    public VelocityTracker f27161s;

    /* renamed from: t */
    public int f27162t;

    /* renamed from: u */
    public final LinkedHashSet f27163u;

    /* renamed from: v */
    public final C1055Pp f27164v;

    public SideSheetBehavior() {
        this.f27147e = new C1253Sp(this);
        this.f27149g = true;
        this.f27150h = 5;
        this.f27153k = 0.1f;
        this.f27160r = -1;
        this.f27163u = new LinkedHashSet();
        this.f27164v = new C1055Pp(this, 1);
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: c */
    public final void mo4686c(C1017PF c1017pf) {
        this.f27158p = null;
        this.f27151i = null;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: f */
    public final void mo4689f() {
        this.f27158p = null;
        this.f27151i = null;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: g */
    public final boolean mo4690g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        Dn2 dn2;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && AbstractC13935xn2.m35847g(view) == null) || !this.f27149g) {
            this.f27152j = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f27161s) != null) {
            velocityTracker.recycle();
            this.f27161s = null;
        }
        if (this.f27161s == null) {
            this.f27161s = VelocityTracker.obtain();
        }
        this.f27161s.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f27162t = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f27152j) {
            this.f27152j = false;
            return false;
        }
        return (this.f27152j || (dn2 = this.f27151i) == null || !dn2.m1639q(motionEvent)) ? false : true;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public final boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        View view2;
        View view3;
        int i2;
        View findViewById;
        int i3 = 1;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.f27158p;
        RW0 rw0 = this.f27144b;
        int i4 = 0;
        if (weakReference == null) {
            this.f27158p = new WeakReference(view);
            new PathInterpolator(0.1f, 0.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
            Context context = view.getContext();
            AbstractC8978Ga2.m2691d0(context, 2130969594, C5651d.f40912a);
            AbstractC8978Ga2.m2691d0(context, 2130969599, FTPReply.FILE_STATUS_OK);
            AbstractC8978Ga2.m2691d0(context, 2130969598, 100);
            Resources resources = view.getResources();
            resources.getDimension(2131165416);
            resources.getDimension(2131165415);
            resources.getDimension(2131165417);
            if (rw0 != null) {
                view.setBackground(rw0);
                float f = this.f27148f;
                if (f == -1.0f) {
                    f = view.getElevation();
                }
                rw0.m6416p(f);
            } else {
                ColorStateList colorStateList = this.f27145c;
                if (colorStateList != null) {
                    WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                    AbstractC12631pn2.m33420i(view, colorStateList);
                }
            }
            int i5 = this.f27150h == 5 ? 4 : 0;
            if (view.getVisibility() != i5) {
                view.setVisibility(i5);
            }
            m16451v();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (AbstractC13935xn2.m35847g(view) == null) {
                AbstractC13935xn2.m35858r(view, view.getResources().getString(2131952227));
            }
        }
        int i6 = Gravity.getAbsoluteGravity(((C1017PF) view.getLayoutParams()).f11433c, i) == 3 ? 1 : 0;
        AbstractC8978Ga2 abstractC8978Ga2 = this.f27143a;
        if (abstractC8978Ga2 == null || abstractC8978Ga2.mo2730R() != i6) {
            C1017PF c1017pf = null;
            DS1 ds1 = this.f27146d;
            if (i6 == 0) {
                this.f27143a = new UM0(this, i3);
                if (ds1 != null) {
                    WeakReference weakReference2 = this.f27158p;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof C1017PF)) {
                        c1017pf = (C1017PF) view3.getLayoutParams();
                    }
                    if (c1017pf == null || ((ViewGroup.MarginLayoutParams) c1017pf).rightMargin <= 0) {
                        CS1 m1519k = ds1.m1519k();
                        m1519k.f1905f = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        m1519k.f1906g = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        DS1 m1190a = m1519k.m1190a();
                        if (rw0 != null) {
                            rw0.setShapeAppearanceModel(m1190a);
                        }
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalArgumentException(GD0.m2526h(i6, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f27143a = new UM0(this, i4);
                if (ds1 != null) {
                    WeakReference weakReference3 = this.f27158p;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof C1017PF)) {
                        c1017pf = (C1017PF) view2.getLayoutParams();
                    }
                    if (c1017pf == null || ((ViewGroup.MarginLayoutParams) c1017pf).leftMargin <= 0) {
                        CS1 m1519k2 = ds1.m1519k();
                        m1519k2.f1904e = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        m1519k2.f1907h = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        DS1 m1190a2 = m1519k2.m1190a();
                        if (rw0 != null) {
                            rw0.setShapeAppearanceModel(m1190a2);
                        }
                    }
                }
            }
        }
        if (this.f27151i == null) {
            this.f27151i = new Dn2(coordinatorLayout.getContext(), coordinatorLayout, this.f27164v);
        }
        int mo2728O = this.f27143a.mo2728O(view);
        coordinatorLayout.m9568q(i, view);
        this.f27155m = coordinatorLayout.getWidth();
        this.f27156n = this.f27143a.mo2729P(coordinatorLayout);
        this.f27154l = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f27157o = marginLayoutParams != null ? this.f27143a.mo2734i(marginLayoutParams) : 0;
        int i7 = this.f27150h;
        if (i7 == 1 || i7 == 2) {
            i4 = mo2728O - this.f27143a.mo2728O(view);
        } else if (i7 != 3) {
            if (i7 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f27150h);
            }
            i4 = this.f27143a.mo2725J();
        }
        WeakHashMap weakHashMap2 = AbstractC13935xn2.f60606a;
        view.offsetLeftAndRight(i4);
        if (this.f27159q == null && (i2 = this.f27160r) != -1 && (findViewById = coordinatorLayout.findViewById(i2)) != null) {
            this.f27159q = new WeakReference(findViewById);
        }
        Iterator it = this.f27163u.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: i */
    public final boolean mo4692i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: n */
    public final void mo4697n(View view, Parcelable parcelable) {
        int i = ((XT1) parcelable).f17694c;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.f27150h = i;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: o */
    public final Parcelable mo4698o(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new XT1(this);
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: r */
    public final boolean mo4701r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f27150h == 1 && actionMasked == 0) {
            return true;
        }
        if (m16449t()) {
            this.f27151i.m1632j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f27161s) != null) {
            velocityTracker.recycle();
            this.f27161s = null;
        }
        if (this.f27161s == null) {
            this.f27161s = VelocityTracker.obtain();
        }
        this.f27161s.addMovement(motionEvent);
        if (m16449t() && actionMasked == 2 && !this.f27152j && m16449t()) {
            float abs = Math.abs(this.f27162t - motionEvent.getX());
            Dn2 dn2 = this.f27151i;
            if (abs > dn2.f2912b) {
                dn2.m1624b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.f27152j;
    }

    /* renamed from: s */
    public final void m16448s(int i) {
        View view;
        if (this.f27150h == i) {
            return;
        }
        this.f27150h = i;
        WeakReference weakReference = this.f27158p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i2 = this.f27150h == 5 ? 4 : 0;
        if (view.getVisibility() != i2) {
            view.setVisibility(i2);
        }
        Iterator it = this.f27163u.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        m16451v();
    }

    /* renamed from: t */
    public final boolean m16449t() {
        if (this.f27151i != null) {
            return this.f27149g || this.f27150h == 1;
        }
        return false;
    }

    /* renamed from: u */
    public final void m16450u(View view, int i, boolean z) {
        int mo2724H;
        if (i == 3) {
            mo2724H = this.f27143a.mo2724H();
        } else {
            if (i != 5) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Invalid state to get outer edge offset: "));
            }
            mo2724H = this.f27143a.mo2725J();
        }
        Dn2 dn2 = this.f27151i;
        if (dn2 == null || (!z ? dn2.m1640r(view, mo2724H, view.getTop()) : dn2.m1638p(mo2724H, view.getTop()))) {
            m16448s(i);
        } else {
            m16448s(2);
            this.f27147e.m6790a(i);
        }
    }

    /* renamed from: v */
    public final void m16451v() {
        View view;
        WeakReference weakReference = this.f27158p;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC13935xn2.m35854n(262144, view);
        AbstractC13935xn2.m35850j(0, view);
        AbstractC13935xn2.m35854n(1048576, view);
        AbstractC13935xn2.m35850j(0, view);
        int i = 5;
        if (this.f27150h != 5) {
            AbstractC13935xn2.m35855o(view, C1267T2.f14337o, new C10338bl1(this, i, 1));
        }
        int i2 = 3;
        if (this.f27150h != 3) {
            AbstractC13935xn2.m35855o(view, C1267T2.f14335m, new C10338bl1(this, i2, 1));
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f27147e = new C1253Sp(this);
        this.f27149g = true;
        this.f27150h = 5;
        this.f27153k = 0.1f;
        this.f27160r = -1;
        this.f27163u = new LinkedHashSet();
        this.f27164v = new C1055Pp(this, 1);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13474G);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f27145c = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f27146d = DS1.m1516g(context, attributeSet, 0, 2132018497).m1190a();
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.f27160r = resourceId;
            WeakReference weakReference = this.f27159q;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f27159q = null;
            WeakReference weakReference2 = this.f27158p;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1 && view.isLaidOut()) {
                    view.requestLayout();
                }
            }
        }
        DS1 ds1 = this.f27146d;
        if (ds1 != null) {
            RW0 rw0 = new RW0(ds1);
            this.f27144b = rw0;
            rw0.m6413m(context);
            ColorStateList colorStateList = this.f27145c;
            if (colorStateList != null) {
                this.f27144b.m6417q(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.f27144b.setTint(typedValue.data);
            }
        }
        this.f27148f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.f27149g = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
