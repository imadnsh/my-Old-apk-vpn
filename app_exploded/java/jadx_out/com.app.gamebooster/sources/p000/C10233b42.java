package p000;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: b42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10233b42 extends AbstractC12776qh2 {

    /* renamed from: d */
    public int f21648d;

    /* renamed from: e */
    public int f21649e = -1;

    /* renamed from: f */
    public final /* synthetic */ SwipeDismissBehavior f21650f;

    public C10233b42(SwipeDismissBehavior swipeDismissBehavior) {
        this.f21650f = swipeDismissBehavior;
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: T */
    public final int mo5707T(View view) {
        return view.getWidth();
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: c0 */
    public final void mo10542c0(int i, View view) {
        this.f21649e = i;
        this.f21648d = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.f21650f;
            swipeDismissBehavior.f26965c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.f26965c = false;
        }
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: d0 */
    public final void mo5709d0(int i) {
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: e0 */
    public final void mo5710e0(View view, int i, int i2) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f21650f;
        float f = width * swipeDismissBehavior.f26967e;
        float width2 = view.getWidth() * swipeDismissBehavior.f26968f;
        float abs = Math.abs(i - this.f21648d);
        if (abs <= f) {
            view.setAlpha(1.0f);
        } else if (abs >= width2) {
            view.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        } else {
            view.setAlpha(Math.min(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f - ((abs - f) / (width2 - f))), 1.0f));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004e, code lost:
    
        if (java.lang.Math.abs(r9.getLeft() - r8.f21648d) >= java.lang.Math.round(r9.getWidth() * 0.5f)) goto L27;
     */
    @Override // p000.AbstractC12776qh2
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo1217f0(android.view.View r9, float r10, float r11) {
        /*
            r8 = this;
            r11 = -1
            r8.f21649e = r11
            int r11 = r9.getWidth()
            r0 = 0
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r2 = 0
            com.google.android.material.behavior.SwipeDismissBehavior r3 = r8.f21650f
            r4 = 1
            if (r1 == 0) goto L37
            int r5 = r9.getLayoutDirection()
            if (r5 != r4) goto L18
            r5 = r4
            goto L19
        L18:
            r5 = r2
        L19:
            int r6 = r3.f26966d
            r7 = 2
            if (r6 != r7) goto L1f
            goto L50
        L1f:
            if (r6 != 0) goto L2b
            if (r5 == 0) goto L28
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L65
            goto L50
        L28:
            if (r1 <= 0) goto L65
            goto L50
        L2b:
            if (r6 != r4) goto L65
            if (r5 == 0) goto L32
            if (r1 <= 0) goto L65
            goto L50
        L32:
            int r1 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r1 >= 0) goto L65
            goto L50
        L37:
            int r1 = r9.getLeft()
            int r5 = r8.f21648d
            int r1 = r1 - r5
            int r5 = r9.getWidth()
            float r5 = (float) r5
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            int r5 = java.lang.Math.round(r5)
            int r1 = java.lang.Math.abs(r1)
            if (r1 < r5) goto L65
        L50:
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 < 0) goto L5f
            int r10 = r9.getLeft()
            int r0 = r8.f21648d
            if (r10 >= r0) goto L5d
            goto L5f
        L5d:
            int r0 = r0 + r11
            goto L63
        L5f:
            int r10 = r8.f21648d
            int r0 = r10 - r11
        L63:
            r2 = r4
            goto L67
        L65:
            int r0 = r8.f21648d
        L67:
            Dn2 r10 = r3.f26963a
            int r11 = r9.getTop()
            boolean r10 = r10.m1638p(r0, r11)
            if (r10 == 0) goto L7b
            p80 r10 = new p80
            r10.<init>(r3, r9, r2)
            r9.postOnAnimation(r10)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10233b42.mo1217f0(android.view.View, float, float):void");
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: r */
    public final int mo1218r(int i, View view) {
        int width;
        int width2;
        int width3;
        boolean z = view.getLayoutDirection() == 1;
        int i2 = this.f21650f.f26966d;
        if (i2 == 0) {
            if (z) {
                width = this.f21648d - view.getWidth();
                width2 = this.f21648d;
            } else {
                width = this.f21648d;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i2 != 1) {
            width = this.f21648d - view.getWidth();
            width2 = view.getWidth() + this.f21648d;
        } else if (z) {
            width = this.f21648d;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f21648d - view.getWidth();
            width2 = this.f21648d;
        }
        return Math.min(Math.max(width, i), width2);
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: s */
    public final int mo1219s(int i, View view) {
        return view.getTop();
    }

    @Override // p000.AbstractC12776qh2
    /* renamed from: u0 */
    public final boolean mo1220u0(int i, View view) {
        int i2 = this.f21649e;
        return (i2 == -1 || i2 == i) && this.f21650f.mo16378s(view);
    }
}
