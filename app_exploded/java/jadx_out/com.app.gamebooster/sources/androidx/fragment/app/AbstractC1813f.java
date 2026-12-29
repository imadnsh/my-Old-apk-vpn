package androidx.fragment.app;

import android.view.View;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC10379bz0;
import p000.AbstractC9327Mm1;

/* renamed from: androidx.fragment.app.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC1813f {

    /* renamed from: a */
    public final C1806E f20987a;

    public AbstractC1813f(C1806E c1806e) {
        AbstractC10379bz0.m10865q(c1806e, "operation");
        this.f20987a = c1806e;
    }

    /* renamed from: a */
    public final boolean m9812a() {
        int i;
        C1806E c1806e = this.f20987a;
        View view = c1806e.f20950c.mView;
        if (view != null) {
            i = 4;
            if (view.getAlpha() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i = 2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(visibility, "Unknown visibility "));
                    }
                    i = 3;
                }
            }
        } else {
            i = 0;
        }
        int i2 = c1806e.f20948a;
        if (i != i2) {
            return (i == 2 || i2 == 2) ? false : true;
        }
        return true;
    }
}
