package p000;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: lp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7633lp {

    /* renamed from: d */
    public static final C7633lp f51853d = new C7633lp();

    /* renamed from: a */
    public final ExecutorService f51854a;

    /* renamed from: b */
    public final ScheduledExecutorService f51855b;

    /* renamed from: c */
    public final ExecutorC7559kp f51856c;

    public C7633lp() {
        ExecutorService executorService;
        String property = System.getProperty("java.runtime.name");
        if (property == null ? false : property.toLowerCase(Locale.US).contains("android")) {
            C8350w9 c8350w9 = C8350w9.f59553b;
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(C8350w9.f59554c, C8350w9.f59555d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            executorService = threadPoolExecutor;
        } else {
            executorService = Executors.newCachedThreadPool();
        }
        this.f51854a = executorService;
        this.f51855b = Executors.newSingleThreadScheduledExecutor();
        ExecutorC7559kp executorC7559kp = new ExecutorC7559kp();
        executorC7559kp.f51167b = new ThreadLocal();
        this.f51856c = executorC7559kp;
    }
}
