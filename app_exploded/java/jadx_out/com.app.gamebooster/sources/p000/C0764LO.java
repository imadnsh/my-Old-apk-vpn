package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.AbstractC1905q;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: LO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0764LO extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ AbstractC1905q f8671a;

    /* renamed from: b */
    public final /* synthetic */ int f8672b;

    /* renamed from: c */
    public final /* synthetic */ View f8673c;

    /* renamed from: d */
    public final /* synthetic */ int f8674d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f8675e;

    /* renamed from: f */
    public final /* synthetic */ C1026PO f8676f;

    public C0764LO(C1026PO c1026po, AbstractC1905q abstractC1905q, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f8676f = c1026po;
        this.f8671a = abstractC1905q;
        this.f8672b = i;
        this.f8673c = view;
        this.f8674d = i2;
        this.f8675e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.f8672b;
        View view = this.f8673c;
        if (i != 0) {
            view.setTranslationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (this.f8674d != 0) {
            view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f8675e.setListener(null);
        C1026PO c1026po = this.f8676f;
        AbstractC1905q abstractC1905q = this.f8671a;
        c1026po.m10399c(abstractC1905q);
        c1026po.f11546p.remove(abstractC1905q);
        c1026po.m5613i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f8676f.getClass();
    }
}
