package p000;

import com.adjust.sdk.ILogger;
import com.adjust.sdk.PackageHandler;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Yj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC9969Yj1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18799a;

    /* renamed from: b */
    public final /* synthetic */ PackageHandler f18800b;

    public /* synthetic */ RunnableC9969Yj1(PackageHandler packageHandler, int i) {
        this.f18799a = i;
        this.f18800b = packageHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ILogger iLogger;
        AtomicBoolean atomicBoolean;
        ILogger iLogger2;
        AtomicBoolean atomicBoolean2;
        switch (this.f18799a) {
            case 0:
                this.f18800b.initI();
                break;
            case 1:
                this.f18800b.sendFirstI();
                break;
            case 2:
                PackageHandler packageHandler = this.f18800b;
                iLogger = packageHandler.logger;
                iLogger.verbose("Package handler can send", new Object[0]);
                atomicBoolean = packageHandler.isSending;
                atomicBoolean.set(false);
                packageHandler.sendFirstPackage();
                break;
            case 3:
                this.f18800b.flushI();
                break;
            default:
                PackageHandler packageHandler2 = this.f18800b;
                iLogger2 = packageHandler2.logger;
                iLogger2.verbose("Package handler finished waiting to continue", new Object[0]);
                atomicBoolean2 = packageHandler2.isSending;
                atomicBoolean2.set(false);
                packageHandler2.sendFirstPackage();
                break;
        }
    }
}
