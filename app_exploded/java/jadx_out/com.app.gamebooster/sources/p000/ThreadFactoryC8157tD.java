package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: tD */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ThreadFactoryC8157tD implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f57622a = new AtomicInteger(0);

    /* renamed from: b */
    public final /* synthetic */ boolean f57623b;

    public ThreadFactoryC8157tD(boolean z) {
        this.f57623b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AbstractC10379bz0.m10865q(runnable, "runnable");
        StringBuilder m35205p = AbstractC8323vk.m35205p(this.f57623b ? "WM.task-" : "androidx.work-");
        m35205p.append(this.f57622a.incrementAndGet());
        return new Thread(runnable, m35205p.toString());
    }
}
