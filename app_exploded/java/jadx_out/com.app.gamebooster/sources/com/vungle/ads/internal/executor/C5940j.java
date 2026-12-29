package com.vungle.ads.internal.executor;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C5126m4;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p000.AbstractC10379bz0;
import p000.RunnableC0537I7;

/* renamed from: com.vungle.ads.internal.executor.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C5940j extends ThreadPoolExecutor implements AutoCloseable {

    /* renamed from: b */
    public static final /* synthetic */ int f41805b = 0;

    /* renamed from: a */
    public final ThreadFactoryC5933c f41806a;

    static {
        new C5937g();
    }

    public C5940j(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactoryC5933c threadFactoryC5933c) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactoryC5933c);
        this.f41806a = threadFactoryC5933c;
        allowCoreThreadTimeOut(true);
    }

    /* renamed from: b */
    public static final void m27782b(C5940j c5940j) {
        AbstractC10379bz0.m10865q(c5940j, "this$0");
        StringBuilder m17298a = AbstractC3251l.m17298a("submit error in ");
        m17298a.append(c5940j.m27784a());
        new OutOfMemory(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* renamed from: c */
    public static final void m27783c(C5940j c5940j) {
        AbstractC10379bz0.m10865q(c5940j, "this$0");
        StringBuilder m17298a = AbstractC3251l.m17298a("submit error with result in ");
        m17298a.append(c5940j.m27784a());
        new OutOfMemory(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* renamed from: a */
    public final String m27784a() {
        String str;
        ThreadFactoryC5933c threadFactoryC5933c = this.f41806a;
        return (threadFactoryC5933c == null || (str = threadFactoryC5933c.f41788a) == null) ? "VungleThreadPoolExecutor" : str;
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean isTerminated;
        if (this == ForkJoinPool.commonPool() || (isTerminated = isTerminated())) {
            return;
        }
        shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, InterfaceC5312f.b.f37475g);
        try {
            super.execute(C5937g.m27777a(runnable, new RunnableC0537I7(this, 2)));
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", "execute exception", e);
        } catch (OutOfMemoryError e2) {
            StringBuilder m17298a = AbstractC3251l.m17298a("execute error in ");
            m17298a.append(m27784a());
            m17298a.append(": ");
            m17298a.append(e2.getLocalizedMessage());
            String sb = m17298a.toString();
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", sb, e2);
            new OutOfMemory(sb).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "task");
        try {
            Future<?> submit = super.submit(C5937g.m27777a(runnable, new RunnableC0537I7(this, 3)));
            AbstractC10379bz0.m10864p(submit, "{\n            super.subm…\n            })\n        }");
            return submit;
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", "submit exception", e);
            return new FutureC5932b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder m17298a = AbstractC3251l.m17298a("submit error in ");
            m17298a.append(m27784a());
            m17298a.append(": ");
            m17298a.append(e2.getLocalizedMessage());
            String sb = m17298a.toString();
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", sb, e2);
            new OutOfMemory(sb).logErrorNoReturnValue$vungle_ads_release();
            return new FutureC5932b(null);
        }
    }

    /* renamed from: a */
    public static final void m27781a(C5940j c5940j) {
        AbstractC10379bz0.m10865q(c5940j, "this$0");
        StringBuilder m17298a = AbstractC3251l.m17298a("execute error in ");
        m17298a.append(c5940j.m27784a());
        new OutOfMemory(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* renamed from: a */
    public final void m27785a(Runnable runnable, Runnable runnable2) {
        AbstractC10379bz0.m10865q(runnable, InterfaceC5312f.b.f37475g);
        AbstractC10379bz0.m10865q(runnable2, C5126m4.g.f35853e);
        try {
            super.execute(C5937g.m27777a(runnable, runnable2));
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", "execute exception with fail", e);
            runnable2.run();
        } catch (OutOfMemoryError e2) {
            StringBuilder m17298a = AbstractC3251l.m17298a("execute error with fail in ");
            m17298a.append(m27784a());
            m17298a.append(": ");
            m17298a.append(e2.getLocalizedMessage());
            String sb = m17298a.toString();
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", sb, e2);
            new OutOfMemory(sb).logErrorNoReturnValue$vungle_ads_release();
            runnable2.run();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        AbstractC10379bz0.m10865q(runnable, "task");
        try {
            Future submit = super.submit(C5937g.m27777a(runnable, new RunnableC0537I7(this, 1)), obj);
            AbstractC10379bz0.m10864p(submit, "{\n            super.subm…     }, result)\n        }");
            return submit;
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", "submit exception with result", e);
            return new FutureC5932b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder m17298a = AbstractC3251l.m17298a("submit error with result in ");
            m17298a.append(m27784a());
            m17298a.append(": ");
            m17298a.append(e2.getLocalizedMessage());
            String sb = m17298a.toString();
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", sb, e2);
            new OutOfMemory(sb).logErrorNoReturnValue$vungle_ads_release();
            return new FutureC5932b(null);
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        Callable m27780b;
        AbstractC10379bz0.m10865q(callable, "task");
        try {
            m27780b = C5937g.m27780b(callable, new C5939i(this));
            Future submit = super.submit(m27780b);
            AbstractC10379bz0.m10864p(submit, "override fun <T> submit(…Future<T>\n        }\n    }");
            return submit;
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28588b("VungleThreadPool", "submit exception callable: " + e);
            return new FutureC5932b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder m17298a = AbstractC3251l.m17298a("submit error callable in ");
            m17298a.append(m27784a());
            m17298a.append(": ");
            m17298a.append(e2.getLocalizedMessage());
            String sb = m17298a.toString();
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("VungleThreadPool", sb, e2);
            new OutOfMemory(sb).logErrorNoReturnValue$vungle_ads_release();
            return new FutureC5932b(null);
        }
    }
}
