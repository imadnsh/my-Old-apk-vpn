package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RU0 implements ThreadFactory {

    /* renamed from: d */
    public static final AtomicInteger f13139d = new AtomicInteger(1);

    /* renamed from: a */
    public final ThreadGroup f13140a;

    /* renamed from: b */
    public final AtomicInteger f13141b = new AtomicInteger(1);

    /* renamed from: c */
    public final String f13142c;

    public RU0() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f13140a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f13142c = "lottie-" + f13139d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f13140a, runnable, this.f13142c + this.f13141b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
