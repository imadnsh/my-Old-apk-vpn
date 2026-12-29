package io.sentry.android.core;

import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import io.sentry.EnumC7361t2;
import io.sentry.ILogger;
import io.sentry.InterfaceC7419x0;
import io.sentry.util.AbstractC7386b;
import java.io.Closeable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class NdkIntegration implements InterfaceC7419x0, Closeable {

    /* renamed from: a */
    public final Class f47758a;

    /* renamed from: b */
    public SentryAndroidOptions f47759b;

    public NdkIntegration(Class cls) {
        this.f47758a = cls;
    }

    /* renamed from: c */
    public static void m30729c(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        Class cls;
        this.f47759b = sentryAndroidOptions;
        boolean isEnableNdk = sentryAndroidOptions.isEnableNdk();
        ILogger logger = this.f47759b.getLogger();
        EnumC7361t2 enumC7361t2 = EnumC7361t2.DEBUG;
        logger.mo30505i(enumC7361t2, "NdkIntegration enabled: %s", Boolean.valueOf(isEnableNdk));
        if (!isEnableNdk || (cls = this.f47758a) == null) {
            m30729c(this.f47759b);
            return;
        }
        if (this.f47759b.getCacheDirPath() == null) {
            this.f47759b.getLogger().mo30505i(EnumC7361t2.ERROR, "No cache dir path is defined in options.", new Object[0]);
            m30729c(this.f47759b);
            return;
        }
        try {
            cls.getMethod("init", SentryAndroidOptions.class).invoke(null, this.f47759b);
            this.f47759b.getLogger().mo30505i(enumC7361t2, "NdkIntegration installed.", new Object[0]);
            AbstractC7386b.m31260a("Ndk");
        } catch (NoSuchMethodException e) {
            m30729c(this.f47759b);
            this.f47759b.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to invoke the SentryNdk.init method.", e);
        } catch (Throwable th) {
            m30729c(this.f47759b);
            this.f47759b.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to initialize SentryNdk.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f47759b;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isEnableNdk()) {
            return;
        }
        Class cls = this.f47758a;
        try {
            if (cls != null) {
                try {
                    try {
                        cls.getMethod(AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, null).invoke(null, null);
                        this.f47759b.getLogger().mo30505i(EnumC7361t2.DEBUG, "NdkIntegration removed.", new Object[0]);
                        m30729c(this.f47759b);
                    } catch (NoSuchMethodException e) {
                        this.f47759b.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to invoke the SentryNdk.close method.", e);
                        m30729c(this.f47759b);
                    }
                } catch (Throwable th) {
                    this.f47759b.getLogger().mo30504f(EnumC7361t2.ERROR, "Failed to close SentryNdk.", th);
                    m30729c(this.f47759b);
                }
            }
        } catch (Throwable th2) {
            m30729c(this.f47759b);
            throw th2;
        }
    }
}
