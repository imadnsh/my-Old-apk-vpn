package p000;

import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class W00 implements F50 {

    /* renamed from: w */
    public static final C8364wN f16618w = new C8364wN(21);

    /* renamed from: c */
    public final Z00 f16621c;

    /* renamed from: d */
    public final InterfaceC13291tq1 f16622d;

    /* renamed from: f */
    public final X00 f16624f;

    /* renamed from: g */
    public final ExecutorServiceC14239zh0 f16625g;

    /* renamed from: h */
    public final ExecutorServiceC14239zh0 f16626h;

    /* renamed from: i */
    public final ExecutorServiceC14239zh0 f16627i;

    /* renamed from: k */
    public Y00 f16629k;

    /* renamed from: l */
    public boolean f16630l;

    /* renamed from: m */
    public boolean f16631m;

    /* renamed from: n */
    public JH1 f16632n;

    /* renamed from: o */
    public int f16633o;

    /* renamed from: p */
    public boolean f16634p;

    /* renamed from: q */
    public GlideException f16635q;

    /* renamed from: r */
    public boolean f16636r;

    /* renamed from: s */
    public C10059a10 f16637s;

    /* renamed from: t */
    public RunnableC8496yM f16638t;

    /* renamed from: u */
    public volatile boolean f16639u;

    /* renamed from: v */
    public boolean f16640v;

    /* renamed from: a */
    public final V00 f16619a = new V00(new ArrayList(2));

    /* renamed from: b */
    public final C12996s02 f16620b = new C12996s02();

    /* renamed from: j */
    public final AtomicInteger f16628j = new AtomicInteger();

    /* renamed from: e */
    public final C8364wN f16623e = f16618w;

    public W00(ExecutorServiceC14239zh0 executorServiceC14239zh0, ExecutorServiceC14239zh0 executorServiceC14239zh02, ExecutorServiceC14239zh0 executorServiceC14239zh03, ExecutorServiceC14239zh0 executorServiceC14239zh04, S00 s00, S00 s002, C7473jU c7473jU) {
        this.f16625g = executorServiceC14239zh0;
        this.f16626h = executorServiceC14239zh02;
        this.f16627i = executorServiceC14239zh04;
        this.f16624f = s00;
        this.f16621c = s002;
        this.f16622d = c7473jU;
    }

    /* renamed from: a */
    public final synchronized void m7805a(WU1 wu1, Executor executor) {
        try {
            this.f16620b.m34045a();
            this.f16619a.f15945a.add(new U00(wu1, executor));
            if (this.f16634p) {
                m7808e(1);
                executor.execute(new T00(this, wu1, 1));
            } else if (this.f16636r) {
                m7808e(1);
                executor.execute(new T00(this, wu1, 0));
            } else {
                H02.m2939n(!this.f16639u, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.F50
    /* renamed from: b */
    public final C12996s02 mo1511b() {
        return this.f16620b;
    }

    /* renamed from: c */
    public final void m7806c() {
        if (m7809f()) {
            return;
        }
        this.f16639u = true;
        RunnableC8496yM runnableC8496yM = this.f16638t;
        runnableC8496yM.f61051C = true;
        InterfaceC0021AJ interfaceC0021AJ = runnableC8496yM.f61049A;
        if (interfaceC0021AJ != null) {
            interfaceC0021AJ.cancel();
        }
        X00 x00 = this.f16624f;
        Y00 y00 = this.f16629k;
        S00 s00 = (S00) x00;
        synchronized (s00) {
            Q71 q71 = s00.f13578a;
            q71.getClass();
            HashMap hashMap = (HashMap) q71.f12243a;
            if (equals(hashMap.get(y00))) {
                hashMap.remove(y00);
            }
        }
    }

    /* renamed from: d */
    public final void m7807d() {
        C10059a10 c10059a10;
        synchronized (this) {
            try {
                this.f16620b.m34045a();
                H02.m2939n(m7809f(), "Not yet complete!");
                int decrementAndGet = this.f16628j.decrementAndGet();
                H02.m2939n(decrementAndGet >= 0, "Can't decrement below 0");
                if (decrementAndGet == 0) {
                    c10059a10 = this.f16637s;
                    m7810g();
                } else {
                    c10059a10 = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c10059a10 != null) {
            c10059a10.m9112c();
        }
    }

    /* renamed from: e */
    public final synchronized void m7808e(int i) {
        C10059a10 c10059a10;
        H02.m2939n(m7809f(), "Not yet complete!");
        if (this.f16628j.getAndAdd(i) == 0 && (c10059a10 = this.f16637s) != null) {
            c10059a10.m9111b();
        }
    }

    /* renamed from: f */
    public final boolean m7809f() {
        return this.f16636r || this.f16634p || this.f16639u;
    }

    /* renamed from: g */
    public final synchronized void m7810g() {
        boolean m5027b;
        if (this.f16629k == null) {
            throw new IllegalArgumentException();
        }
        this.f16619a.f15945a.clear();
        this.f16629k = null;
        this.f16637s = null;
        this.f16632n = null;
        this.f16636r = false;
        this.f16639u = false;
        this.f16634p = false;
        this.f16640v = false;
        RunnableC8496yM runnableC8496yM = this.f16638t;
        C0917Nj c0917Nj = runnableC8496yM.f61062g;
        synchronized (c0917Nj) {
            c0917Nj.f10400a = true;
            m5027b = c0917Nj.m5027b();
        }
        if (m5027b) {
            runnableC8496yM.m36074k();
        }
        this.f16638t = null;
        this.f16635q = null;
        this.f16633o = 0;
        this.f16622d.mo3939a(this);
    }

    /* renamed from: h */
    public final synchronized void m7811h(WU1 wu1) {
        try {
            this.f16620b.m34045a();
            this.f16619a.f15945a.remove(new U00(wu1, Y51.f18239f));
            if (this.f16619a.f15945a.isEmpty()) {
                m7806c();
                if (!this.f16634p) {
                    if (this.f16636r) {
                    }
                }
                if (this.f16628j.get() == 0) {
                    m7810g();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
