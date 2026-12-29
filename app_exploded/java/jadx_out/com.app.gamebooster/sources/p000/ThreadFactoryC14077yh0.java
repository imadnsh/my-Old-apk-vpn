package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: yh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ThreadFactoryC14077yh0 implements ThreadFactory {

    /* renamed from: a */
    public final ThreadFactoryC1395V3 f61333a;

    /* renamed from: b */
    public final String f61334b;

    /* renamed from: c */
    public final C10381bz2 f61335c;

    /* renamed from: d */
    public final boolean f61336d;

    /* renamed from: e */
    public final AtomicInteger f61337e;

    public ThreadFactoryC14077yh0(ThreadFactoryC1395V3 threadFactoryC1395V3, String str, boolean z) {
        C10381bz2 c10381bz2 = C10381bz2.f22193e;
        this.f61337e = new AtomicInteger();
        this.f61333a = threadFactoryC1395V3;
        this.f61334b = str;
        this.f61335c = c10381bz2;
        this.f61336d = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        RunnableC12529p80 runnableC12529p80 = new RunnableC12529p80(1, this, runnable);
        this.f61333a.getClass();
        C13915xh0 c13915xh0 = new C13915xh0(runnableC12529p80);
        c13915xh0.setName("glide-" + this.f61334b + "-thread-" + this.f61337e.getAndIncrement());
        return c13915xh0;
    }
}
