package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: co */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ExecutorC2042co implements Executor {

    /* renamed from: a */
    public final /* synthetic */ int f22779a;

    /* renamed from: b */
    public final Handler f22780b;

    public /* synthetic */ ExecutorC2042co(Handler handler, int i) {
        this.f22779a = i;
        this.f22780b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f22779a) {
            case 0:
                this.f22780b.post(runnable);
                return;
            case 1:
                this.f22780b.post(runnable);
                return;
            case 2:
                runnable.getClass();
                Handler handler = this.f22780b;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            default:
                runnable.getClass();
                Handler handler2 = this.f22780b;
                if (handler2.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler2 + " is shutting down");
        }
    }

    public ExecutorC2042co(int i) {
        this.f22779a = i;
        switch (i) {
            case 1:
                this.f22780b = new Handler(Looper.getMainLooper());
                break;
            default:
                this.f22780b = new Handler(Looper.getMainLooper());
                break;
        }
    }
}
