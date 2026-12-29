package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: qp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12799qp1 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f55783a;

    /* renamed from: b */
    public final /* synthetic */ C13125sp1 f55784b;

    public /* synthetic */ C12799qp1(C13125sp1 c13125sp1, int i) {
        this.f55783a = i;
        this.f55784b = c13125sp1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f55783a) {
            case 0:
                C13125sp1 c13125sp1 = this.f55784b;
                View view = c13125sp1.f57239b;
                if (view != null) {
                    view.setVisibility(4);
                }
                ViewGroup viewGroup = c13125sp1.f57240c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                }
                ViewGroup viewGroup2 = c13125sp1.f57242e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(4);
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                this.f55784b.m34436i(0);
                break;
            case 3:
                this.f55784b.m34436i(0);
                break;
            case 4:
                ViewGroup viewGroup3 = this.f55784b.f57243f;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(4);
                    break;
                }
                break;
            case 5:
                ViewGroup viewGroup4 = this.f55784b.f57245h;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.f55783a;
        C13125sp1 c13125sp1 = this.f55784b;
        switch (i) {
            case 0:
                View view = c13125sp1.f57247j;
                if ((view instanceof C1616YP) && !c13125sp1.f57235A) {
                    C1616YP c1616yp = (C1616YP) view;
                    ValueAnimator valueAnimator = c1616yp.f18525E;
                    if (valueAnimator.isStarted()) {
                        valueAnimator.cancel();
                    }
                    valueAnimator.setFloatValues(c1616yp.f18526F, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    valueAnimator.setDuration(250L);
                    valueAnimator.start();
                    break;
                }
                break;
            case 1:
                View view2 = c13125sp1.f57239b;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ViewGroup viewGroup = c13125sp1.f57240c;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                ViewGroup viewGroup2 = c13125sp1.f57242e;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(c13125sp1.f57235A ? 0 : 4);
                }
                View view3 = c13125sp1.f57247j;
                if ((view3 instanceof C1616YP) && !c13125sp1.f57235A) {
                    C1616YP c1616yp2 = (C1616YP) view3;
                    ValueAnimator valueAnimator2 = c1616yp2.f18525E;
                    if (valueAnimator2.isStarted()) {
                        valueAnimator2.cancel();
                    }
                    c1616yp2.f18527G = false;
                    valueAnimator2.setFloatValues(c1616yp2.f18526F, 1.0f);
                    valueAnimator2.setDuration(250L);
                    valueAnimator2.start();
                    break;
                }
                break;
            case 2:
                c13125sp1.m34436i(4);
                break;
            case 3:
                c13125sp1.m34436i(4);
                break;
            case 4:
                ViewGroup viewGroup3 = c13125sp1.f57245h;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(0);
                    c13125sp1.f57245h.setTranslationX(r9.getWidth());
                    ViewGroup viewGroup4 = c13125sp1.f57245h;
                    viewGroup4.scrollTo(viewGroup4.getWidth(), 0);
                    break;
                }
                break;
            default:
                ViewGroup viewGroup5 = c13125sp1.f57243f;
                if (viewGroup5 != null) {
                    viewGroup5.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
