package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: mC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractRunnableC12051mC2 implements Runnable {

    /* renamed from: a */
    public final TaskCompletionSource f52202a;

    public AbstractRunnableC12051mC2() {
        this.f52202a = null;
    }

    /* renamed from: a */
    public abstract void mo31889a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo31889a();
        } catch (Exception e) {
            TaskCompletionSource taskCompletionSource = this.f52202a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(e);
            }
        }
    }

    public AbstractRunnableC12051mC2(TaskCompletionSource taskCompletionSource) {
        this.f52202a = taskCompletionSource;
    }
}
