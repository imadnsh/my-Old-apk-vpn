package p000;

/* renamed from: T7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1272T7 {

    /* renamed from: a */
    public static final Class f14437a;

    /* renamed from: b */
    public static final boolean f14438b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f14437a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f14438b = cls2 != null;
    }

    /* renamed from: a */
    public static boolean m6939a() {
        return (f14437a == null || f14438b) ? false : true;
    }
}
