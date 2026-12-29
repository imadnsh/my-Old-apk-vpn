package p000;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class BP0 {
    private Context mAppContext;
    private volatile int mStopReason = -256;
    private boolean mUsed;
    private WorkerParameters mWorkerParams;

    public BP0(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f21501f;
    }

    public ListenableFuture getForegroundInfoAsync() {
        C12246nS1 c12246nS1 = new C12246nS1();
        c12246nS1.m32703i(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return c12246nS1;
    }

    public final UUID getId() {
        return this.mWorkerParams.f21496a;
    }

    public final C8093sJ getInputData() {
        return this.mWorkerParams.f21497b;
    }

    public final Network getNetwork() {
        return (Network) this.mWorkerParams.f21499d.f54708d;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.f21500e;
    }

    public final int getStopReason() {
        return this.mStopReason;
    }

    public final Set<String> getTags() {
        return this.mWorkerParams.f21498c;
    }

    public InterfaceC13503v62 getTaskExecutor() {
        return this.mWorkerParams.f21502g;
    }

    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.f21499d.f54706b;
    }

    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.f21499d.f54707c;
    }

    public AbstractC14283zv2 getWorkerFactory() {
        return this.mWorkerParams.f21503h;
    }

    public final boolean isStopped() {
        return this.mStopReason != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    public void onStopped() {
    }

    public final ListenableFuture setForegroundAsync(C13574vc0 c13574vc0) {
        Su2 su2 = this.mWorkerParams.f21505j;
        Context applicationContext = getApplicationContext();
        UUID id = getId();
        su2.getClass();
        C12246nS1 c12246nS1 = new C12246nS1();
        su2.f14226a.m35079a(new Ru2(su2, c12246nS1, id, c13574vc0, applicationContext));
        return c12246nS1;
    }

    public ListenableFuture setProgressAsync(C8093sJ c8093sJ) {
        C11674jv2 c11674jv2 = this.mWorkerParams.f21504i;
        getApplicationContext();
        UUID id = getId();
        c11674jv2.getClass();
        C12246nS1 c12246nS1 = new C12246nS1();
        c11674jv2.f50491b.m35079a(new RunnableC0863Mu(c11674jv2, id, c8093sJ, c12246nS1, 4));
        return c12246nS1;
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract ListenableFuture startWork();

    public final void stop(int i) {
        this.mStopReason = i;
        onStopped();
    }
}
