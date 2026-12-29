package p000;

import java.util.Collections;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V40 {

    /* renamed from: a */
    public static volatile V40 f16019a;

    /* renamed from: b */
    public static final V40 f16020b;

    static {
        V40 v40 = new V40();
        Map map = Collections.EMPTY_MAP;
        f16020b = v40;
    }

    /* renamed from: a */
    public static V40 m7567a() {
        V40 v40;
        V40 v402 = f16019a;
        if (v402 != null) {
            return v402;
        }
        synchronized (V40.class) {
            try {
                v40 = f16019a;
                if (v40 == null) {
                    Class cls = R40.f12883a;
                    V40 v403 = null;
                    if (cls != null) {
                        try {
                            v403 = (V40) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    v40 = v403 != null ? v403 : f16020b;
                    f16019a = v40;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return v40;
    }
}
