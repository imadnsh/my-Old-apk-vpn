package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.AbstractC1900l;
import androidx.recyclerview.widget.C1901m;
import androidx.recyclerview.widget.RecyclerView;
import com.unity3d.services.UnityAdsConstants;
import p000.AE1;
import p000.AbstractC1506Wi;
import p000.AbstractC9327Mm1;
import p000.AbstractC9615Rv1;
import p000.C0661Ju;
import p000.C0732Ku;
import p000.C0799Lu;
import p000.C7897pY;
import p000.IE1;
import p000.JE1;
import p000.ViewOnLayoutChangeListenerC0586Iu;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class CarouselLayoutManager extends AbstractC1900l implements IE1 {

    /* renamed from: p */
    public final C7897pY f27078p;

    /* renamed from: q */
    public AbstractC1506Wi f27079q;

    /* renamed from: r */
    public final View.OnLayoutChangeListener f27080r;

    public CarouselLayoutManager() {
        C7897pY c7897pY = new C7897pY(3);
        new C0732Ku();
        this.f27080r = new ViewOnLayoutChangeListenerC0586Iu(this, 0);
        this.f27078p = c7897pY;
        m10423o0();
        m16434G0(0);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: A0 */
    public final void mo1900A0(RecyclerView recyclerView, int i) {
        C0661Ju c0661Ju = new C0661Ju(this, recyclerView.getContext());
        c0661Ju.f21419a = i;
        m10409B0(c0661Ju);
    }

    /* renamed from: D0 */
    public final float m16431D0(float f, float f2) {
        return m16433F0() ? f - f2 : f + f2;
    }

    /* renamed from: E0 */
    public final boolean m16432E0() {
        return this.f27079q.f17139b == 0;
    }

    /* renamed from: F0 */
    public final boolean m16433F0() {
        return m16432E0() && m10410C() == 1;
    }

    /* renamed from: G0 */
    public final void m16434G0(int i) {
        C0799Lu c0799Lu;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "invalid orientation:"));
        }
        mo10313c(null);
        AbstractC1506Wi abstractC1506Wi = this.f27079q;
        if (abstractC1506Wi == null || i != abstractC1506Wi.f17139b) {
            if (i == 0) {
                c0799Lu = new C0799Lu(this, 1);
            } else {
                if (i != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                c0799Lu = new C0799Lu(this, 0);
            }
            this.f27079q = c0799Lu;
            m10423o0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: L */
    public final boolean mo10296L() {
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: R */
    public final void mo10416R(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        C7897pY c7897pY = this.f27078p;
        float f = c7897pY.f54868a;
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = context.getResources().getDimension(2131165483);
        }
        c7897pY.f54868a = f;
        float f2 = c7897pY.f54869b;
        if (f2 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = context.getResources().getDimension(2131165482);
        }
        c7897pY.f54869b = f2;
        m10423o0();
        recyclerView.addOnLayoutChangeListener(this.f27080r);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: S */
    public final void mo10303S(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f27080r);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x003a, code lost:
    
        if (r6 == 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0044, code lost:
    
        if (m16433F0() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0048, code lost:
    
        if (r6 == 1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0051, code lost:
    
        if (m16433F0() != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View mo10258T(android.view.View r4, int r5, androidx.recyclerview.widget.C1901m r6, p000.JE1 r7) {
        /*
            r3 = this;
            int r6 = r3.m10428v()
            if (r6 != 0) goto L8
            goto L96
        L8:
            Wi r6 = r3.f27079q
            int r6 = r6.f17139b
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = -1
            r1 = 1
            if (r5 == r1) goto L46
            r2 = 2
            if (r5 == r2) goto L3c
            r2 = 17
            if (r5 == r2) goto L4b
            r2 = 33
            if (r5 == r2) goto L48
            r2 = 66
            if (r5 == r2) goto L3e
            r2 = 130(0x82, float:1.82E-43)
            if (r5 == r2) goto L3a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown focus request:"
            r6.<init>(r2)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.String r6 = "CarouselLayoutManager"
            android.util.Log.d(r6, r5)
        L38:
            r5 = r7
            goto L54
        L3a:
            if (r6 != r1) goto L38
        L3c:
            r5 = r1
            goto L54
        L3e:
            if (r6 != 0) goto L38
            boolean r5 = r3.m16433F0()
            if (r5 == 0) goto L3c
        L46:
            r5 = r0
            goto L54
        L48:
            if (r6 != r1) goto L38
            goto L46
        L4b:
            if (r6 != 0) goto L38
            boolean r5 = r3.m16433F0()
            if (r5 == 0) goto L46
            goto L3c
        L54:
            if (r5 != r7) goto L57
            goto L96
        L57:
            r6 = 0
            if (r5 != r0) goto L8b
            int r4 = androidx.recyclerview.widget.AbstractC1900l.m10401H(r4)
            if (r4 != 0) goto L61
            goto L96
        L61:
            android.view.View r4 = r3.m10427u(r6)
            int r4 = androidx.recyclerview.widget.AbstractC1900l.m10401H(r4)
            int r4 = r4 - r1
            if (r4 < 0) goto L7a
            int r5 = r3.m10408B()
            if (r4 < r5) goto L73
            goto L7a
        L73:
            Wi r4 = r3.f27079q
            r4.mo4573m()
            r4 = 0
            throw r4
        L7a:
            boolean r4 = r3.m16433F0()
            if (r4 == 0) goto L86
            int r4 = r3.m10428v()
            int r6 = r4 + (-1)
        L86:
            android.view.View r4 = r3.m10427u(r6)
            return r4
        L8b:
            int r4 = androidx.recyclerview.widget.AbstractC1900l.m10401H(r4)
            int r5 = r3.m10408B()
            int r5 = r5 - r1
            if (r4 != r5) goto L98
        L96:
            r4 = 0
            return r4
        L98:
            int r4 = r3.m10428v()
            int r4 = r4 - r1
            android.view.View r4 = r3.m10427u(r4)
            int r4 = androidx.recyclerview.widget.AbstractC1900l.m10401H(r4)
            int r4 = r4 + r1
            if (r4 < 0) goto Lb6
            int r5 = r3.m10408B()
            if (r4 < r5) goto Laf
            goto Lb6
        Laf:
            Wi r4 = r3.f27079q
            r4.mo4573m()
            r4 = 0
            throw r4
        Lb6:
            boolean r4 = r3.m16433F0()
            if (r4 == 0) goto Lbd
            goto Lc3
        Lbd:
            int r4 = r3.m10428v()
            int r6 = r4 + (-1)
        Lc3:
            android.view.View r4 = r3.m10427u(r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.mo10258T(android.view.View, int, androidx.recyclerview.widget.m, JE1):android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: U */
    public final void mo10306U(AccessibilityEvent accessibilityEvent) {
        super.mo10306U(accessibilityEvent);
        if (m10428v() > 0) {
            accessibilityEvent.setFromIndex(AbstractC1900l.m10401H(m10427u(0)));
            accessibilityEvent.setToIndex(AbstractC1900l.m10401H(m10427u(m10428v() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: Y */
    public final void mo10260Y(int i, int i2) {
        m10408B();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: Z */
    public final void mo10262Z() {
        m10408B();
    }

    @Override // p000.IE1
    /* renamed from: a */
    public final PointF mo3435a(int i) {
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: b0 */
    public final void mo10264b0(int i, int i2) {
        m10408B();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: d */
    public final boolean mo10315d() {
        return m16432E0();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: d0 */
    public final void mo10266d0(C1901m c1901m, JE1 je1) {
        if (je1.m3766b() > 0) {
            if ((m16432E0() ? this.f21457n : this.f21458o) > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                m16433F0();
                c1901m.m10438d(0);
                throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            }
        }
        m10419j0(c1901m);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: e */
    public final boolean mo10317e() {
        return !m16432E0();
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: e0 */
    public final void mo10267e0(JE1 je1) {
        if (m10428v() == 0) {
            return;
        }
        AbstractC1900l.m10401H(m10427u(0));
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: j */
    public final int mo10325j(JE1 je1) {
        m10428v();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: k */
    public final int mo10272k(JE1 je1) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: l */
    public final int mo10274l(JE1 je1) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: m */
    public final int mo10326m(JE1 je1) {
        m10428v();
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: n */
    public final int mo10277n(JE1 je1) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: n0 */
    public final boolean mo320n0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: o */
    public final int mo10279o(JE1 je1) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: p0 */
    public final int mo10281p0(int i, JE1 je1, C1901m c1901m) {
        if (!m16432E0() || m10428v() == 0 || i == 0) {
            return 0;
        }
        c1901m.m10438d(0);
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: q0 */
    public final void mo10328q0(int i) {
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r */
    public final AE1 mo10284r() {
        return new AE1(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: r0 */
    public final int mo10285r0(int i, JE1 je1, C1901m c1901m) {
        if (!mo10317e() || m10428v() == 0 || i == 0) {
            return 0;
        }
        c1901m.m10438d(0);
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.AbstractC1900l
    /* renamed from: y */
    public final void mo10432y(View view, Rect rect) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        rect.centerY();
        if (m16432E0()) {
            rect.centerX();
        }
        throw null;
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new C0732Ku();
        this.f27080r = new ViewOnLayoutChangeListenerC0586Iu(this, 0);
        this.f27078p = new C7897pY(3);
        m10423o0();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13485f);
            obtainStyledAttributes.getInt(0, 0);
            m10423o0();
            m16434G0(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
