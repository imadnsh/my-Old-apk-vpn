package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: W1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1462W1 implements Runnable {

    /* renamed from: a */
    public final AbstractC1658Z1 f16643a;

    /* renamed from: b */
    public final ListenableFuture f16644b;

    public RunnableC1462W1(AbstractC1658Z1 abstractC1658Z1, ListenableFuture listenableFuture) {
        this.f16643a = abstractC1658Z1;
        this.f16644b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f16643a.value != this) {
            return;
        }
        if (AbstractC1658Z1.ATOMIC_HELPER.mo5846b(this.f16643a, this, AbstractC1658Z1.getFutureValue(this.f16644b))) {
            AbstractC1658Z1.complete(this.f16643a);
        }
    }
}
