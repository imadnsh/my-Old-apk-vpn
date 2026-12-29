package p000;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* renamed from: h2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractRunnableC6668h2 extends AbstractC8760Ca0 implements Runnable {

    /* renamed from: d */
    public static final /* synthetic */ int f45991d = 0;

    /* renamed from: b */
    public ListenableFuture f45992b;

    /* renamed from: c */
    public Object f45993c;

    public AbstractRunnableC6668h2(ListenableFuture listenableFuture, Object obj) {
        listenableFuture.getClass();
        this.f45992b = listenableFuture;
        obj.getClass();
        this.f45993c = obj;
    }

    @Override // p000.AbstractC1657Z0
    public final void afterDone() {
        maybePropagateCancellationTo(this.f45992b);
        this.f45992b = null;
        this.f45993c = null;
    }

    /* renamed from: h */
    public abstract Object mo29276h(Object obj, Object obj2);

    /* renamed from: i */
    public abstract void mo29277i(Object obj);

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        String str;
        ListenableFuture listenableFuture = this.f45992b;
        Object obj = this.f45993c;
        String pendingToString = super.pendingToString();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = "";
        }
        if (obj == null) {
            if (pendingToString != null) {
                return AbstractC0804Lz.m4593j(str, pendingToString);
            }
            return null;
        }
        return str + "function=[" + obj + C5126m4.j.f36039e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f45992b;
        Object obj = this.f45993c;
        if ((isCancelled() | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.f45992b = null;
        if (listenableFuture.isCancelled()) {
            setFuture(listenableFuture);
            return;
        }
        try {
            try {
                Object mo29276h = mo29276h(obj, AbstractC12931rf0.m33867b(listenableFuture));
                this.f45993c = null;
                mo29277i(mo29276h);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    setException(th);
                } finally {
                    this.f45993c = null;
                }
            }
        } catch (Error e) {
            setException(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            setException(e2.getCause());
        } catch (Exception e3) {
            setException(e3);
        }
    }
}
