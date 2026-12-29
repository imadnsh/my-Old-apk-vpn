package p000;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: bv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class GestureDetectorOnGestureListenerC10367bv0 implements GestureDetector.OnGestureListener {

    /* renamed from: a */
    public final /* synthetic */ C1253Sp f22146a;

    public GestureDetectorOnGestureListenerC10367bv0(C1253Sp c1253Sp) {
        this.f22146a = c1253Sp;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C1253Sp c1253Sp = this.f22146a;
        C7719n8 c7719n8 = (C7719n8) c1253Sp.f14143d;
        if (!c1253Sp.f14142c) {
            int i = c1253Sp.f14141b;
            if (i == 1) {
                if (Math.abs(f) > Math.abs(f2)) {
                    ((C9786Va0) c7719n8.f52954j.getFocusOwner()).m7679g(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : 2, false);
                    return true;
                }
            } else if (i == 2 && Math.abs(f2) > Math.abs(f)) {
                ((C9786Va0) c7719n8.f52954j.getFocusOwner()).m7679g(f2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 1 : 2, false);
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }
}
