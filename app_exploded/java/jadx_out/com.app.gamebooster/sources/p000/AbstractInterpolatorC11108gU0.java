package p000;

import android.view.animation.Interpolator;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: gU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractInterpolatorC11108gU0 implements Interpolator {

    /* renamed from: a */
    public final float[] f45617a;

    /* renamed from: b */
    public final float f45618b;

    public AbstractInterpolatorC11108gU0(float[] fArr) {
        this.f45617a = fArr;
        this.f45618b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float[] fArr = this.f45617a;
        int min = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.f45618b;
        float f3 = (f - (min * f2)) / f2;
        float f4 = fArr[min];
        return AbstractC0804Lz.m4586c(fArr[min + 1], f4, f3, f4);
    }
}
