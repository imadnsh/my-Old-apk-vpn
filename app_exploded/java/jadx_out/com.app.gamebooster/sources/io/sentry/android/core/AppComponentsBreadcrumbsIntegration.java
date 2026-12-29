package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import io.sentry.C6826L;
import io.sentry.C6832M1;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import java.io.Closeable;
import p000.C0362FW;
import p000.RunnableC10345bn2;
import p000.RunnableC10508cn2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AppComponentsBreadcrumbsIntegration implements InterfaceC7419x0, Closeable, ComponentCallbacks2 {

    /* renamed from: e */
    public static final C6826L f47671e = new C6826L();

    /* renamed from: a */
    public final Context f47672a;

    /* renamed from: b */
    public C6832M1 f47673b;

    /* renamed from: c */
    public SentryAndroidOptions f47674c;

    /* renamed from: d */
    public final C0362FW f47675d = new C0362FW(60000, 0);

    public AppComponentsBreadcrumbsIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f47672a = applicationContext != null ? applicationContext : context;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47673b = C6832M1.f47488a;
        this.f47674c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        logger.mo30505i(enumC7361t2, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f47674c.isEnableAppComponentBreadcrumbs()));
        if (this.f47674c.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f47672a.registerComponentCallbacks(this);
                sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                AbstractC7386b.m31260a("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.f47674c.setEnableAppComponentBreadcrumbs(false);
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }

    /* renamed from: c */
    public final void m30697c(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f47674c;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.f47674c.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.f47672a.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.f47674c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f47674c;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        m30697c(new RunnableC10508cn2(this, System.currentTimeMillis(), configuration, 3));
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i >= 40 && !this.f47675d.m2300a()) {
            m30697c(new RunnableC10345bn2(this, i, 2, System.currentTimeMillis()));
        }
    }
}
