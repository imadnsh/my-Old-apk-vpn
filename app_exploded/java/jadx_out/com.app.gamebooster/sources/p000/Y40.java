package p000;

import java.util.Collections;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y40 {

    /* renamed from: a */
    public static volatile Y40 f18227a;

    /* renamed from: b */
    public static final Y40 f18228b;

    static {
        Y40 y40 = new Y40();
        Map map = Collections.EMPTY_MAP;
        f18228b = y40;
    }

    /* renamed from: a */
    public static Y40 m8390a() {
        Y40 y40;
        C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
        Y40 y402 = f18227a;
        if (y402 != null) {
            return y402;
        }
        synchronized (Y40.class) {
            try {
                y40 = f18227a;
                if (y40 == null) {
                    Class cls = T40.f14372a;
                    Y40 y403 = null;
                    if (cls != null) {
                        try {
                            y403 = (Y40) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    y40 = y403 != null ? y403 : f18228b;
                    f18227a = y40;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y40;
    }
}
