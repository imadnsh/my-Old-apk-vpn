package p000;

import android.animation.Animator;
import android.view.View;
import android.widget.FrameLayout;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: aC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10093aC1 implements Animator.AnimatorListener {

    /* renamed from: a */
    public final /* synthetic */ int f19882a;

    /* renamed from: b */
    public final /* synthetic */ View f19883b;

    public /* synthetic */ C10093aC1(View view, int i) {
        this.f19882a = i;
        this.f19883b = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.f19882a) {
            case 0:
                AbstractC10379bz0.m10865q(animator, "animator");
                AbstractC10256bC1.m10619c((FrameLayout) this.f19883b, EnumC13543vN1.f59028f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                animator.removeListener(this);
                break;
            case 1:
                AbstractC10379bz0.m10865q(animator, "animator");
                ((TB1) ((FrameLayout) this.f19883b)).getReactScrollViewScrollState().f18342d = true;
                break;
            default:
                AbstractC10379bz0.m10865q(animator, "animation");
                AbstractC8978Ga2.m2697g0((C11923lU0) this.f19883b, true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f19882a) {
            case 0:
                AbstractC10379bz0.m10865q(animator, "animator");
                AbstractC10256bC1.m10619c((FrameLayout) this.f19883b, EnumC13543vN1.f59028f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                animator.removeListener(this);
                break;
            case 1:
                AbstractC10379bz0.m10865q(animator, "animator");
                FrameLayout frameLayout = (FrameLayout) this.f19883b;
                ((TB1) frameLayout).getReactScrollViewScrollState().f18343e = true;
                AbstractC10256bC1.m10628l(frameLayout);
                break;
            default:
                AbstractC10379bz0.m10865q(animator, "animation");
                AbstractC8978Ga2.m2697g0((C11923lU0) this.f19883b, false);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        String str;
        switch (this.f19882a) {
            case 0:
            case 1:
                str = "animator";
                break;
            default:
                str = "animation";
                break;
        }
        AbstractC10379bz0.m10865q(animator, str);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f19882a) {
            case 0:
                AbstractC10379bz0.m10865q(animator, "animator");
                break;
            case 1:
                AbstractC10379bz0.m10865q(animator, "animator");
                YB1 reactScrollViewScrollState = ((TB1) ((FrameLayout) this.f19883b)).getReactScrollViewScrollState();
                reactScrollViewScrollState.f18342d = false;
                reactScrollViewScrollState.f18343e = false;
                break;
            default:
                AbstractC10379bz0.m10865q(animator, "animation");
                break;
        }
    }
}
