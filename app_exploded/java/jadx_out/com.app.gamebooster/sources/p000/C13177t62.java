package p000;

import bolts.ExecutorException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: t62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13177t62 {

    /* renamed from: g */
    public static final ExecutorService f57547g;

    /* renamed from: h */
    public static final ExecutorC7559kp f57548h;

    /* renamed from: i */
    public static final C13177t62 f57549i;

    /* renamed from: j */
    public static final C13177t62 f57550j;

    /* renamed from: b */
    public boolean f57552b;

    /* renamed from: c */
    public boolean f57553c;

    /* renamed from: d */
    public Object f57554d;

    /* renamed from: e */
    public Exception f57555e;

    /* renamed from: a */
    public final Object f57551a = new Object();

    /* renamed from: f */
    public ArrayList f57556f = new ArrayList();

    static {
        C7633lp c7633lp = C7633lp.f51853d;
        f57547g = c7633lp.f51854a;
        f57548h = c7633lp.f51856c;
        ExecutorC8284v9 executorC8284v9 = C8350w9.f59553b.f59556a;
        new C13177t62((Boolean) null);
        f57549i = new C13177t62(Boolean.TRUE);
        f57550j = new C13177t62(Boolean.FALSE);
        new C13177t62(0);
    }

    public C13177t62() {
    }

    /* renamed from: a */
    public static C13177t62 m34573a(Callable callable, Executor executor) {
        C14213zX1 c14213zX1 = new C14213zX1(2);
        try {
            executor.execute(new RunnableC12529p80(c14213zX1, false, callable, 15));
        } catch (Exception e) {
            c14213zX1.m36328b(new ExecutorException(e));
        }
        return (C13177t62) c14213zX1.f61867a;
    }

    /* renamed from: b */
    public static C13177t62 m34574b(Exception exc) {
        C13177t62 c13177t62 = new C13177t62();
        synchronized (c13177t62.f57551a) {
            try {
                if (c13177t62.f57552b) {
                    throw new IllegalStateException("Cannot set the error on a completed task.");
                }
                c13177t62.f57552b = true;
                c13177t62.f57555e = exc;
                c13177t62.f57551a.notifyAll();
                c13177t62.m34577e();
                return c13177t62;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final Exception m34575c() {
        Exception exc;
        synchronized (this.f57551a) {
            exc = this.f57555e;
        }
        return exc;
    }

    /* renamed from: d */
    public final boolean m34576d() {
        boolean z;
        synchronized (this.f57551a) {
            z = m34575c() != null;
        }
        return z;
    }

    /* renamed from: e */
    public final void m34577e() {
        synchronized (this.f57551a) {
            Iterator it = this.f57556f.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC8557zF) it.next()).mo32223a(this);
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f57556f = null;
        }
    }

    /* renamed from: f */
    public final boolean m34578f() {
        synchronized (this.f57551a) {
            try {
                if (this.f57552b) {
                    return false;
                }
                this.f57552b = true;
                this.f57553c = true;
                this.f57551a.notifyAll();
                m34577e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final boolean m34579g(Object obj) {
        synchronized (this.f57551a) {
            try {
                if (this.f57552b) {
                    return false;
                }
                this.f57552b = true;
                this.f57554d = obj;
                this.f57551a.notifyAll();
                m34577e();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public C13177t62(Boolean bool) {
        m34579g(bool);
    }

    public C13177t62(int i) {
        m34578f();
    }
}
