package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.search.SearchBar$ScrollingViewBehavior;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.WeakHashMap;
import p000.AbstractC0822MF;
import p000.AbstractC13612vo2;
import p000.AbstractC13935xn2;
import p000.AbstractC9615Rv1;
import p000.C0977Oe;
import p000.C1017PF;
import p000.C90;
import p000.Qt2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AppBarLayout$ScrollingViewBehavior extends AbstractC13612vo2 {

    /* renamed from: c */
    public final Rect f26931c;

    /* renamed from: d */
    public final Rect f26932d;

    /* renamed from: e */
    public int f26933e;

    /* renamed from: f */
    public final int f26934f;

    public AppBarLayout$ScrollingViewBehavior() {
        this.f26931c = new Rect();
        this.f26932d = new Rect();
        this.f26933e = 0;
    }

    /* renamed from: u */
    public static C0977Oe m16371u(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = (View) list.get(i);
            if (view instanceof C0977Oe) {
                return (C0977Oe) view;
            }
        }
        return null;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: b */
    public final boolean mo4685b(View view, View view2) {
        return view2 instanceof C0977Oe;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: d */
    public boolean mo4687d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        AbstractC0822MF abstractC0822MF = ((C1017PF) view2.getLayoutParams()).f11431a;
        if (abstractC0822MF instanceof AppBarLayout$BaseBehavior) {
            int bottom = (((view2.getBottom() - view.getTop()) + ((AppBarLayout$BaseBehavior) abstractC0822MF).f26926j) + this.f26933e) - m16373v(view2);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            view.offsetTopAndBottom(bottom);
        }
        if (!(view2 instanceof C0977Oe)) {
            return false;
        }
        C0977Oe c0977Oe = (C0977Oe) view2;
        if (!c0977Oe.f11022k) {
            return false;
        }
        c0977Oe.m5302e(c0977Oe.m5303f(view));
        return false;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: e */
    public final void mo4688e(CoordinatorLayout coordinatorLayout, View view) {
        if (view instanceof C0977Oe) {
            AbstractC13935xn2.m35857q(coordinatorLayout, null);
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: i */
    public final boolean mo4692i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        C0977Oe m16371u;
        Qt2 lastWindowInsets;
        int i4 = view.getLayoutParams().height;
        if ((i4 != -1 && i4 != -2) || (m16371u = m16371u(coordinatorLayout.m9563j(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (m16371u.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m6114a() + lastWindowInsets.m6117d();
        }
        int totalScrollRange = m16371u.getTotalScrollRange() + size;
        int measuredHeight = m16371u.getMeasuredHeight();
        if (this instanceof SearchBar$ScrollingViewBehavior) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            totalScrollRange -= measuredHeight;
        }
        coordinatorLayout.m9569r(view, i, i2, View.MeasureSpec.makeMeasureSpec(totalScrollRange, i4 == -1 ? 1073741824 : Integer.MIN_VALUE));
        return true;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: m */
    public final boolean mo4696m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
        C0977Oe m16371u = m16371u(coordinatorLayout.m9563j(view));
        if (m16371u != null) {
            Rect rect2 = new Rect(rect);
            rect2.offset(view.getLeft(), view.getTop());
            int width = coordinatorLayout.getWidth();
            int height = coordinatorLayout.getHeight();
            Rect rect3 = this.f26931c;
            rect3.set(0, 0, width, height);
            if (!rect3.contains(rect2)) {
                m16371u.m5301d(false, !z, true);
                return true;
            }
        }
        return false;
    }

    @Override // p000.AbstractC13612vo2
    /* renamed from: t */
    public final void mo16372t(CoordinatorLayout coordinatorLayout, View view, int i) {
        C0977Oe m16371u = m16371u(coordinatorLayout.m9563j(view));
        if (m16371u == null) {
            coordinatorLayout.m9568q(i, view);
            this.f26933e = 0;
            return;
        }
        C1017PF c1017pf = (C1017PF) view.getLayoutParams();
        int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c1017pf).leftMargin;
        int bottom = m16371u.getBottom() + ((ViewGroup.MarginLayoutParams) c1017pf).topMargin;
        int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c1017pf).rightMargin;
        int bottom2 = ((m16371u.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c1017pf).bottomMargin;
        Rect rect = this.f26931c;
        rect.set(paddingLeft, bottom, width, bottom2);
        Qt2 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left = lastWindowInsets.m6115b() + rect.left;
            rect.right -= lastWindowInsets.m6116c();
        }
        int i2 = c1017pf.f11433c;
        if (i2 == 0) {
            i2 = 8388659;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        Rect rect2 = this.f26932d;
        Gravity.apply(i2, measuredWidth, measuredHeight, rect, rect2, i);
        int m16373v = m16373v(m16371u);
        view.layout(rect2.left, rect2.top - m16373v, rect2.right, rect2.bottom - m16373v);
        this.f26933e = rect2.top - m16371u.getBottom();
    }

    /* renamed from: v */
    public final int m16373v(View view) {
        int i;
        if (this.f26934f == 0) {
            return 0;
        }
        boolean z = view instanceof C0977Oe;
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z) {
            C0977Oe c0977Oe = (C0977Oe) view;
            int totalScrollRange = c0977Oe.getTotalScrollRange();
            int downNestedPreScrollRange = c0977Oe.getDownNestedPreScrollRange();
            AbstractC0822MF abstractC0822MF = ((C1017PF) c0977Oe.getLayoutParams()).f11431a;
            int m16368x = abstractC0822MF instanceof AppBarLayout$BaseBehavior ? ((AppBarLayout$BaseBehavior) abstractC0822MF).m16368x() : 0;
            if ((downNestedPreScrollRange == 0 || totalScrollRange + m16368x > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                f = (m16368x / i) + 1.0f;
            }
        }
        int i2 = this.f26934f;
        return C90.m1104q((int) (f * i2), 0, i2);
    }

    public AppBarLayout$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.f26931c = new Rect();
        this.f26932d = new Rect();
        this.f26933e = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13472E);
        this.f26934f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
    }
}
