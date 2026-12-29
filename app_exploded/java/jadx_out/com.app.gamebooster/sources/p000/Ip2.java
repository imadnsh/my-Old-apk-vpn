package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ip2 extends AnimatorListenerAdapter implements InterfaceC10155ae2 {

    /* renamed from: a */
    public final View f6618a;

    /* renamed from: b */
    public final int f6619b;

    /* renamed from: c */
    public final ViewGroup f6620c;

    /* renamed from: e */
    public boolean f6622e;

    /* renamed from: f */
    public boolean f6623f = false;

    /* renamed from: d */
    public final boolean f6621d = true;

    public Ip2(View view, int i) {
        this.f6618a = view;
        this.f6619b = i;
        this.f6620c = (ViewGroup) view.getParent();
        m3677h(true);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: a */
    public final void mo2961a() {
        m3677h(false);
        if (this.f6623f) {
            return;
        }
        AbstractC11167gp2.m29845b(this.f6619b, this.f6618a);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: c */
    public final void mo2963c() {
        m3677h(true);
        if (this.f6623f) {
            return;
        }
        AbstractC11167gp2.m29845b(0, this.f6618a);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: d */
    public final void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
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
    public final void m3677h(boolean z) {
        ViewGroup viewGroup;
        if (!this.f6621d || this.f6622e == z || (viewGroup = this.f6620c) == null) {
            return;
        }
        this.f6622e = z;
        Uv2.m7517m0(viewGroup, z);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f6623f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f6623f) {
            AbstractC11167gp2.m29845b(this.f6619b, this.f6618a);
            ViewGroup viewGroup = this.f6620c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m3677h(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            AbstractC11167gp2.m29845b(0, this.f6618a);
            ViewGroup viewGroup = this.f6620c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        if (!this.f6623f) {
            AbstractC11167gp2.m29845b(this.f6619b, this.f6618a);
            ViewGroup viewGroup = this.f6620c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m3677h(false);
    }
}
