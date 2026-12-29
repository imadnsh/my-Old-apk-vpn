package io.sentry.backpressure;

import io.sentry.C6832M1;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7233l0;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.C7385a;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: io.sentry.backpressure.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC7122a implements InterfaceC7123b, Runnable {

    /* renamed from: a */
    public final SentryAndroidOptions f48579a;

    /* renamed from: b */
    public final C6832M1 f48580b;

    /* renamed from: c */
    public int f48581c;

    /* renamed from: d */
    public volatile Future f48582d;

    /* renamed from: e */
    public final C7385a f48583e;

    public RunnableC7122a(SentryAndroidOptions sentryAndroidOptions) {
        C6832M1 c6832m1 = C6832M1.f47488a;
        this.f48581c = 0;
        this.f48582d = null;
        this.f48583e = new C7385a();
        this.f48579a = sentryAndroidOptions;
        this.f48580b = c6832m1;
    }

    @Override // io.sentry.backpressure.InterfaceC7123b
    /* renamed from: a */
    public final int mo30956a() {
        return this.f48581c;
    }

    /* renamed from: b */
    public final void m30957b(int i) {
        InterfaceC7233l0 executorService = this.f48579a.getExecutorService();
        if (executorService.isClosed()) {
            return;
        }
        C7385a c7385a = this.f48583e;
        c7385a.m31259c();
        try {
            try {
                this.f48582d = executorService.mo31123a(i, this);
            } catch (RejectedExecutionException e) {
                this.f48579a.getLogger().mo30504f(EnumC7361t2.WARNING, "Backpressure monitor reschedule task rejected", e);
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

    @Override // io.sentry.backpressure.InterfaceC7123b
    public final void close() {
        Future future = this.f48582d;
        if (future != null) {
            C7385a c7385a = this.f48583e;
            c7385a.m31259c();
            try {
                future.cancel(true);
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
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean mo30554d = this.f48580b.mo30554d();
        SentryAndroidOptions sentryAndroidOptions = this.f48579a;
        if (mo30554d) {
            if (this.f48581c > 0) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f48581c = 0;
        } else {
            int i = this.f48581c;
            if (i < 10) {
                this.f48581c = i + 1;
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f48581c));
            }
        }
        m30957b(10000);
    }

    @Override // io.sentry.backpressure.InterfaceC7123b
    public final void start() {
        m30957b(500);
    }
}
