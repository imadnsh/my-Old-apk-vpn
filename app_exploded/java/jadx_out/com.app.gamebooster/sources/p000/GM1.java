package p000;

import android.animation.Animator;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GM1 implements Animator.AnimatorListener {

    /* renamed from: a */
    public final C10116aN1 f4911a;

    /* renamed from: b */
    public final Ow2 f4912b;

    /* renamed from: c */
    public final EM1 f4913c;

    /* renamed from: d */
    public FM1 f4914d = FM1.f4182a;

    public GM1(C10116aN1 c10116aN1, Ow2 ow2, EM1 em1) {
        this.f4911a = c10116aN1;
        this.f4912b = ow2;
        this.f4913c = em1;
    }

    /* renamed from: a */
    public final void m2568a() {
        FM1 fm1;
        int ordinal = this.f4914d.ordinal();
        if (ordinal == 0) {
            fm1 = FM1.f4183b;
        } else if (ordinal == 1) {
            fm1 = FM1.f4184c;
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            fm1 = FM1.f4184c;
        }
        this.f4914d = fm1;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        AbstractC10379bz0.m10865q(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Ow2 ow2 = this.f4912b;
        DM1 dm1 = (DM1) ow2.f11278a;
        AbstractC10379bz0.m10865q(animator, "animation");
        if (this.f4914d == FM1.f4183b) {
            m2568a();
            animator.removeListener(this);
            EM1 em1 = this.f4913c;
            int ordinal = em1.ordinal();
            if (ordinal == 0) {
                EventDispatcher reactEventDispatcher = dm1.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.mo85g(new C12848r52(LV1.m4350F(dm1), dm1.getId(), 14));
                }
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                EventDispatcher reactEventDispatcher2 = dm1.getReactEventDispatcher();
                if (reactEventDispatcher2 != null) {
                    reactEventDispatcher2.mo85g(new C12848r52(LV1.m4350F(dm1), dm1.getId(), 15));
                }
            }
            boolean z = em1 == EM1.f3314b;
            ow2.m5461l(1.0f, z, z);
            DM1 screen = this.f4911a.getScreen();
            if (screen.f2618q) {
                screen.f2618q = false;
                DM1.m1503b(screen);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        AbstractC10379bz0.m10865q(animator, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Ow2 ow2 = this.f4912b;
        DM1 dm1 = (DM1) ow2.f11278a;
        AbstractC10379bz0.m10865q(animator, "animation");
        if (this.f4914d == FM1.f4182a) {
            m2568a();
            EM1 em1 = this.f4913c;
            int ordinal = em1.ordinal();
            if (ordinal == 0) {
                EventDispatcher reactEventDispatcher = dm1.getReactEventDispatcher();
                if (reactEventDispatcher != null) {
                    reactEventDispatcher.mo85g(new C12848r52(LV1.m4350F(dm1), dm1.getId(), 17));
                }
            } else {
                if (ordinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                EventDispatcher reactEventDispatcher2 = dm1.getReactEventDispatcher();
                if (reactEventDispatcher2 != null) {
                    reactEventDispatcher2.mo85g(new C12848r52(LV1.m4350F(dm1), dm1.getId(), 18));
                }
            }
            boolean z = em1 == EM1.f3314b;
            ow2.m5461l(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, z, z);
        }
    }
}
