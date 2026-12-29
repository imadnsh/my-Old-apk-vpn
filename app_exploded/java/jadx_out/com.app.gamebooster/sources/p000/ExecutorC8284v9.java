package p000;

import android.os.Handler;
import android.os.Looper;
import com.facebook.react.bridge.UiThreadUtil;
import com.ironsource.sdk.controller.InterfaceC5312f;
import java.util.concurrent.Executor;

/* renamed from: v9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ExecutorC8284v9 implements Executor {

    /* renamed from: a */
    public final /* synthetic */ int f58869a;

    public /* synthetic */ ExecutorC8284v9(int i) {
        this.f58869a = i;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f58869a) {
            case 0:
                new Handler(Looper.getMainLooper()).post(runnable);
                break;
            case 1:
                new Thread(runnable).start();
                break;
            case 2:
                AbstractC10992fl2.m29628f().post(runnable);
                break;
            case 3:
                runnable.run();
                break;
            case 4:
                AbstractC10379bz0.m10865q(runnable, InterfaceC5312f.b.f37475g);
                runnable.run();
                break;
            case 5:
                AbstractC10379bz0.m10865q(runnable, InterfaceC5312f.b.f37475g);
                UiThreadUtil.runOnUiThread(runnable);
                break;
            case 6:
                AbstractC10379bz0.m10865q(runnable, InterfaceC5312f.b.f37475g);
                if (!UiThreadUtil.isOnUiThread()) {
                    UiThreadUtil.runOnUiThread(runnable);
                    break;
                } else {
                    runnable.run();
                    break;
                }
            default:
                runnable.run();
                break;
        }
    }
}
