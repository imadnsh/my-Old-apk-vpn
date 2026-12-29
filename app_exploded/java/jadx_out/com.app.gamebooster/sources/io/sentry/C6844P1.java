package io.sentry;

import io.sentry.android.core.C7016q;
import io.sentry.util.AbstractC7386b;

/* renamed from: io.sentry.P1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6844P1 {

    /* renamed from: a */
    public final /* synthetic */ int f47517a;

    /* renamed from: b */
    public final C7016q f47518b;

    public /* synthetic */ C6844P1(C7016q c7016q, int i) {
        this.f47517a = i;
        this.f47518b = c7016q;
    }

    /* renamed from: b */
    public static boolean m30591b(String str, ILogger iLogger) {
        if (str != null && !str.isEmpty()) {
            return true;
        }
        iLogger.mo30505i(EnumC7361t2.INFO, "No cached dir path is defined in options.", new Object[0]);
        return false;
    }

    /* renamed from: a */
    public final C6840O1 m30592a(InterfaceC7182h0 interfaceC7182h0, C6864U2 c6864u2) {
        switch (this.f47517a) {
            case 0:
                AbstractC7386b.m31279t(interfaceC7182h0, "Scopes are required");
                AbstractC7386b.m31279t(c6864u2, "SentryOptions is required");
                String cacheDirPath = this.f47518b.f48200b.getCacheDirPath();
                if (cacheDirPath != null && m30591b(cacheDirPath, c6864u2.getLogger())) {
                    break;
                } else {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.ERROR, "No cache dir path is defined in options.", new Object[0]);
                    break;
                }
                break;
            default:
                AbstractC7386b.m31279t(interfaceC7182h0, "Scopes are required");
                AbstractC7386b.m31279t(c6864u2, "SentryOptions is required");
                String outboxPath = this.f47518b.f48200b.getOutboxPath();
                if (outboxPath != null && m30591b(outboxPath, c6864u2.getLogger())) {
                    break;
                } else {
                    c6864u2.getLogger().mo30505i(EnumC7361t2.ERROR, "No outbox dir path is defined in options.", new Object[0]);
                    break;
                }
                break;
        }
        return null;
    }
}
