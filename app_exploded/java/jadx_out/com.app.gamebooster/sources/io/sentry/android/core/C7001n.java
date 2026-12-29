package io.sentry.android.core;

import io.sentry.EnumC7361t2;
import io.sentry.logger.C7240d;

/* renamed from: io.sentry.android.core.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7001n extends C7240d implements InterfaceC6900F {
    @Override // io.sentry.logger.C7240d, io.sentry.logger.InterfaceC7238b
    /* renamed from: b */
    public final void mo30849b(boolean z) {
        C6906I.f47714e.m30719h(this);
        super.mo30849b(z);
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: e */
    public final void mo30707e() {
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: g */
    public final void mo30708g() {
        SentryAndroidOptions sentryAndroidOptions = this.f48865a;
        try {
            sentryAndroidOptions.getExecutorService().submit(new RunnableC6999m(this, 0));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Failed to submit log flush in onBackground()", new Object[0]);
        }
    }
}
