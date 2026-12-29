package io.sentry.android.core;

import android.content.Context;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.android.core.internal.util.C6978b;
import io.sentry.util.AbstractC7386b;
import io.sentry.util.C7385a;
import java.io.Closeable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class NetworkBreadcrumbsIntegration implements InterfaceC7419x0, Closeable {

    /* renamed from: a */
    public final Context f47760a;

    /* renamed from: b */
    public final C6926T f47761b;

    /* renamed from: c */
    public final C7385a f47762c = new C7385a();

    /* renamed from: d */
    public volatile C7000m0 f47763d;

    public NetworkBreadcrumbsIntegration(Context context, C6926T c6926t) {
        Context applicationContext = context.getApplicationContext();
        this.f47760a = applicationContext != null ? applicationContext : context;
        this.f47761b = c6926t;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        ILogger logger = sentryAndroidOptions.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        logger.mo30505i(enumC7361t2, "NetworkBreadcrumbsIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
        if (sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()) {
            this.f47761b.getClass();
            C7385a c7385a = this.f47762c;
            c7385a.m31259c();
            try {
                this.f47763d = new C7000m0(this.f47761b, sentryAndroidOptions.getDateProvider());
                if (C6978b.m30829c(this.f47760a, sentryAndroidOptions.getLogger(), this.f47761b, this.f47763d)) {
                    sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "NetworkBreadcrumbsIntegration installed.", new Object[0]);
                    AbstractC7386b.m31260a("NetworkBreadcrumbs");
                } else {
                    sentryAndroidOptions.getLogger().mo30505i(enumC7361t2, "NetworkBreadcrumbsIntegration not installed.", new Object[0]);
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
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C7385a c7385a = this.f47762c;
        c7385a.m31259c();
        try {
            C7000m0 c7000m0 = this.f47763d;
            this.f47763d = null;
            c7385a.close();
            if (c7000m0 != null) {
                C7385a c7385a2 = C6978b.f48057n;
                c7385a2.m31259c();
                try {
                    C6978b.f48058o.remove(c7000m0);
                    c7385a2.close();
                } catch (Throwable th) {
                    try {
                        c7385a2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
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
