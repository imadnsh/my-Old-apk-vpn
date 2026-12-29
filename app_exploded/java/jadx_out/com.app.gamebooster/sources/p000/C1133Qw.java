package p000;

import android.animation.Animator;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Qw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1133Qw implements Animator.AnimatorListener {

    /* renamed from: a */
    public final /* synthetic */ C1197Rw f12792a;

    /* renamed from: b */
    public final /* synthetic */ C1260Sw f12793b;

    public C1133Qw(C1260Sw c1260Sw, C1197Rw c1197Rw) {
        this.f12793b = c1260Sw;
        this.f12792a = c1197Rw;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        C1260Sw c1260Sw = this.f12793b;
        C1197Rw c1197Rw = this.f12792a;
        c1260Sw.m6808a(1.0f, c1197Rw, true);
        c1197Rw.f13520k = c1197Rw.f13514e;
        c1197Rw.f13521l = c1197Rw.f13515f;
        c1197Rw.f13522m = c1197Rw.f13516g;
        c1197Rw.m6502a((c1197Rw.f13519j + 1) % c1197Rw.f13518i.length);
        if (!c1260Sw.f14250f) {
            c1260Sw.f14249e += 1.0f;
            return;
        }
        c1260Sw.f14250f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (c1197Rw.f13523n) {
            c1197Rw.f13523n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f12793b.f14249e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }
}
