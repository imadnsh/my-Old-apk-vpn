package io.sentry.exception;

import io.sentry.protocol.C7296o;
import io.sentry.util.AbstractC7386b;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ExceptionMechanismException extends RuntimeException {

    /* renamed from: a */
    public final C7296o f48688a;

    /* renamed from: b */
    public final Throwable f48689b;

    /* renamed from: c */
    public final Thread f48690c;

    /* renamed from: d */
    public final boolean f48691d;

    public ExceptionMechanismException(C7296o c7296o, Throwable th, Thread thread, boolean z) {
        this.f48688a = c7296o;
        AbstractC7386b.m31279t(th, "Throwable is required.");
        this.f48689b = th;
        this.f48690c = thread;
        this.f48691d = z;
    }
}
