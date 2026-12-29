package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: xi2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScheduledExecutorServiceC13920xi2 extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* renamed from: b */
    public static ScheduledExecutorServiceC13920xi2 f60548b;

    /* renamed from: a */
    public final Handler f60549a;

    public ScheduledExecutorServiceC13920xi2(Handler handler) {
        this.f60549a = handler;
    }

    /* renamed from: e */
    public static ScheduledExecutorServiceC13920xi2 m35831e() {
        if (f60548b == null) {
            f60548b = new ScheduledExecutorServiceC13920xi2(new Handler(Looper.getMainLooper()));
        }
        return f60548b;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: c */
    public final void m35832c(Runnable runnable) {
        this.f60549a.post(runnable);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        if (this == ForkJoinPool.commonPool()) {
            return;
        }
        shutdown();
        throw null;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (Thread.currentThread() == this.f60549a.getLooper().getThread()) {
            runnable.run();
        } else {
            m35832c(runnable);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new RunnableFutureC11093gM1(runnable, obj);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        RunnableFutureC11093gM1 runnableFutureC11093gM1 = new RunnableFutureC11093gM1(runnable, null);
        this.f60549a.postDelayed(runnableFutureC11093gM1, timeUnit.toMillis(j));
        return runnableFutureC11093gM1;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        runnable.getClass();
        RunnableFutureC11093gM1 runnableFutureC11093gM1 = new RunnableFutureC11093gM1(runnable, null);
        execute(runnableFutureC11093gM1);
        return runnableFutureC11093gM1;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new RunnableFutureC11093gM1(callable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        RunnableFutureC11093gM1 runnableFutureC11093gM1 = new RunnableFutureC11093gM1(callable);
        this.f60549a.postDelayed(runnableFutureC11093gM1, timeUnit.toMillis(j));
        return runnableFutureC11093gM1;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        runnable.getClass();
        RunnableFutureC11093gM1 runnableFutureC11093gM1 = new RunnableFutureC11093gM1(runnable, obj);
        execute(runnableFutureC11093gM1);
        return runnableFutureC11093gM1;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        callable.getClass();
        RunnableFutureC11093gM1 runnableFutureC11093gM1 = new RunnableFutureC11093gM1(callable);
        execute(runnableFutureC11093gM1);
        return runnableFutureC11093gM1;
    }
}
