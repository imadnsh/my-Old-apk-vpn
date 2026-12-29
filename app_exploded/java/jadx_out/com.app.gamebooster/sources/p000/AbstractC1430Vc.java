package p000;

import android.os.Handler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Vc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1430Vc {

    /* renamed from: a */
    public static final AtomicInteger f16359a = new AtomicInteger(0);

    /* renamed from: b */
    public static final AtomicInteger f16360b = new AtomicInteger(0);

    /* renamed from: c */
    public static final AtomicInteger f16361c = new AtomicInteger(0);

    /* renamed from: d */
    public static final ConcurrentHashMap f16362d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final C13497v42 f16363e;

    /* renamed from: f */
    public static final RunnableC0399G6 f16364f;

    /* renamed from: g */
    public static final RunnableC0399G6 f16365g;

    static {
        C13497v42 m34078U = AbstractC13019s81.m34078U(new C8475y2(4));
        f16363e = m34078U;
        RunnableC0399G6 runnableC0399G6 = new RunnableC0399G6(3);
        f16364f = runnableC0399G6;
        RunnableC0399G6 runnableC0399G62 = new RunnableC0399G6(4);
        f16365g = runnableC0399G62;
        ((Handler) m34078U.getValue()).post(runnableC0399G6);
        ((Handler) m34078U.getValue()).post(runnableC0399G62);
    }

    /* renamed from: a */
    public static void m7686a(C9524Qd0 c9524Qd0, int i) {
        int i2 = c9524Qd0.f12561a;
        C9578Rd0 c9578Rd0 = c9524Qd0.f12562b;
        float f = i2 * 0.5f;
        if (f < 1.0f) {
            f = 1.0f;
        }
        int m29587r = C10987fk0.m29587r(c9578Rd0.f13264j + i, (int) f, i2);
        int i3 = c9578Rd0.f13264j;
        if (m29587r == i3 || m29587r == i3) {
            return;
        }
        c9578Rd0.f13264j = C10987fk0.m29587r(m29587r, 1, c9578Rd0.f13263i);
        C1711Zq m6449f = c9578Rd0.m6449f();
        if (m6449f != null) {
            m6449f.m9071a(c9578Rd0.f13264j);
        }
    }
}
