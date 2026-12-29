package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: androidx.recyclerview.widget.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1903o {

    /* renamed from: a */
    public int f21468a;

    /* renamed from: b */
    public int f21469b;

    /* renamed from: c */
    public int f21470c;

    /* renamed from: d */
    public int f21471d;

    /* renamed from: e */
    public Interpolator f21472e;

    /* renamed from: f */
    public boolean f21473f;

    /* renamed from: g */
    public int f21474g;

    /* renamed from: a */
    public final void m10450a(RecyclerView recyclerView) {
        int i = this.f21471d;
        if (i >= 0) {
            this.f21471d = -1;
            recyclerView.jumpToPositionForSmoothScroller(i);
            this.f21473f = false;
            return;
        }
        if (!this.f21473f) {
            this.f21474g = 0;
            return;
        }
        Interpolator interpolator = this.f21472e;
        if (interpolator != null && this.f21470c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i2 = this.f21470c;
        if (i2 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.mViewFlinger.m10453c(this.f21468a, this.f21469b, interpolator, i2);
        int i3 = this.f21474g + 1;
        this.f21474g = i3;
        if (i3 > 10) {
            AbstractC6925S.m30751h("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f21473f = false;
    }
}
