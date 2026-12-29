package p000;

import com.ironsource.C5126m4;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* renamed from: Gy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractRunnableC9026Gy0 extends AtomicReference implements Runnable {

    /* renamed from: a */
    public static final RunnableC1172RZ f5384a;

    /* renamed from: b */
    public static final RunnableC1172RZ f5385b;

    static {
        int i = 1;
        f5384a = new RunnableC1172RZ(i);
        f5385b = new RunnableC1172RZ(i);
    }

    /* renamed from: a */
    public abstract void mo2834a(Throwable th);

    /* renamed from: b */
    public abstract void mo2835b(Object obj);

    /* renamed from: c */
    public final void m2836c() {
        RunnableC1172RZ runnableC1172RZ = f5385b;
        RunnableC1172RZ runnableC1172RZ2 = f5384a;
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            RunnableC8972Fy0 runnableC8972Fy0 = new RunnableC8972Fy0(this);
            RunnableC8972Fy0.m2468a(runnableC8972Fy0, Thread.currentThread());
            if (compareAndSet(runnable, runnableC8972Fy0)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(runnableC1172RZ2)) == runnableC1172RZ) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public abstract boolean mo2837d();

    /* renamed from: e */
    public abstract Object mo2838e();

    /* renamed from: f */
    public abstract String mo2839f();

    /* renamed from: g */
    public final void m2840g(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC8972Fy0 runnableC8972Fy0 = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof RunnableC8972Fy0;
            RunnableC1172RZ runnableC1172RZ = f5385b;
            if (!z2 && runnable != runnableC1172RZ) {
                break;
            }
            if (z2) {
                runnableC8972Fy0 = (RunnableC8972Fy0) runnable;
            }
            i++;
            if (i <= 1000) {
                Thread.yield();
            } else if (runnable == runnableC1172RZ || compareAndSet(runnable, runnableC1172RZ)) {
                z = Thread.interrupted() || z;
                LockSupport.park(runnableC8972Fy0);
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        Object obj = null;
        if (compareAndSet(null, currentThread)) {
            boolean mo2837d = mo2837d();
            RunnableC1172RZ runnableC1172RZ = f5384a;
            if (!mo2837d) {
                try {
                    obj = mo2838e();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, runnableC1172RZ)) {
                            m2840g(currentThread);
                        }
                        if (mo2837d) {
                            return;
                        }
                        mo2834a(th);
                        return;
                    } finally {
                        if (!compareAndSet(currentThread, runnableC1172RZ)) {
                            m2840g(currentThread);
                        }
                        if (!mo2837d) {
                            mo2835b(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f5384a) {
            str = "running=[DONE]";
        } else if (runnable instanceof RunnableC8972Fy0) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + C5126m4.j.f36039e;
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, ", ");
        m4816w.append(mo2839f());
        return m4816w.toString();
    }
}
