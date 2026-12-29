package p000;

import com.adjust.sdk.AdjustFactory;
import com.speedchecker.android.sdk.Public.EDebug;
import java.lang.Thread;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V92 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final /* synthetic */ int f16106a;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        switch (this.f16106a) {
            case 0:
                AdjustFactory.getLogger().error("Thread [%s] with error [%s]", thread.getName(), th.getMessage());
                break;
            default:
                EDebug.m27041l(th, "@@@ -> SDK uncaughtException");
                System.exit(2);
                break;
        }
    }
}
