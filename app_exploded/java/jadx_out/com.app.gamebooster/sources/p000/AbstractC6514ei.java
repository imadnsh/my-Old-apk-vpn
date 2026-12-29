package p000;

/* renamed from: ei */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC6514ei {

    /* renamed from: a */
    public static final int f44307a;

    static {
        Object m34972o;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            AbstractC10379bz0.m10864p(property, "getProperty(...)");
            m34972o = E12.m1736w0(property);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        Integer num = (Integer) m34972o;
        f44307a = num != null ? num.intValue() : 2097152;
    }
}
