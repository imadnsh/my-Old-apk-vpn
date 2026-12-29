package p000;

import io.sentry.android.core.AbstractC6925S;
import java.util.HashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AS0 {

    /* renamed from: a */
    public static final C14202zS0 f222a = new C14202zS0();

    /* renamed from: a */
    public static void m176a() {
        f222a.getClass();
    }

    /* renamed from: b */
    public static void m177b(String str) {
        f222a.getClass();
        HashSet hashSet = C14202zS0.f61836a;
        if (hashSet.contains(str)) {
            return;
        }
        AbstractC6925S.m30742A("LOTTIE", str, null);
        hashSet.add(str);
    }

    /* renamed from: c */
    public static void m178c(String str, Throwable th) {
        f222a.getClass();
        HashSet hashSet = C14202zS0.f61836a;
        if (hashSet.contains(str)) {
            return;
        }
        AbstractC6925S.m30742A("LOTTIE", str, th);
        hashSet.add(str);
    }
}
