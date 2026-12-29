package com.google.android.material.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import com.unity3d.services.UnityAdsConstants;
import p000.C0977Oe;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class SearchBar$ScrollingViewBehavior extends AppBarLayout$ScrollingViewBehavior {

    /* renamed from: g */
    public boolean f27142g;

    public SearchBar$ScrollingViewBehavior() {
        this.f27142g = false;
    }

    @Override // com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior, p000.AbstractC0822MF
    /* renamed from: d */
    public final boolean mo4687d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        super.mo4687d(coordinatorLayout, view, view2);
        if (!this.f27142g && (view2 instanceof C0977Oe)) {
            this.f27142g = true;
            C0977Oe c0977Oe = (C0977Oe) view2;
            c0977Oe.setTouchscreenBlocksFocus(false);
            c0977Oe.setBackgroundColor(0);
            c0977Oe.setTargetElevation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        return false;
    }

    public SearchBar$ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27142g = false;
    }
}
