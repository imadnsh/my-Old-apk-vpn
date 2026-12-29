package io.sentry.android.replay.util;

import io.sentry.C6864U2;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.android.core.SentryAndroidOptions;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.E12;

/* renamed from: io.sentry.android.replay.util.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScheduledExecutorServiceC7097e implements ScheduledExecutorService, AutoCloseable {

    /* renamed from: a */
    public final ScheduledExecutorService f48523a;

    /* renamed from: b */
    public final C6864U2 f48524b;

    public ScheduledExecutorServiceC7097e(ScheduledExecutorService scheduledExecutorService, SentryAndroidOptions sentryAndroidOptions) {
        AbstractC10379bz0.m10865q(sentryAndroidOptions, "options");
        this.f48523a = scheduledExecutorService;
        this.f48524b = sentryAndroidOptions;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f48523a.awaitTermination(j, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean isTerminated;
        if (this == ForkJoinPool.commonPool() || (isTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f48523a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection) {
        return this.f48523a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection) {
        return this.f48523a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f48523a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f48523a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f48523a.schedule(runnable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f48523a.scheduleAtFixedRate(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f48523a.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        synchronized (this) {
            if (!this.f48523a.isShutdown()) {
                this.f48523a.shutdown();
            }
            try {
                if (!this.f48523a.awaitTermination(this.f48524b.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                    shutdownNow();
                }
            } catch (InterruptedException unused) {
                shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.f48523a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        return this.f48523a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.f48523a.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.f48523a.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        return this.f48523a.schedule(callable, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        return this.f48523a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        String str;
        AbstractC10379bz0.m10865q(runnable, "task");
        String name = Thread.currentThread().getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        if (E12.m1735v0(name, "SentryReplayIntegration", false)) {
            runnable.run();
            return FutureC7093a.f48511a;
        }
        try {
            return this.f48523a.submit(new RunnableC6909J0(10, runnable, this));
        } catch (Throwable th) {
            ILogger logger = this.f48524b.getLogger();
            EnumC7361t2 enumC7361t2 = EnumC7361t2.ERROR;
            StringBuilder sb = new StringBuilder("Failed to submit task ");
            if (runnable instanceof RunnableC7098f) {
                str = ((RunnableC7098f) runnable).f48525a;
            } else {
                str = "";
            }
            logger.mo30504f(enumC7361t2, AbstractC0804Lz.m4595l(str, " to executor", sb), th);
            return null;
        }
    }
}
