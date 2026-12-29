package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import p000.AE1;
import p000.IE1;
import p000.JE1;

/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C1895g {

    /* renamed from: a */
    public int f21419a = -1;

    /* renamed from: b */
    public RecyclerView f21420b;

    /* renamed from: c */
    public AbstractC1900l f21421c;

    /* renamed from: d */
    public boolean f21422d;

    /* renamed from: e */
    public boolean f21423e;

    /* renamed from: f */
    public View f21424f;

    /* renamed from: g */
    public final C1903o f21425g;

    /* renamed from: h */
    public boolean f21426h;

    /* renamed from: i */
    public final LinearInterpolator f21427i;

    /* renamed from: j */
    public final DecelerateInterpolator f21428j;

    /* renamed from: k */
    public PointF f21429k;

    /* renamed from: l */
    public final DisplayMetrics f21430l;

    /* renamed from: m */
    public boolean f21431m;

    /* renamed from: n */
    public float f21432n;

    /* renamed from: o */
    public int f21433o;

    /* renamed from: p */
    public int f21434p;

    public C1895g(Context context) {
        C1903o c1903o = new C1903o();
        c1903o.f21471d = -1;
        c1903o.f21473f = false;
        c1903o.f21474g = 0;
        c1903o.f21468a = 0;
        c1903o.f21469b = 0;
        c1903o.f21470c = Integer.MIN_VALUE;
        c1903o.f21472e = null;
        this.f21425g = c1903o;
        this.f21427i = new LinearInterpolator();
        this.f21428j = new DecelerateInterpolator();
        this.f21431m = false;
        this.f21433o = 0;
        this.f21434p = 0;
        this.f21430l = context.getResources().getDisplayMetrics();
    }

    /* renamed from: a */
    public static int m10393a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    /* renamed from: b */
    public int mo3922b(View view, int i) {
        AbstractC1900l abstractC1900l = this.f21421c;
        if (abstractC1900l == null || !abstractC1900l.mo10315d()) {
            return 0;
        }
        AE1 ae1 = (AE1) view.getLayoutParams();
        return m10393a((view.getLeft() - ((AE1) view.getLayoutParams()).f123b.left) - ((ViewGroup.MarginLayoutParams) ae1).leftMargin, view.getRight() + ((AE1) view.getLayoutParams()).f123b.right + ((ViewGroup.MarginLayoutParams) ae1).rightMargin, abstractC1900l.m10412E(), abstractC1900l.f21457n - abstractC1900l.m10413F(), i);
    }

    /* renamed from: c */
    public int mo3923c(View view, int i) {
        AbstractC1900l abstractC1900l = this.f21421c;
        if (abstractC1900l == null || !abstractC1900l.mo10317e()) {
            return 0;
        }
        AE1 ae1 = (AE1) view.getLayoutParams();
        return m10393a((view.getTop() - ((AE1) view.getLayoutParams()).f123b.top) - ((ViewGroup.MarginLayoutParams) ae1).topMargin, view.getBottom() + ((AE1) view.getLayoutParams()).f123b.bottom + ((ViewGroup.MarginLayoutParams) ae1).bottomMargin, abstractC1900l.m10414G(), abstractC1900l.f21458o - abstractC1900l.m10411D(), i);
    }

    /* renamed from: d */
    public float mo3924d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* renamed from: e */
    public int mo5359e(int i) {
        float abs = Math.abs(i);
        if (!this.f21431m) {
            this.f21432n = mo3924d(this.f21430l);
            this.f21431m = true;
        }
        return (int) Math.ceil(abs * this.f21432n);
    }

    /* renamed from: f */
    public PointF mo3925f(int i) {
        Object obj = this.f21421c;
        if (obj instanceof IE1) {
            return ((IE1) obj).mo3435a(i);
        }
        AbstractC6925S.m30769z("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + IE1.class.getCanonicalName());
        return null;
    }

    /* renamed from: g */
    public final void m10394g(int i, int i2) {
        PointF mo3925f;
        RecyclerView recyclerView = this.f21420b;
        if (this.f21419a == -1 || recyclerView == null) {
            m10395i();
        }
        if (this.f21422d && this.f21424f == null && this.f21421c != null && (mo3925f = mo3925f(this.f21419a)) != null) {
            float f = mo3925f.x;
            if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || mo3925f.y != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                recyclerView.scrollStep((int) Math.signum(f), (int) Math.signum(mo3925f.y), null);
            }
        }
        this.f21422d = false;
        View view = this.f21424f;
        C1903o c1903o = this.f21425g;
        if (view != null) {
            if (this.f21420b.getChildLayoutPosition(view) == this.f21419a) {
                View view2 = this.f21424f;
                JE1 je1 = recyclerView.mState;
                mo5360h(view2, c1903o);
                c1903o.m10450a(recyclerView);
                m10395i();
            } else {
                AbstractC6925S.m30751h("RecyclerView", "Passed over target position while smooth scrolling.");
                this.f21424f = null;
            }
        }
        if (this.f21423e) {
            JE1 je12 = recyclerView.mState;
            if (this.f21420b.mLayout.m10428v() == 0) {
                m10395i();
            } else {
                int i3 = this.f21433o;
                int i4 = i3 - i;
                if (i3 * i4 <= 0) {
                    i4 = 0;
                }
                this.f21433o = i4;
                int i5 = this.f21434p;
                int i6 = i5 - i2;
                if (i5 * i6 <= 0) {
                    i6 = 0;
                }
                this.f21434p = i6;
                if (i4 == 0 && i6 == 0) {
                    PointF mo3925f2 = mo3925f(this.f21419a);
                    if (mo3925f2 != null) {
                        if (mo3925f2.x != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || mo3925f2.y != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            float f2 = mo3925f2.y;
                            float sqrt = (float) Math.sqrt((f2 * f2) + (r9 * r9));
                            float f3 = mo3925f2.x / sqrt;
                            mo3925f2.x = f3;
                            float f4 = mo3925f2.y / sqrt;
                            mo3925f2.y = f4;
                            this.f21429k = mo3925f2;
                            this.f21433o = (int) (f3 * 10000.0f);
                            this.f21434p = (int) (f4 * 10000.0f);
                            int mo5359e = mo5359e(10000);
                            c1903o.f21468a = (int) (this.f21433o * 1.2f);
                            c1903o.f21469b = (int) (this.f21434p * 1.2f);
                            c1903o.f21470c = (int) (mo5359e * 1.2f);
                            c1903o.f21472e = this.f21427i;
                            c1903o.f21473f = true;
                        }
                    }
                    c1903o.f21471d = this.f21419a;
                    m10395i();
                }
            }
            boolean z = c1903o.f21471d >= 0;
            c1903o.m10450a(recyclerView);
            if (z && this.f21423e) {
                this.f21422d = true;
                recyclerView.mViewFlinger.m10452b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo5360h(android.view.View r7, androidx.recyclerview.widget.C1903o r8) {
        /*
            r6 = this;
            android.graphics.PointF r0 = r6.f21429k
            r1 = 0
            r2 = -1
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L15
            float r0 = r0.x
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto Lf
            goto L15
        Lf:
            if (r0 <= 0) goto L13
            r0 = r3
            goto L16
        L13:
            r0 = r2
            goto L16
        L15:
            r0 = r1
        L16:
            int r0 = r6.mo3922b(r7, r0)
            android.graphics.PointF r5 = r6.f21429k
            if (r5 == 0) goto L2a
            float r5 = r5.y
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L25
            goto L2a
        L25:
            if (r4 <= 0) goto L29
            r1 = r3
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r7 = r6.mo3923c(r7, r1)
            int r1 = r0 * r0
            int r2 = r7 * r7
            int r2 = r2 + r1
            double r1 = (double) r2
            double r1 = java.lang.Math.sqrt(r1)
            int r1 = (int) r1
            int r1 = r6.mo5359e(r1)
            double r1 = (double) r1
            r4 = 4599717252057688074(0x3fd57a786c22680a, double:0.3356)
            double r1 = r1 / r4
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            if (r1 <= 0) goto L59
            int r0 = -r0
            int r7 = -r7
            r8.f21468a = r0
            r8.f21469b = r7
            r8.f21470c = r1
            android.view.animation.DecelerateInterpolator r7 = r6.f21428j
            r8.f21472e = r7
            r8.f21473f = r3
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C1895g.mo5360h(android.view.View, androidx.recyclerview.widget.o):void");
    }

    /* renamed from: i */
    public final void m10395i() {
        if (this.f21423e) {
            this.f21423e = false;
            this.f21434p = 0;
            this.f21433o = 0;
            this.f21429k = null;
            this.f21420b.mState.f6974a = -1;
            this.f21424f = null;
            this.f21419a = -1;
            this.f21422d = false;
            AbstractC1900l abstractC1900l = this.f21421c;
            if (abstractC1900l.f21448e == this) {
                abstractC1900l.f21448e = null;
            }
            this.f21421c = null;
            this.f21420b = null;
        }
    }
}
