package p000;

import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class C62 {

    /* renamed from: a */
    public static final String f1595a;

    /* renamed from: b */
    public static final long f1596b;

    /* renamed from: c */
    public static final int f1597c;

    /* renamed from: d */
    public static final int f1598d;

    /* renamed from: e */
    public static final long f1599e;

    /* renamed from: f */
    public static final X81 f1600f;

    static {
        String str;
        int i = U42.f15168a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f1595a = str;
        f1596b = C90.m1084e0(100000L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");
        int i2 = U42.f15168a;
        if (i2 < 2) {
            i2 = 2;
        }
        f1597c = C90.m1086f0(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f1598d = C90.m1086f0(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f1599e = TimeUnit.SECONDS.toNanos(C90.m1084e0(60L, 1L, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));
        f1600f = X81.f17442h;
    }
}
