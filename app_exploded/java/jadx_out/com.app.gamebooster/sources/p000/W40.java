package p000;

import java.util.Collections;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class W40 {

    /* renamed from: a */
    public static volatile W40 f16690a;

    /* renamed from: b */
    public static final W40 f16691b;

    static {
        W40 w40 = new W40();
        Map map = Collections.EMPTY_MAP;
        f16691b = w40;
    }

    /* renamed from: a */
    public static W40 m7826a() {
        W40 w40;
        W40 w402 = f16690a;
        if (w402 != null) {
            return w402;
        }
        synchronized (W40.class) {
            try {
                w40 = f16690a;
                if (w40 == null) {
                    Class cls = S40.f13620a;
                    W40 w403 = null;
                    if (cls != null) {
                        try {
                            w403 = (W40) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    w40 = w403 != null ? w403 : f16691b;
                    f16690a = w40;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return w40;
    }
}
