package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: Hx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0526Hx extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f6107a;

    /* renamed from: b */
    public final /* synthetic */ C0589Ix f6108b;

    public /* synthetic */ C0526Hx(C0589Ix c0589Ix, int i) {
        this.f6107a = i;
        this.f6108b = c0589Ix;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f6107a) {
            case 1:
                this.f6108b.f12846b.m5806i(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f6107a) {
            case 0:
                this.f6108b.f12846b.m5806i(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
