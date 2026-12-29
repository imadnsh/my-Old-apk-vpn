package p000;

import androidx.media3.common.C1848C;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* renamed from: gO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC6625gO extends AbstractC13652w20 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: i */
    public static final RunnableC6625gO f45570i;

    /* renamed from: j */
    public static final long f45571j;

    static {
        Long l;
        RunnableC6625gO runnableC6625gO = new RunnableC6625gO();
        f45570i = runnableC6625gO;
        runnableC6625gO.m35637n0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f45571j = timeUnit.toNanos(l.longValue());
    }

    @Override // p000.AbstractC13652w20, p000.InterfaceC0160CQ
    /* renamed from: M */
    public final InterfaceC1167RU mo1180M(long j, Runnable runnable, InterfaceC0481HG interfaceC0481HG) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : C1848C.MICROS_PER_SECOND * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return C13022s91.f56737a;
        }
        long nanoTime = System.nanoTime();
        C13163t20 c13163t20 = new C13163t20(j2 + nanoTime, runnable);
        m35304v0(nanoTime, c13163t20);
        return c13163t20;
    }

    @Override // p000.AbstractC13815x20
    /* renamed from: m0 */
    public final Thread mo9062m0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(f45570i.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // p000.AbstractC13815x20
    /* renamed from: q0 */
    public final void mo29764q0(long j, AbstractRunnableC13326u20 abstractRunnableC13326u20) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p000.AbstractC13652w20
    /* renamed from: r0 */
    public final void mo29765r0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.mo29765r0(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean m35303u0;
        X92.f17489a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    if (m35303u0) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long mo35300o0 = mo35300o0();
                    if (mo35300o0 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f45571j + nanoTime;
                        }
                        long j2 = j - nanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            m29766w0();
                            if (m35303u0()) {
                                return;
                            }
                            mo9062m0();
                            return;
                        }
                        if (mo35300o0 > j2) {
                            mo35300o0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (mo35300o0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            m29766w0();
                            if (m35303u0()) {
                                return;
                            }
                            mo9062m0();
                            return;
                        }
                        LockSupport.parkNanos(this, mo35300o0);
                    }
                }
            }
        } finally {
            _thread = null;
            m29766w0();
            if (!m35303u0()) {
                mo9062m0();
            }
        }
    }

    @Override // p000.AbstractC13652w20, p000.AbstractC13815x20
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p000.AbstractC0685KG
    public final String toString() {
        return "DefaultExecutor";
    }

    /* renamed from: w0 */
    public final synchronized void m29766w0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            AbstractC13652w20.f59476f.set(this, null);
            AbstractC13652w20.f59477g.set(this, null);
            notifyAll();
        }
    }
}
