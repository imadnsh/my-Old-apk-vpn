package p000;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: y62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13992y62 {

    /* renamed from: e */
    public static final HashMap f60906e = new HashMap();

    /* renamed from: f */
    public static final RejectedExecutionHandlerC13829x62 f60907f = new RejectedExecutionHandlerC13829x62();

    /* renamed from: a */
    public final String f60908a;

    /* renamed from: b */
    public final int f60909b;

    /* renamed from: c */
    public final int f60910c;

    /* renamed from: d */
    public final RejectedExecutionHandlerC13666w62 f60911d = new RejectedExecutionHandler() { // from class: w62
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            if (threadPoolExecutor.isShutdown()) {
                return;
            }
            C13992y62.this.m35984b("", true).execute(runnable);
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [w62] */
    public C13992y62(String str) {
        this.f60908a = str;
        QA1 qa1 = QA1.f12283b;
        JSONObject jSONObject = qa1.f12284a;
        this.f60909b = jSONObject != null ? jSONObject.optInt("android_task_executor_maximum_pool_size", 1) : 1;
        JSONObject jSONObject2 = qa1.f12284a;
        this.f60910c = jSONObject2 != null ? jSONObject2.optInt("android_task_executor_keep_alive_seconds", 3) : 3;
    }

    /* renamed from: e */
    public static void m35982e(String str) {
        HashMap hashMap = f60906e;
        synchronized (hashMap) {
            try {
                ExecutorService executorService = (ExecutorService) hashMap.get(str);
                if (executorService != null) {
                    executorService.shutdownNow();
                    hashMap.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final ExecutorService m35983a() {
        return m35984b("", this.f60909b <= 1);
    }

    /* renamed from: b */
    public final ExecutorService m35984b(String str, boolean z) {
        String m35985c = m35985c(str, z);
        HashMap hashMap = f60906e;
        synchronized (hashMap) {
            try {
                ExecutorService executorService = (ExecutorService) hashMap.get(m35985c);
                if (executorService != null) {
                    return executorService;
                }
                ThreadPoolExecutor m35986d = m35986d(z);
                hashMap.put(m35985c, m35986d);
                return m35986d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final String m35985c(String str, boolean z) {
        String str2 = this.f60908a;
        return z ? AbstractC8323vk.m35212w(str2, "TransactionalExecutor", str) : AbstractC8323vk.m35212w(str2, "Executor", str);
    }

    /* renamed from: d */
    public final ThreadPoolExecutor m35986d(boolean z) {
        if (z) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.setRejectedExecutionHandler(f60907f);
            return threadPoolExecutor;
        }
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, this.f60909b, this.f60910c, TimeUnit.SECONDS, new SynchronousQueue());
        threadPoolExecutor2.setRejectedExecutionHandler(this.f60911d);
        return threadPoolExecutor2;
    }

    /* renamed from: f */
    public final void m35987f() {
        HashMap hashMap = f60906e;
        synchronized (hashMap) {
            try {
                Iterator it = new ArrayList(hashMap.keySet()).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str.startsWith(this.f60908a)) {
                        m35982e(str);
                    } else {
                        f60906e.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
