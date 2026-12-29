package com.applovin.impl;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.applovin.impl.adview.C2518g;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;

/* renamed from: com.applovin.impl.x1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
abstract class AbstractC2849x1 {

    /* renamed from: a */
    final C2782l f26278a;

    /* renamed from: b */
    final Activity f26279b;

    /* renamed from: c */
    final AbstractC2770b f26280c;

    /* renamed from: d */
    final ViewGroup f26281d;

    /* renamed from: e */
    final FrameLayout.LayoutParams f26282e;

    public AbstractC2849x1(AbstractC2770b abstractC2770b, Activity activity, C2782l c2782l) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        this.f26282e = layoutParams;
        this.f26280c = abstractC2770b;
        this.f26278a = c2782l;
        this.f26279b = activity;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.f26281d = frameLayout;
        frameLayout.setBackgroundColor(-16777216);
        frameLayout.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public void mo12133a(View view) {
        this.f26281d.removeView(view);
    }

    /* renamed from: a */
    public void mo11511a(C2518g c2518g) {
        if (c2518g == null || c2518g.getParent() != null) {
            return;
        }
        m15520a(this.f26280c.m14386o(), (this.f26280c.m14401v0() ? 3 : 5) | 48, c2518g);
    }

    /* renamed from: a */
    public void m15520a(AbstractC2770b.d dVar, int i, C2518g c2518g) {
        c2518g.m11774a(dVar.f25602a, dVar.f25606e, dVar.f25605d, i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(c2518g.getLayoutParams());
        int i2 = dVar.f25604c;
        layoutParams.setMargins(i2, dVar.f25603b, i2, 0);
        layoutParams.gravity = i;
        this.f26281d.addView(c2518g, layoutParams);
    }
}
