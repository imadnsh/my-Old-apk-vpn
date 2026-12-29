package p000;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class QU0 {

    /* renamed from: e */
    public static final Executor f12494e;

    /* renamed from: a */
    public final LinkedHashSet f12495a = new LinkedHashSet(1);

    /* renamed from: b */
    public final LinkedHashSet f12496b = new LinkedHashSet(1);

    /* renamed from: c */
    public final Handler f12497c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public volatile OU0 f12498d = null;

    static {
        if ("true".equals(System.getProperty("lottie.testing.directExecutor"))) {
            f12494e = new ExecutorC0308Eh(2);
        } else {
            f12494e = Executors.newCachedThreadPool(new RU0());
        }
    }

    public QU0(C13393uU0 c13393uU0) {
        m6042d(new OU0(c13393uU0));
    }

    /* renamed from: a */
    public final synchronized void m6039a(MU0 mu0) {
        Throwable th;
        try {
            OU0 ou0 = this.f12498d;
            if (ou0 != null && (th = ou0.f10913b) != null) {
                mu0.onResult(th);
            }
            this.f12496b.add(mu0);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: b */
    public final synchronized void m6040b(MU0 mu0) {
        C13393uU0 c13393uU0;
        try {
            OU0 ou0 = this.f12498d;
            if (ou0 != null && (c13393uU0 = ou0.f10912a) != null) {
                mu0.onResult(c13393uU0);
            }
            this.f12495a.add(mu0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: c */
    public final void m6041c() {
        OU0 ou0 = this.f12498d;
        if (ou0 == null) {
            return;
        }
        C13393uU0 c13393uU0 = ou0.f10912a;
        if (c13393uU0 != null) {
            synchronized (this) {
                Iterator it = new ArrayList(this.f12495a).iterator();
                while (it.hasNext()) {
                    ((MU0) it.next()).onResult(c13393uU0);
                }
            }
            return;
        }
        Throwable th = ou0.f10913b;
        synchronized (this) {
            ArrayList arrayList = new ArrayList(this.f12496b);
            if (arrayList.isEmpty()) {
                AS0.m178c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((MU0) it2.next()).onResult(th);
            }
        }
    }

    /* renamed from: d */
    public final void m6042d(OU0 ou0) {
        if (this.f12498d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f12498d = ou0;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m6041c();
        } else {
            this.f12497c.post(new RunnableC1027PP(this, 29));
        }
    }

    public QU0(Callable callable, boolean z) {
        if (z) {
            try {
                m6042d((OU0) callable.call());
                return;
            } catch (Throwable th) {
                m6042d(new OU0(th));
                return;
            }
        }
        Executor executor = f12494e;
        PU0 pu0 = new PU0(callable);
        pu0.f11595b = this;
        executor.execute(pu0);
    }
}
