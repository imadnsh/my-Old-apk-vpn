package p000;

import com.ironsource.sdk.controller.InterfaceC5312f;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DQ1 implements Executor {

    /* renamed from: a */
    public final /* synthetic */ int f2663a;

    /* renamed from: b */
    public final Executor f2664b;

    /* renamed from: c */
    public final ArrayDeque f2665c;

    /* renamed from: d */
    public Runnable f2666d;

    /* renamed from: e */
    public final Object f2667e;

    public DQ1(Executor executor, int i) {
        this.f2663a = i;
        switch (i) {
            case 1:
                AbstractC10379bz0.m10865q(executor, "executor");
                this.f2664b = executor;
                this.f2665c = new ArrayDeque();
                this.f2667e = new Object();
                break;
            default:
                this.f2664b = executor;
                this.f2665c = new ArrayDeque();
                this.f2667e = new Object();
                break;
        }
    }

    /* renamed from: a */
    public final void m1509a() {
        switch (this.f2663a) {
            case 0:
                Runnable runnable = (Runnable) this.f2665c.poll();
                this.f2666d = runnable;
                if (runnable != null) {
                    this.f2664b.execute(runnable);
                    return;
                }
                return;
            case 1:
                synchronized (this.f2667e) {
                    Object poll = this.f2665c.poll();
                    Runnable runnable2 = (Runnable) poll;
                    this.f2666d = runnable2;
                    if (poll != null) {
                        this.f2664b.execute(runnable2);
                    }
                }
                return;
            default:
                synchronized (this.f2667e) {
                    try {
                        Runnable runnable3 = (Runnable) this.f2665c.poll();
                        this.f2666d = runnable3;
                        if (runnable3 != null) {
                            ((ExecutorC8284v9) this.f2664b).execute(runnable3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f2663a) {
            case 0:
                synchronized (this.f2667e) {
                    try {
                        this.f2665c.add(new RunnableC12529p80(this, false, runnable, 11));
                        if (this.f2666d == null) {
                            m1509a();
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                AbstractC10379bz0.m10865q(runnable, InterfaceC5312f.b.f37475g);
                synchronized (this.f2667e) {
                    this.f2665c.offer(new QI1(21, runnable, this));
                    if (this.f2666d == null) {
                        m1509a();
                    }
                }
                return;
            default:
                synchronized (this.f2667e) {
                    try {
                        this.f2665c.add(new RunnableC7579l(10, this, runnable));
                        if (this.f2666d == null) {
                            m1509a();
                        }
                    } finally {
                    }
                }
                return;
        }
    }

    public DQ1(ExecutorC8284v9 executorC8284v9) {
        this.f2663a = 2;
        this.f2667e = new Object();
        this.f2665c = new ArrayDeque();
        this.f2664b = executorC8284v9;
    }
}
