package p000;

import android.graphics.drawable.Drawable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class OJ1 extends Drawable {

    /* renamed from: a */
    public static final double f10810a = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public static float m5193a(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        return (float) (((1.0d - f10810a) * f2) + f);
    }

    /* renamed from: b */
    public static float m5194b(float f, float f2, boolean z) {
        if (!z) {
            return f * 1.5f;
        }
        return (float) (((1.0d - f10810a) * f2) + (f * 1.5f));
    }
}
