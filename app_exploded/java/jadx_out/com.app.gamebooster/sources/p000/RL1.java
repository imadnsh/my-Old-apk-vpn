package p000;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RL1 extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a */
    public final /* synthetic */ SL1 f13055a;

    public RL1(SL1 sl1) {
        this.f13055a = sl1;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        SL1 sl1 = this.f13055a;
        sl1.f13839m = x;
        sl1.f13840n = motionEvent.getY();
        sl1.f13841o = 1;
        return true;
    }
}
