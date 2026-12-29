package p000;

import java.util.concurrent.ThreadFactory;

/* renamed from: V3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ThreadFactoryC1395V3 implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f16011a;

    public /* synthetic */ ThreadFactoryC1395V3(int i) {
        this.f16011a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f16011a) {
            case 0:
                return new Thread(new RunnableC1332U3(runnable, 0), "glide-active-resources");
            case 1:
                return new C13915xh0(runnable);
            default:
                return new C12553pH1(runnable);
        }
    }
}
