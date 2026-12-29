package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0822MF;
import p000.AbstractC13935xn2;
import p000.C10233b42;
import p000.C1267T2;
import p000.Dn2;
import p000.GU1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SwipeDismissBehavior<V extends View> extends AbstractC0822MF {

    /* renamed from: a */
    public Dn2 f26963a;

    /* renamed from: b */
    public boolean f26964b;

    /* renamed from: c */
    public boolean f26965c;

    /* renamed from: d */
    public int f26966d = 2;

    /* renamed from: e */
    public float f26967e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: f */
    public float f26968f = 0.5f;

    /* renamed from: g */
    public final C10233b42 f26969g = new C10233b42(this);

    @Override // p000.AbstractC0822MF
    /* renamed from: g */
    public boolean mo4690g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z = this.f26964b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.m9566o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f26964b = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f26964b = false;
        }
        if (z) {
            if (this.f26963a == null) {
                this.f26963a = new Dn2(coordinatorLayout.getContext(), coordinatorLayout, this.f26969g);
            }
            if (!this.f26965c && this.f26963a.m1639q(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: h */
    public final boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            AbstractC13935xn2.m35854n(1048576, view);
            AbstractC13935xn2.m35850j(0, view);
            if (mo16378s(view)) {
                AbstractC13935xn2.m35855o(view, C1267T2.f14337o, new GU1(this));
            }
        }
        return false;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: r */
    public final boolean mo4701r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f26963a == null) {
            return false;
        }
        if (this.f26965c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f26963a.m1632j(motionEvent);
        return true;
    }

    /* renamed from: s */
    public boolean mo16378s(View view) {
        return true;
    }
}
