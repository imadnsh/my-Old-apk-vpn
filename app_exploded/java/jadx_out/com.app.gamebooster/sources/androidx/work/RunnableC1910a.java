package androidx.work;

/* renamed from: androidx.work.a */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC1910a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Worker f21506a;

    public RunnableC1910a(Worker worker) {
        this.f21506a = worker;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Worker worker = this.f21506a;
        try {
            worker.mFuture.m32702h(worker.doWork());
        } catch (Throwable th) {
            worker.mFuture.m32703i(th);
        }
    }
}
