package p000;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class R20 extends AtomicReference implements Executor, Runnable {

    /* renamed from: e */
    public static final /* synthetic */ int f12865e = 0;

    /* renamed from: a */
    public S20 f12866a;

    /* renamed from: b */
    public Executor f12867b;

    /* renamed from: c */
    public Runnable f12868c;

    /* renamed from: d */
    public Thread f12869d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (get() == Q20.f12161b) {
            this.f12867b = null;
            this.f12866a = null;
            return;
        }
        this.f12869d = Thread.currentThread();
        try {
            S20 s20 = this.f12866a;
            Objects.requireNonNull(s20);
            C7473jU c7473jU = s20.f13596b;
            if (((Thread) c7473jU.f50020b) == this.f12869d) {
                this.f12866a = null;
                if (((Runnable) c7473jU.f50021c) != null) {
                    throw new IllegalStateException();
                }
                c7473jU.f50021c = runnable;
                Executor executor = this.f12867b;
                Objects.requireNonNull(executor);
                c7473jU.f50022d = executor;
                this.f12867b = null;
            } else {
                Executor executor2 = this.f12867b;
                Objects.requireNonNull(executor2);
                this.f12867b = null;
                this.f12868c = runnable;
                executor2.execute(this);
            }
            this.f12869d = null;
        } catch (Throwable th) {
            this.f12869d = null;
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Thread currentThread = Thread.currentThread();
        if (currentThread != this.f12869d) {
            Runnable runnable = this.f12868c;
            Objects.requireNonNull(runnable);
            this.f12868c = null;
            runnable.run();
            return;
        }
        C7473jU c7473jU = new C7473jU(5, false);
        c7473jU.f50020b = currentThread;
        S20 s20 = this.f12866a;
        Objects.requireNonNull(s20);
        s20.f13596b = c7473jU;
        this.f12866a = null;
        try {
            Runnable runnable2 = this.f12868c;
            Objects.requireNonNull(runnable2);
            this.f12868c = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = (Runnable) c7473jU.f50021c;
                if (runnable3 == null || (executor = (Executor) c7473jU.f50022d) == null) {
                    break;
                }
                c7473jU.f50021c = null;
                c7473jU.f50022d = null;
                executor.execute(runnable3);
            }
        } finally {
            c7473jU.f50020b = null;
        }
    }
}
