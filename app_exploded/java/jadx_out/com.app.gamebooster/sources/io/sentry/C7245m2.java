package io.sentry;

import io.sentry.util.C7385a;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: io.sentry.m2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7245m2 implements InterfaceC7233l0 {

    /* renamed from: a */
    public final ScheduledThreadPoolExecutor f48876a;

    /* renamed from: b */
    public final C7385a f48877b;

    /* renamed from: c */
    public final C6864U2 f48878c;

    public C7245m2(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, C6864U2 c6864u2) {
        this.f48877b = new C7385a();
        this.f48876a = scheduledThreadPoolExecutor;
        this.f48878c = c6864u2;
    }

    @Override // io.sentry.InterfaceC7233l0
    /* renamed from: a */
    public final Future mo31123a(long j, Runnable runnable) {
        return this.f48876a.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // io.sentry.InterfaceC7233l0
    /* renamed from: b */
    public final void mo31124b(long j) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f48876a;
        C7385a c7385a = this.f48877b;
        c7385a.m31259c();
        try {
            if (!scheduledThreadPoolExecutor.isShutdown()) {
                scheduledThreadPoolExecutor.shutdown();
                try {
                    if (!scheduledThreadPoolExecutor.awaitTermination(j, TimeUnit.MILLISECONDS)) {
                        scheduledThreadPoolExecutor.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    scheduledThreadPoolExecutor.shutdownNow();
                    Thread.currentThread().interrupt();
                }
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7233l0
    public final boolean isClosed() {
        C7385a c7385a = this.f48877b;
        c7385a.m31259c();
        try {
            boolean isShutdown = this.f48876a.isShutdown();
            c7385a.close();
            return isShutdown;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7233l0
    public final Future submit(Runnable runnable) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f48876a;
        if (scheduledThreadPoolExecutor.getQueue().size() >= 271) {
            scheduledThreadPoolExecutor.purge();
        }
        if (scheduledThreadPoolExecutor.getQueue().size() < 271) {
            return scheduledThreadPoolExecutor.submit(runnable);
        }
        C6864U2 c6864u2 = this.f48878c;
        if (c6864u2 != null) {
            c6864u2.getLogger().mo30505i(EnumC7361t2.WARNING, "Task " + runnable + " rejected from " + scheduledThreadPoolExecutor, new Object[0]);
        }
        return new FutureC7181h();
    }

    public C7245m2(C6864U2 c6864u2) {
        this(new ScheduledThreadPoolExecutor(1, new ThreadFactoryC6834N(1)), c6864u2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7245m2(C6864U2 c6864u2, int i) {
        this(c6864u2);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f48876a.setRemoveOnCancelPolicy(true);
        this.f48876a.setKeepAliveTime(30L, timeUnit);
        this.f48876a.allowCoreThreadTimeOut(true);
        this.f48876a.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
    }

    public C7245m2() {
        this(new ScheduledThreadPoolExecutor(1, new ThreadFactoryC6834N(1)), (C6864U2) null);
    }
}
