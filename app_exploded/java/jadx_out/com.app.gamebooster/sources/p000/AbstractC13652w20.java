package p000;

import androidx.media3.common.C1848C;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: w20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13652w20 extends AbstractC13815x20 implements InterfaceC0160CQ {

    /* renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f59476f = AtomicReferenceFieldUpdater.newUpdater(AbstractC13652w20.class, Object.class, "_queue$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f59477g = AtomicReferenceFieldUpdater.newUpdater(AbstractC13652w20.class, Object.class, "_delayed$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f59478h = AtomicIntegerFieldUpdater.newUpdater(AbstractC13652w20.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    /* renamed from: M */
    public InterfaceC1167RU mo1180M(long j, Runnable runnable, InterfaceC0481HG interfaceC0481HG) {
        return AbstractC6691hO.f46244a.mo1180M(j, runnable, interfaceC0481HG);
    }

    @Override // p000.AbstractC0685KG
    /* renamed from: g0 */
    public final void mo3536g0(InterfaceC0481HG interfaceC0481HG, Runnable runnable) {
        mo29765r0(runnable);
    }

    @Override // p000.AbstractC13815x20
    /* renamed from: o0 */
    public final long mo35300o0() {
        Runnable runnable;
        AbstractRunnableC13326u20 abstractRunnableC13326u20;
        C7894pV c7894pV = C10987fk0.f45164g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f59476f;
        if (!m35638p0()) {
            m35301s0();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    break;
                }
                if (!(obj instanceof CR0)) {
                    if (obj != c7894pV) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        runnable = (Runnable) obj;
                        break loop0;
                    }
                    break;
                }
                CR0 cr0 = (CR0) obj;
                Object m1185d = cr0.m1185d();
                if (m1185d != CR0.f1892g) {
                    runnable = (Runnable) m1185d;
                    break;
                }
                CR0 m1184c = cr0.m1184c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, m1184c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            }
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            C1181Rh c1181Rh = this.f60074d;
            if (((c1181Rh == null || c1181Rh.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof CR0) {
                        long j = CR0.f1891f.get((CR0) obj2);
                        if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == c7894pV) {
                        return Long.MAX_VALUE;
                    }
                }
                C13489v20 c13489v20 = (C13489v20) f59477g.get(this);
                if (c13489v20 != null) {
                    synchronized (c13489v20) {
                        AbstractRunnableC13326u20[] abstractRunnableC13326u20Arr = c13489v20.f19068a;
                        abstractRunnableC13326u20 = abstractRunnableC13326u20Arr != null ? abstractRunnableC13326u20Arr[0] : null;
                    }
                    if (abstractRunnableC13326u20 != null) {
                        long nanoTime = abstractRunnableC13326u20.f58159a - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    @Override // p000.InterfaceC0160CQ
    /* renamed from: p */
    public final void mo1181p(long j, C7770nu c7770nu) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : C1848C.MICROS_PER_SECOND * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            C13000s20 c13000s20 = new C13000s20(this, j2 + nanoTime, c7770nu);
            m35304v0(nanoTime, c13000s20);
            c7770nu.m32866w(new C6461du(c13000s20, 2));
        }
    }

    /* renamed from: r0 */
    public void mo29765r0(Runnable runnable) {
        m35301s0();
        if (!m35302t0(runnable)) {
            RunnableC6625gO.f45570i.mo29765r0(runnable);
            return;
        }
        Thread mo9062m0 = mo9062m0();
        if (Thread.currentThread() != mo9062m0) {
            LockSupport.unpark(mo9062m0);
        }
    }

    /* renamed from: s0 */
    public final void m35301s0() {
        AbstractRunnableC13326u20 abstractRunnableC13326u20;
        C13489v20 c13489v20 = (C13489v20) f59477g.get(this);
        if (c13489v20 == null || Z92.f19067b.get(c13489v20) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (c13489v20) {
                try {
                    AbstractRunnableC13326u20[] abstractRunnableC13326u20Arr = c13489v20.f19068a;
                    AbstractRunnableC13326u20 abstractRunnableC13326u202 = abstractRunnableC13326u20Arr != null ? abstractRunnableC13326u20Arr[0] : null;
                    if (abstractRunnableC13326u202 != null) {
                        abstractRunnableC13326u20 = ((nanoTime - abstractRunnableC13326u202.f58159a) > 0L ? 1 : ((nanoTime - abstractRunnableC13326u202.f58159a) == 0L ? 0 : -1)) >= 0 ? m35302t0(abstractRunnableC13326u202) : false ? c13489v20.m8846b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (abstractRunnableC13326u20 != null);
    }

    @Override // p000.AbstractC13815x20
    public void shutdown() {
        AbstractRunnableC13326u20 m8846b;
        X92.f17489a.set(null);
        f59478h.set(this, 1);
        C7894pV c7894pV = C10987fk0.f45164g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f59476f;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof CR0)) {
                    if (obj != c7894pV) {
                        CR0 cr0 = new CR0(8, true);
                        cr0.m1182a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, cr0)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((CR0) obj).m1183b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c7894pV)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (mo35300o0() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            C13489v20 c13489v20 = (C13489v20) f59477g.get(this);
            if (c13489v20 == null) {
                return;
            }
            synchronized (c13489v20) {
                m8846b = Z92.f19067b.get(c13489v20) > 0 ? c13489v20.m8846b(0) : null;
            }
            if (m8846b == null) {
                return;
            } else {
                mo29764q0(nanoTime, m8846b);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        return true;
     */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m35302t0(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p000.AbstractC13652w20.f59476f
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = p000.AbstractC13652w20.f59478h
            int r2 = r2.get(r5)
            r3 = 1
            if (r2 != r3) goto L10
            goto L4a
        L10:
            if (r1 != 0) goto L21
        L12:
            r1 = 0
            boolean r1 = r0.compareAndSet(r5, r1, r6)
            if (r1 == 0) goto L1a
            goto L62
        L1a:
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L12
            goto L0
        L21:
            boolean r2 = r1 instanceof p000.CR0
            if (r2 == 0) goto L46
            r2 = r1
            CR0 r2 = (p000.CR0) r2
            int r4 = r2.m1182a(r6)
            if (r4 == 0) goto L62
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            CR0 r2 = r2.m1184c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            pV r2 = p000.C10987fk0.f45164g
            if (r1 != r2) goto L4c
        L4a:
            r6 = 0
            return r6
        L4c:
            CR0 r2 = new CR0
            r4 = 8
            r2.<init>(r4, r3)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r2.m1182a(r4)
            r2.m1182a(r6)
        L5c:
            boolean r4 = r0.compareAndSet(r5, r1, r2)
            if (r4 == 0) goto L63
        L62:
            return r3
        L63:
            java.lang.Object r4 = r0.get(r5)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13652w20.m35302t0(java.lang.Runnable):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if ((p000.Z92.f19067b.get(r0) == 0) == false) goto L29;
     */
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m35303u0() {
        /*
            r7 = this;
            Rh r0 = r7.f60074d
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p000.AbstractC13652w20.f59477g
            java.lang.Object r0 = r0.get(r7)
            v20 r0 = (p000.C13489v20) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = p000.Z92.f19067b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p000.AbstractC13652w20.f59476f
            java.lang.Object r0 = r0.get(r7)
            if (r0 != 0) goto L30
            goto L53
        L30:
            boolean r3 = r0 instanceof p000.CR0
            if (r3 == 0) goto L4f
            CR0 r0 = (p000.CR0) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = p000.CR0.f1891f
            long r3 = r3.get(r0)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r0 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r5 = 30
            long r3 = r3 >> r5
            int r3 = (int) r3
            if (r0 != r3) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            pV r3 = p000.C10987fk0.f45164g
            if (r0 != r3) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC13652w20.m35303u0():boolean");
    }

    /* renamed from: v0 */
    public final void m35304v0(long j, AbstractRunnableC13326u20 abstractRunnableC13326u20) {
        int m34836b;
        Thread mo9062m0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f59477g;
        if (f59478h.get(this) == 1) {
            m34836b = 1;
        } else {
            C13489v20 c13489v20 = (C13489v20) atomicReferenceFieldUpdater.get(this);
            if (c13489v20 == null) {
                C13489v20 c13489v202 = new C13489v20();
                c13489v202.f58795c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c13489v202) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                AbstractC10379bz0.m10862n(obj);
                c13489v20 = (C13489v20) obj;
            }
            m34836b = abstractRunnableC13326u20.m34836b(j, c13489v20, this);
        }
        if (m34836b != 0) {
            if (m34836b == 1) {
                mo29764q0(j, abstractRunnableC13326u20);
                return;
            } else {
                if (m34836b != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        C13489v20 c13489v203 = (C13489v20) atomicReferenceFieldUpdater.get(this);
        if (c13489v203 != null) {
            synchronized (c13489v203) {
                AbstractRunnableC13326u20[] abstractRunnableC13326u20Arr = c13489v203.f19068a;
                r2 = abstractRunnableC13326u20Arr != null ? abstractRunnableC13326u20Arr[0] : null;
            }
        }
        if (r2 != abstractRunnableC13326u20 || Thread.currentThread() == (mo9062m0 = mo9062m0())) {
            return;
        }
        LockSupport.unpark(mo9062m0);
    }
}
