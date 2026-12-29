package p000;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$PoolSizeViolationException;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* renamed from: Bm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0116Bm implements InterfaceC11984lq1 {

    /* renamed from: a */
    public final Class f1276a = getClass();

    /* renamed from: b */
    public final InterfaceC11933lZ0 f1277b;

    /* renamed from: c */
    public final C12310nq1 f1278c;

    /* renamed from: d */
    public final SparseArray f1279d;

    /* renamed from: e */
    public final Set f1280e;

    /* renamed from: f */
    public final boolean f1281f;

    /* renamed from: g */
    public final C8189ti f1282g;

    /* renamed from: h */
    public final C8189ti f1283h;

    /* renamed from: i */
    public final InterfaceC12476oq1 f1284i;

    public AbstractC0116Bm(InterfaceC11933lZ0 interfaceC11933lZ0, C12310nq1 c12310nq1, InterfaceC12476oq1 interfaceC12476oq1) {
        interfaceC11933lZ0.getClass();
        this.f1277b = interfaceC11933lZ0;
        c12310nq1.getClass();
        this.f1278c = c12310nq1;
        interfaceC12476oq1.getClass();
        this.f1284i = interfaceC12476oq1;
        SparseArray sparseArray = new SparseArray();
        this.f1279d = sparseArray;
        SparseIntArray sparseIntArray = new SparseIntArray(0);
        synchronized (this) {
            try {
                sparseArray.clear();
                SparseIntArray sparseIntArray2 = c12310nq1.f53547c;
                if (sparseIntArray2 != null) {
                    for (int i = 0; i < sparseIntArray2.size(); i++) {
                        int keyAt = sparseIntArray2.keyAt(i);
                        int valueAt = sparseIntArray2.valueAt(i);
                        int i2 = sparseIntArray.get(keyAt, 0);
                        SparseArray sparseArray2 = this.f1279d;
                        int mo843h = mo843h(keyAt);
                        this.f1278c.getClass();
                        sparseArray2.put(keyAt, new C1381Uq(mo843h, valueAt, i2));
                    }
                    this.f1281f = false;
                } else {
                    this.f1281f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1280e = Collections.newSetFromMap(new IdentityHashMap());
        this.f1283h = new C8189ti();
        this.f1282g = new C8189ti();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00af, code lost:
    
        if (r2.f15762d <= 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b1, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b4, code lost:
    
        p000.AbstractC8978Ga2.m2710o(r5);
        r2.f15762d--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
    
        r5 = false;
     */
    @Override // p000.YH1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo836a(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC0116Bm.mo836a(java.lang.Object):void");
    }

    /* renamed from: b */
    public abstract Object mo837b(int i);

    /* renamed from: c */
    public final synchronized boolean m838c(int i) {
        C12310nq1 c12310nq1 = this.f1278c;
        int i2 = c12310nq1.f53545a;
        int i3 = this.f1282g.f57947b;
        if (i > i2 - i3) {
            this.f1284i.getClass();
            return false;
        }
        int i4 = c12310nq1.f53546b;
        if (i > i4 - (i3 + this.f1283h.f57947b)) {
            m848m(i4 - i);
        }
        if (i <= i2 - (this.f1282g.f57947b + this.f1283h.f57947b)) {
            return true;
        }
        this.f1284i.getClass();
        return false;
    }

    /* renamed from: d */
    public abstract void mo839d(Object obj);

    /* renamed from: e */
    public final synchronized C1381Uq m840e(int i) {
        try {
            C1381Uq c1381Uq = (C1381Uq) this.f1279d.get(i);
            if (c1381Uq == null && this.f1281f) {
                if (AbstractC13498v50.f58836a.m7861m(2)) {
                    AbstractC13498v50.m35066l(this.f1276a, "creating new bucket %s", Integer.valueOf(i));
                }
                int mo843h = mo843h(i);
                this.f1278c.getClass();
                C1381Uq c1381Uq2 = new C1381Uq(mo843h, Integer.MAX_VALUE, 0);
                this.f1279d.put(i, c1381Uq2);
                return c1381Uq2;
            }
            return c1381Uq;
        } finally {
        }
    }

    /* renamed from: f */
    public abstract int mo841f(int i);

    /* renamed from: g */
    public abstract int mo842g(Object obj);

    @Override // p000.InterfaceC11984lq1
    public final Object get(int i) {
        boolean z;
        Object obj;
        Object mo844i;
        synchronized (this) {
            try {
                if (m845j() && this.f1283h.f57947b != 0) {
                    z = false;
                    AbstractC8978Ga2.m2710o(z);
                }
                z = true;
                AbstractC8978Ga2.m2710o(z);
            } finally {
            }
        }
        int mo841f = mo841f(i);
        synchronized (this) {
            try {
                C1381Uq m840e = m840e(mo841f);
                if (m840e != null && (mo844i = mo844i(m840e)) != null) {
                    AbstractC8978Ga2.m2710o(this.f1280e.add(mo844i));
                    int mo842g = mo842g(mo844i);
                    int mo843h = mo843h(mo842g);
                    C8189ti c8189ti = this.f1282g;
                    c8189ti.f57946a++;
                    c8189ti.f57947b += mo843h;
                    this.f1283h.m34734a(mo843h);
                    this.f1284i.getClass();
                    m847l();
                    if (AbstractC13498v50.f58836a.m7861m(2)) {
                        AbstractC13498v50.m35067m(this.f1276a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(mo844i)), Integer.valueOf(mo842g));
                    }
                    return mo844i;
                }
                int mo843h2 = mo843h(mo841f);
                if (!m838c(mo843h2)) {
                    int i2 = this.f1278c.f53545a;
                    int i3 = this.f1282g.f57947b;
                    int i4 = this.f1283h.f57947b;
                    StringBuilder m2533o = GD0.m2533o(i2, "Pool hard cap violation? Hard cap = ", i3, " Used size = ", " Free size = ");
                    m2533o.append(i4);
                    m2533o.append(" Request size = ");
                    m2533o.append(mo843h2);
                    throw new BasePool$PoolSizeViolationException(m2533o.toString());
                }
                C8189ti c8189ti2 = this.f1282g;
                c8189ti2.f57946a++;
                c8189ti2.f57947b += mo843h2;
                if (m840e != null) {
                    m840e.f15762d++;
                }
                try {
                    obj = mo837b(mo841f);
                } catch (Throwable th) {
                    synchronized (this) {
                        this.f1282g.m34734a(mo843h2);
                        C1381Uq m840e2 = m840e(mo841f);
                        if (m840e2 != null) {
                            AbstractC8978Ga2.m2710o(m840e2.f15762d > 0);
                            m840e2.f15762d--;
                        }
                        if (Error.class.isInstance(th)) {
                            throw ((Throwable) Error.class.cast(th));
                        }
                        if (RuntimeException.class.isInstance(th)) {
                            throw ((Throwable) RuntimeException.class.cast(th));
                        }
                        obj = null;
                    }
                }
                synchronized (this) {
                    try {
                        AbstractC8978Ga2.m2710o(this.f1280e.add(obj));
                        synchronized (this) {
                            if (m845j()) {
                                m848m(this.f1278c.f53546b);
                            }
                        }
                        return obj;
                    } finally {
                    }
                }
                this.f1284i.getClass();
                m847l();
                if (AbstractC13498v50.f58836a.m7861m(2)) {
                    AbstractC13498v50.m35067m(this.f1276a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(mo841f));
                }
                return obj;
            } finally {
            }
        }
    }

    /* renamed from: h */
    public abstract int mo843h(int i);

    /* renamed from: i */
    public synchronized Object mo844i(C1381Uq c1381Uq) {
        Object m7428a;
        m7428a = c1381Uq.m7428a();
        if (m7428a != null) {
            c1381Uq.f15762d++;
        }
        return m7428a;
    }

    /* renamed from: j */
    public final synchronized boolean m845j() {
        boolean z;
        z = this.f1282g.f57947b + this.f1283h.f57947b > this.f1278c.f53546b;
        if (z) {
            this.f1284i.getClass();
        }
        return z;
    }

    /* renamed from: k */
    public boolean mo846k(Object obj) {
        obj.getClass();
        return true;
    }

    /* renamed from: l */
    public final void m847l() {
        if (AbstractC13498v50.f58836a.m7861m(2)) {
            C8189ti c8189ti = this.f1282g;
            Integer valueOf = Integer.valueOf(c8189ti.f57946a);
            Integer valueOf2 = Integer.valueOf(c8189ti.f57947b);
            C8189ti c8189ti2 = this.f1283h;
            Integer valueOf3 = Integer.valueOf(c8189ti2.f57946a);
            Integer valueOf4 = Integer.valueOf(c8189ti2.f57947b);
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                W81.m7858n(2, this.f1276a.getSimpleName(), String.format(null, "Used = (%d, %d); Free = (%d, %d)", valueOf, valueOf2, valueOf3, valueOf4));
            }
        }
    }

    /* renamed from: m */
    public final synchronized void m848m(int i) {
        try {
            int i2 = this.f1282g.f57947b;
            int i3 = this.f1283h.f57947b;
            int min = Math.min((i2 + i3) - i, i3);
            if (min <= 0) {
                return;
            }
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                AbstractC13498v50.m35068n(this.f1276a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i), Integer.valueOf(this.f1282g.f57947b + this.f1283h.f57947b), Integer.valueOf(min));
            }
            m847l();
            for (int i4 = 0; i4 < this.f1279d.size() && min > 0; i4++) {
                C1381Uq c1381Uq = (C1381Uq) this.f1279d.valueAt(i4);
                c1381Uq.getClass();
                while (min > 0) {
                    Object m7428a = c1381Uq.m7428a();
                    if (m7428a == null) {
                        break;
                    }
                    mo839d(m7428a);
                    int i5 = c1381Uq.f15759a;
                    min -= i5;
                    this.f1283h.m34734a(i5);
                }
            }
            m847l();
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                AbstractC13498v50.m35067m(this.f1276a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i), Integer.valueOf(this.f1282g.f57947b + this.f1283h.f57947b));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
