package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.hints.EnumC7190e;
import io.sentry.protocol.C7296o;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.Closeable;
import java.lang.Thread;
import java.util.HashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UncaughtExceptionHandlerIntegration implements InterfaceC7419x0, Thread.UncaughtExceptionHandler, Closeable {

    /* renamed from: e */
    public static final C7385a f47558e = new C7385a();

    /* renamed from: a */
    public Thread.UncaughtExceptionHandler f47559a;

    /* renamed from: b */
    public C6832M1 f47560b;

    /* renamed from: c */
    public SentryAndroidOptions f47561c;

    /* renamed from: d */
    public boolean f47562d = false;

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        C6832M1 c6832m1 = C6832M1.f47488a;
        if (this.f47562d) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.f47562d = true;
        this.f47560b = c6832m1;
        this.f47561c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        logger.mo30505i(enumC7361t2, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f47561c.isEnableUncaughtExceptionHandler()));
        if (this.f47561c.isEnableUncaughtExceptionHandler()) {
            C7385a c7385a = f47558e;
            c7385a.m31259c();
            try {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler != null) {
                    this.f47561c.getLogger().mo30505i(enumC7361t2, "default UncaughtExceptionHandler class='" + defaultUncaughtExceptionHandler.getClass().getName() + "'", new Object[0]);
                    if (defaultUncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
                        UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) defaultUncaughtExceptionHandler;
                        C6832M1 c6832m12 = uncaughtExceptionHandlerIntegration.f47560b;
                        if (c6832m12 != null) {
                            InterfaceC7199i0 interfaceC7199i0 = AbstractC6855S1.f47532a;
                            c6832m12.getClass();
                            this.f47559a = uncaughtExceptionHandlerIntegration.f47559a;
                        } else {
                            this.f47559a = defaultUncaughtExceptionHandler;
                        }
                    } else {
                        this.f47559a = defaultUncaughtExceptionHandler;
                    }
                }
                Thread.setDefaultUncaughtExceptionHandler(this);
                c7385a.close();
                this.f47561c.getLogger().mo30505i(enumC7361t2, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
                AbstractC7386b.m31260a("UncaughtExceptionHandler");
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

    /* renamed from: c */
    public final void m30621c(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, HashSet hashSet) {
        if (uncaughtExceptionHandler == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f47561c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Found no UncaughtExceptionHandler to remove.", new Object[0]);
                return;
            }
            return;
        }
        if (!hashSet.add(uncaughtExceptionHandler)) {
            SentryAndroidOptions sentryAndroidOptions2 = this.f47561c;
            if (sentryAndroidOptions2 != null) {
                sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.WARNING, "Cycle detected in UncaughtExceptionHandler chain while removing handler.", new Object[0]);
                return;
            }
            return;
        }
        if (uncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
            UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) uncaughtExceptionHandler;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandlerIntegration.f47559a;
            if (this != uncaughtExceptionHandler2) {
                m30621c(uncaughtExceptionHandler2, hashSet);
                return;
            }
            uncaughtExceptionHandlerIntegration.f47559a = this.f47559a;
            SentryAndroidOptions sentryAndroidOptions3 = this.f47561c;
            if (sentryAndroidOptions3 != null) {
                sentryAndroidOptions3.getLogger().mo30505i(EnumC7361t2.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C7385a c7385a = f47558e;
        c7385a.m31259c();
        try {
            if (this == Thread.getDefaultUncaughtExceptionHandler()) {
                Thread.setDefaultUncaughtExceptionHandler(this.f47559a);
                SentryAndroidOptions sentryAndroidOptions = this.f47561c;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
                }
            } else {
                m30621c(Thread.getDefaultUncaughtExceptionHandler(), new HashSet());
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

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        C7307w c7307w;
        SentryAndroidOptions sentryAndroidOptions = this.f47561c;
        if (sentryAndroidOptions == null || this.f47560b == null) {
            return;
        }
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "Uncaught exception received.", new Object[0]);
        try {
            C7320r3 c7320r3 = new C7320r3(this.f47561c.getFlushTimeoutMillis(), this.f47561c.getLogger());
            C7296o c7296o = new C7296o();
            c7296o.f49093d = Boolean.FALSE;
            c7296o.f49090a = "UncaughtExceptionHandler";
            C7230k2 c7230k2 = new C7230k2(new ExceptionMechanismException(c7296o, th, thread, false));
            c7230k2.f48849u = EnumC7361t2.FATAL;
            if (this.f47560b.mo30562l() == null && (c7307w = c7230k2.f47583a) != null) {
                c7320r3.mo30703g(c7307w);
            }
            C6826L m31265f = AbstractC7386b.m31265f(c7320r3);
            boolean equals = this.f47560b.mo30572w(c7230k2, m31265f).equals(C7307w.f49159b);
            EnumC7190e enumC7190e = (EnumC7190e) m31265f.m30525c(EnumC7190e.class, "sentry:eventDropReason");
            if ((!equals || EnumC7190e.MULTITHREADED_DEDUPLICATION.equals(enumC7190e)) && !c7320r3.mo30797d()) {
                this.f47561c.getLogger().mo30505i(EnumC7361t2.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", c7230k2.f47583a);
            }
        } catch (Throwable th2) {
            this.f47561c.getLogger().mo30504f(EnumC7361t2.ERROR, "Error sending uncaught exception to Sentry.", th2);
        }
        if (this.f47559a != null) {
            this.f47561c.getLogger().mo30505i(EnumC7361t2.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
            this.f47559a.uncaughtException(thread, th);
        } else if (this.f47561c.isPrintUncaughtStackTrace()) {
            th.printStackTrace();
        }
    }
}
