package p000;

import android.content.Context;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: mN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12073mN1 extends CoordinatorLayout implements InterfaceC13354uB1 {

    /* renamed from: x */
    public final C10116aN1 f52446x;

    /* renamed from: y */
    public final C1294TT f52447y;

    /* renamed from: z */
    public final PI0 f52448z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12073mN1(Context context, C10116aN1 c10116aN1) {
        super(context, null);
        C1294TT c1294tt = new C1294TT(2);
        this.f52446x = c10116aN1;
        this.f52447y = c1294tt;
        this.f52448z = new PI0(this, 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        if (getVisibility() != 4) {
            super.clearFocus();
        }
    }

    public final C10116aN1 getFragment$react_native_screens_release() {
        return this.f52446x;
    }

    @Override // p000.InterfaceC13354uB1
    public EnumC9441Op1 getPointerEvents() {
        return (EnumC9441Op1) this.f52447y.f14726b;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        AbstractC10379bz0.m10864p(onApplyWindowInsets, "onApplyWindowInsets(...)");
        return onApplyWindowInsets;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C10116aN1 c10116aN1 = this.f52446x;
        if (Cg2.m1347s0(c10116aN1.getScreen())) {
            c10116aN1.getScreen().m1505d(z);
        }
    }

    @Override // android.view.View
    public final void startAnimation(Animation animation) {
        AbstractC10379bz0.m10865q(animation, "animation");
        C10116aN1 c10116aN1 = this.f52446x;
        C10396c42 c10396c42 = new C10396c42(c10116aN1);
        c10396c42.setDuration(animation.getDuration());
        boolean z = animation instanceof AnimationSet;
        PI0 pi0 = this.f52448z;
        if (z && !c10116aN1.isRemoving()) {
            AnimationSet animationSet = (AnimationSet) animation;
            animationSet.addAnimation(c10396c42);
            animationSet.setAnimationListener(pi0);
            super.startAnimation(animationSet);
            return;
        }
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(animation);
        animationSet2.addAnimation(c10396c42);
        animationSet2.setAnimationListener(pi0);
        super.startAnimation(animationSet2);
    }
}
