package io.sentry.android.core;

import io.sentry.C6832M1;
import io.sentry.C7313q1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.Closeable;
import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class EnvelopeFileObserverIntegration implements InterfaceC7419x0, Closeable {

    /* renamed from: a */
    public FileObserverC6943b0 f47685a;

    /* renamed from: b */
    public ILogger f47686b;

    /* renamed from: c */
    public boolean f47687c = false;

    /* renamed from: d */
    public final C7385a f47688d = new C7385a();

    public static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        public /* synthetic */ OutboxEnvelopeFileObserverIntegration(int i) {
            this();
        }
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47686b = sentryAndroidOptions.getLogger();
        String outboxPath = sentryAndroidOptions.getOutboxPath();
        if (outboxPath == null) {
            this.f47686b.mo30505i(EnumC7361t2.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f47686b.mo30505i(EnumC7361t2.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", outboxPath);
        try {
            sentryAndroidOptions.getExecutorService().submit(new RunnableC7029w0(this, sentryAndroidOptions, outboxPath, 3));
        } catch (Throwable th) {
            this.f47686b.mo30504f(EnumC7361t2.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
        }
    }

    /* renamed from: c */
    public final void m30706c(SentryAndroidOptions sentryAndroidOptions, String str) {
        if (!AbstractC7386b.m31264e(new File(str))) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to create outbox dir %s", str);
        }
        FileObserverC6943b0 fileObserverC6943b0 = new FileObserverC6943b0(str, new C7313q1(C6832M1.f47488a, sentryAndroidOptions.getEnvelopeReader(), sentryAndroidOptions.getSerializer(), sentryAndroidOptions.getLogger(), sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getMaxQueueSize()), sentryAndroidOptions.getLogger(), sentryAndroidOptions.getFlushTimeoutMillis());
        this.f47685a = fileObserverC6943b0;
        try {
            fileObserverC6943b0.startWatching();
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
            AbstractC7386b.m31260a("EnvelopeFileObserver");
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C7385a c7385a = this.f47688d;
        c7385a.m31259c();
        try {
            this.f47687c = true;
            c7385a.close();
            FileObserverC6943b0 fileObserverC6943b0 = this.f47685a;
            if (fileObserverC6943b0 != null) {
                fileObserverC6943b0.stopWatching();
                ILogger iLogger = this.f47686b;
                if (iLogger != null) {
                    iLogger.mo30505i(EnumC7361t2.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
                }
            }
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
