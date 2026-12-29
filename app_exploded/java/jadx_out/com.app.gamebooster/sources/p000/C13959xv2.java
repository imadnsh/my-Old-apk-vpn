package p000;

import java.util.HashMap;

/* renamed from: xv2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13959xv2 {

    /* renamed from: e */
    public static final String f60750e = C13996y80.m35990l("WorkTimer");

    /* renamed from: a */
    public final C0941O5 f60751a;

    /* renamed from: b */
    public final HashMap f60752b = new HashMap();

    /* renamed from: c */
    public final HashMap f60753c = new HashMap();

    /* renamed from: d */
    public final Object f60754d = new Object();

    public C13959xv2(C0941O5 c0941o5) {
        this.f60751a = c0941o5;
    }

    /* renamed from: a */
    public final void m35893a(Tu2 tu2) {
        synchronized (this.f60754d) {
            try {
                if (((RunnableC13796wv2) this.f60752b.remove(tu2)) != null) {
                    C13996y80.m35989h().m35991e(f60750e, "Stopping timer for " + tu2);
                    this.f60753c.remove(tu2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
