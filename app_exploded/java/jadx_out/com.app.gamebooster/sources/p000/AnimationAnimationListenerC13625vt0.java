package p000;

import android.view.animation.Animation;

/* renamed from: vt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AnimationAnimationListenerC13625vt0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ C13136st0 f59381a;

    public AnimationAnimationListenerC13625vt0(C0523Hu c0523Hu, C13136st0 c13136st0) {
        this.f59381a = c13136st0;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
        Zr2 zr2 = this.f59381a.f57312s;
        if (zr2 == null || zr2.f19654a.f16531m) {
            return;
        }
        Vr2 vr2 = zr2.f19655b;
        ((C9594Rl0) vr2.f16522d).m2065a(new C9432Ol0(vr2.f16519a));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
    }
}
