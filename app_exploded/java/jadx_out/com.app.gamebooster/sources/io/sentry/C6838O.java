package io.sentry;

import io.sentry.util.C7385a;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.CallableC7767nr;

/* renamed from: io.sentry.O */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6838O {

    /* renamed from: i */
    public static volatile C6838O f47500i;

    /* renamed from: a */
    public final long f47502a;

    /* renamed from: b */
    public volatile String f47503b;

    /* renamed from: c */
    public volatile long f47504c;

    /* renamed from: d */
    public final AtomicBoolean f47505d;

    /* renamed from: e */
    public final CallableC6830M f47506e;

    /* renamed from: f */
    public final ThreadPoolExecutor f47507f;

    /* renamed from: g */
    public static final long f47498g = TimeUnit.HOURS.toMillis(5);

    /* renamed from: h */
    public static final long f47499h = TimeUnit.SECONDS.toMillis(1);

    /* renamed from: j */
    public static final C7385a f47501j = new C7385a();

    public C6838O() {
        CallableC6830M callableC6830M = new CallableC6830M(0);
        this.f47505d = new AtomicBoolean(false);
        this.f47502a = f47498g;
        this.f47506e = callableC6830M;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC6834N(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f47507f = threadPoolExecutor;
        m30587b();
    }

    /* renamed from: a */
    public static C6838O m30586a() {
        if (f47500i == null) {
            C7385a c7385a = f47501j;
            c7385a.m31259c();
            try {
                if (f47500i == null) {
                    f47500i = new C6838O();
                }
                c7385a.close();
            } catch (Throwable th) {
                try {
                    c7385a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return f47500i;
    }

    /* renamed from: b */
    public final void m30587b() {
        try {
            this.f47507f.submit(new CallableC7767nr(this, 10)).get(f47499h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f47504c = TimeUnit.SECONDS.toMillis(1L) + System.currentTimeMillis();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            this.f47504c = TimeUnit.SECONDS.toMillis(1L) + System.currentTimeMillis();
        }
    }
}
