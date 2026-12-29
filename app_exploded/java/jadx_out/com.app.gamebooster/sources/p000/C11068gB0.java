package p000;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: gB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11068gB0 {

    /* renamed from: a */
    public final Executor f45416a;

    /* renamed from: b */
    public final InterfaceC10905fB0 f45417b;

    /* renamed from: c */
    public final RunnableC10742eB0 f45418c = new RunnableC10742eB0(this, 0);

    /* renamed from: d */
    public final RunnableC10742eB0 f45419d = new RunnableC10742eB0(this, 1);

    /* renamed from: e */
    public F00 f45420e = null;

    /* renamed from: f */
    public int f45421f = 0;

    /* renamed from: g */
    public int f45422g = 1;

    /* renamed from: h */
    public long f45423h = 0;

    /* renamed from: i */
    public long f45424i = 0;

    public C11068gB0(Executor executor, InterfaceC10905fB0 interfaceC10905fB0) {
        this.f45416a = executor;
        this.f45417b = interfaceC10905fB0;
    }

    /* renamed from: d */
    public static boolean m29742d(F00 f00, int i) {
        return AbstractC7491jm.m31763a(i) || AbstractC7491jm.m31765l(i, 4) || F00.m2048G(f00);
    }

    /* renamed from: a */
    public final void m29743a(long j) {
        RunnableC10742eB0 runnableC10742eB0 = this.f45419d;
        if (j <= 0) {
            runnableC10742eB0.run();
            return;
        }
        if (AbstractC10216az0.f21603j == null) {
            AbstractC10216az0.f21603j = Executors.newSingleThreadScheduledExecutor();
        }
        AbstractC10216az0.f21603j.schedule(runnableC10742eB0, j, TimeUnit.MILLISECONDS);
    }

    /* renamed from: b */
    public final void m29744b() {
        boolean z;
        long j;
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                z = true;
                if (this.f45422g == 4) {
                    j = Math.max(this.f45424i + 100, uptimeMillis);
                    this.f45423h = uptimeMillis;
                    this.f45422g = 2;
                } else {
                    this.f45422g = 1;
                    j = 0;
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m29743a(j - uptimeMillis);
        }
    }

    /* renamed from: c */
    public final void m29745c() {
        boolean z;
        long j;
        long uptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (m29742d(this.f45420e, this.f45421f)) {
                    int m4582A = AbstractC0804Lz.m4582A(this.f45422g);
                    if (m4582A != 0) {
                        if (m4582A == 2) {
                            this.f45422g = 4;
                        }
                        j = 0;
                        z = false;
                    } else {
                        long max = Math.max(this.f45424i + 100, uptimeMillis);
                        this.f45423h = uptimeMillis;
                        this.f45422g = 2;
                        z = true;
                        j = max;
                    }
                    if (z) {
                        m29743a(j - uptimeMillis);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public final boolean m29746e(F00 f00, int i) {
        F00 f002;
        if (!m29742d(f00, i)) {
            return false;
        }
        synchronized (this) {
            f002 = this.f45420e;
            this.f45420e = F00.m2049c(f00);
            this.f45421f = i;
        }
        F00.m2050e(f002);
        return true;
    }
}
