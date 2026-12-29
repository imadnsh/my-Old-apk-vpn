package p000;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Executor;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: GP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0418GP extends AbstractExecutorService implements EQ1, AutoCloseable {

    /* renamed from: h */
    public static final /* synthetic */ int f4953h = 0;

    /* renamed from: a */
    public final String f4954a;

    /* renamed from: b */
    public final Executor f4955b;

    /* renamed from: c */
    public volatile int f4956c;

    /* renamed from: d */
    public final LinkedBlockingQueue f4957d;

    /* renamed from: e */
    public final RunnableC1464W3 f4958e;

    /* renamed from: f */
    public final AtomicInteger f4959f;

    /* renamed from: g */
    public final AtomicInteger f4960g;

    public C0418GP(Executor executor) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f4954a = "SerialExecutor";
        this.f4955b = executor;
        this.f4956c = 1;
        this.f4957d = linkedBlockingQueue;
        this.f4958e = new RunnableC1464W3(this, 9);
        this.f4959f = new AtomicInteger(0);
        this.f4960g = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public final void m2595c(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable parameter is null");
        }
        LinkedBlockingQueue linkedBlockingQueue = this.f4957d;
        boolean offer = linkedBlockingQueue.offer(runnable);
        String str = this.f4954a;
        if (!offer) {
            StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " queue is full, size=");
            m4816w.append(linkedBlockingQueue.size());
            throw new RejectedExecutionException(m4816w.toString());
        }
        int size = linkedBlockingQueue.size();
        AtomicInteger atomicInteger = this.f4960g;
        int i = atomicInteger.get();
        if (size > i && atomicInteger.compareAndSet(i, size)) {
            AbstractC13498v50.m35067m(C0418GP.class, "%s: max pending work in queue = %d", str, Integer.valueOf(size));
        }
        m2596e();
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        if (this == ForkJoinPool.commonPool()) {
            return;
        }
        shutdown();
        throw null;
    }

    /* renamed from: e */
    public final void m2596e() {
        int i = this.f4959f.get();
        while (i < this.f4956c) {
            int i2 = i + 1;
            if (this.f4959f.compareAndSet(i, i2)) {
                AbstractC13498v50.m35068n(C0418GP.class, "%s: starting worker %d of %d", this.f4954a, Integer.valueOf(i2), Integer.valueOf(this.f4956c));
                this.f4955b.execute(this.f4958e);
                return;
            } else {
                AbstractC13498v50.m35066l(C0418GP.class, "%s: race in startWorkerIfNeeded; retrying", this.f4954a);
                i = this.f4959f.get();
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final synchronized void execute(Runnable runnable) {
        m2595c(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
