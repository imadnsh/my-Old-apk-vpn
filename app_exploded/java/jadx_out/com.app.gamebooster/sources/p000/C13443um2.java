package p000;

import android.view.MotionEvent;
import android.view.VelocityTracker;

/* renamed from: um2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13443um2 {

    /* renamed from: a */
    public VelocityTracker f58648a;

    /* renamed from: b */
    public float f58649b;

    /* renamed from: c */
    public float f58650c;

    /* renamed from: a */
    public final void m34988a(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        if (this.f58648a == null) {
            this.f58648a = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.f58648a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction() & 255;
            if (action == 1 || action == 3) {
                velocityTracker.computeCurrentVelocity(1);
                this.f58649b = velocityTracker.getXVelocity();
                this.f58650c = velocityTracker.getYVelocity();
                velocityTracker.recycle();
                this.f58648a = null;
            }
        }
    }
}
