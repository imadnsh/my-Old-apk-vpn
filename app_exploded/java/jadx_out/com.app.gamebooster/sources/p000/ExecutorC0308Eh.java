package p000;

import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import java.util.concurrent.Executor;

/* renamed from: Eh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class ExecutorC0308Eh implements Executor {

    /* renamed from: a */
    public final /* synthetic */ int f3562a;

    public /* synthetic */ ExecutorC0308Eh(int i) {
        this.f3562a = i;
    }

    /* renamed from: a */
    private final void m1945a(Runnable runnable) {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f3562a) {
            case 0:
                C0373Fh.m2337e0().f4461p.f14688q.execute(runnable);
                break;
            case 1:
                break;
            case 2:
                runnable.run();
                break;
            case 3:
                ReactInstanceManagerInspectorTarget.mHybridData$lambda$0(runnable);
                break;
            default:
                AppLovinSdkUtils.runOnUiThread(runnable);
                break;
        }
    }
}
