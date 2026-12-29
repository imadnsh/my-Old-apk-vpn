package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.AbstractC1905q;

/* renamed from: KO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0693KO extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f7884a = 1;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1905q f7885b;

    /* renamed from: c */
    public final /* synthetic */ View f7886c;

    /* renamed from: d */
    public final /* synthetic */ ViewPropertyAnimator f7887d;

    /* renamed from: e */
    public final /* synthetic */ C1026PO f7888e;

    public C0693KO(C1026PO c1026po, AbstractC1905q abstractC1905q, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f7888e = c1026po;
        this.f7885b = abstractC1905q;
        this.f7887d = viewPropertyAnimator;
        this.f7886c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f7884a) {
            case 1:
                this.f7886c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f7884a) {
            case 0:
                this.f7887d.setListener(null);
                this.f7886c.setAlpha(1.0f);
                C1026PO c1026po = this.f7888e;
                AbstractC1905q abstractC1905q = this.f7885b;
                c1026po.m10399c(abstractC1905q);
                c1026po.f11547q.remove(abstractC1905q);
                c1026po.m5613i();
                break;
            default:
                this.f7887d.setListener(null);
                C1026PO c1026po2 = this.f7888e;
                AbstractC1905q abstractC1905q2 = this.f7885b;
                c1026po2.m10399c(abstractC1905q2);
                c1026po2.f11545o.remove(abstractC1905q2);
                c1026po2.m5613i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f7884a) {
            case 0:
                this.f7888e.getClass();
                break;
            default:
                this.f7888e.getClass();
                break;
        }
    }

    public C0693KO(C1026PO c1026po, AbstractC1905q abstractC1905q, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f7888e = c1026po;
        this.f7885b = abstractC1905q;
        this.f7886c = view;
        this.f7887d = viewPropertyAnimator;
    }
}
