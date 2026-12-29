package p000;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I50 extends Lp2 {
    public I50(int i) {
        this.f8971G = i;
    }

    /* renamed from: T */
    public static float m3423T(C12275ne2 c12275ne2, float f) {
        Float f2;
        return (c12275ne2 == null || (f2 = (Float) c12275ne2.f53354a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // p000.Lp2
    /* renamed from: Q */
    public final ObjectAnimator mo3424Q(ViewGroup viewGroup, View view, C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        AbstractC11167gp2.f45858a.getClass();
        return m3426S(view, m3423T(c12275ne2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), 1.0f);
    }

    @Override // p000.Lp2
    /* renamed from: R */
    public final ObjectAnimator mo3425R(ViewGroup viewGroup, View view, C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        C11982lp2 c11982lp2 = AbstractC11167gp2.f45858a;
        c11982lp2.getClass();
        ObjectAnimator m3426S = m3426S(view, m3423T(c12275ne2, 1.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (m3426S == null) {
            c11982lp2.mo32061b(view, m3423T(c12275ne22, 1.0f));
        }
        return m3426S;
    }

    /* renamed from: S */
    public final ObjectAnimator m3426S(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        AbstractC11167gp2.f45858a.mo32061b(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AbstractC11167gp2.f45859b, f2);
        H50 h50 = new H50(view);
        ofFloat.addListener(h50);
        m11114p().m11103a(h50);
        return ofFloat;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: g */
    public final void mo3427g(C12275ne2 c12275ne2) {
        Lp2.m4549O(c12275ne2);
        View view = c12275ne2.f53355b;
        Float f = (Float) view.getTag(2131362632);
        if (f == null) {
            f = view.getVisibility() == 0 ? Float.valueOf(AbstractC11167gp2.f45858a.mo32060a(view)) : Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        c12275ne2.f53354a.put("android:fade:transitionAlpha", f);
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: u */
    public final boolean mo3428u() {
        return true;
    }
}
