package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* renamed from: rf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC12931rf0 {
    /* renamed from: a */
    public static C0667K m33866a(ListenableFuture listenableFuture, Class cls, InterfaceC0245Di interfaceC0245Di, Executor executor) {
        int i = AbstractRunnableC0805M.f9092e;
        C0667K c0667k = new C0667K(listenableFuture, cls, interfaceC0245Di);
        listenableFuture.addListener(c0667k, H02.m2918S(executor, c0667k));
        return c0667k;
    }

    /* renamed from: b */
    public static Object m33867b(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(AbstractC14007yB2.m36007K("Future was expected to be done: %s", future));
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* renamed from: c */
    public static C10358bs0 m33868c(Exception exc) {
        exc.getClass();
        C10358bs0 c10358bs0 = new C10358bs0();
        c10358bs0.setException(exc);
        return c10358bs0;
    }

    /* renamed from: d */
    public static C10522cs0 m33869d(Object obj) {
        return obj == null ? C10522cs0.f42856b : new C10522cs0(obj);
    }

    /* renamed from: e */
    public static ListenableFuture m33870e(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        RunnableC12768qf0 runnableC12768qf0 = new RunnableC12768qf0();
        runnableC12768qf0.f55707a = listenableFuture;
        listenableFuture.addListener(runnableC12768qf0, EnumC1490WT.f16950a);
        return runnableC12768qf0;
    }

    /* renamed from: f */
    public static C6602g2 m33871f(ListenableFuture listenableFuture, InterfaceC8824De0 interfaceC8824De0, Executor executor) {
        int i = AbstractRunnableC6668h2.f45991d;
        interfaceC8824De0.getClass();
        C6602g2 c6602g2 = new C6602g2(listenableFuture, interfaceC8824De0);
        listenableFuture.addListener(c6602g2, H02.m2918S(executor, c6602g2));
        return c6602g2;
    }

    /* renamed from: g */
    public static C6538f2 m33872g(ListenableFuture listenableFuture, InterfaceC0245Di interfaceC0245Di, Executor executor) {
        int i = AbstractRunnableC6668h2.f45991d;
        executor.getClass();
        C6538f2 c6538f2 = new C6538f2(listenableFuture, interfaceC0245Di);
        listenableFuture.addListener(c6538f2, H02.m2918S(executor, c6538f2));
        return c6538f2;
    }
}
