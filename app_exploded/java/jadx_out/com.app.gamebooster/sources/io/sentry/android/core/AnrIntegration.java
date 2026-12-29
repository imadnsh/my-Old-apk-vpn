package io.sentry.android.core;

import android.content.Context;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.Closeable;
import p000.RunnableC11336hr2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AnrIntegration implements InterfaceC7419x0, Closeable {

    /* renamed from: e */
    public static C6933a f47662e;

    /* renamed from: f */
    public static final C7385a f47663f = new C7385a();

    /* renamed from: a */
    public final Context f47664a;

    /* renamed from: b */
    public boolean f47665b = false;

    /* renamed from: c */
    public final C7385a f47666c = new C7385a();

    /* renamed from: d */
    public SentryAndroidOptions f47667d;

    public AnrIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f47664a = applicationContext != null ? applicationContext : context;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47667d = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            AbstractC7386b.m31260a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new RunnableC11336hr2(26, this, sentryAndroidOptions));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }

    /* renamed from: c */
    public final void m30696c(SentryAndroidOptions sentryAndroidOptions) {
        C7385a c7385a = f47663f;
        c7385a.m31259c();
        try {
            if (f47662e == null) {
                ILogger logger = sentryAndroidOptions.getLogger();
                EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
                logger.mo30505i(enumC7361t2, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                C6933a c6933a = new C6933a(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new C6954g(1, this, sentryAndroidOptions), sentryAndroidOptions.getLogger(), this.f47664a);
                f47662e = c6933a;
                c6933a.start();
                sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "AnrIntegration installed.", new Object[0]);
            }
            c7385a.close();
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C7385a c7385a = this.f47666c;
        c7385a.m31259c();
        try {
            this.f47665b = true;
            c7385a.close();
            C7385a c7385a2 = f47663f;
            c7385a2.m31259c();
            try {
                C6933a c6933a = f47662e;
                if (c6933a != null) {
                    c6933a.interrupt();
                    f47662e = null;
                    SentryAndroidOptions sentryAndroidOptions = this.f47667d;
                    if (sentryAndroidOptions != null) {
                        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
                c7385a2.close();
            } catch (Throwable th) {
                try {
                    c7385a2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                c7385a.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
