package p000;

import android.view.ViewConfiguration;

/* renamed from: SY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1236SY {

    /* renamed from: a */
    public static final float f13962a = ViewConfiguration.getScrollFriction();

    /* renamed from: b */
    public static final double f13963b;

    /* renamed from: c */
    public static final double f13964c;

    static {
        double log = Math.log(0.78d) / Math.log(0.9d);
        f13963b = log;
        f13964c = log - 1.0d;
    }
}
