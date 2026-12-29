package com.applovin.impl;

import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.ironsource.C5266r2;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p000.GD0;

/* renamed from: com.applovin.impl.i6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2609i6 {

    /* renamed from: q */
    private static final ExecutorService f24467q = Executors.newFixedThreadPool(4);

    /* renamed from: a */
    private final C2782l f24468a;

    /* renamed from: b */
    private final C2803p f24469b;

    /* renamed from: c */
    private final ScheduledThreadPoolExecutor f24470c;

    /* renamed from: d */
    private final ScheduledThreadPoolExecutor f24471d;

    /* renamed from: e */
    private final ScheduledThreadPoolExecutor f24472e;

    /* renamed from: f */
    private final ScheduledThreadPoolExecutor f24473f;

    /* renamed from: g */
    private final ScheduledThreadPoolExecutor f24474g;

    /* renamed from: h */
    private final ScheduledThreadPoolExecutor f24475h;

    /* renamed from: i */
    private final ScheduledThreadPoolExecutor f24476i;

    /* renamed from: k */
    private ExecutorService f24478k;

    /* renamed from: l */
    private ExecutorService f24479l;

    /* renamed from: o */
    private boolean f24482o;

    /* renamed from: p */
    private boolean f24483p;

    /* renamed from: j */
    private final Map f24477j = new HashMap();

    /* renamed from: m */
    private final List f24480m = new ArrayList(5);

    /* renamed from: n */
    private final Object f24481n = new Object();

    /* renamed from: com.applovin.impl.i6$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f24484a;

        static {
            int[] iArr = new int[b.values().length];
            f24484a = iArr;
            try {
                iArr[b.CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24484a[b.CACHING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24484a[b.MEDIATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24484a[b.TIMEOUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.applovin.impl.i6$b */
    public enum b {
        CORE,
        CACHING,
        MEDIATION,
        TIMEOUT,
        OTHER
    }

    /* renamed from: com.applovin.impl.i6$c */
    public static class c extends e {

        /* renamed from: f */
        private final long f24491f;

        public c(C2782l c2782l, AbstractRunnableC2695n5 abstractRunnableC2695n5, b bVar, long j) {
            super(c2782l, abstractRunnableC2695n5, bVar);
            this.f24491f = j;
        }
    }

    /* renamed from: com.applovin.impl.i6$d */
    public class d implements ThreadFactory {

        /* renamed from: a */
        private final String f24492a;

        /* renamed from: com.applovin.impl.i6$d$a */
        public class a implements Thread.UncaughtExceptionHandler {
            public a() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                C2803p unused = C2609i6.this.f24469b;
                if (C2803p.m15039a()) {
                    C2609i6.this.f24469b.m15051a("TaskManager", "Caught unhandled exception", th);
                }
            }
        }

        public d(String str) {
            this.f24492a = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.f24492a);
            thread.setDaemon(true);
            thread.setPriority(((Integer) C2609i6.this.f24468a.m14652a(C2548c5.f23550Q)).intValue());
            thread.setUncaughtExceptionHandler(new a());
            return thread;
        }
    }

    /* renamed from: com.applovin.impl.i6$e */
    public static class e implements Runnable {

        /* renamed from: a */
        private final C2782l f24495a;

        /* renamed from: b */
        private final String f24496b;

        /* renamed from: c */
        private final C2803p f24497c;

        /* renamed from: d */
        protected final AbstractRunnableC2695n5 f24498d;

        /* renamed from: e */
        protected final b f24499e;

        public e(C2782l c2782l, AbstractRunnableC2695n5 abstractRunnableC2695n5, b bVar) {
            this.f24495a = c2782l;
            this.f24497c = c2782l.m14635Q();
            this.f24496b = abstractRunnableC2695n5.m13520c();
            this.f24498d = abstractRunnableC2695n5;
            this.f24499e = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[DONT_GENERATE] */
        /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r6 = this;
                java.lang.String r0 = " queue finished task "
                com.applovin.impl.AbstractC2710p0.m13649a()     // Catch: java.lang.Throwable -> L26
                com.applovin.impl.sdk.l r1 = r6.f24495a     // Catch: java.lang.Throwable -> L26
                boolean r1 = r1.m14622G0()     // Catch: java.lang.Throwable -> L26
                if (r1 == 0) goto L38
                com.applovin.impl.n5 r1 = r6.f24498d     // Catch: java.lang.Throwable -> L26
                boolean r1 = r1.m13521d()     // Catch: java.lang.Throwable -> L26
                if (r1 == 0) goto L16
                goto L38
            L16:
                boolean r1 = com.applovin.impl.sdk.C2803p.m15039a()     // Catch: java.lang.Throwable -> L26
                if (r1 == 0) goto L28
                com.applovin.impl.sdk.p r1 = r6.f24497c     // Catch: java.lang.Throwable -> L26
                java.lang.String r2 = r6.f24496b     // Catch: java.lang.Throwable -> L26
                java.lang.String r3 = "Task re-scheduled..."
                r1.m15054d(r2, r3)     // Catch: java.lang.Throwable -> L26
                goto L28
            L26:
                r1 = move-exception
                goto L83
            L28:
                com.applovin.impl.sdk.l r1 = r6.f24495a     // Catch: java.lang.Throwable -> L26
                com.applovin.impl.i6 r1 = r1.m14706s0()     // Catch: java.lang.Throwable -> L26
                com.applovin.impl.n5 r2 = r6.f24498d     // Catch: java.lang.Throwable -> L26
                com.applovin.impl.i6$b r3 = r6.f24499e     // Catch: java.lang.Throwable -> L26
                r4 = 2000(0x7d0, double:9.88E-321)
                r1.m12643a(r2, r3, r4)     // Catch: java.lang.Throwable -> L26
                goto L5b
            L38:
                com.applovin.impl.n5 r1 = r6.f24498d     // Catch: java.lang.Throwable -> L26
                java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L26
                com.applovin.impl.sdk.l r3 = r6.f24495a     // Catch: java.lang.Throwable -> L26
                com.applovin.impl.c5 r4 = com.applovin.impl.C2548c5.f23817v     // Catch: java.lang.Throwable -> L26
                java.lang.Object r3 = r3.m14652a(r4)     // Catch: java.lang.Throwable -> L26
                java.lang.Long r3 = (java.lang.Long) r3     // Catch: java.lang.Throwable -> L26
                long r3 = r3.longValue()     // Catch: java.lang.Throwable -> L26
                java.util.concurrent.ScheduledFuture r1 = r1.m13519b(r2, r3)     // Catch: java.lang.Throwable -> L26
                com.applovin.impl.n5 r2 = r6.f24498d     // Catch: java.lang.Throwable -> L26
                r2.run()     // Catch: java.lang.Throwable -> L26
                if (r1 == 0) goto L5b
                r2 = 0
                r1.cancel(r2)     // Catch: java.lang.Throwable -> L26
            L5b:
                boolean r1 = com.applovin.impl.sdk.C2803p.m15039a()
                if (r1 == 0) goto Lc1
                com.applovin.impl.sdk.p r1 = r6.f24497c
                java.lang.String r2 = r6.f24496b
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                com.applovin.impl.i6$b r4 = r6.f24499e
                r3.append(r4)
                r3.append(r0)
                com.applovin.impl.n5 r0 = r6.f24498d
                java.lang.String r0 = r0.m13520c()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                r1.m15054d(r2, r0)
                return
            L83:
                boolean r2 = com.applovin.impl.sdk.C2803p.m15039a()     // Catch: java.lang.Throwable -> L93
                if (r2 == 0) goto L95
                com.applovin.impl.sdk.p r2 = r6.f24497c     // Catch: java.lang.Throwable -> L93
                java.lang.String r3 = r6.f24496b     // Catch: java.lang.Throwable -> L93
                java.lang.String r4 = "Task failed execution"
                r2.m15051a(r3, r4, r1)     // Catch: java.lang.Throwable -> L93
                goto L95
            L93:
                r1 = move-exception
                goto Lc2
            L95:
                com.applovin.impl.n5 r2 = r6.f24498d     // Catch: java.lang.Throwable -> L93
                r2.m13516a(r1)     // Catch: java.lang.Throwable -> L93
                boolean r1 = com.applovin.impl.sdk.C2803p.m15039a()
                if (r1 == 0) goto Lc1
                com.applovin.impl.sdk.p r1 = r6.f24497c
                java.lang.String r2 = r6.f24496b
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                com.applovin.impl.i6$b r4 = r6.f24499e
                r3.append(r4)
                r3.append(r0)
                com.applovin.impl.n5 r0 = r6.f24498d
                java.lang.String r0 = r0.m13520c()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                r1.m15054d(r2, r0)
            Lc1:
                return
            Lc2:
                boolean r2 = com.applovin.impl.sdk.C2803p.m15039a()
                if (r2 == 0) goto Le9
                com.applovin.impl.sdk.p r2 = r6.f24497c
                java.lang.String r3 = r6.f24496b
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                com.applovin.impl.i6$b r5 = r6.f24499e
                r4.append(r5)
                r4.append(r0)
                com.applovin.impl.n5 r0 = r6.f24498d
                java.lang.String r0 = r0.m13520c()
                r4.append(r0)
                java.lang.String r0 = r4.toString()
                r2.m15054d(r3, r0)
            Le9:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.C2609i6.e.run():void");
        }
    }

    public C2609i6(C2782l c2782l) {
        this.f24468a = c2782l;
        this.f24469b = c2782l.m14635Q();
        this.f24483p = ((Boolean) c2782l.m14652a(C2548c5.f23574T)).booleanValue();
        this.f24470c = m12634b("auxiliary_operations", ((Integer) c2782l.m14652a(C2548c5.f23534O)).intValue());
        this.f24471d = m12634b("shared_thread_pool", ((Integer) c2782l.m14652a(C2548c5.f23526N)).intValue());
        this.f24472e = m12634b("core", ((Integer) c2782l.m14652a(C2548c5.f23582U)).intValue());
        this.f24474g = m12634b("caching", ((Integer) c2782l.m14652a(C2548c5.f23590V)).intValue());
        this.f24475h = m12634b("mediation", ((Integer) c2782l.m14652a(C2548c5.f23598W)).intValue());
        this.f24473f = m12634b("timeout", ((Integer) c2782l.m14652a(C2548c5.f23606X)).intValue());
        this.f24476i = m12634b(C5266r2.f37146d, ((Integer) c2782l.m14652a(C2548c5.f23614Y)).intValue());
        if (((Boolean) c2782l.m14652a(C2548c5.f23495J0)).booleanValue() && ((Boolean) c2782l.m14652a(C2548c5.f23503K0)).booleanValue()) {
            this.f24478k = Executors.newFixedThreadPool(((Integer) c2782l.m14652a(C2548c5.f23511L0)).intValue(), new d("com.applovin.sdk.caching.shared"));
            this.f24479l = Executors.newFixedThreadPool(((Integer) c2782l.m14652a(C2548c5.f23519M0)).intValue(), new d("com.applovin.sdk.caching.html.shared"));
        }
    }

    /* renamed from: c */
    public Executor m12649c() {
        return this.f24483p ? this.f24472e : this.f24471d;
    }

    /* renamed from: d */
    public ExecutorService m12650d() {
        return this.f24479l;
    }

    /* renamed from: e */
    public boolean m12651e() {
        return (m12639a() == null || m12650d() == null) ? false : true;
    }

    /* renamed from: f */
    public boolean m12652f() {
        return this.f24482o;
    }

    /* renamed from: g */
    public void m12653g() {
        synchronized (this.f24481n) {
            try {
                this.f24482o = true;
                Iterator it = this.f24480m.iterator();
                while (it.hasNext()) {
                    c cVar = (c) ((e) it.next());
                    m12643a(cVar.f24498d, cVar.f24499e, cVar.f24491f);
                }
                this.f24480m.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: h */
    public void m12654h() {
        synchronized (this.f24481n) {
            this.f24482o = false;
        }
    }

    /* renamed from: a */
    public ExecutorService m12639a() {
        return this.f24478k;
    }

    /* renamed from: b */
    public ScheduledFuture m12648b(AbstractRunnableC2695n5 abstractRunnableC2695n5, b bVar, long j) {
        if (this.f24483p) {
            return m12628a(new e(this.f24468a, abstractRunnableC2695n5, bVar)).schedule(abstractRunnableC2695n5, j, TimeUnit.MILLISECONDS);
        }
        return this.f24470c.schedule(abstractRunnableC2695n5, j, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m12642a(AbstractRunnableC2695n5 abstractRunnableC2695n5, b bVar) {
        m12643a(abstractRunnableC2695n5, bVar, 0L);
    }

    /* renamed from: a */
    public void m12643a(AbstractRunnableC2695n5 abstractRunnableC2695n5, b bVar, long j) {
        m12644a(abstractRunnableC2695n5, bVar, j, false);
    }

    /* renamed from: a */
    public void m12644a(AbstractRunnableC2695n5 abstractRunnableC2695n5, b bVar, long j, boolean z) {
        if (abstractRunnableC2695n5 == null) {
            throw new IllegalArgumentException("No task specified");
        }
        if (j >= 0) {
            c cVar = new c(this.f24468a, abstractRunnableC2695n5, bVar, j);
            if (!m12636b(cVar)) {
                m12629a(cVar, j, z);
                return;
            } else {
                if (C2803p.m15039a()) {
                    this.f24469b.m15054d(abstractRunnableC2695n5.m13520c(), "Task execution delayed until after init");
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException(GD0.m2529k("Invalid delay (millis) specified: ", j));
    }

    /* renamed from: b */
    public ExecutorService m12647b() {
        return this.f24483p ? this.f24474g : f24467q;
    }

    /* renamed from: b */
    private boolean m12636b(e eVar) {
        if (eVar.f24498d.m13521d()) {
            return false;
        }
        synchronized (this.f24481n) {
            try {
                if (this.f24482o) {
                    return false;
                }
                this.f24480m.add(eVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    private ScheduledThreadPoolExecutor m12634b(String str, int i) {
        return new ScheduledThreadPoolExecutor(i, new d(str));
    }

    /* renamed from: a */
    public void m12646a(Runnable runnable, b bVar) {
        if (this.f24483p) {
            C2782l c2782l = this.f24468a;
            e eVar = new e(c2782l, new C2854x6(c2782l, "auxiliaryOperation", runnable), bVar);
            m12628a(eVar).submit(eVar);
            return;
        }
        this.f24470c.submit(runnable);
    }

    /* renamed from: a */
    public Executor m12638a(final String str) {
        return new Executor() { // from class: Wz2
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C2609i6.this.m12631a(str, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12631a(String str, Runnable runnable) {
        m12641a(new C2854x6(this.f24468a, str, runnable));
    }

    /* renamed from: a */
    public void m12641a(AbstractRunnableC2695n5 abstractRunnableC2695n5) {
        if (abstractRunnableC2695n5 != null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f24483p ? this.f24472e : this.f24471d;
            try {
                if (AbstractC2817t7.m15235i()) {
                    scheduledThreadPoolExecutor.submit(new e(this.f24468a, abstractRunnableC2695n5, b.CORE));
                    return;
                }
                ScheduledFuture m13519b = abstractRunnableC2695n5.m13519b(Thread.currentThread(), ((Long) this.f24468a.m14652a(C2548c5.f23817v)).longValue());
                abstractRunnableC2695n5.run();
                if (m13519b != null) {
                    m13519b.cancel(false);
                    return;
                }
                return;
            } catch (Throwable th) {
                if (C2803p.m15039a()) {
                    this.f24469b.m15051a(abstractRunnableC2695n5.m13520c(), "Task failed execution", th);
                }
                abstractRunnableC2695n5.m13516a(th);
                return;
            }
        }
        throw new IllegalArgumentException("No task specified");
    }

    /* renamed from: a */
    public void m12645a(AbstractRunnableC2695n5 abstractRunnableC2695n5, C2703o3 c2703o3) {
        String m13568b = c2703o3.m13568b();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.f24477j.get(m13568b);
        if (scheduledThreadPoolExecutor == null) {
            scheduledThreadPoolExecutor = m12634b(m13568b, 1);
            this.f24477j.put(m13568b, scheduledThreadPoolExecutor);
        }
        scheduledThreadPoolExecutor.submit(new e(this.f24468a, abstractRunnableC2695n5, b.MEDIATION));
    }

    /* renamed from: a */
    private void m12629a(e eVar, long j, boolean z) {
        ScheduledThreadPoolExecutor m12628a = this.f24483p ? m12628a(eVar) : this.f24471d;
        if (j <= 0) {
            m12628a.submit(eVar);
        } else if (z) {
            C2603i0.m12537a(j, this.f24468a, new RunnableC2493B(1, m12628a, eVar));
        } else {
            m12628a.schedule(eVar, j, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: a */
    private ScheduledThreadPoolExecutor m12628a(e eVar) {
        int i = a.f24484a[eVar.f24499e.ordinal()];
        if (i == 1) {
            return this.f24472e;
        }
        if (i == 2) {
            return this.f24474g;
        }
        if (i == 3) {
            return this.f24475h;
        }
        if (i != 4) {
            return this.f24476i;
        }
        return this.f24473f;
    }

    /* renamed from: a */
    public ExecutorService m12640a(String str, int i) {
        return Executors.newFixedThreadPool(i, new d(str));
    }

    /* renamed from: a */
    public List m12637a(List list, ExecutorService executorService) {
        try {
            if (C2803p.m15039a()) {
                this.f24469b.m15050a("TaskManager", "Awaiting " + list.size() + " tasks...");
            }
            return executorService.invokeAll(list);
        } catch (Throwable th) {
            if (!C2803p.m15039a()) {
                return null;
            }
            this.f24469b.m15051a("TaskManager", "Awaiting tasks were interrupted", th);
            return null;
        }
    }
}
