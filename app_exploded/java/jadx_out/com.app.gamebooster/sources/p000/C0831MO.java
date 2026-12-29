package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.AbstractC1905q;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: MO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0831MO extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f9308a;

    /* renamed from: b */
    public final /* synthetic */ C0895NO f9309b;

    /* renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f9310c;

    /* renamed from: d */
    public final /* synthetic */ View f9311d;

    /* renamed from: e */
    public final /* synthetic */ C1026PO f9312e;

    public /* synthetic */ C0831MO(C1026PO c1026po, C0895NO c0895no, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.f9308a = i;
        this.f9312e = c1026po;
        this.f9309b = c0895no;
        this.f9310c = viewPropertyAnimator;
        this.f9311d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f9308a) {
            case 0:
                this.f9310c.setListener(null);
                View view = this.f9311d;
                view.setAlpha(1.0f);
                view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                C0895NO c0895no = this.f9309b;
                AbstractC1905q abstractC1905q = c0895no.f10103a;
                C1026PO c1026po = this.f9312e;
                c1026po.m10399c(abstractC1905q);
                c1026po.f11548r.remove(c0895no.f10103a);
                c1026po.m5613i();
                break;
            default:
                this.f9310c.setListener(null);
                View view2 = this.f9311d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                view2.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                C0895NO c0895no2 = this.f9309b;
                AbstractC1905q abstractC1905q2 = c0895no2.f10104b;
                C1026PO c1026po2 = this.f9312e;
                c1026po2.m10399c(abstractC1905q2);
                c1026po2.f11548r.remove(c0895no2.f10104b);
                c1026po2.m5613i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f9308a) {
            case 0:
                AbstractC1905q abstractC1905q = this.f9309b.f10103a;
                this.f9312e.getClass();
                break;
            default:
                AbstractC1905q abstractC1905q2 = this.f9309b.f10104b;
                this.f9312e.getClass();
                break;
        }
    }
}
