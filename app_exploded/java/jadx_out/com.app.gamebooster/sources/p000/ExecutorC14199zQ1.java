package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: zQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ExecutorC14199zQ1 implements Executor {

    /* renamed from: f */
    public static final C14190zM0 f61825f = new C14190zM0(ExecutorC14199zQ1.class);

    /* renamed from: a */
    public final Executor f61826a;

    /* renamed from: b */
    public final ArrayDeque f61827b = new ArrayDeque();

    /* renamed from: c */
    public int f61828c = 1;

    /* renamed from: d */
    public long f61829d = 0;

    /* renamed from: e */
    public final RunnableC12529p80 f61830e = new RunnableC12529p80(this);

    public ExecutorC14199zQ1(Executor executor) {
        executor.getClass();
        this.f61826a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f61827b) {
            int i = this.f61828c;
            if (i != 4 && i != 3) {
                long j = this.f61829d;
                RunnableC1332U3 runnableC1332U3 = new RunnableC1332U3(runnable, 2);
                this.f61827b.add(runnableC1332U3);
                this.f61828c = 2;
                try {
                    this.f61826a.execute(this.f61830e);
                    if (this.f61828c != 2) {
                        return;
                    }
                    synchronized (this.f61827b) {
                        try {
                            if (this.f61829d == j && this.f61828c == 2) {
                                this.f61828c = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    synchronized (this.f61827b) {
                        try {
                            int i2 = this.f61828c;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.f61827b.removeLastOccurrence(runnableC1332U3)) {
                                z = false;
                            }
                            if (!(th instanceof RejectedExecutionException) || z) {
                                throw th;
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            this.f61827b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f61826a + "}";
    }
}
