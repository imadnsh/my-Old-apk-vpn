package p000;

import android.os.Process;
import io.sentry.android.core.AbstractC6925S;

/* renamed from: U3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1332U3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f15154a;

    /* renamed from: b */
    public final Runnable f15155b;

    public /* synthetic */ RunnableC1332U3(Runnable runnable, int i) {
        this.f15154a = i;
        this.f15155b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f15154a) {
            case 0:
                Process.setThreadPriority(10);
                this.f15155b.run();
                break;
            case 1:
                try {
                    this.f15155b.run();
                    break;
                } catch (Exception e) {
                    AbstractC13019s81.m34123x("Executor", "Background execution failure.", e);
                    return;
                }
            case 2:
                this.f15155b.run();
                break;
            default:
                try {
                    this.f15155b.run();
                    break;
                } catch (RuntimeException e2) {
                    AbstractC6925S.m30752i("ServiceConnMgrImpl", "error caused by ", e2);
                }
        }
    }

    public String toString() {
        switch (this.f15154a) {
            case 2:
                return this.f15155b.toString();
            default:
                return super.toString();
        }
    }
}
