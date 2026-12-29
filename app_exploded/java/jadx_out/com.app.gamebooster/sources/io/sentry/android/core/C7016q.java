package io.sentry.android.core;

import io.sentry.EnumC7361t2;
import io.sentry.android.core.cache.C6947b;
import io.sentry.util.C7392h;
import io.sentry.util.InterfaceC7389e;
import java.io.File;
import java.util.List;

/* renamed from: io.sentry.android.core.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C7016q implements InterfaceC7389e {

    /* renamed from: a */
    public final /* synthetic */ int f48199a;

    /* renamed from: b */
    public final /* synthetic */ SentryAndroidOptions f48200b;

    public /* synthetic */ C7016q(SentryAndroidOptions sentryAndroidOptions, int i) {
        this.f48199a = i;
        this.f48200b = sentryAndroidOptions;
    }

    @Override // io.sentry.util.InterfaceC7389e
    /* renamed from: e */
    public Object mo11152e() {
        int i = this.f48199a;
        SentryAndroidOptions sentryAndroidOptions = this.f48200b;
        switch (i) {
            case 0:
                return sentryAndroidOptions.getExecutorService();
            case 1:
                return sentryAndroidOptions.getExecutorService();
            case 2:
                List list = C6947b.f47920k;
                String outboxPath = sentryAndroidOptions.getOutboxPath();
                boolean z = false;
                if (outboxPath == null) {
                    sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.DEBUG, "Outbox path is null, the startup crash marker file does not exist", new Object[0]);
                } else {
                    File file = new File(outboxPath, "startup_crash");
                    try {
                        boolean exists = file.exists();
                        if (exists && !file.delete()) {
                            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.ERROR, "Failed to delete the startup crash marker file. %s.", file.getAbsolutePath());
                        }
                        z = exists;
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().mo30504f(EnumC7361t2.ERROR, "Error reading/deleting the startup crash marker file on the disk", th);
                    }
                }
                return Boolean.valueOf(z);
            case 3:
            default:
                return Boolean.valueOf(C7392h.m31293a(sentryAndroidOptions, "androidx.core.view.ScrollingView"));
            case 4:
                return sentryAndroidOptions.getExecutorService();
        }
    }

    public /* synthetic */ C7016q(C7392h c7392h, SentryAndroidOptions sentryAndroidOptions) {
        this.f48199a = 5;
        this.f48200b = sentryAndroidOptions;
    }
}
