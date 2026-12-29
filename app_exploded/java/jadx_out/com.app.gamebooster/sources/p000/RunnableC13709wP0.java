package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.KotlinNullPointerException;

/* renamed from: wP0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC13709wP0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59712a = 1;

    /* renamed from: b */
    public final ListenableFuture f59713b;

    /* renamed from: c */
    public final C7770nu f59714c;

    public RunnableC13709wP0(C7770nu c7770nu, ListenableFuture listenableFuture) {
        this.f59714c = c7770nu;
        this.f59713b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f59712a) {
            case 0:
                C7770nu c7770nu = this.f59714c;
                try {
                    c7770nu.resumeWith(this.f59713b.get());
                    return;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        cause = th;
                    }
                    if (th instanceof CancellationException) {
                        c7770nu.mo30169j(cause);
                        return;
                    } else {
                        c7770nu.resumeWith(AbstractC13426uh0.m34972o(cause));
                        return;
                    }
                }
            default:
                ListenableFuture listenableFuture = this.f59713b;
                boolean isCancelled = listenableFuture.isCancelled();
                C7770nu c7770nu2 = this.f59714c;
                if (isCancelled) {
                    c7770nu2.mo30169j(null);
                    return;
                }
                try {
                    c7770nu2.resumeWith(AbstractC1658Z1.getUninterruptibly(listenableFuture));
                    return;
                } catch (ExecutionException e) {
                    Throwable cause2 = e.getCause();
                    if (cause2 != null) {
                        c7770nu2.resumeWith(AbstractC13426uh0.m34972o(cause2));
                        return;
                    } else {
                        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
                        AbstractC10379bz0.m10840W(kotlinNullPointerException, AbstractC10379bz0.class.getName());
                        throw kotlinNullPointerException;
                    }
                }
        }
    }

    public RunnableC13709wP0(ListenableFuture listenableFuture, C7770nu c7770nu) {
        AbstractC10379bz0.m10866r(listenableFuture, "futureToObserve");
        this.f59713b = listenableFuture;
        this.f59714c = c7770nu;
    }
}
