package io.sentry.util;

/* renamed from: io.sentry.util.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC7398n {

    /* renamed from: a */
    public static final ThreadLocal f49430a = new ThreadLocal();

    /* renamed from: b */
    public static final C7397m f49431b = new C7397m();

    /* renamed from: a */
    public static C7397m m31301a() {
        ThreadLocal threadLocal = f49430a;
        Integer num = (Integer) threadLocal.get();
        threadLocal.set(Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        return f49431b;
    }

    /* renamed from: b */
    public static boolean m31302b() {
        Integer num = (Integer) f49430a.get();
        return num != null && num.intValue() > 0;
    }
}
