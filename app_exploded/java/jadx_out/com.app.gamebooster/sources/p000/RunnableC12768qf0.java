package p000;

import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C5126m4;

/* renamed from: qf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC12768qf0 extends AbstractC1137R0 implements Runnable {

    /* renamed from: a */
    public ListenableFuture f55707a;

    @Override // p000.AbstractC1657Z0
    public final void afterDone() {
        this.f55707a = null;
    }

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        ListenableFuture listenableFuture = this.f55707a;
        if (listenableFuture == null) {
            return null;
        }
        return "delegate=[" + listenableFuture + C5126m4.j.f36039e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f55707a;
        if (listenableFuture != null) {
            setFuture(listenableFuture);
        }
    }
}
