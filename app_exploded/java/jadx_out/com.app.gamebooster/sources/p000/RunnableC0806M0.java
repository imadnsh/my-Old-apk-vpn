package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: M0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0806M0 implements Runnable {

    /* renamed from: a */
    public final AbstractC1657Z0 f9096a;

    /* renamed from: b */
    public final ListenableFuture f9097b;

    public RunnableC0806M0(AbstractC1657Z0 abstractC1657Z0, ListenableFuture listenableFuture) {
        this.f9096a = abstractC1657Z0;
        this.f9097b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object m8783f;
        AbstractC1657Z0 abstractC1657Z0 = this.f9096a;
        obj = abstractC1657Z0.value;
        if (obj != this) {
            return;
        }
        m8783f = AbstractC1657Z0.m8783f(this.f9097b);
        if (AbstractC1657Z0.ATOMIC_HELPER.mo415b(abstractC1657Z0, this, m8783f)) {
            AbstractC1657Z0.m8780c(abstractC1657Z0, false);
        }
    }
}
