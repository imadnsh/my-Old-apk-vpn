package p000;

import com.ironsource.C5126m4;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ye2 extends AbstractC8760Ca0 implements RunnableFuture {

    /* renamed from: b */
    public volatile AbstractRunnableC9026Gy0 f18740b;

    public Ye2(Callable callable) {
        this.f18740b = new Xe2(this, callable);
    }

    @Override // p000.AbstractC1657Z0
    public final void afterDone() {
        AbstractRunnableC9026Gy0 abstractRunnableC9026Gy0;
        super.afterDone();
        if (wasInterrupted() && (abstractRunnableC9026Gy0 = this.f18740b) != null) {
            abstractRunnableC9026Gy0.m2836c();
        }
        this.f18740b = null;
    }

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        AbstractRunnableC9026Gy0 abstractRunnableC9026Gy0 = this.f18740b;
        if (abstractRunnableC9026Gy0 == null) {
            return super.pendingToString();
        }
        return "task=[" + abstractRunnableC9026Gy0 + C5126m4.j.f36039e;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        AbstractRunnableC9026Gy0 abstractRunnableC9026Gy0 = this.f18740b;
        if (abstractRunnableC9026Gy0 != null) {
            abstractRunnableC9026Gy0.run();
        }
        this.f18740b = null;
    }
}
