package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import p000.AbstractC10379bz0;
import p000.C10251bA2;
import p000.R81;

/* renamed from: androidx.fragment.app.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C1811d extends AbstractC1813f {

    /* renamed from: b */
    public final boolean f20982b;

    /* renamed from: c */
    public boolean f20983c;

    /* renamed from: d */
    public C10251bA2 f20984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1811d(C1806E c1806e, boolean z) {
        super(c1806e);
        AbstractC10379bz0.m10865q(c1806e, "operation");
        this.f20982b = z;
    }

    /* renamed from: b */
    public final C10251bA2 m9811b(Context context) {
        Animation loadAnimation;
        C10251bA2 c10251bA2;
        if (this.f20983c) {
            return this.f20984d;
        }
        C1806E c1806e = this.f20987a;
        AbstractComponentCallbacksC1822o abstractComponentCallbacksC1822o = c1806e.f20950c;
        boolean z = c1806e.f20948a == 2;
        int nextTransition = abstractComponentCallbacksC1822o.getNextTransition();
        int popEnterAnim = this.f20982b ? z ? abstractComponentCallbacksC1822o.getPopEnterAnim() : abstractComponentCallbacksC1822o.getPopExitAnim() : z ? abstractComponentCallbacksC1822o.getEnterAnim() : abstractComponentCallbacksC1822o.getExitAnim();
        abstractComponentCallbacksC1822o.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = abstractComponentCallbacksC1822o.mContainer;
        C10251bA2 c10251bA22 = null;
        if (viewGroup != null && viewGroup.getTag(2131362657) != null) {
            abstractComponentCallbacksC1822o.mContainer.setTag(2131362657, null);
        }
        ViewGroup viewGroup2 = abstractComponentCallbacksC1822o.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation onCreateAnimation = abstractComponentCallbacksC1822o.onCreateAnimation(nextTransition, z, popEnterAnim);
            if (onCreateAnimation != null) {
                c10251bA22 = new C10251bA2(onCreateAnimation);
            } else {
                Animator onCreateAnimator = abstractComponentCallbacksC1822o.onCreateAnimator(nextTransition, z, popEnterAnim);
                if (onCreateAnimator != null) {
                    c10251bA22 = new C10251bA2(onCreateAnimator);
                } else {
                    if (popEnterAnim == 0 && nextTransition != 0) {
                        popEnterAnim = nextTransition != 4097 ? nextTransition != 8194 ? nextTransition != 8197 ? nextTransition != 4099 ? nextTransition != 4100 ? -1 : z ? R81.m6221S(R.attr.activityOpenEnterAnimation, context) : R81.m6221S(R.attr.activityOpenExitAnimation, context) : z ? 2130837511 : 2130837512 : z ? R81.m6221S(R.attr.activityCloseEnterAnimation, context) : R81.m6221S(R.attr.activityCloseExitAnimation, context) : z ? 2130837509 : 2130837510 : z ? 2130837513 : 2130837514;
                    }
                    if (popEnterAnim != 0) {
                        boolean equals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                        try {
                            if (equals) {
                                try {
                                    loadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                                } catch (Resources.NotFoundException e) {
                                    throw e;
                                } catch (RuntimeException unused) {
                                }
                                if (loadAnimation != null) {
                                    c10251bA2 = new C10251bA2(loadAnimation);
                                    c10251bA22 = c10251bA2;
                                }
                            }
                            Animator loadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                            if (loadAnimator != null) {
                                c10251bA2 = new C10251bA2(loadAnimator);
                                c10251bA22 = c10251bA2;
                            }
                        } catch (RuntimeException e2) {
                            if (equals) {
                                throw e2;
                            }
                            Animation loadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                            if (loadAnimation2 != null) {
                                c10251bA22 = new C10251bA2(loadAnimation2);
                            }
                        }
                    }
                }
            }
        }
        this.f20984d = c10251bA22;
        this.f20983c = true;
        return c10251bA22;
    }
}
