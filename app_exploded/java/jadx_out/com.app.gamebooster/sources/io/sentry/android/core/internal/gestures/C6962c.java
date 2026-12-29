package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import io.sentry.util.C7385a;

/* renamed from: io.sentry.android.core.internal.gestures.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6962c {

    /* renamed from: a */
    public final GestureDetectorOnGestureListenerC6966g f47977a;

    /* renamed from: b */
    public final int f47978b;

    /* renamed from: c */
    public final int f47979c;

    /* renamed from: d */
    public final int f47980d;

    /* renamed from: e */
    public boolean f47981e;

    /* renamed from: f */
    public boolean f47982f;

    /* renamed from: g */
    public float f47983g;

    /* renamed from: h */
    public float f47984h;

    /* renamed from: i */
    public float f47985i;

    /* renamed from: j */
    public float f47986j;

    /* renamed from: k */
    public MotionEvent f47987k;

    /* renamed from: l */
    public VelocityTracker f47988l;

    /* renamed from: m */
    public final C7385a f47989m = new C7385a();

    public C6962c(Context context, GestureDetectorOnGestureListenerC6966g gestureDetectorOnGestureListenerC6966g) {
        this.f47977a = gestureDetectorOnGestureListenerC6966g;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.f47978b = scaledTouchSlop * scaledTouchSlop;
        this.f47979c = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f47980d = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* renamed from: a */
    public final void m30814a() {
        C7385a c7385a = this.f47989m;
        c7385a.m31259c();
        try {
            MotionEvent motionEvent = this.f47987k;
            this.f47987k = null;
            VelocityTracker velocityTracker = this.f47988l;
            this.f47988l = null;
            c7385a.close();
            if (motionEvent != null) {
                motionEvent.recycle();
            }
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
