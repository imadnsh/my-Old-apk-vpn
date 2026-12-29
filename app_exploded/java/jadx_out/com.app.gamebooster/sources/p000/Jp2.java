package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Jp2 extends AnimatorListenerAdapter implements InterfaceC10155ae2 {

    /* renamed from: a */
    public final ViewGroup f7447a;

    /* renamed from: b */
    public final View f7448b;

    /* renamed from: c */
    public final View f7449c;

    /* renamed from: d */
    public boolean f7450d = true;

    /* renamed from: e */
    public final /* synthetic */ Lp2 f7451e;

    public Jp2(Lp2 lp2, ViewGroup viewGroup, View view, View view2) {
        this.f7451e = lp2;
        this.f7447a = viewGroup;
        this.f7448b = view;
        this.f7449c = view2;
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: a */
    public final void mo2961a() {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: c */
    public final void mo2963c() {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: d */
    public final void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
        if (this.f7450d) {
            m3909h();
        }
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: e */
    public final void mo2965e(AbstractC10481ce2 abstractC10481ce2) {
        abstractC10481ce2.mo11090B(this);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: f */
    public final void mo2966f(AbstractC10481ce2 abstractC10481ce2) {
    }

    /* renamed from: h */
    public final void m3909h() {
        this.f7449c.setTag(2131362489, null);
        this.f7447a.getOverlay().remove(this.f7448b);
        this.f7450d = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        m3909h();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        this.f7447a.getOverlay().remove(this.f7448b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        View view = this.f7448b;
        if (view.getParent() == null) {
            AbstractC13935xn2.m35841a(this.f7447a, view);
        } else {
            this.f7451e.cancel();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            View view = this.f7449c;
            View view2 = this.f7448b;
            view.setTag(2131362489, view2);
            AbstractC13935xn2.m35841a(this.f7447a, view2);
            this.f7450d = true;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        m3909h();
    }
}
