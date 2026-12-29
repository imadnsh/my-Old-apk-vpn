package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: ut0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13462ut0 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ C13136st0 f58694a;

    /* renamed from: b */
    public final /* synthetic */ Sq2 f58695b;

    public C13462ut0(C13136st0 c13136st0, Sq2 sq2) {
        this.f58694a = c13136st0;
        this.f58695b = sq2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AbstractC10379bz0.m10865q(animator, "animation");
        C13136st0 c13136st0 = this.f58694a;
        int i = C13136st0.f57292w;
        c13136st0.m34460h();
        Zr2 zr2 = c13136st0.f57312s;
        if (zr2 != null) {
            Vr2 vr2 = zr2.f19654a;
            synchronized (vr2.f16530l) {
                vr2.f16531m = true;
                vr2.f16534p = true;
            }
            zr2.f19654a.m7759e();
        }
        this.f58695b.m6792a();
    }
}
