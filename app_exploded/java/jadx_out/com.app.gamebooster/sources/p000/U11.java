package p000;

import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U11 extends AbstractC1137R0 implements Runnable {

    /* renamed from: a */
    public final Runnable f15146a;

    public U11(Runnable runnable) {
        runnable.getClass();
        this.f15146a = runnable;
    }

    @Override // p000.AbstractC1657Z0
    public final String pendingToString() {
        return "task=[" + this.f15146a + C5126m4.j.f36039e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f15146a.run();
        } catch (Throwable th) {
            setException(th);
            throw th;
        }
    }
}
