package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: cB0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10415cB0 implements ListenableFuture {

    /* renamed from: a */
    public final C12246nS1 f22305a = new C12246nS1();

    public C10415cB0(C10089aB0 c10089aB0) {
        c10089aB0.mo8849A(new C8150t7(this, 28));
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f22305a.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f22305a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f22305a.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f22305a.f19765a instanceof C0199D0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f22305a.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f22305a.get(j, timeUnit);
    }
}
