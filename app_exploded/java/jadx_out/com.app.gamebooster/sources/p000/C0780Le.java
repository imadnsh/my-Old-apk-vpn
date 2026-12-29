package p000;

import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout$BaseBehavior;

/* renamed from: Le */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0780Le implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ CoordinatorLayout f8794a;

    /* renamed from: b */
    public final /* synthetic */ C0977Oe f8795b;

    /* renamed from: c */
    public final /* synthetic */ AppBarLayout$BaseBehavior f8796c;

    public C0780Le(C0977Oe c0977Oe, CoordinatorLayout coordinatorLayout, AppBarLayout$BaseBehavior appBarLayout$BaseBehavior) {
        this.f8796c = appBarLayout$BaseBehavior;
        this.f8794a = coordinatorLayout;
        this.f8795b = c0977Oe;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f8796c.m16365B(this.f8794a, this.f8795b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}
