package io.sentry.android.core;

import io.sentry.C6832M1;
import io.sentry.C6840O1;
import io.sentry.C6844P1;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC6857T;
import io.sentry.InterfaceC6861U;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import io.sentry.util.C7390f;
import java.io.Closeable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class SendCachedEnvelopeIntegration implements InterfaceC7419x0, InterfaceC6857T, Closeable {

    /* renamed from: a */
    public final C6844P1 f47798a;

    /* renamed from: b */
    public final C7390f f47799b;

    /* renamed from: d */
    public InterfaceC6861U f47801d;

    /* renamed from: e */
    public C6832M1 f47802e;

    /* renamed from: f */
    public SentryAndroidOptions f47803f;

    /* renamed from: g */
    public C6840O1 f47804g;

    /* renamed from: c */
    public final AtomicBoolean f47800c = new AtomicBoolean(false);

    /* renamed from: h */
    public final AtomicBoolean f47805h = new AtomicBoolean(false);

    /* renamed from: i */
    public final AtomicBoolean f47806i = new AtomicBoolean(false);

    /* renamed from: j */
    public final C7385a f47807j = new C7385a();

    public SendCachedEnvelopeIntegration(C6844P1 c6844p1, C7390f c7390f) {
        this.f47798a = c6844p1;
        this.f47799b = c7390f;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        C6832M1 c6832m1 = C6832M1.f47488a;
        this.f47802e = c6832m1;
        this.f47803f = sentryAndroidOptions;
        String cacheDirPath = sentryAndroidOptions.getCacheDirPath();
        ILogger logger = sentryAndroidOptions.getLogger();
        this.f47798a.getClass();
        if (!C6844P1.m30591b(cacheDirPath, logger)) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            AbstractC7386b.m31260a("SendCachedEnvelope");
            m30771c(c6832m1, this.f47803f);
        }
    }

    /* renamed from: c */
    public final void m30771c(C6832M1 c6832m1, SentryAndroidOptions sentryAndroidOptions) {
        try {
            C7385a c7385a = this.f47807j;
            c7385a.m31259c();
            try {
                Future submit = sentryAndroidOptions.getExecutorService().submit(new RunnableC7029w0(this, sentryAndroidOptions, c6832m1, 0));
                if (((Boolean) this.f47799b.m31291a()).booleanValue() && this.f47800c.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        submit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
                c7385a.close();
            } finally {
            }
        } catch (RejectedExecutionException e) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to call the executor. Cached events will not be sent", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f47806i.set(true);
        InterfaceC6861U interfaceC6861U = this.f47801d;
        if (interfaceC6861U != null) {
            interfaceC6861U.mo30617d0(this);
        }
    }

    @Override // io.sentry.InterfaceC6857T
    /* renamed from: e */
    public final void mo30609e(EnumC6853S enumC6853S) {
        SentryAndroidOptions sentryAndroidOptions;
        C6832M1 c6832m1 = this.f47802e;
        if (c6832m1 == null || (sentryAndroidOptions = this.f47803f) == null || enumC6853S == EnumC6853S.DISCONNECTED) {
            return;
        }
        m30771c(c6832m1, sentryAndroidOptions);
    }
}
