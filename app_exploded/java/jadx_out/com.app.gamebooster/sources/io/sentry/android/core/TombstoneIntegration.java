package io.sentry.android.core;

import android.content.Context;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7233l0;
import io.sentry.InterfaceC7419x0;
import io.sentry.transport.C7365d;
import io.sentry.util.AbstractC7386b;
import java.io.Closeable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class TombstoneIntegration implements InterfaceC7419x0, Closeable {

    /* renamed from: a */
    public final Context f47827a;

    /* renamed from: b */
    public final C7365d f47828b;

    /* renamed from: c */
    public SentryAndroidOptions f47829c;

    public TombstoneIntegration(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f47827a = applicationContext != null ? applicationContext : context;
        this.f47828b = C7365d.f49364a;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        this.f47829c = sentryAndroidOptions;
        sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "TombstoneIntegration enabled: %s", Boolean.valueOf(this.f47829c.isTombstoneEnabled()));
        if (this.f47829c.isTombstoneEnabled()) {
            if (this.f47829c.getCacheDirPath() == null) {
                this.f47829c.getLogger().mo30505i(EnumC7361t2.INFO, "Cache dir is not set, unable to process Tombstones", new Object[0]);
                return;
            }
            try {
                InterfaceC7233l0 executorService = sentryAndroidOptions.getExecutorService();
                Context context = this.f47827a;
                SentryAndroidOptions sentryAndroidOptions2 = this.f47829c;
                executorService.submit(new RunnableC6918O(context, sentryAndroidOptions2, this.f47828b, new C6916N(context, sentryAndroidOptions2)));
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.DEBUG, "Failed to start tombstone processor.", th);
            }
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "TombstoneIntegration installed.", new Object[0]);
            AbstractC7386b.m31260a("Tombstone");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        SentryAndroidOptions sentryAndroidOptions = this.f47829c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "TombstoneIntegration removed.", new Object[0]);
        }
    }
}
