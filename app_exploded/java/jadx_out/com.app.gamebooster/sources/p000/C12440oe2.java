package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* renamed from: oe2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12440oe2 extends AnimatorListenerAdapter implements InterfaceC10155ae2 {

    /* renamed from: a */
    public final View f54118a;

    /* renamed from: b */
    public final View f54119b;

    /* renamed from: c */
    public int[] f54120c;

    /* renamed from: d */
    public float f54121d;

    /* renamed from: e */
    public float f54122e;

    /* renamed from: f */
    public final float f54123f;

    /* renamed from: g */
    public final float f54124g;

    /* renamed from: h */
    public boolean f54125h;

    public C12440oe2(View view, View view2, float f, float f2) {
        this.f54119b = view;
        this.f54118a = view2;
        this.f54123f = f;
        this.f54124g = f2;
        int[] iArr = (int[]) view2.getTag(2131362633);
        this.f54120c = iArr;
        if (iArr != null) {
            view2.setTag(2131362633, null);
        }
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: a */
    public final void mo2961a() {
        if (this.f54120c == null) {
            this.f54120c = new int[2];
        }
        int[] iArr = this.f54120c;
        View view = this.f54119b;
        view.getLocationOnScreen(iArr);
        this.f54118a.setTag(2131362633, this.f54120c);
        this.f54121d = view.getTranslationX();
        this.f54122e = view.getTranslationY();
        view.setTranslationX(this.f54123f);
        view.setTranslationY(this.f54124g);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: c */
    public final void mo2963c() {
        float f = this.f54121d;
        View view = this.f54119b;
        view.setTranslationX(f);
        view.setTranslationY(this.f54122e);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: d */
    public final void mo2964d(AbstractC10481ce2 abstractC10481ce2) {
        this.f54125h = true;
        float f = this.f54123f;
        View view = this.f54119b;
        view.setTranslationX(f);
        view.setTranslationY(this.f54124g);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: e */
    public final void mo2965e(AbstractC10481ce2 abstractC10481ce2) {
        mo9305g(abstractC10481ce2);
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: f */
    public final void mo2966f(AbstractC10481ce2 abstractC10481ce2) {
    }

    @Override // p000.InterfaceC10155ae2
    /* renamed from: g */
    public final void mo9305g(AbstractC10481ce2 abstractC10481ce2) {
        if (this.f54125h) {
            return;
        }
        this.f54118a.setTag(2131362633, null);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f54125h = true;
        float f = this.f54123f;
        View view = this.f54119b;
        view.setTranslationX(f);
        view.setTranslationY(this.f54124g);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (z) {
            return;
        }
        float f = this.f54123f;
        View view = this.f54119b;
        view.setTranslationX(f);
        view.setTranslationY(this.f54124g);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }
}
