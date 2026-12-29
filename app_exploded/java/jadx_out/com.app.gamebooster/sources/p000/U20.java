package p000;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U20 extends T20 implements InterfaceC0160CQ {

    /* renamed from: b */
    public final Executor f15150b;

    public U20(Executor executor) {
        Method method;
        this.f15150b = executor;
        Method method2 = AbstractC6481eD.f43890a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC6481eD.f43890a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // p000.InterfaceC0160CQ
    /* renamed from: M */
    public final InterfaceC1167RU mo1180M(long j, Runnable runnable, InterfaceC0481HG interfaceC0481HG) {
        Executor executor = this.f15150b;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                AbstractC13426uh0.m34967j(interfaceC0481HG, AbstractC0492HP.m3120b("The task was rejected", e));
            }
        }
        return scheduledFuture != null ? new C1099QU(scheduledFuture) : RunnableC6625gO.f45570i.mo1180M(j, runnable, interfaceC0481HG);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f15150b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof U20) && ((U20) obj).f15150b == this.f15150b;
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        try {
            this.f15150b.execute(runnable);
        } catch (RejectedExecutionException e) {
            AbstractC13426uh0.m34967j(interfaceC0481HG, AbstractC0492HP.m3120b("The task was rejected", e));
            C0027AP c0027ap = AbstractC0624JU.f7176a;
            ExecutorC0554IO.f6345b.mo3536g0(interfaceC0481HG, runnable);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f15150b);
    }

    @Override // p000.T20
    /* renamed from: k0 */
    public final Executor mo3539k0() {
        return this.f15150b;
    }

    @Override // p000.InterfaceC0160CQ
    /* renamed from: p */
    public final void mo1181p(long j, C7770nu c7770nu) {
        Executor executor = this.f15150b;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            RunnableC12529p80 runnableC12529p80 = new RunnableC12529p80(this, false, c7770nu, 9);
            InterfaceC0481HG interfaceC0481HG = c7770nu.f53604e;
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnableC12529p80, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                AbstractC13426uh0.m34967j(interfaceC0481HG, AbstractC0492HP.m3120b("The task was rejected", e));
            }
        }
        if (scheduledFuture != null) {
            c7770nu.m32866w(new C6461du(scheduledFuture, 0));
        } else {
            RunnableC6625gO.f45570i.mo1181p(j, c7770nu);
        }
    }

    @Override // p000.AbstractC0685KG
    public final String toString() {
        return this.f15150b.toString();
    }
}
