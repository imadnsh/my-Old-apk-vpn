package p000;

import com.facebook.react.runtime.internal.bolts.ExecutorException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* renamed from: r62, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12851r62 implements A62 {

    /* renamed from: g */
    public static final C12851r62 f55951g = new C12851r62((Boolean) null);

    /* renamed from: h */
    public static final C12851r62 f55952h = new C12851r62(Boolean.TRUE);

    /* renamed from: i */
    public static final C12851r62 f55953i = new C12851r62(Boolean.FALSE);

    /* renamed from: j */
    public static final C12851r62 f55954j = new C12851r62(0);

    /* renamed from: b */
    public boolean f55956b;

    /* renamed from: c */
    public boolean f55957c;

    /* renamed from: d */
    public Object f55958d;

    /* renamed from: e */
    public Exception f55959e;

    /* renamed from: a */
    public final Object f55955a = new Object();

    /* renamed from: f */
    public final ArrayList f55960f = new ArrayList();

    public C12851r62() {
    }

    /* renamed from: a */
    public static C12851r62 m33761a(C12851r62 c12851r62, InterfaceC8425xF interfaceC8425xF) {
        boolean z;
        ExecutorC8284v9 executorC8284v9 = U51.f15182d;
        c12851r62.getClass();
        C13340u62 c13340u62 = new C13340u62();
        synchronized (c12851r62.f55955a) {
            synchronized (c12851r62.f55955a) {
                z = c12851r62.f55956b;
            }
            if (!z) {
                c12851r62.f55960f.add(new C12033m62(c13340u62, interfaceC8425xF, executorC8284v9, 1));
            }
        }
        if (z) {
            try {
                executorC8284v9.execute(new RunnableC12688q62(interfaceC8425xF, c12851r62, c13340u62, 0));
            } catch (Exception e) {
                c13340u62.m34851d(new ExecutorException(e));
            }
        }
        return (C12851r62) c13340u62.f58202a;
    }

    /* renamed from: b */
    public final C12851r62 m33762b(InterfaceC8425xF interfaceC8425xF, Executor executor) {
        boolean z;
        AbstractC10379bz0.m10865q(executor, "executor");
        C13340u62 c13340u62 = new C13340u62();
        synchronized (this.f55955a) {
            synchronized (this.f55955a) {
                z = this.f55956b;
            }
            if (!z) {
                this.f55960f.add(new C12033m62(c13340u62, interfaceC8425xF, executor, 0));
            }
        }
        if (z) {
            C10084a91.m9219d(c13340u62, interfaceC8425xF, this, executor);
        }
        return (C12851r62) c13340u62.f58202a;
    }

    /* renamed from: c */
    public final Exception m33763c() {
        Exception exc;
        synchronized (this.f55955a) {
            exc = this.f55959e;
        }
        return exc;
    }

    /* renamed from: d */
    public final Object m33764d() {
        Object obj;
        synchronized (this.f55955a) {
            obj = this.f55958d;
        }
        return obj;
    }

    /* renamed from: e */
    public final boolean m33765e() {
        boolean z;
        synchronized (this.f55955a) {
            z = this.f55957c;
        }
        return z;
    }

    /* renamed from: f */
    public final boolean m33766f() {
        boolean z;
        synchronized (this.f55955a) {
            z = m33763c() != null;
        }
        return z;
    }

    /* renamed from: g */
    public final C12851r62 m33767g(InterfaceC8425xF interfaceC8425xF, Executor executor) {
        AbstractC10379bz0.m10865q(executor, "executor");
        return m33762b(new C12196n62(interfaceC8425xF, 0), executor);
    }

    /* renamed from: h */
    public final void m33768h() {
        synchronized (this.f55955a) {
            Iterator it = this.f55960f.iterator();
            while (it.hasNext()) {
                try {
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new RuntimeException(e2);
                }
            }
            this.f55960f.clear();
        }
    }

    /* renamed from: i */
    public final boolean m33769i() {
        synchronized (this.f55955a) {
            if (this.f55956b) {
                return false;
            }
            this.f55956b = true;
            this.f55957c = true;
            this.f55955a.notifyAll();
            m33768h();
            return true;
        }
    }

    /* renamed from: j */
    public final boolean m33770j(Object obj) {
        synchronized (this.f55955a) {
            if (this.f55956b) {
                return false;
            }
            this.f55956b = true;
            this.f55958d = obj;
            this.f55955a.notifyAll();
            m33768h();
            return true;
        }
    }

    public C12851r62(Boolean bool) {
        m33770j(bool);
    }

    public C12851r62(int i) {
        m33769i();
    }
}
