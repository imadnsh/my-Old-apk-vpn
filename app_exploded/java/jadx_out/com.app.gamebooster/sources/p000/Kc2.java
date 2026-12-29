package p000;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Kc2 extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, InterfaceC9045Hg1 {

    /* renamed from: c */
    public final C11280hY1 f8078c;

    /* renamed from: e */
    public final GestureDetector f8080e;

    /* renamed from: a */
    public final PointF f8076a = new PointF();

    /* renamed from: b */
    public final PointF f8077b = new PointF();

    /* renamed from: d */
    public final float f8079d = 25.0f;

    /* renamed from: f */
    public volatile float f8081f = 3.1415927f;

    public Kc2(Context context, C11280hY1 c11280hY1) {
        this.f8078c = c11280hY1;
        this.f8080e = new GestureDetector(context, this);
    }

    @Override // p000.InterfaceC9045Hg1
    /* renamed from: a */
    public final void mo3271a(float[] fArr, float f) {
        this.f8081f = -f;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f8076a.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float x = (motionEvent2.getX() - this.f8076a.x) / this.f8079d;
        float y = motionEvent2.getY();
        PointF pointF = this.f8076a;
        float f3 = (y - pointF.y) / this.f8079d;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d = this.f8081f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        PointF pointF2 = this.f8077b;
        pointF2.x -= (cos * x) - (sin * f3);
        float f4 = (cos * f3) + (sin * x) + pointF2.y;
        pointF2.y = f4;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
        C11280hY1 c11280hY1 = this.f8078c;
        PointF pointF3 = this.f8077b;
        synchronized (c11280hY1) {
            float f5 = pointF3.y;
            c11280hY1.f46358g = f5;
            Matrix.setRotateM(c11280hY1.f46356e, 0, -f5, (float) Math.cos(c11280hY1.f46359h), (float) Math.sin(c11280hY1.f46359h), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Matrix.setRotateM(c11280hY1.f46357f, 0, -pointF3.x, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f8078c.f46362k.performClick();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f8080e.onTouchEvent(motionEvent);
    }
}
