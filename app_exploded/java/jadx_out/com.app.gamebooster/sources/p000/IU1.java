package p000;

import android.view.animation.Interpolator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class IU1 implements Interpolator {

    /* renamed from: a */
    public final float f6425a;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public IU1(float f) {
        this.f6425a = f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) ((Math.sin((((f - (r5 / 4)) * 3.141592653589793d) * 2) / this.f6425a) * Math.pow(2.0d, (-10) * f)) + 1);
    }
}
