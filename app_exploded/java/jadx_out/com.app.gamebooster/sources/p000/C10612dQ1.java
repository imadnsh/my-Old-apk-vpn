package p000;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: dQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C10612dQ1 {

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43362c = AtomicReferenceFieldUpdater.newUpdater(C10612dQ1.class, Object.class, "head$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f43363d = AtomicLongFieldUpdater.newUpdater(C10612dQ1.class, "deqIdx$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43364e = AtomicReferenceFieldUpdater.newUpdater(C10612dQ1.class, Object.class, "tail$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f43365f = AtomicLongFieldUpdater.newUpdater(C10612dQ1.class, "enqIdx$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43366g = AtomicIntegerFieldUpdater.newUpdater(C10612dQ1.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a */
    public final int f43367a;

    /* renamed from: b */
    public final C8490yG f43368b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public C10612dQ1(int i) {
        this.f43367a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "The number of acquired permits should be in 0..").toString());
        }
        C11101gQ1 c11101gQ1 = new C11101gQ1(0L, null, 2);
        this.head$volatile = c11101gQ1;
        this.tail$volatile = c11101gQ1;
        this._availablePermits$volatile = i;
        this.f43368b = new C8490yG(this, 5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0025, code lost:
    
        r5.mo30170o(r3, r4.f43368b);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m28819a(p000.AbstractC0017AF r5) {
        /*
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = p000.C10612dQ1.f43366g
            int r1 = r0.getAndDecrement(r4)
            int r2 = r4.f43367a
            if (r1 > r2) goto L0
            Ti2 r3 = p000.Ti2.f14964a
            if (r1 <= 0) goto Lf
            goto L3e
        Lf:
            yF r5 = p000.AbstractC10369bv2.m10803y(r5)
            nu r5 = p000.AbstractC0677K8.m4016K(r5)
            boolean r1 = r4.m28820b(r5)     // Catch: java.lang.Throwable -> L3f
            if (r1 != 0) goto L31
        L1d:
            int r1 = r0.getAndDecrement(r4)     // Catch: java.lang.Throwable -> L3f
            if (r1 > r2) goto L1d
            if (r1 <= 0) goto L2b
            yG r0 = r4.f43368b     // Catch: java.lang.Throwable -> L3f
            r5.mo30170o(r3, r0)     // Catch: java.lang.Throwable -> L3f
            goto L31
        L2b:
            boolean r1 = r4.m28820b(r5)     // Catch: java.lang.Throwable -> L3f
            if (r1 == 0) goto L1d
        L31:
            java.lang.Object r5 = r5.m32862s()
            TG r0 = p000.EnumC1281TG.f14601a
            if (r5 != r0) goto L3a
            goto L3b
        L3a:
            r5 = r3
        L3b:
            if (r5 != r0) goto L3e
            return r5
        L3e:
            return r3
        L3f:
            r0 = move-exception
            r5.m32853A()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10612dQ1.m28819a(AF):java.lang.Object");
    }

    /* renamed from: b */
    public final boolean m28820b(Rq2 rq2) {
        Object m34199w;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43364e;
        C11101gQ1 c11101gQ1 = (C11101gQ1) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f43365f.getAndIncrement(this);
        C10285bQ1 c10285bQ1 = C10285bQ1.f21790b;
        long j = andIncrement / AbstractC10938fQ1.f44970f;
        loop0: while (true) {
            m34199w = AbstractC13032sC2.m34199w(c11101gQ1, j, c10285bQ1);
            if (!AbstractC0492HP.m3098B(m34199w)) {
                AbstractC10446cP1 m3142z = AbstractC0492HP.m3142z(m34199w);
                while (true) {
                    AbstractC10446cP1 abstractC10446cP1 = (AbstractC10446cP1) atomicReferenceFieldUpdater.get(this);
                    if (abstractC10446cP1.f22495c >= m3142z.f22495c) {
                        break loop0;
                    }
                    if (!m3142z.m11038j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC10446cP1, m3142z)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC10446cP1) {
                            if (m3142z.m11036f()) {
                                m3142z.m29401e();
                            }
                        }
                    }
                    if (abstractC10446cP1.m11036f()) {
                        abstractC10446cP1.m29401e();
                    }
                }
            } else {
                break;
            }
        }
        C11101gQ1 c11101gQ12 = (C11101gQ1) AbstractC0492HP.m3142z(m34199w);
        AtomicReferenceArray atomicReferenceArray = c11101gQ12.f45596e;
        int i = (int) (andIncrement % AbstractC10938fQ1.f44970f);
        while (!atomicReferenceArray.compareAndSet(i, null, rq2)) {
            if (atomicReferenceArray.get(i) != null) {
                C7894pV c7894pV = AbstractC10938fQ1.f44966b;
                C7894pV c7894pV2 = AbstractC10938fQ1.f44967c;
                while (!atomicReferenceArray.compareAndSet(i, c7894pV, c7894pV2)) {
                    if (atomicReferenceArray.get(i) != c7894pV) {
                        return false;
                    }
                }
                ((InterfaceC7640lu) rq2).mo30170o(Ti2.f14964a, this.f43368b);
                return true;
            }
        }
        rq2.mo6479b(c11101gQ12, i);
        return true;
    }

    /* renamed from: c */
    public final void m28821c() {
        int i;
        Object m34199w;
        boolean z;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f43366g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.f43367a;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43362c;
            C11101gQ1 c11101gQ1 = (C11101gQ1) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f43363d.getAndIncrement(this);
            long j = andIncrement2 / AbstractC10938fQ1.f44970f;
            C10448cQ1 c10448cQ1 = C10448cQ1.f22497b;
            while (true) {
                m34199w = AbstractC13032sC2.m34199w(c11101gQ1, j, c10448cQ1);
                if (AbstractC0492HP.m3098B(m34199w)) {
                    break;
                }
                AbstractC10446cP1 m3142z = AbstractC0492HP.m3142z(m34199w);
                while (true) {
                    AbstractC10446cP1 abstractC10446cP1 = (AbstractC10446cP1) atomicReferenceFieldUpdater.get(this);
                    if (abstractC10446cP1.f22495c >= m3142z.f22495c) {
                        break;
                    }
                    if (!m3142z.m11038j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC10446cP1, m3142z)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC10446cP1) {
                            if (m3142z.m11036f()) {
                                m3142z.m29401e();
                            }
                        }
                    }
                    if (abstractC10446cP1.m11036f()) {
                        abstractC10446cP1.m29401e();
                    }
                }
            }
            C11101gQ1 c11101gQ12 = (C11101gQ1) AbstractC0492HP.m3142z(m34199w);
            AtomicReferenceArray atomicReferenceArray = c11101gQ12.f45596e;
            c11101gQ12.m29399b();
            z = false;
            if (c11101gQ12.f22495c <= j) {
                int i3 = (int) (andIncrement2 % AbstractC10938fQ1.f44970f);
                Object andSet = atomicReferenceArray.getAndSet(i3, AbstractC10938fQ1.f44966b);
                if (andSet == null) {
                    int i4 = AbstractC10938fQ1.f44965a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (atomicReferenceArray.get(i3) == AbstractC10938fQ1.f44967c) {
                            z = true;
                            break;
                        }
                    }
                    C7894pV c7894pV = AbstractC10938fQ1.f44966b;
                    C7894pV c7894pV2 = AbstractC10938fQ1.f44968d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i3, c7894pV, c7894pV2)) {
                            if (atomicReferenceArray.get(i3) != c7894pV) {
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    z = !z;
                } else if (andSet != AbstractC10938fQ1.f44969e) {
                    boolean z2 = andSet instanceof InterfaceC7640lu;
                    Ti2 ti2 = Ti2.f14964a;
                    if (!z2) {
                        if (!(andSet instanceof InterfaceC11425iP1)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        if (((C11262hP1) ((InterfaceC11425iP1) andSet)).m30057g(this, ti2) != 0) {
                        }
                        z = true;
                        break;
                        break;
                    }
                    InterfaceC7640lu interfaceC7640lu = (InterfaceC7640lu) andSet;
                    C7894pV mo30167a = interfaceC7640lu.mo30167a(ti2, this.f43368b);
                    if (mo30167a != null) {
                        interfaceC7640lu.mo30171q(mo30167a);
                        z = true;
                        break;
                        break;
                    }
                }
            }
        } while (!z);
    }
}
