package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class H50 extends AnimatorListenerAdapter implements InterfaceC10155ae2 {

    /* renamed from: a */
    public final View f5462a;

    /* renamed from: b */
    public boolean f5463b = false;

    public H50(View view) {
        this.f5462a = view;
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: a */
    public final void mo2961a() {
        View view = this.f5462a;
        view.setTag(2131362632, Float.valueOf(view.getVisibility() == 0 ? AbstractC11167gp2.f45858a.mo32060a(view) : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: b */
    public final void mo2962b(AbstractC10481ce2 abstractC10481ce2) {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: c */
    public final void mo2963c() {
        this.f5462a.setTag(2131362632, null);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: d */
    public final void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: e */
    public final void mo2965e(AbstractC10481ce2 abstractC10481ce2) {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: f */
    public final void mo2966f(AbstractC10481ce2 abstractC10481ce2) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        AbstractC11167gp2.f45858a.mo32061b(this.f5462a, 1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        View view = this.f5462a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f5463b = true;
            view.setLayerType(2, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        boolean z2 = this.f5463b;
        View view = this.f5462a;
        if (z2) {
            view.setLayerType(0, null);
        }
        if (z) {
            return;
        }
        C11982lp2 c11982lp2 = AbstractC11167gp2.f45858a;
        c11982lp2.mo32061b(view, 1.0f);
        c11982lp2.getClass();
    }
}
