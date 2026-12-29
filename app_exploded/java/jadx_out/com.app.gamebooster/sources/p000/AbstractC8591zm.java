package p000;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: zm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8591zm extends AbstractC6537f1 {
    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    @Override // p000.AbstractC6537f1
    /* renamed from: b */
    public final Animation mo28803b(View view, int i, int i2, int i3, int i4) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        EnumC0302Ec enumC0302Ec = this.f44571c;
        if (enumC0302Ec == null) {
            throw new IllegalViewOperationException("Missing animated property from animation config");
        }
        int ordinal = enumC0302Ec.ordinal();
        float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (ordinal == 0) {
            float alpha = mo8948e() ? view.getAlpha() : 0.0f;
            if (!mo8948e()) {
                f = view.getAlpha();
            }
            return new C11136gf1(view, alpha, f);
        }
        if (ordinal == 1) {
            return new ScaleAnimation(mo8948e() ? 1.0f : 0.0f, mo8948e() ? 0.0f : 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        if (ordinal == 2) {
            return new ScaleAnimation(1.0f, 1.0f, mo8948e() ? 1.0f : 0.0f, mo8948e() ? 0.0f : 1.0f, 1, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1, 0.5f);
        }
        if (ordinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        float f2 = mo8948e() ? 1.0f : 0.0f;
        float f3 = mo8948e() ? 0.0f : 1.0f;
        return new ScaleAnimation(f2, f3, f2, f3, 1, 0.5f, 1, 0.5f);
    }

    @Override // p000.AbstractC6537f1
    /* renamed from: d */
    public final boolean mo28804d() {
        return this.f44572d > 0 && this.f44571c != null;
    }

    /* renamed from: e */
    public abstract boolean mo8948e();
}
