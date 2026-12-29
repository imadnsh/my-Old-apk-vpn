package p000;

/* renamed from: R7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1144R7 {

    /* renamed from: a */
    public static final Class f12900a;

    /* renamed from: b */
    public static final boolean f12901b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f12900a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f12901b = cls2 != null;
    }

    /* renamed from: a */
    public static boolean m6202a() {
        return (f12900a == null || f12901b) ? false : true;
    }
}
