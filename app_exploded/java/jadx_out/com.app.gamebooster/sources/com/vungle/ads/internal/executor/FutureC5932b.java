package com.vungle.ads.internal.executor;

import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.executor.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FutureC5932b implements Future {

    /* renamed from: b */
    public static final String f41786b = "b";

    /* renamed from: a */
    public final Future f41787a;

    public FutureC5932b(Future future) {
        this.f41787a = future;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Future future = this.f41787a;
        if (future != null) {
            return future.cancel(z);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            Future future = this.f41787a;
            if (future != null) {
                return future.get();
            }
            return null;
        } catch (InterruptedException unused) {
            boolean z = AbstractC6364w.f42790a;
            String str = f41786b;
            AbstractC10379bz0.m10864p(str, "TAG");
            AbstractC6363v.m28589c(str, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            boolean z2 = AbstractC6364w.f42790a;
            String str2 = f41786b;
            AbstractC10379bz0.m10864p(str2, "TAG");
            AbstractC6363v.m28585a(str2, "error on execution", e);
            return null;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        Future future = this.f41787a;
        if (future != null) {
            return future.isCancelled();
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Future future = this.f41787a;
        if (future != null) {
            return future.isDone();
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        AbstractC10379bz0.m10865q(timeUnit, "unit");
        try {
            Future future = this.f41787a;
            if (future != null) {
                return future.get(j, timeUnit);
            }
            return null;
        } catch (InterruptedException unused) {
            boolean z = AbstractC6364w.f42790a;
            String str = f41786b;
            AbstractC10379bz0.m10864p(str, "TAG");
            AbstractC6363v.m28589c(str, "future.get() Interrupted on Thread " + Thread.currentThread().getName());
            Thread.currentThread().interrupt();
            return null;
        } catch (ExecutionException e) {
            boolean z2 = AbstractC6364w.f42790a;
            String str2 = f41786b;
            AbstractC10379bz0.m10864p(str2, "TAG");
            AbstractC6363v.m28585a(str2, "error on execution", e);
            return null;
        } catch (TimeoutException e2) {
            boolean z3 = AbstractC6364w.f42790a;
            String str3 = f41786b;
            AbstractC10379bz0.m10864p(str3, "TAG");
            AbstractC6363v.m28585a(str3, "error on timeout", e2);
            AbstractC6363v.m28589c(str3, "future.get() Timeout on Thread " + Thread.currentThread().getName());
            return null;
        }
    }
}
