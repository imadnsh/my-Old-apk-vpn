package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.Window;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.internal.gestures.C7215b;
import io.sentry.util.C7385a;
import io.sentry.util.C7392h;
import java.util.Collections;

/* renamed from: io.sentry.android.core.internal.gestures.h */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6967h extends AbstractWindowCallbackC6969j {

    /* renamed from: b */
    public final Window.Callback f48002b;

    /* renamed from: c */
    public final GestureDetectorOnGestureListenerC6966g f48003c;

    /* renamed from: d */
    public final C6962c f48004d;

    /* renamed from: e */
    public final C6864U2 f48005e;

    /* renamed from: f */
    public final C7392h f48006f;

    /* renamed from: g */
    public volatile boolean f48007g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6967h(Window.Callback callback, Activity activity, GestureDetectorOnGestureListenerC6966g gestureDetectorOnGestureListenerC6966g, C6864U2 c6864u2) {
        super(callback);
        C6962c c6962c = new C6962c(activity, gestureDetectorOnGestureListenerC6966g);
        C7392h c7392h = new C7392h();
        this.f48002b = callback;
        this.f48003c = gestureDetectorOnGestureListenerC6966g;
        this.f48005e = c6864u2;
        this.f48004d = c6962c;
        this.f48006f = c7392h;
    }

    /* renamed from: a */
    public final void m30819a(MotionEvent motionEvent) {
        if (this.f48007g) {
            return;
        }
        C6962c c6962c = this.f48004d;
        int i = c6962c.f47979c;
        GestureDetectorOnGestureListenerC6966g gestureDetectorOnGestureListenerC6966g = c6962c.f47977a;
        C7385a c7385a = c6962c.f47989m;
        c7385a.m31259c();
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (c6962c.f47988l == null) {
                c6962c.f47988l = VelocityTracker.obtain();
            }
            c6962c.f47988l.addMovement(motionEvent);
            if (actionMasked == 0) {
                c6962c.f47983g = motionEvent.getX();
                float y = motionEvent.getY();
                c6962c.f47984h = y;
                c6962c.f47985i = c6962c.f47983g;
                c6962c.f47986j = y;
                c6962c.f47981e = true;
                c6962c.f47982f = false;
                MotionEvent motionEvent2 = c6962c.f47987k;
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                c6962c.f47987k = MotionEvent.obtain(motionEvent);
                gestureDetectorOnGestureListenerC6966g.onDown(motionEvent);
            } else if (actionMasked != 1) {
                if (actionMasked == 2) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    float f = x - c6962c.f47983g;
                    float f2 = y2 - c6962c.f47984h;
                    if ((f2 * f2) + (f * f) > c6962c.f47978b) {
                        gestureDetectorOnGestureListenerC6966g.onScroll(c6962c.f47987k, motionEvent, c6962c.f47985i - x, c6962c.f47986j - y2);
                        c6962c.f47981e = false;
                        c6962c.f47985i = x;
                        c6962c.f47986j = y2;
                    }
                } else if (actionMasked == 3) {
                    c6962c.m30814a();
                } else if (actionMasked == 5) {
                    c6962c.f47981e = false;
                    c6962c.f47982f = true;
                }
            } else if (c6962c.f47982f) {
                c6962c.m30814a();
            } else {
                if (c6962c.f47981e) {
                    gestureDetectorOnGestureListenerC6966g.onSingleTapUp(motionEvent);
                } else {
                    int pointerId = motionEvent.getPointerId(0);
                    c6962c.f47988l.computeCurrentVelocity(1000, c6962c.f47980d);
                    float xVelocity = c6962c.f47988l.getXVelocity(pointerId);
                    float yVelocity = c6962c.f47988l.getYVelocity(pointerId);
                    float f3 = i;
                    if (Math.abs(xVelocity) > f3 || Math.abs(yVelocity) > f3) {
                        gestureDetectorOnGestureListenerC6966g.onFling(c6962c.f47987k, motionEvent, xVelocity, yVelocity);
                    }
                }
                c6962c.m30814a();
            }
            c7385a.close();
            if (motionEvent.getActionMasked() == 1) {
                GestureDetectorOnGestureListenerC6966g gestureDetectorOnGestureListenerC6966g2 = this.f48003c;
                View m30816b = gestureDetectorOnGestureListenerC6966g2.m30816b("onUp");
                C6965f c6965f = gestureDetectorOnGestureListenerC6966g2.f48001g;
                C7215b c7215b = c6965f.f47992b;
                if (m30816b == null || c7215b == null) {
                    return;
                }
                EnumC6964e enumC6964e = c6965f.f47991a;
                EnumC6964e enumC6964e2 = EnumC6964e.Unknown;
                if (enumC6964e == enumC6964e2) {
                    gestureDetectorOnGestureListenerC6966g2.f47997c.getLogger().mo30505i(EnumC7361t2.DEBUG, "Unable to define scroll type. No breadcrumb captured.", new Object[0]);
                    return;
                }
                float x2 = motionEvent.getX() - c6965f.f47993c;
                float y3 = motionEvent.getY() - c6965f.f47994d;
                gestureDetectorOnGestureListenerC6966g2.m30815a(c7215b, c6965f.f47991a, Collections.singletonMap("direction", Math.abs(x2) > Math.abs(y3) ? x2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? "right" : "left" : y3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? "down" : "up"), motionEvent);
                gestureDetectorOnGestureListenerC6966g2.m30817c(c7215b, c6965f.f47991a);
                c6965f.f47992b = null;
                c6965f.f47991a = enumC6964e2;
                c6965f.f47993c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                c6965f.f47994d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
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

    @Override // io.sentry.android.core.internal.gestures.AbstractWindowCallbackC6969j, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C6864U2 c6864u2;
        if (motionEvent != null) {
            this.f48006f.getClass();
            try {
                m30819a(MotionEvent.obtain(motionEvent));
            } finally {
                if (c6864u2 != null) {
                    try {
                    } finally {
                    }
                }
            }
        }
        return this.f48011a.dispatchTouchEvent(motionEvent);
    }
}
