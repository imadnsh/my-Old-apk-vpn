package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;

/* renamed from: qt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12812qt2 extends AbstractC13301tt2 {

    /* renamed from: e */
    public static final PathInterpolator f55837e = new PathInterpolator(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);

    /* renamed from: f */
    public static final P50 f55838f = new P50(0);

    /* renamed from: g */
    public static final DecelerateInterpolator f55839g = new DecelerateInterpolator(1.5f);

    /* renamed from: h */
    public static final AccelerateInterpolator f55840h = new AccelerateInterpolator(1.5f);

    /* renamed from: f */
    public static void m33717f(View view, C13464ut2 c13464ut2) {
        AbstractC12320nt2 m33722k = m33722k(view);
        if (m33722k != null) {
            m33722k.onEnd(c13464ut2);
            if (m33722k.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m33717f(viewGroup.getChildAt(i), c13464ut2);
            }
        }
    }

    /* renamed from: g */
    public static void m33718g(View view, C13464ut2 c13464ut2, Qt2 qt2, boolean z) {
        AbstractC12320nt2 m33722k = m33722k(view);
        if (m33722k != null) {
            m33722k.mDispachedInsets = qt2;
            if (!z) {
                m33722k.onPrepare(c13464ut2);
                z = m33722k.getDispatchMode() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m33718g(viewGroup.getChildAt(i), c13464ut2, qt2, z);
            }
        }
    }

    /* renamed from: h */
    public static void m33719h(View view, Qt2 qt2, List list) {
        AbstractC12320nt2 m33722k = m33722k(view);
        if (m33722k != null) {
            qt2 = m33722k.onProgress(qt2, list);
            if (m33722k.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m33719h(viewGroup.getChildAt(i), qt2, list);
            }
        }
    }

    /* renamed from: i */
    public static void m33720i(View view, C13464ut2 c13464ut2, C12157mt2 c12157mt2) {
        AbstractC12320nt2 m33722k = m33722k(view);
        if (m33722k != null) {
            m33722k.onStart(c13464ut2, c12157mt2);
            if (m33722k.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                m33720i(viewGroup.getChildAt(i), c13464ut2, c12157mt2);
            }
        }
    }

    /* renamed from: j */
    public static WindowInsets m33721j(View view, WindowInsets windowInsets) {
        return view.getTag(2131362586) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    /* renamed from: k */
    public static AbstractC12320nt2 m33722k(View view) {
        Object tag = view.getTag(2131362595);
        if (tag instanceof ViewOnApplyWindowInsetsListenerC12649pt2) {
            return ((ViewOnApplyWindowInsetsListenerC12649pt2) tag).f55168a;
        }
        return null;
    }
}
