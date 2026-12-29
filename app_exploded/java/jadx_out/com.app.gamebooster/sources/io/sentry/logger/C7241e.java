package io.sentry.logger;

import io.sentry.C7157d;
import io.sentry.C7409v2;
import io.sentry.EnumC7421x2;
import io.sentry.android.core.SentryAndroidOptions;
import p000.C11569jG0;

/* renamed from: io.sentry.logger.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C7241e implements InterfaceC7237a, InterfaceC7238b, InterfaceC7239c {

    /* renamed from: a */
    public static final C7241e f48872a = new C7241e();

    /* renamed from: b */
    public static final C7241e f48873b = new C7241e();

    @Override // io.sentry.logger.InterfaceC7238b
    /* renamed from: a */
    public void mo31184a(long j) {
    }

    @Override // io.sentry.logger.InterfaceC7238b
    /* renamed from: b */
    public void mo30849b(boolean z) {
    }

    @Override // io.sentry.logger.InterfaceC7239c
    /* renamed from: c */
    public InterfaceC7238b mo30890c(SentryAndroidOptions sentryAndroidOptions, C11569jG0 c11569jG0) {
        return new C7240d(sentryAndroidOptions, c11569jG0);
    }

    @Override // io.sentry.logger.InterfaceC7238b
    /* renamed from: d */
    public void mo31185d(C7409v2 c7409v2) {
    }

    @Override // io.sentry.logger.InterfaceC7237a
    /* renamed from: e */
    public void mo30501e(EnumC7421x2 enumC7421x2, C7157d c7157d, String str, Object... objArr) {
    }
}
