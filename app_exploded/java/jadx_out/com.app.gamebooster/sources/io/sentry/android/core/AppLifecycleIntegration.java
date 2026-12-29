package io.sentry.android.core;

import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.Closeable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AppLifecycleIntegration implements InterfaceC7419x0, Closeable {

    /* renamed from: a */
    public final C7385a f47676a = new C7385a();

    /* renamed from: b */
    public volatile C6957h0 f47677b;

    /* renamed from: c */
    public SentryAndroidOptions f47678c;

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47678c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        logger.mo30505i(enumC7361t2, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f47678c.isEnableAutoSessionTracking()));
        this.f47678c.getLogger().mo30505i(enumC7361t2, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f47678c.isEnableAppLifecycleBreadcrumbs()));
        if (this.f47678c.isEnableAutoSessionTracking() || this.f47678c.isEnableAppLifecycleBreadcrumbs()) {
            C7385a c7385a = this.f47676a;
            c7385a.m31259c();
            try {
                if (this.f47677b != null) {
                    c7385a.close();
                    return;
                }
                this.f47677b = new C6957h0(this.f47678c.getSessionTrackingIntervalMillis(), this.f47678c.isEnableAutoSessionTracking(), this.f47678c.isEnableAppLifecycleBreadcrumbs());
                C6906I.f47714e.m30716c(this.f47677b);
                c7385a.close();
                sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "AppLifecycleIntegration installed.", new Object[0]);
                AbstractC7386b.m31260a("AppLifecycle");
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C7385a c7385a = this.f47676a;
        c7385a.m31259c();
        try {
            C6957h0 c6957h0 = this.f47677b;
            this.f47677b = null;
            c7385a.close();
            if (c6957h0 != null) {
                C6906I.f47714e.m30719h(c6957h0);
                SentryAndroidOptions sentryAndroidOptions = this.f47678c;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
                }
            }
            C6906I.f47714e.m30720i();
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
