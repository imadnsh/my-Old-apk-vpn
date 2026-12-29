package io.sentry.android.core;

import android.content.Context;
import android.content.IntentFilter;
import android.os.HandlerThread;
import io.sentry.C6832M1;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.C7385a;
import java.io.Closeable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SystemEventsBreadcrumbsIntegration implements InterfaceC7419x0, Closeable, InterfaceC6900F {

    /* renamed from: a */
    public final Context f47813a;

    /* renamed from: b */
    public volatile C6923Q0 f47814b;

    /* renamed from: c */
    public SentryAndroidOptions f47815c;

    /* renamed from: d */
    public C6832M1 f47816d;

    /* renamed from: e */
    public final String[] f47817e;

    /* renamed from: f */
    public volatile boolean f47818f = false;

    /* renamed from: g */
    public volatile boolean f47819g = false;

    /* renamed from: h */
    public volatile IntentFilter f47820h = null;

    /* renamed from: i */
    public volatile HandlerThread f47821i = null;

    /* renamed from: j */
    public final AtomicBoolean f47822j = new AtomicBoolean(false);

    /* renamed from: k */
    public final C7385a f47823k = new C7385a();

    /* renamed from: l */
    public C6921P0 f47824l;

    public SystemEventsBreadcrumbsIntegration(Context context) {
        String[] strArr = {"android.intent.action.ACTION_SHUTDOWN", "android.intent.action.AIRPLANE_MODE", "android.intent.action.BATTERY_CHANGED", "android.intent.action.CAMERA_BUTTON", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.DATE_CHANGED", "android.intent.action.DEVICE_STORAGE_LOW", "android.intent.action.DEVICE_STORAGE_OK", "android.intent.action.DOCK_EVENT", "android.intent.action.DREAMING_STARTED", "android.intent.action.DREAMING_STOPPED", "android.intent.action.INPUT_METHOD_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.SCREEN_OFF", "android.intent.action.SCREEN_ON", "android.intent.action.TIMEZONE_CHANGED", "android.intent.action.TIME_SET", "android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.POWER_SAVE_MODE_CHANGED"};
        Context applicationContext = context.getApplicationContext();
        this.f47813a = applicationContext == null ? context : applicationContext;
        this.f47817e = strArr;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47815c = sentryAndroidOptions;
        this.f47816d = C6832M1.f47488a;
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f47815c.isEnableSystemEventBreadcrumbs()));
        if (this.f47815c.isEnableSystemEventBreadcrumbs()) {
            C6906I.f47714e.m30716c(this);
            if (AbstractC6925S.m30760q()) {
                m30774c(this.f47816d, this.f47815c);
            }
        }
    }

    /* renamed from: c */
    public final void m30774c(C6832M1 c6832m1, SentryAndroidOptions sentryAndroidOptions) {
        if (sentryAndroidOptions.isEnableSystemEventBreadcrumbs() && !this.f47818f && !this.f47819g && this.f47814b == null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(new RunnableC7029w0(this, c6832m1, sentryAndroidOptions));
            } catch (Throwable unused) {
                sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.WARNING, "Failed to start SystemEventsBreadcrumbsIntegration on executor thread.", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C7385a c7385a = this.f47823k;
        c7385a.m31259c();
        try {
            this.f47818f = true;
            this.f47820h = null;
            if (this.f47821i != null) {
                this.f47821i.quit();
            }
            this.f47821i = null;
            c7385a.close();
            C6906I.f47714e.m30719h(this);
            SentryAndroidOptions sentryAndroidOptions = this.f47815c;
            if (sentryAndroidOptions != null) {
                try {
                    sentryAndroidOptions.getExecutorService().submit(new RunnableC7022t(this, 7));
                } catch (RejectedExecutionException unused) {
                    m30775h(this.f47815c);
                }
            }
            SentryAndroidOptions sentryAndroidOptions2 = this.f47815c;
            if (sentryAndroidOptions2 != null) {
                sentryAndroidOptions2.getLogger().mo30505i(EnumC7361t2.DEBUG, "SystemEventsBreadcrumbsIntegration removed.", new Object[0]);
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

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: e */
    public final void mo30707e() {
        if (this.f47816d == null || this.f47815c == null) {
            return;
        }
        this.f47819g = false;
        m30774c(this.f47816d, this.f47815c);
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: g */
    public final void mo30708g() {
        SentryAndroidOptions sentryAndroidOptions = this.f47815c;
        if (sentryAndroidOptions == null) {
            return;
        }
        try {
            sentryAndroidOptions.getExecutorService().submit(new RunnableC7022t(this, 7));
        } catch (RejectedExecutionException unused) {
            m30775h(this.f47815c);
        }
    }

    /* renamed from: h */
    public final void m30775h(SentryAndroidOptions sentryAndroidOptions) {
        C7385a c7385a = this.f47823k;
        c7385a.m31259c();
        try {
            this.f47819g = true;
            C6923Q0 c6923q0 = this.f47814b;
            this.f47814b = null;
            c7385a.close();
            if (c6923q0 != null) {
                try {
                    this.f47813a.unregisterReceiver(c6923q0);
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Failed to unregister SystemEventsBroadcastReceiver", new Object[0]);
                }
            }
        } catch (Throwable th2) {
            try {
                c7385a.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
