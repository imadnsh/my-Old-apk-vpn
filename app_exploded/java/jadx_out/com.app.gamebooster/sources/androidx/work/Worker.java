package androidx.work;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import p000.AP0;
import p000.BP0;
import p000.C12246nS1;
import p000.C13574vc0;
import p000.RunnableC12529p80;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class Worker extends BP0 {
    C12246nS1 mFuture;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract AP0 doWork();

    public C13574vc0 getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override // p000.BP0
    public ListenableFuture getForegroundInfoAsync() {
        C12246nS1 c12246nS1 = new C12246nS1();
        getBackgroundExecutor().execute(new RunnableC12529p80(20, this, c12246nS1));
        return c12246nS1;
    }

    @Override // p000.BP0
    public final ListenableFuture startWork() {
        this.mFuture = new C12246nS1();
        getBackgroundExecutor().execute(new RunnableC1910a(this));
        return this.mFuture;
    }
}
