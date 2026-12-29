package p000;

import android.view.animation.Interpolator;

/* renamed from: te1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class InterpolatorC13255te1 implements Interpolator {

    /* renamed from: a */
    public final double f57876a;

    /* renamed from: b */
    public final double f57877b;

    public InterpolatorC13255te1(double d, double d2) {
        this.f57876a = d;
        this.f57877b = d2;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) ((Math.cos(this.f57877b * f) * Math.pow(2.718281828459045d, (-f) / this.f57876a) * (-1)) + 1);
    }
}
