package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.recyclerview.widget.C1892d;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class R50 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f12886a = false;

    /* renamed from: b */
    public final /* synthetic */ C1892d f12887b;

    public R50(C1892d c1892d) {
        this.f12887b = c1892d;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f12886a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f12886a) {
            this.f12886a = false;
            return;
        }
        C1892d c1892d = this.f12887b;
        if (((Float) c1892d.f21408z.getAnimatedValue()).floatValue() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            c1892d.f21381A = 0;
            c1892d.m10386f(0);
        } else {
            c1892d.f21381A = 2;
            c1892d.f21401s.invalidate();
        }
    }
}
