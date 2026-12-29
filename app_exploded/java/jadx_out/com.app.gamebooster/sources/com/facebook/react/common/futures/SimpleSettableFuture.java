package com.facebook.react.common.futures;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class SimpleSettableFuture implements Future {

    /* renamed from: a */
    public final CountDownLatch f26757a = new CountDownLatch(1);

    /* renamed from: b */
    public Object f26758b;

    /* renamed from: c */
    public Exception f26759c;

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        this.f26757a.await();
        if (this.f26759c == null) {
            return this.f26758b;
        }
        throw new ExecutionException(this.f26759c);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f26757a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        AbstractC10379bz0.m10865q(timeUnit, "unit");
        if (this.f26757a.await(j, timeUnit)) {
            if (this.f26759c == null) {
                return this.f26758b;
            }
            throw new ExecutionException(this.f26759c);
        }
        throw new TimeoutException("Timed out waiting for result");
    }
}
