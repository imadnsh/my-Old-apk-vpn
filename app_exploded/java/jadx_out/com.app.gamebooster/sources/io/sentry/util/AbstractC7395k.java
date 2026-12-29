package io.sentry.util;

/* renamed from: io.sentry.util.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC7395k {

    /* renamed from: a */
    public static final boolean f49425a;

    /* renamed from: b */
    public static final boolean f49426b;

    static {
        try {
            f49425a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f49425a = false;
        }
        if (f49425a) {
            f49426b = false;
            return;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                f49426b = Double.parseDouble(property) >= 9.0d;
            } else {
                f49426b = false;
            }
        } catch (Throwable unused2) {
            f49426b = false;
        }
    }
}
