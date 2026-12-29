package p000;

import java.util.concurrent.Executor;

/* renamed from: GU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ExecutorC0431GU implements Executor {

    /* renamed from: a */
    public final AbstractC0685KG f5023a;

    public ExecutorC0431GU(AbstractC0685KG abstractC0685KG) {
        this.f5023a = abstractC0685KG;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        AbstractC0685KG abstractC0685KG = this.f5023a;
        C12505p00 c12505p00 = C12505p00.f54523a;
        if (AbstractC12602pe0.m33347V(abstractC0685KG, c12505p00)) {
            AbstractC12602pe0.m33346U(abstractC0685KG, c12505p00, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f5023a.toString();
    }
}
