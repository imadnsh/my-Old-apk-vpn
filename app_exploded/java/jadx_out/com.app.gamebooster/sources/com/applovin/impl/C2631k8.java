package com.applovin.impl;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.k8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2631k8 {

    /* renamed from: a */
    private final C2782l f24659a;

    /* renamed from: b */
    private final C2803p f24660b;

    /* renamed from: c */
    private final View f24661c;

    public C2631k8(View view, C2782l c2782l) {
        this.f24659a = c2782l;
        this.f24660b = c2782l.m14635Q();
        this.f24661c = view;
    }

    /* renamed from: a */
    public long m12860a(AbstractC2636l3 abstractC2636l3) {
        long j;
        if (C2803p.m15039a()) {
            this.f24660b.m15050a("ViewabilityTracker", "Checking visibility...");
        }
        Point m13652b = AbstractC2710p0.m13652b(this.f24661c.getContext());
        if (this.f24661c.isShown()) {
            j = 0;
        } else {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "View is hidden");
            }
            j = 2;
        }
        if (this.f24661c.getAlpha() < abstractC2636l3.m12881m0()) {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "View is transparent");
            }
            j |= 4;
        }
        Animation animation = this.f24661c.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "View is animating");
            }
            j |= 8;
        }
        if (this.f24661c.getParent() == null) {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "No parent view found");
            }
            j |= 16;
        }
        int pxToDp = AppLovinSdkUtils.pxToDp(this.f24661c.getContext(), this.f24661c.getWidth());
        if (pxToDp < Math.min(abstractC2636l3.m12887s0(), m13652b.x)) {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "View has width (" + pxToDp + ") below threshold");
            }
            j |= 32;
        }
        int pxToDp2 = AppLovinSdkUtils.pxToDp(this.f24661c.getContext(), this.f24661c.getHeight());
        if (pxToDp2 < abstractC2636l3.m12883o0()) {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "View has height (" + pxToDp2 + ") below threshold");
            }
            j |= 64;
        }
        Rect rect = new Rect(0, 0, m13652b.x, m13652b.y);
        int[] iArr = {-1, -1};
        this.f24661c.getLocationOnScreen(iArr);
        int i = iArr[0];
        Rect rect2 = new Rect(i, iArr[1], this.f24661c.getWidth() + i, this.f24661c.getHeight() + iArr[1]);
        if (!Rect.intersects(rect, rect2)) {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            }
            j |= 128;
        }
        Activity m11864b = this.f24659a.m14679e().m11864b();
        if (m11864b != null && !AbstractC2621j8.m12754a(this.f24661c, m11864b)) {
            if (C2803p.m15039a()) {
                this.f24660b.m15053b("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            j |= 256;
        }
        if (C2803p.m15039a()) {
            this.f24660b.m15050a("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j));
        }
        return j;
    }
}
