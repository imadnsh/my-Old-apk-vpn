package p000;

import android.animation.ValueAnimator;

/* renamed from: b71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10241b71 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ float f21668a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC10568d71 f21669b;

    public C10241b71(AbstractC10568d71 abstractC10568d71, float f) {
        this.f21669b = abstractC10568d71;
        this.f21668a = f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f21669b.m28739d(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f21668a);
    }
}
