package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Sd2 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f14028a;

    /* renamed from: b */
    public final /* synthetic */ Object f14029b;

    /* renamed from: c */
    public final /* synthetic */ Object f14030c;

    public /* synthetic */ Sd2(Object obj, View view, int i) {
        this.f14028a = i;
        this.f14029b = obj;
        this.f14030c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f14028a) {
            case 1:
                ((Mo2) this.f14029b).mo4824a();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f14028a) {
            case 0:
                ((C1969bi) this.f14029b).remove(animator);
                ((AbstractC10481ce2) this.f14030c).f22681o.remove(animator);
                break;
            case 1:
                ((Mo2) this.f14029b).mo4826c();
                break;
            default:
                C13464ut2 c13464ut2 = (C13464ut2) this.f14029b;
                c13464ut2.f58704a.mo34465e(1.0f);
                C12812qt2.m33717f((View) this.f14030c, c13464ut2);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f14028a) {
            case 0:
                ((AbstractC10481ce2) this.f14030c).f22681o.add(animator);
                break;
            case 1:
                ((Mo2) this.f14029b).mo4825b();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public Sd2(AbstractC10481ce2 abstractC10481ce2, C1969bi c1969bi) {
        this.f14028a = 0;
        this.f14030c = abstractC10481ce2;
        this.f14029b = c1969bi;
    }
}
