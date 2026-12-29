package io.sentry.transport;

import io.sentry.AbstractC7120b2;
import io.sentry.C6871W1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7128c2;
import io.sentry.ThreadFactoryC6834N;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.transport.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C7375n extends ThreadPoolExecutor implements AutoCloseable {

    /* renamed from: a */
    public final int f49376a;

    /* renamed from: b */
    public AbstractC7120b2 f49377b;

    /* renamed from: c */
    public final ILogger f49378c;

    /* renamed from: d */
    public final InterfaceC7128c2 f49379d;

    /* renamed from: e */
    public final C6871W1 f49380e;

    public C7375n(int i, ThreadFactoryC6834N threadFactoryC6834N, RejectedExecutionHandlerC7362a rejectedExecutionHandlerC7362a, ILogger iLogger, InterfaceC7128c2 interfaceC7128c2) {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactoryC6834N, rejectedExecutionHandlerC7362a);
        this.f49377b = null;
        this.f49380e = new C6871W1(10);
        this.f49376a = i;
        this.f49378c = iLogger;
        this.f49379d = interfaceC7128c2;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        C6871W1 c6871w1 = this.f49380e;
        try {
            super.afterExecute(runnable, th);
        } finally {
            C7378q c7378q = (C7378q) c6871w1.f47566b;
            int i = C7378q.f49387a;
            c7378q.releaseShared(1);
        }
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

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        C6871W1 c6871w1 = this.f49380e;
        C7378q c7378q = (C7378q) c6871w1.f47566b;
        C7378q c7378q2 = (C7378q) c6871w1.f47566b;
        int m31257a = C7378q.m31257a(c7378q);
        int i = this.f49376a;
        ILogger iLogger = this.f49378c;
        InterfaceC7128c2 interfaceC7128c2 = this.f49379d;
        if (m31257a >= i) {
            this.f49377b = interfaceC7128c2.now();
            iLogger.mo30505i(EnumC7361t2.WARNING, "Submit cancelled", new Object[0]);
            return new FutureC7374m();
        }
        C7378q.m31258b(c7378q2);
        try {
            return super.submit(runnable);
        } catch (RejectedExecutionException e) {
            c7378q2.releaseShared(1);
            this.f49377b = interfaceC7128c2.now();
            iLogger.mo30504f(EnumC7361t2.WARNING, "Submit rejected by thread pool executor", e);
            return new FutureC7374m();
        }
    }
}
