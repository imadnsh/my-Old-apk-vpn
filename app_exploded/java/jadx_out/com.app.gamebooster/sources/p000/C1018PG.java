package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: PG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1018PG extends Thread {

    /* renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f11448i = AtomicIntegerFieldUpdater.newUpdater(C1018PG.class, "workerCtl$volatile");

    /* renamed from: a */
    public final C11837kv2 f11449a;

    /* renamed from: b */
    public final YE1 f11450b;

    /* renamed from: c */
    public EnumC1085QG f11451c;

    /* renamed from: d */
    public long f11452d;

    /* renamed from: e */
    public long f11453e;

    /* renamed from: f */
    public int f11454f;

    /* renamed from: g */
    public boolean f11455g;

    /* renamed from: h */
    public final /* synthetic */ ExecutorC1153RG f11456h;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public C1018PG(ExecutorC1153RG executorC1153RG, int i) {
        this.f11456h = executorC1153RG;
        setDaemon(true);
        setContextClassLoader(ExecutorC1153RG.class.getClassLoader());
        this.f11449a = new C11837kv2();
        this.f11450b = new YE1();
        this.f11451c = EnumC1085QG.f12363d;
        this.nextParkedWorker = ExecutorC1153RG.f12981k;
        int nanoTime = (int) System.nanoTime();
        this.f11454f = nanoTime == 0 ? 42 : nanoTime;
        m5573f(i);
    }

    /* renamed from: a */
    public final AbstractRunnableC13014s62 m5568a(boolean z) {
        AbstractRunnableC13014s62 m5572e;
        AbstractRunnableC13014s62 m5572e2;
        long j;
        EnumC1085QG enumC1085QG = this.f11451c;
        EnumC1085QG enumC1085QG2 = EnumC1085QG.f12360a;
        ExecutorC1153RG executorC1153RG = this.f11456h;
        AbstractRunnableC13014s62 abstractRunnableC13014s62 = null;
        C11837kv2 c11837kv2 = this.f11449a;
        if (enumC1085QG != enumC1085QG2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC1153RG.f12979i;
            do {
                j = atomicLongFieldUpdater.get(executorC1153RG);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c11837kv2.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C11837kv2.f51247b;
                        AbstractRunnableC13014s62 abstractRunnableC13014s622 = (AbstractRunnableC13014s62) atomicReferenceFieldUpdater.get(c11837kv2);
                        if (abstractRunnableC13014s622 != null && abstractRunnableC13014s622.f56702b) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(c11837kv2, abstractRunnableC13014s622, null)) {
                                if (atomicReferenceFieldUpdater.get(c11837kv2) != abstractRunnableC13014s622) {
                                    break;
                                }
                            }
                            abstractRunnableC13014s62 = abstractRunnableC13014s622;
                            break loop1;
                        }
                    }
                    int i = C11837kv2.f51249d.get(c11837kv2);
                    int i2 = C11837kv2.f51248c.get(c11837kv2);
                    while (true) {
                        if (i == i2 || C11837kv2.f51250e.get(c11837kv2) == 0) {
                            break;
                        }
                        i2--;
                        AbstractRunnableC13014s62 m32093c = c11837kv2.m32093c(i2, true);
                        if (m32093c != null) {
                            abstractRunnableC13014s62 = m32093c;
                            break;
                        }
                    }
                    if (abstractRunnableC13014s62 != null) {
                        return abstractRunnableC13014s62;
                    }
                    AbstractRunnableC13014s62 abstractRunnableC13014s623 = (AbstractRunnableC13014s62) executorC1153RG.f12987f.m175d();
                    return abstractRunnableC13014s623 == null ? m5576i(1) : abstractRunnableC13014s623;
                }
            } while (!ExecutorC1153RG.f12979i.compareAndSet(executorC1153RG, j, j - 4398046511104L));
            this.f11451c = EnumC1085QG.f12360a;
        }
        if (z) {
            boolean z2 = m5571d(executorC1153RG.f12982a * 2) == 0;
            if (z2 && (m5572e2 = m5572e()) != null) {
                return m5572e2;
            }
            c11837kv2.getClass();
            AbstractRunnableC13014s62 abstractRunnableC13014s624 = (AbstractRunnableC13014s62) C11837kv2.f51247b.getAndSet(c11837kv2, null);
            if (abstractRunnableC13014s624 == null) {
                abstractRunnableC13014s624 = c11837kv2.m32092b();
            }
            if (abstractRunnableC13014s624 != null) {
                return abstractRunnableC13014s624;
            }
            if (!z2 && (m5572e = m5572e()) != null) {
                return m5572e;
            }
        } else {
            AbstractRunnableC13014s62 m5572e3 = m5572e();
            if (m5572e3 != null) {
                return m5572e3;
            }
        }
        return m5576i(3);
    }

    /* renamed from: b */
    public final int m5569b() {
        return this.indexInArray;
    }

    /* renamed from: c */
    public final Object m5570c() {
        return this.nextParkedWorker;
    }

    /* renamed from: d */
    public final int m5571d(int i) {
        int i2 = this.f11454f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f11454f = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Integer.MAX_VALUE) % i;
    }

    /* renamed from: e */
    public final AbstractRunnableC13014s62 m5572e() {
        int m5571d = m5571d(2);
        ExecutorC1153RG executorC1153RG = this.f11456h;
        if (m5571d == 0) {
            AbstractRunnableC13014s62 abstractRunnableC13014s62 = (AbstractRunnableC13014s62) executorC1153RG.f12986e.m175d();
            return abstractRunnableC13014s62 != null ? abstractRunnableC13014s62 : (AbstractRunnableC13014s62) executorC1153RG.f12987f.m175d();
        }
        AbstractRunnableC13014s62 abstractRunnableC13014s622 = (AbstractRunnableC13014s62) executorC1153RG.f12987f.m175d();
        return abstractRunnableC13014s622 != null ? abstractRunnableC13014s622 : (AbstractRunnableC13014s62) executorC1153RG.f12986e.m175d();
    }

    /* renamed from: f */
    public final void m5573f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11456h.f12985d);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    /* renamed from: g */
    public final void m5574g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* renamed from: h */
    public final boolean m5575h(EnumC1085QG enumC1085QG) {
        EnumC1085QG enumC1085QG2 = this.f11451c;
        boolean z = enumC1085QG2 == EnumC1085QG.f12360a;
        if (z) {
            ExecutorC1153RG.f12979i.addAndGet(this.f11456h, 4398046511104L);
        }
        if (enumC1085QG2 != enumC1085QG) {
            this.f11451c = enumC1085QG;
        }
        return z;
    }

    /* renamed from: i */
    public final AbstractRunnableC13014s62 m5576i(int i) {
        long j;
        AbstractRunnableC13014s62 abstractRunnableC13014s62;
        long j2;
        long j3;
        AbstractRunnableC13014s62 abstractRunnableC13014s622;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC1153RG.f12979i;
        ExecutorC1153RG executorC1153RG = this.f11456h;
        int i2 = (int) (atomicLongFieldUpdater.get(executorC1153RG) & 2097151);
        AbstractRunnableC13014s62 abstractRunnableC13014s623 = null;
        if (i2 < 2) {
            return null;
        }
        int m5571d = m5571d(i2);
        int i3 = 0;
        long j4 = Long.MAX_VALUE;
        while (i3 < i2) {
            m5571d++;
            if (m5571d > i2) {
                m5571d = 1;
            }
            C1018PG c1018pg = (C1018PG) executorC1153RG.f12988g.m1139b(m5571d);
            if (c1018pg != null && c1018pg != this) {
                C11837kv2 c11837kv2 = c1018pg.f11449a;
                if (i == 3) {
                    abstractRunnableC13014s62 = c11837kv2.m32092b();
                    j = 0;
                } else {
                    c11837kv2.getClass();
                    int i4 = C11837kv2.f51249d.get(c11837kv2);
                    int i5 = C11837kv2.f51248c.get(c11837kv2);
                    boolean z = i == 1;
                    while (true) {
                        if (i4 == i5) {
                            j = 0;
                            break;
                        }
                        j = 0;
                        if (!z || C11837kv2.f51250e.get(c11837kv2) != 0) {
                            int i6 = i4 + 1;
                            abstractRunnableC13014s62 = c11837kv2.m32093c(i4, z);
                            if (abstractRunnableC13014s62 != null) {
                                break;
                            }
                            i4 = i6;
                        } else {
                            break;
                        }
                    }
                    abstractRunnableC13014s62 = abstractRunnableC13014s623;
                }
                YE1 ye1 = this.f11450b;
                if (abstractRunnableC13014s62 != null) {
                    ye1.f18428a = abstractRunnableC13014s62;
                    abstractRunnableC13014s622 = abstractRunnableC13014s623;
                    j3 = -1;
                    j2 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C11837kv2.f51247b;
                        AbstractRunnableC13014s62 abstractRunnableC13014s624 = (AbstractRunnableC13014s62) atomicReferenceFieldUpdater.get(c11837kv2);
                        if (abstractRunnableC13014s624 == null) {
                            j2 = -1;
                            break;
                        }
                        j2 = -1;
                        if (((abstractRunnableC13014s624.f56702b ? 1 : 2) & i) == 0) {
                            break;
                        }
                        C62.f1600f.getClass();
                        C11837kv2 c11837kv22 = c11837kv2;
                        long nanoTime = System.nanoTime() - abstractRunnableC13014s624.f56701a;
                        long j5 = C62.f1596b;
                        if (nanoTime < j5) {
                            j3 = j5 - nanoTime;
                            abstractRunnableC13014s622 = null;
                            break;
                        }
                        do {
                            abstractRunnableC13014s622 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(c11837kv22, abstractRunnableC13014s624, null)) {
                                ye1.f18428a = abstractRunnableC13014s624;
                                j3 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(c11837kv22) == abstractRunnableC13014s624);
                        c11837kv2 = c11837kv22;
                        abstractRunnableC13014s623 = null;
                    }
                    j3 = -2;
                    abstractRunnableC13014s622 = abstractRunnableC13014s623;
                }
                if (j3 == j2) {
                    AbstractRunnableC13014s62 abstractRunnableC13014s625 = (AbstractRunnableC13014s62) ye1.f18428a;
                    ye1.f18428a = abstractRunnableC13014s622;
                    return abstractRunnableC13014s625;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i3++;
            abstractRunnableC13014s623 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.f11453e = j4;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1018PG.run():void");
    }
}
