package p000;

import com.applovin.impl.communicator.MessagingServiceImpl;
import com.app.gamebooster.turbomodule.eventdispatch.NativeEventDispatchModule;
import java.util.concurrent.ThreadFactory;

/* renamed from: cd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class ThreadFactoryC2030cd implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f22649a;

    public /* synthetic */ ThreadFactoryC2030cd(int i) {
        this.f22649a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread m12015a;
        Thread dispatchExecutor$lambda$3;
        switch (this.f22649a) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setPriority(1);
                return thread;
            case 1:
                m12015a = MessagingServiceImpl.m12015a(runnable);
                return m12015a;
            case 2:
                dispatchExecutor$lambda$3 = NativeEventDispatchModule.dispatchExecutor$lambda$3(runnable);
                return dispatchExecutor$lambda$3;
            default:
                Thread thread2 = new Thread(runnable, "OSOperationRepoScope");
                thread2.setDaemon(true);
                return thread2;
        }
    }
}
