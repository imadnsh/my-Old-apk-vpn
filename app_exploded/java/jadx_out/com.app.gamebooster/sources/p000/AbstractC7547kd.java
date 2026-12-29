package p000;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* renamed from: kd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7547kd {

    /* renamed from: a */
    public static final LinearInterpolator f51027a = new LinearInterpolator();

    /* renamed from: b */
    public static final P50 f51028b = new P50(1);

    /* renamed from: c */
    public static final P50 f51029c = new P50(0);

    /* renamed from: d */
    public static final P50 f51030d = new P50(P50.f11338e);

    /* renamed from: e */
    public static final DecelerateInterpolator f51031e = new DecelerateInterpolator();

    /* renamed from: a */
    public static float m32015a(float f, float f2, float f3) {
        return AbstractC0804Lz.m4586c(f2, f, f3, f);
    }

    /* renamed from: b */
    public static float m32016b(float f, float f2, float f3, float f4, float f5) {
        return f5 <= f3 ? f : f5 >= f4 ? f2 : m32015a(f, f2, (f5 - f3) / (f4 - f3));
    }

    /* renamed from: c */
    public static int m32017c(float f, int i, int i2) {
        return Math.round(f * (i2 - i)) + i;
    }
}
