package com.ironsource.environment.thread;

import com.ironsource.C3391Fe;
import com.ironsource.environment.thread.ScheduledExecutorServiceC4984b;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C10319bf0;
import p000.InterfaceC13254te0;
import p000.Ti2;

/* renamed from: com.ironsource.environment.thread.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ScheduledExecutorServiceC4984b implements ScheduledExecutorService, AutoCloseable {

    /* renamed from: c */
    public static final a f35025c = new a(null);

    /* renamed from: a */
    private final AtomicReference<Thread> f35026a;

    /* renamed from: b */
    private final ScheduledExecutorService f35027b;

    /* renamed from: com.ironsource.environment.thread.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ScheduledExecutorServiceC4984b m21702a(final String str) {
            AbstractC10379bz0.m10865q(str, "threadName");
            final AtomicReference atomicReference = new AtomicReference();
            return new ScheduledExecutorServiceC4984b(atomicReference, new C3391Fe(1, new ThreadFactory() { // from class: ex2
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    Thread m21700a;
                    m21700a = ScheduledExecutorServiceC4984b.a.m21700a(str, atomicReference, runnable);
                    return m21700a;
                }
            }), null);
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final Thread m21700a(String str, AtomicReference atomicReference, Runnable runnable) {
            Thread thread = new Thread(runnable, str);
            atomicReference.set(thread);
            return thread;
        }
    }

    /* renamed from: com.ironsource.environment.thread.b$b */
    public /* synthetic */ class b extends C10319bf0 implements InterfaceC13254te0 {
        public b(Object obj) {
            super(0, 0, Runnable.class, obj, "run", "run()V");
        }

        /* renamed from: a */
        public final void m21703a() {
            ((Runnable) this.receiver).run();
        }

        @Override // p000.InterfaceC13254te0
        public /* bridge */ /* synthetic */ Object invoke() {
            m21703a();
            return Ti2.f14964a;
        }
    }

    public /* synthetic */ ScheduledExecutorServiceC4984b(AtomicReference atomicReference, ScheduledExecutorService scheduledExecutorService, DefaultConstructorMarker defaultConstructorMarker) {
        this(atomicReference, scheduledExecutorService);
    }

    /* renamed from: a */
    public final boolean m21699a() {
        return this.f35026a.get() == Thread.currentThread();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.f35027b.awaitTermination(j, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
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
    public void execute(Runnable runnable) {
        this.f35027b.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f35027b.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f35027b.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f35027b.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f35027b.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f35027b.schedule(runnable, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f35027b.scheduleAtFixedRate(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f35027b.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f35027b.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f35027b.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f35027b.submit(runnable);
    }

    private ScheduledExecutorServiceC4984b(AtomicReference<Thread> atomicReference, ScheduledExecutorService scheduledExecutorService) {
        this.f35026a = atomicReference;
        this.f35027b = scheduledExecutorService;
    }

    /* renamed from: a */
    public final void m21698a(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        AbstractRunnableC4983a abstractRunnableC4983a = runnable instanceof AbstractRunnableC4983a ? (AbstractRunnableC4983a) runnable : null;
        if (abstractRunnableC4983a == null) {
            abstractRunnableC4983a = AbstractRunnableC4983a.f35023a.m21696a(new b(runnable));
        }
        if (m21699a()) {
            abstractRunnableC4983a.run();
        } else {
            execute(abstractRunnableC4983a);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return this.f35027b.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        return (T) this.f35027b.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
        return this.f35027b.schedule(callable, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f35027b.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f35027b.submit(callable);
    }
}
