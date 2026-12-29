package io.sentry;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.util.AbstractC7386b;
import java.io.Closeable;
import p000.RunnableC11336hr2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ShutdownHookIntegration implements InterfaceC7419x0, Closeable {

    /* renamed from: a */
    public final Runtime f47539a;

    /* renamed from: b */
    public Thread f47540b;

    public ShutdownHookIntegration() {
        Runtime runtime = Runtime.getRuntime();
        AbstractC7386b.m31279t(runtime, "Runtime is required");
        this.f47539a = runtime;
    }

    @Override // io.sentry.InterfaceC7419x0
    /* renamed from: G */
    public final void mo30608G(SentryAndroidOptions sentryAndroidOptions) {
        if (!sentryAndroidOptions.isEnableShutdownHook()) {
            sentryAndroidOptions.getLogger().mo30505i(EnumC7361t2.INFO, "enableShutdownHook is disabled.", new Object[0]);
            return;
        }
        this.f47540b = new Thread(new RunnableC6848Q1(sentryAndroidOptions, 3), "sentry-shutdownhook");
        try {
            new RunnableC11336hr2(24, this, sentryAndroidOptions).run();
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message == null || !(message.equals("Shutdown in progress") || message.equals("VM already shutting down"))) {
                throw e;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f47540b != null) {
            try {
                this.f47539a.removeShutdownHook(this.f47540b);
            } catch (IllegalStateException e) {
                String message = e.getMessage();
                if (message == null || !(message.equals("Shutdown in progress") || message.equals("VM already shutting down"))) {
                    throw e;
                }
            }
        }
    }
}
