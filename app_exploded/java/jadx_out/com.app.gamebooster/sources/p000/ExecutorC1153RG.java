package p000;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: RG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ExecutorC1153RG implements Executor, Closeable {

    /* renamed from: h */
    public static final /* synthetic */ AtomicLongFieldUpdater f12978h = AtomicLongFieldUpdater.newUpdater(ExecutorC1153RG.class, "parkedWorkersStack$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater f12979i = AtomicLongFieldUpdater.newUpdater(ExecutorC1153RG.class, "controlState$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f12980j = AtomicIntegerFieldUpdater.newUpdater(ExecutorC1153RG.class, "_isTerminated$volatile");

    /* renamed from: k */
    public static final C7894pV f12981k = new C7894pV("NOT_IN_STACK", 2);
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* renamed from: a */
    public final int f12982a;

    /* renamed from: b */
    public final int f12983b;

    /* renamed from: c */
    public final long f12984c;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: d */
    public final String f12985d;

    /* renamed from: e */
    public final C8992Gh0 f12986e;

    /* renamed from: f */
    public final C8992Gh0 f12987f;

    /* renamed from: g */
    public final CH1 f12988g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public ExecutorC1153RG(int i, int i2, String str, long j) {
        this.f12982a = i;
        this.f12983b = i2;
        this.f12984c = j;
        this.f12985d = str;
        if (i < 1) {
            throw new IllegalArgumentException(GD0.m2526h(i, "Core pool size ", " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(GD0.m2524f(i2, "Max pool size ", i, " should be greater than or equals to core pool size ").toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(GD0.m2526h(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4806m(j, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.f12986e = new C8992Gh0();
        this.f12987f = new C8992Gh0();
        this.f12988g = new CH1((i + 1) * 2);
        this.controlState$volatile = i << 42;
    }

    /* renamed from: g */
    public static /* synthetic */ void m6312g(ExecutorC1153RG executorC1153RG, Runnable runnable, int i) {
        executorC1153RG.m6314e(runnable, false, (i & 4) == 0);
    }

    /* renamed from: c */
    public final int m6313c() {
        synchronized (this.f12988g) {
            try {
                if (f12980j.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f12979i;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.f12982a) {
                    return 0;
                }
                if (i >= this.f12983b) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.f12988g.m1139b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C1018PG c1018pg = new C1018PG(this, i3);
                this.f12988g.m1140c(i3, c1018pg);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                c1018pg.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = p000.ExecutorC1153RG.f12980j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof p000.C1018PG
            r3 = 0
            if (r1 == 0) goto L17
            PG r0 = (p000.C1018PG) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L23
            RG r1 = r0.f11456h
            boolean r1 = p000.AbstractC10379bz0.m10859k(r1, r8)
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            CH1 r1 = r8.f12988g
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = p000.ExecutorC1153RG.f12979i     // Catch: java.lang.Throwable -> Lc3
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc3
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L78
            r1 = r2
        L36:
            CH1 r5 = r8.f12988g
            java.lang.Object r5 = r5.m1139b(r1)
            p000.AbstractC10379bz0.m10862n(r5)
            PG r5 = (p000.C1018PG) r5
            if (r5 == r0) goto L73
        L43:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L54
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L43
        L54:
            kv2 r5 = r5.f11449a
            Gh0 r6 = r8.f12987f
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = p000.C11837kv2.f51247b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            s62 r7 = (p000.AbstractRunnableC13014s62) r7
            if (r7 == 0) goto L68
            r6.m172a(r7)
        L68:
            s62 r7 = r5.m32092b()
            if (r7 != 0) goto L6f
            goto L73
        L6f:
            r6.m172a(r7)
            goto L68
        L73:
            if (r1 == r4) goto L78
            int r1 = r1 + 1
            goto L36
        L78:
            Gh0 r1 = r8.f12987f
            r1.m173b()
            Gh0 r1 = r8.f12986e
            r1.m173b()
        L82:
            if (r0 == 0) goto L8a
            s62 r1 = r0.m5568a(r2)
            if (r1 != 0) goto Lb2
        L8a:
            Gh0 r1 = r8.f12986e
            java.lang.Object r1 = r1.m175d()
            s62 r1 = (p000.AbstractRunnableC13014s62) r1
            if (r1 != 0) goto Lb2
            Gh0 r1 = r8.f12987f
            java.lang.Object r1 = r1.m175d()
            s62 r1 = (p000.AbstractRunnableC13014s62) r1
            if (r1 != 0) goto Lb2
            if (r0 == 0) goto La5
            QG r1 = p000.EnumC1085QG.f12364e
            r0.m5575h(r1)
        La5:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p000.ExecutorC1153RG.f12978h
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p000.ExecutorC1153RG.f12979i
            r0.set(r8, r1)
            return
        Lb2:
            r1.run()     // Catch: java.lang.Throwable -> Lb6
            goto L82
        Lb6:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L82
        Lc3:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ExecutorC1153RG.close():void");
    }

    /* renamed from: e */
    public final void m6314e(Runnable runnable, boolean z, boolean z2) {
        AbstractRunnableC13014s62 c14154z62;
        EnumC1085QG enumC1085QG;
        C62.f1600f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC13014s62) {
            c14154z62 = (AbstractRunnableC13014s62) runnable;
            c14154z62.f56701a = nanoTime;
            c14154z62.f56702b = z;
        } else {
            c14154z62 = new C14154z62(nanoTime, runnable, z);
        }
        boolean z3 = c14154z62.f56702b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f12979i;
        long addAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        C1018PG c1018pg = currentThread instanceof C1018PG ? (C1018PG) currentThread : null;
        if (c1018pg == null || !AbstractC10379bz0.m10859k(c1018pg.f11456h, this)) {
            c1018pg = null;
        }
        if (c1018pg != null && (enumC1085QG = c1018pg.f11451c) != EnumC1085QG.f12364e && (c14154z62.f56702b || enumC1085QG != EnumC1085QG.f12361b)) {
            c1018pg.f11455g = true;
            C11837kv2 c11837kv2 = c1018pg.f11449a;
            if (z2) {
                c14154z62 = c11837kv2.m32091a(c14154z62);
            } else {
                c11837kv2.getClass();
                AbstractRunnableC13014s62 abstractRunnableC13014s62 = (AbstractRunnableC13014s62) C11837kv2.f51247b.getAndSet(c11837kv2, c14154z62);
                c14154z62 = abstractRunnableC13014s62 == null ? null : c11837kv2.m32091a(abstractRunnableC13014s62);
            }
        }
        if (c14154z62 != null) {
            if (!(c14154z62.f56702b ? this.f12987f.m172a(c14154z62) : this.f12986e.m172a(c14154z62))) {
                throw new RejectedExecutionException(AbstractC0804Lz.m4595l(this.f12985d, " was terminated", new StringBuilder()));
            }
        }
        if (z3) {
            if (m6317p() || m6316i(addAndGet)) {
                return;
            }
            m6317p();
            return;
        }
        if (m6317p() || m6316i(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m6317p();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m6312g(this, runnable, 6);
    }

    /* renamed from: h */
    public final void m6315h(C1018PG c1018pg, int i, int i2) {
        while (true) {
            long j = f12978h.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object m5570c = c1018pg.m5570c();
                    while (true) {
                        if (m5570c == f12981k) {
                            i3 = -1;
                            break;
                        }
                        if (m5570c == null) {
                            i3 = 0;
                            break;
                        }
                        C1018PG c1018pg2 = (C1018PG) m5570c;
                        int m5569b = c1018pg2.m5569b();
                        if (m5569b != 0) {
                            i3 = m5569b;
                            break;
                        }
                        m5570c = c1018pg2.m5570c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (f12978h.compareAndSet(this, j, i3 | j2)) {
                    return;
                }
            }
        }
    }

    /* renamed from: i */
    public final boolean m6316i(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.f12982a;
        if (i < i2) {
            int m6313c = m6313c();
            if (m6313c == 1 && i2 > 1) {
                m6313c();
            }
            if (m6313c > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m6317p() {
        C7894pV c7894pV;
        int i;
        while (true) {
            long j = f12978h.get(this);
            C1018PG c1018pg = (C1018PG) this.f12988g.m1139b((int) (2097151 & j));
            if (c1018pg == null) {
                c1018pg = null;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object m5570c = c1018pg.m5570c();
                while (true) {
                    c7894pV = f12981k;
                    if (m5570c == c7894pV) {
                        i = -1;
                        break;
                    }
                    if (m5570c == null) {
                        i = 0;
                        break;
                    }
                    C1018PG c1018pg2 = (C1018PG) m5570c;
                    i = c1018pg2.m5569b();
                    if (i != 0) {
                        break;
                    }
                    m5570c = c1018pg2.m5570c();
                }
                if (i >= 0) {
                    if (f12978h.compareAndSet(this, j, i | j2)) {
                        c1018pg.m5574g(c7894pV);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (c1018pg == null) {
                return false;
            }
            if (C1018PG.f11448i.compareAndSet(c1018pg, -1, 0)) {
                LockSupport.unpark(c1018pg);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        CH1 ch1 = this.f12988g;
        int m1138a = ch1.m1138a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < m1138a; i6++) {
            C1018PG c1018pg = (C1018PG) ch1.m1139b(i6);
            if (c1018pg != null) {
                C11837kv2 c11837kv2 = c1018pg.f11449a;
                c11837kv2.getClass();
                int i7 = C11837kv2.f51247b.get(c11837kv2) != null ? (C11837kv2.f51248c.get(c11837kv2) - C11837kv2.f51249d.get(c11837kv2)) + 1 : C11837kv2.f51248c.get(c11837kv2) - C11837kv2.f51249d.get(c11837kv2);
                int ordinal = c1018pg.f11451c.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i5++;
                }
            }
        }
        long j = f12979i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f12985d);
        sb4.append('@');
        sb4.append(AbstractC6490eM.m29044M(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.f12982a;
        sb4.append(i8);
        sb4.append(", max = ");
        AbstractC0804Lz.m4601r(this.f12983b, i, "}, Worker States {CPU = ", ", blocking = ", sb4);
        AbstractC0804Lz.m4601r(i2, i3, ", parked = ", ", dormant = ", sb4);
        AbstractC0804Lz.m4601r(i4, i5, ", terminated = ", "}, running workers queues = ", sb4);
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f12986e.m174c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f12987f.m174c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
