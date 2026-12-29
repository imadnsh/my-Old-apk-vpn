package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class T11 extends Y51 implements ScheduledFuture, ListenableFuture, Future {

    /* renamed from: k */
    public final AbstractC1657Z0 f14323k;

    /* renamed from: l */
    public final ScheduledFuture f14324l;

    public T11(AbstractC1657Z0 abstractC1657Z0, ScheduledFuture scheduledFuture) {
        super(14);
        this.f14323k = abstractC1657Z0;
        this.f14324l = scheduledFuture;
    }

    /* renamed from: Z */
    public final boolean m6895Z(boolean z) {
        return this.f14323k.cancel(z);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f14323k.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean m6895Z = m6895Z(z);
        if (m6895Z) {
            this.f14324l.cancel(z);
        }
        return m6895Z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f14324l.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f14323k.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f14324l.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f14323k.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f14323k.isDone();
    }

    @Override // p000.Y51
    /* renamed from: o */
    public final Object mo170o() {
        return this.f14323k;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f14323k.get(j, timeUnit);
    }
}
