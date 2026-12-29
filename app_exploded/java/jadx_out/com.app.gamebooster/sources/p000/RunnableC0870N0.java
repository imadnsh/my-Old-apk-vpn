package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: N0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC0870N0 implements Runnable {

    /* renamed from: a */
    public final C12246nS1 f9820a;

    /* renamed from: b */
    public final ListenableFuture f9821b;

    public RunnableC0870N0(C12246nS1 c12246nS1, ListenableFuture listenableFuture) {
        this.f9820a = c12246nS1;
        this.f9821b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f9820a.f19765a != this) {
            return;
        }
        if (AbstractC1724a1.f19763f.mo2955l(this.f9820a, this, AbstractC1724a1.m9107e(this.f9821b))) {
            AbstractC1724a1.m9104b(this.f9820a);
        }
    }
}
