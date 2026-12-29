package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: Fc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8928Fc0 extends AbstractC8814Da0 {

    /* renamed from: b */
    public final ListenableFuture f4393b;

    public C8928Fc0(ListenableFuture listenableFuture) {
        listenableFuture.getClass();
        this.f4393b = listenableFuture;
    }

    @Override // p000.AbstractC1657Z0, com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f4393b.addListener(runnable, executor);
    }

    @Override // p000.AbstractC1657Z0, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f4393b.cancel(z);
    }

    @Override // p000.AbstractC1657Z0, java.util.concurrent.Future
    public final Object get() {
        return this.f4393b.get();
    }

    @Override // p000.AbstractC1657Z0, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f4393b.isCancelled();
    }

    @Override // p000.AbstractC1657Z0, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f4393b.isDone();
    }

    @Override // p000.AbstractC1657Z0
    public final String toString() {
        return this.f4393b.toString();
    }

    @Override // p000.AbstractC1657Z0, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f4393b.get(j, timeUnit);
    }
}
