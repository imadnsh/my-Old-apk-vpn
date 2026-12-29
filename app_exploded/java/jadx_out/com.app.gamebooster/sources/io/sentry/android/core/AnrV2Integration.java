package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.content.Context;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7233l0;
import io.sentry.InterfaceC7419x0;
import io.sentry.transport.C7365d;
import io.sentry.util.AbstractC7386b;
import java.io.Closeable;

@SuppressLint({"NewApi"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class AnrV2Integration implements InterfaceC7419x0, Closeable {

    /* renamed from: a */
    public final Context f47668a;

    /* renamed from: b */
    public final C7365d f47669b;

    /* renamed from: c */
    public SentryAndroidOptions f47670c;

    public AnrV2Integration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f47668a = applicationContext != null ? applicationContext : context;
        this.f47669b = C7365d.f49364a;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47670c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(this.f47670c.isAnrEnabled()));
        if (this.f47670c.getCacheDirPath() == null) {
            this.f47670c.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, unable to process ANRs", new Object[0]);
            return;
        }
        if (this.f47670c.isAnrEnabled()) {
            try {
                InterfaceC7233l0 executorService = sentryAndroidOptions.getExecutorService();
                Context context = this.f47668a;
                SentryAndroidOptions sentryAndroidOptions2 = this.f47670c;
                executorService.submit(new RunnableC6918O(context, sentryAndroidOptions2, this.f47669b, new C6890A(sentryAndroidOptions2)));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to start ANR processor.", th);
            }
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "AnrV2Integration installed.", new Object[0]);
            AbstractC7386b.m31260a("AnrV2");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f47670c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "AnrV2Integration removed.", new Object[0]);
        }
    }
}
