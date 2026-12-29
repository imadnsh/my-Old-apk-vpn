package p000;

import com.google.android.gms.tasks.TaskCompletionSource;

/* renamed from: hC2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractRunnableC11236hC2 implements Runnable {

    /* renamed from: a */
    public final TaskCompletionSource f46163a;

    public AbstractRunnableC11236hC2() {
        this.f46163a = null;
    }

    /* renamed from: a */
    public abstract void mo7594a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            mo7594a();
        } catch (Exception e) {
            TaskCompletionSource taskCompletionSource = this.f46163a;
            if (taskCompletionSource != null) {
                taskCompletionSource.trySetException(e);
            }
        }
    }

    public AbstractRunnableC11236hC2(TaskCompletionSource taskCompletionSource) {
        this.f46163a = taskCompletionSource;
    }
}
