package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* renamed from: cs0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10522cs0 implements ListenableFuture {

    /* renamed from: b */
    public static final C10522cs0 f42856b = new C10522cs0(null);

    /* renamed from: c */
    public static final C14190zM0 f42857c = new C14190zM0(C10522cs0.class);

    /* renamed from: a */
    public final Object f42858a;

    public C10522cs0(Object obj) {
        this.f42858a = obj;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        Cg2.m1354z(runnable, "Runnable was null.");
        Cg2.m1354z(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f42857c.m36307a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f42858a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f42858a + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f42858a;
    }
}
