package p000;

import android.animation.ValueAnimator;

/* renamed from: Pw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1064Pw implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C1197Rw f12046a;

    /* renamed from: b */
    public final /* synthetic */ C1260Sw f12047b;

    public C1064Pw(C1260Sw c1260Sw, C1197Rw c1197Rw) {
        this.f12047b = c1260Sw;
        this.f12046a = c1197Rw;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C1197Rw c1197Rw = this.f12046a;
        C1260Sw.m6807d(floatValue, c1197Rw);
        C1260Sw c1260Sw = this.f12047b;
        c1260Sw.m6808a(floatValue, c1197Rw, false);
        c1260Sw.invalidateSelf();
    }
}
