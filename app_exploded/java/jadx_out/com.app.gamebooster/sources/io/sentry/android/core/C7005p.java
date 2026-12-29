package io.sentry.android.core;

import io.sentry.EnumC7361t2;
import p000.Xx2;

/* renamed from: io.sentry.android.core.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7005p extends Xx2 implements InterfaceC6900F {
    @Override // p000.Xx2, io.sentry.metrics.InterfaceC7247a
    /* renamed from: b */
    public final void mo8348b(boolean z) {
        C6906I.f47714e.m30719h(this);
        super.mo8348b(z);
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: e */
    public final void mo30707e() {
    }

    @Override // io.sentry.android.core.InterfaceC6900F
    /* renamed from: g */
    public final void mo30708g() {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f18148a;
        try {
            sentryAndroidOptions.getExecutorService().submit(new RunnableC6999m(this, 1));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30503d(EnumC7361t2.ERROR, th, "Failed to submit metrics flush in onBackground()", new Object[0]);
        }
    }
}
