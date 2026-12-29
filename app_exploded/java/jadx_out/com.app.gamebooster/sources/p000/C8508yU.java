package p000;

import android.os.Handler;
import android.util.Log;
import io.sentry.android.core.AbstractC6925S;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: yU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8508yU implements InterfaceC6697hU {

    /* renamed from: a */
    public final long f61168a;

    /* renamed from: b */
    public final Object f61169b;

    /* renamed from: c */
    public final Object f61170c;

    /* renamed from: d */
    public final Object f61171d;

    /* renamed from: e */
    public Object f61172e;

    public C8508yU(C0941O5 c0941o5, C11254hL1 c11254hL1) {
        AbstractC10379bz0.m10865q(c0941o5, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f61169b = c0941o5;
        this.f61170c = c11254hL1;
        this.f61168a = millis;
        this.f61171d = new Object();
        this.f61172e = new LinkedHashMap();
    }

    /* renamed from: a */
    public void m36096a(RZ1 rz1) {
        Runnable runnable;
        AbstractC10379bz0.m10865q(rz1, "token");
        synchronized (this.f61171d) {
            runnable = (Runnable) ((LinkedHashMap) this.f61172e).remove(rz1);
        }
        if (runnable != null) {
            ((Handler) ((C0941O5) this.f61169b).f10640b).removeCallbacks(runnable);
        }
    }

    /* renamed from: b */
    public synchronized C8440xU m36097b() {
        try {
            if (((C8440xU) this.f61172e) == null) {
                this.f61172e = C8440xU.m35753C((File) this.f61170c, this.f61168a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C8440xU) this.f61172e;
    }

    /* renamed from: c */
    public void m36098c(RZ1 rz1) {
        QI1 qi1 = new QI1(20, this, rz1);
        synchronized (this.f61171d) {
        }
        C0941O5 c0941o5 = (C0941O5) this.f61169b;
        ((Handler) c0941o5.f10640b).postDelayed(qi1, this.f61168a);
    }

    @Override // p000.InterfaceC6697hU
    /* renamed from: d */
    public File mo10889d(KF0 kf0) {
        String m30041d = ((C11254hL1) this.f61169b).m30041d(kf0);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + m30041d + " for for Key: " + kf0);
        }
        try {
            C13893xZ1 m35766p = m36097b().m35766p(m30041d);
            if (m35766p != null) {
                return ((File[]) m35766p.f60442b)[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            AbstractC6925S.m30742A("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // p000.InterfaceC6697hU
    /* renamed from: j */
    public void mo10890j(KF0 kf0, C0495HS c0495hs) {
        C7812oU c7812oU;
        boolean z;
        String m30041d = ((C11254hL1) this.f61169b).m30041d(kf0);
        C9076Hw0 c9076Hw0 = (C9076Hw0) this.f61171d;
        synchronized (c9076Hw0) {
            c7812oU = (C7812oU) ((HashMap) c9076Hw0.f6090b).get(m30041d);
            if (c7812oU == null) {
                Q71 q71 = (Q71) c9076Hw0.f6091c;
                synchronized (((ArrayDeque) q71.f12243a)) {
                    c7812oU = (C7812oU) ((ArrayDeque) q71.f12243a).poll();
                }
                if (c7812oU == null) {
                    c7812oU = new C7812oU();
                }
                ((HashMap) c9076Hw0.f6090b).put(m30041d, c7812oU);
            }
            c7812oU.f54024b++;
        }
        c7812oU.f54023a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + m30041d + " for for Key: " + kf0);
            }
            try {
                C8440xU m36097b = m36097b();
                if (m36097b.m35766p(m30041d) == null) {
                    C12273ne0 m35765h = m36097b.m35765h(m30041d);
                    if (m35765h == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(m30041d));
                    }
                    try {
                        if (((J00) c0495hs.f5793a).mo3362m(c0495hs.f5794b, m35765h.m32783g(), (C8721Bg1) c0495hs.f5795c)) {
                            C8440xU.m35755c((C8440xU) m35765h.f53353d, m35765h, true);
                            m35765h.f53350a = true;
                        }
                        if (!z) {
                            try {
                                m35765h.m32780b();
                            } catch (IOException unused) {
                            }
                        }
                    } finally {
                        if (!m35765h.f53350a) {
                            try {
                                m35765h.m32780b();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    AbstractC6925S.m30742A("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
        } finally {
            ((C9076Hw0) this.f61171d).m3344K(m30041d);
        }
    }

    public C8508yU(File file) {
        this.f61171d = new C9076Hw0(12);
        this.f61170c = file;
        this.f61168a = 262144000L;
        this.f61169b = new C11254hL1(0);
    }
}
