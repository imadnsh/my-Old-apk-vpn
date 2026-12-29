package p000;

import com.adjust.sdk.AdjustFactory;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: eV1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RejectedExecutionHandlerC10785eV1 implements RejectedExecutionHandler {

    /* renamed from: a */
    public final /* synthetic */ int f44140a;

    /* renamed from: b */
    public final /* synthetic */ String f44141b;

    public /* synthetic */ RejectedExecutionHandlerC10785eV1(String str, int i) {
        this.f44140a = i;
        this.f44141b = str;
    }

    @Override // java.util.concurrent.RejectedExecutionHandler
    public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        switch (this.f44140a) {
            case 0:
                AdjustFactory.getLogger().warn("Runnable [%s] rejected from [%s] ", runnable.toString(), this.f44141b);
                break;
            default:
                AdjustFactory.getLogger().warn("Runnable [%s] rejected from [%s] ", runnable.toString(), this.f44141b);
                break;
        }
    }
}
