package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p000.AbstractC0822MF;
import p000.AbstractC7547kd;
import p000.AbstractC8978Ga2;
import p000.AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0;
import p000.C8277v3;
import p000.GD0;
import p000.ViewOnAttachStateChangeListenerC0273E9;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends AbstractC0822MF {

    /* renamed from: b */
    public int f26942b;

    /* renamed from: c */
    public int f26943c;

    /* renamed from: d */
    public TimeInterpolator f26944d;

    /* renamed from: e */
    public TimeInterpolator f26945e;

    /* renamed from: g */
    public AccessibilityManager f26947g;

    /* renamed from: h */
    public AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0 f26948h;

    /* renamed from: k */
    public ViewPropertyAnimator f26951k;

    /* renamed from: a */
    public final LinkedHashSet f26941a = new LinkedHashSet();

    /* renamed from: f */
    public int f26946f = 0;

    /* renamed from: i */
    public final boolean f26949i = true;

    /* renamed from: j */
    public int f26950j = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.f26946f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f26942b = AbstractC8978Ga2.m2691d0(view.getContext(), 2130969590, 225);
        this.f26943c = AbstractC8978Ga2.m2691d0(view.getContext(), 2130969596, 175);
        this.f26944d = AbstractC8978Ga2.m2693e0(view.getContext(), 2130969606, AbstractC7547kd.f51030d);
        this.f26945e = AbstractC8978Ga2.m2693e0(view.getContext(), 2130969606, AbstractC7547kd.f51029c);
        if (this.f26947g == null) {
            this.f26947g = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.f26947g;
        if (accessibilityManager == null || this.f26948h != null) {
            return false;
        }
        AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0 accessibilityManagerTouchExplorationStateChangeListenerC10824ek0 = new AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0(this, view, 0);
        this.f26948h = accessibilityManagerTouchExplorationStateChangeListenerC10824ek0;
        accessibilityManager.addTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC10824ek0);
        view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0273E9(this, 4));
        return false;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: l */
    public final void mo4695l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        AccessibilityManager accessibilityManager;
        if (i <= 0) {
            if (i < 0) {
                m16375s(view);
                return;
            }
            return;
        }
        if (this.f26950j == 1) {
            return;
        }
        if (this.f26949i && (accessibilityManager = this.f26947g) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f26951k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f26950j = 1;
        Iterator it = this.f26941a.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        this.f26951k = view.animate().translationY(this.f26946f).setInterpolator(this.f26945e).setDuration(this.f26943c).setListener(new C8277v3(this, 3));
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: p */
    public boolean mo4699p(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return i == 2;
    }

    /* renamed from: s */
    public final void m16375s(View view) {
        if (this.f26950j == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f26951k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f26950j = 2;
        Iterator it = this.f26941a.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        this.f26951k = view.animate().translationY(0).setInterpolator(this.f26944d).setDuration(this.f26942b).setListener(new C8277v3(this, 3));
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
