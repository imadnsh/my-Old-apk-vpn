package p000;

import android.os.Handler;
import android.view.Choreographer;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.HandlerWrapper;
import java.util.concurrent.Executor;

/* renamed from: uC */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class ExecutorC8221uC implements Executor {

    /* renamed from: a */
    public final /* synthetic */ int f58276a;

    /* renamed from: b */
    public final /* synthetic */ Object f58277b;

    public /* synthetic */ ExecutorC8221uC(Object obj, int i) {
        this.f58276a = i;
        this.f58277b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f58276a) {
            case 0:
                ((HandlerWrapper) this.f58277b).post(runnable);
                break;
            case 1:
                ((Handler) this.f58277b).post(runnable);
                break;
            case 2:
                ((SimpleBasePlayer) this.f58277b).postOrRunOnApplicationHandler(runnable);
                break;
            default:
                ((Choreographer) this.f58277b).postFrameCallback(new ChoreographerFrameCallbackC1763ad(runnable, 1));
                break;
        }
    }
}
