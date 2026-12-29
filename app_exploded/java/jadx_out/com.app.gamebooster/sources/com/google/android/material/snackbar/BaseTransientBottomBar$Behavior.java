package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC1052Pm;
import p000.C1528X2;
import p000.C8364wN;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* renamed from: h */
    public final C8364wN f27165h;

    public BaseTransientBottomBar$Behavior() {
        C8364wN c8364wN = new C8364wN(13);
        this.f26967e = Math.min(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.1f), 1.0f);
        this.f26968f = Math.min(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.6f), 1.0f);
        this.f26966d = 0;
        this.f27165h = c8364wN;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, p000.AbstractC0822MF
    /* renamed from: g */
    public final boolean mo4690g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f27165h.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (C1528X2.f17368b == null) {
                    C1528X2.f17368b = new C1528X2();
                }
                synchronized (C1528X2.f17368b.f17369a) {
                }
            }
        } else if (coordinatorLayout.m9566o(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (C1528X2.f17368b == null) {
                C1528X2.f17368b = new C1528X2();
            }
            synchronized (C1528X2.f17368b.f17369a) {
            }
        }
        return super.mo4690g(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    /* renamed from: s */
    public final boolean mo16378s(View view) {
        this.f27165h.getClass();
        return view instanceof AbstractC1052Pm;
    }
}
