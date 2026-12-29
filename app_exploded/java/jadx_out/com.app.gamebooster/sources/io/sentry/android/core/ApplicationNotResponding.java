package io.sentry.android.core;

import io.sentry.util.AbstractC7386b;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class ApplicationNotResponding extends RuntimeException {

    /* renamed from: a */
    public final Thread f47679a;

    public ApplicationNotResponding(String str) {
        super(str);
        this.f47679a = null;
    }

    public ApplicationNotResponding(String str, Thread thread) {
        super(str);
        AbstractC7386b.m31279t(thread, "Thread must be provided.");
        this.f47679a = thread;
        setStackTrace(thread.getStackTrace());
    }
}
