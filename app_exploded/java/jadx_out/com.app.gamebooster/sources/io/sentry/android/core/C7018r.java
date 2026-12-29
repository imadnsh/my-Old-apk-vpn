package io.sentry.android.core;

import android.content.Context;
import java.util.function.Supplier;

/* renamed from: io.sentry.android.core.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C7018r implements Supplier {

    /* renamed from: a */
    public final /* synthetic */ Context f48221a;

    /* renamed from: b */
    public final /* synthetic */ SentryAndroidOptions f48222b;

    public /* synthetic */ C7018r(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f48221a = context;
        this.f48222b = sentryAndroidOptions;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        SentryAndroidOptions sentryAndroidOptions = this.f48222b;
        return new C7023t0(this.f48221a, sentryAndroidOptions.getLogger(), sentryAndroidOptions.getExecutorService());
    }
}
