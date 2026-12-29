package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: yt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8533yt implements ListenableFuture {

    /* renamed from: a */
    public final WeakReference f61473a;

    /* renamed from: b */
    public final C8465xt f61474b = new C8465xt(this);

    public C8533yt(C8265ut c8265ut) {
        this.f61473a = new WeakReference(c8265ut);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void addListener(Runnable runnable, Executor executor) {
        this.f61474b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C8265ut c8265ut = (C8265ut) this.f61473a.get();
        boolean cancel = this.f61474b.cancel(z);
        if (cancel && c8265ut != null) {
            c8265ut.f58690a = null;
            c8265ut.f58691b = null;
            c8265ut.f58692c.set(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f61474b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f61474b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f61474b.isDone();
    }

    public final String toString() {
        return this.f61474b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f61474b.get(j, timeUnit);
    }
}
