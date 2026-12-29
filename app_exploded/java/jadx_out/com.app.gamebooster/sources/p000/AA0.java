package p000;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AA0 implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f93a = 0;

    /* renamed from: b */
    public final AtomicInteger f94b = new AtomicInteger(1);

    /* renamed from: c */
    public final Object f95c;

    public AA0(String str) {
        this.f95c = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f93a) {
            case 0:
                return new Thread(runnable, "JavaScriptSandbox Thread #" + this.f94b.getAndIncrement());
            default:
                String str = (String) this.f95c;
                AbstractC10379bz0.m10865q(runnable, "runnable");
                return new Thread(new RunnableC10383c01(15, this, runnable), str + "-" + this.f94b.getAndIncrement());
        }
    }

    public AA0(CA0 ca0) {
        this.f95c = ca0;
    }
}
