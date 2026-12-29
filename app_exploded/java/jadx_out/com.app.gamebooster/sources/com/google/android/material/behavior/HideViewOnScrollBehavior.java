package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Gravity;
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
import p000.C1017PF;
import p000.C10987fk0;
import p000.C8277v3;
import p000.GD0;
import p000.ViewOnAttachStateChangeListenerC0273E9;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class HideViewOnScrollBehavior<V extends View> extends AbstractC0822MF {

    /* renamed from: a */
    public C10987fk0 f26952a;

    /* renamed from: b */
    public AccessibilityManager f26953b;

    /* renamed from: c */
    public AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0 f26954c;

    /* renamed from: e */
    public int f26956e;

    /* renamed from: f */
    public int f26957f;

    /* renamed from: g */
    public TimeInterpolator f26958g;

    /* renamed from: h */
    public TimeInterpolator f26959h;

    /* renamed from: k */
    public ViewPropertyAnimator f26962k;

    /* renamed from: d */
    public final LinkedHashSet f26955d = new LinkedHashSet();

    /* renamed from: i */
    public int f26960i = 0;

    /* renamed from: j */
    public int f26961j = 2;

    public HideViewOnScrollBehavior() {
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public final boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        int measuredHeight;
        int i2;
        if (this.f26953b == null) {
            this.f26953b = (AccessibilityManager) view.getContext().getSystemService(AccessibilityManager.class);
        }
        AccessibilityManager accessibilityManager = this.f26953b;
        if (accessibilityManager != null && this.f26954c == null) {
            AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0 accessibilityManagerTouchExplorationStateChangeListenerC10824ek0 = new AccessibilityManagerTouchExplorationStateChangeListenerC10824ek0(this, view, 1);
            this.f26954c = accessibilityManagerTouchExplorationStateChangeListenerC10824ek0;
            accessibilityManager.addTouchExplorationStateChangeListener(accessibilityManagerTouchExplorationStateChangeListenerC10824ek0);
            view.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0273E9(this, 5));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i3 = ((C1017PF) view.getLayoutParams()).f11433c;
        if (i3 == 80 || i3 == 81) {
            m16376s(1);
        } else {
            int absoluteGravity = Gravity.getAbsoluteGravity(i3, i);
            m16376s((absoluteGravity == 3 || absoluteGravity == 19) ? 2 : 0);
        }
        switch (this.f26952a.f45170a) {
            case 0:
                measuredHeight = view.getMeasuredHeight();
                i2 = marginLayoutParams.bottomMargin;
                break;
            case 1:
                measuredHeight = view.getMeasuredWidth();
                i2 = marginLayoutParams.leftMargin;
                break;
            default:
                measuredHeight = view.getMeasuredWidth();
                i2 = marginLayoutParams.rightMargin;
                break;
        }
        this.f26960i = measuredHeight + i2;
        this.f26956e = AbstractC8978Ga2.m2691d0(view.getContext(), 2130969590, 225);
        this.f26957f = AbstractC8978Ga2.m2691d0(view.getContext(), 2130969596, 175);
        this.f26958g = AbstractC8978Ga2.m2693e0(view.getContext(), 2130969606, AbstractC7547kd.f51030d);
        this.f26959h = AbstractC8978Ga2.m2693e0(view.getContext(), 2130969606, AbstractC7547kd.f51029c);
        return false;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: l */
    public final void mo4695l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        if (i <= 0) {
            if (i < 0) {
                m16377t(view);
                return;
            }
            return;
        }
        if (this.f26961j == 1) {
            return;
        }
        AccessibilityManager accessibilityManager = this.f26953b;
        if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
            ViewPropertyAnimator viewPropertyAnimator = this.f26962k;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f26961j = 1;
            Iterator it = this.f26955d.iterator();
            if (it.hasNext()) {
                throw GD0.m2522d(it);
            }
            this.f26962k = this.f26952a.m29603M(this.f26960i, view).setInterpolator(this.f26959h).setDuration(this.f26957f).setListener(new C8277v3(this, 4));
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: p */
    public final boolean mo4699p(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        return i == 2;
    }

    /* renamed from: s */
    public final void m16376s(int i) {
        int i2;
        C10987fk0 c10987fk0 = this.f26952a;
        if (c10987fk0 != null) {
            switch (c10987fk0.f45170a) {
                case 0:
                    i2 = 1;
                    break;
                case 1:
                    i2 = 2;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            if (i2 == i) {
                return;
            }
        }
        if (i == 0) {
            this.f26952a = new C10987fk0(2);
        } else if (i == 1) {
            this.f26952a = new C10987fk0(0);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(GD0.m2526h(i, "Invalid view edge position value: ", ". Must be 0, 1 or 2."));
            }
            this.f26952a = new C10987fk0(1);
        }
    }

    /* renamed from: t */
    public final void m16377t(View view) {
        if (this.f26961j == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f26962k;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        this.f26961j = 2;
        Iterator it = this.f26955d.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        this.f26952a.getClass();
        this.f26962k = this.f26952a.m29603M(0, view).setInterpolator(this.f26958g).setDuration(this.f26956e).setListener(new C8277v3(this, 4));
    }

    public HideViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
