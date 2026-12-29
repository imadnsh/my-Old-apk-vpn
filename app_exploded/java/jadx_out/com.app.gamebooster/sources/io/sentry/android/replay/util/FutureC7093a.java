package io.sentry.android.replay.util;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p000.AbstractC10379bz0;
import p000.Ti2;

/* renamed from: io.sentry.android.replay.util.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FutureC7093a implements Future {

    /* renamed from: a */
    public static final FutureC7093a f48511a = new FutureC7093a();

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        AbstractC10379bz0.m10865q(timeUnit, "unit");
        return Ti2.f14964a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // java.util.concurrent.Future
    public final /* bridge */ /* synthetic */ Object get() {
        return Ti2.f14964a;
    }
}
