package io.sentry.android.core;

import java.util.concurrent.ThreadFactory;

/* renamed from: io.sentry.android.core.U */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ThreadFactoryC6927U implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "SentryDeviceInfoCache");
        thread.setDaemon(true);
        return thread;
    }
}
