package p000;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Gc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC8982Gc0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f5133a;

    /* renamed from: b */
    public final /* synthetic */ AbstractViewOnTouchListenerC9036Hc0 f5134b;

    public /* synthetic */ RunnableC8982Gc0(AbstractViewOnTouchListenerC9036Hc0 abstractViewOnTouchListenerC9036Hc0, int i) {
        this.f5133a = i;
        this.f5134b = abstractViewOnTouchListenerC9036Hc0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5133a) {
            case 0:
                ViewParent parent = this.f5134b.f5871d.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    break;
                }
                break;
            default:
                AbstractViewOnTouchListenerC9036Hc0 abstractViewOnTouchListenerC9036Hc0 = this.f5134b;
                abstractViewOnTouchListenerC9036Hc0.m3240a();
                View view = abstractViewOnTouchListenerC9036Hc0.f5871d;
                if (view.isEnabled() && !view.isLongClickable() && abstractViewOnTouchListenerC9036Hc0.mo1460c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    abstractViewOnTouchListenerC9036Hc0.f5874g = true;
                    break;
                }
                break;
        }
    }
}
