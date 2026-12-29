package p000;

import android.util.Pair;
import com.unity3d.services.UnityAdsConstants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* renamed from: t0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC8140t0 implements InterfaceC0890NJ {

    /* renamed from: a */
    public Map f57492a;

    /* renamed from: d */
    public Object f57495d = null;

    /* renamed from: e */
    public Throwable f57496e = null;

    /* renamed from: f */
    public float f57497f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: c */
    public boolean f57494c = false;

    /* renamed from: b */
    public int f57493b = 1;

    /* renamed from: g */
    public final ConcurrentLinkedQueue f57498g = new ConcurrentLinkedQueue();

    @Override // p000.InterfaceC0890NJ
    /* renamed from: a */
    public synchronized boolean mo4920a() {
        return this.f57495d != null;
    }

    /* renamed from: b */
    public void mo8092b(Object obj) {
    }

    /* renamed from: c */
    public final synchronized Throwable m34530c() {
        return this.f57496e;
    }

    @Override // p000.InterfaceC0890NJ
    public boolean close() {
        synchronized (this) {
            try {
                if (this.f57494c) {
                    return false;
                }
                this.f57494c = true;
                Object obj = this.f57495d;
                this.f57495d = null;
                if (obj != null) {
                    mo8092b(obj);
                }
                if (!m34533f()) {
                    m34534g();
                }
                synchronized (this) {
                    this.f57498g.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final synchronized float m34531d() {
        return this.f57497f;
    }

    /* renamed from: e */
    public final synchronized boolean m34532e() {
        return this.f57494c;
    }

    /* renamed from: f */
    public final synchronized boolean m34533f() {
        return this.f57493b != 1;
    }

    /* renamed from: g */
    public final void m34534g() {
        boolean z;
        synchronized (this) {
            z = this.f57493b == 3;
        }
        boolean m34539l = m34539l();
        Iterator it = this.f57498g.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            ((Executor) pair.second).execute(new RunnableC8074s0(this, z, (InterfaceC0487HK) pair.first, m34539l));
        }
    }

    @Override // p000.InterfaceC0890NJ
    public synchronized Object getResult() {
        return this.f57495d;
    }

    /* renamed from: h */
    public final boolean m34535h(Throwable th, Map map) {
        boolean z;
        synchronized (this) {
            if (!this.f57494c) {
                z = true;
                if (this.f57493b == 1) {
                    this.f57493b = 3;
                    this.f57496e = th;
                    this.f57492a = map;
                }
            }
            z = false;
        }
        if (z) {
            m34534g();
        }
        return z;
    }

    /* renamed from: i */
    public final boolean m34536i(float f) {
        boolean z;
        synchronized (this) {
            z = false;
            if (!this.f57494c && this.f57493b == 1) {
                if (f >= this.f57497f) {
                    this.f57497f = f;
                    z = true;
                }
            }
        }
        if (z) {
            Iterator it = this.f57498g.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                ((Executor) pair.second).execute(new RunnableC12605pf0(this, false, (InterfaceC0487HK) pair.first, 1));
            }
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r1 == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        m34534g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0033, code lost:
    
        if (r3 != null) goto L22;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0019 -> B:29:0x003c). Please report as a decompilation issue!!! */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m34537j(java.lang.Object r3, boolean r4, java.util.Map r5) {
        /*
            r2 = this;
            r2.f57492a = r5
            r5 = 0
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r2.f57494c     // Catch: java.lang.Throwable -> L18
            if (r0 != 0) goto L31
            int r0 = r2.f57493b     // Catch: java.lang.Throwable -> L18
            r1 = 1
            if (r0 == r1) goto Le
            goto L31
        Le:
            if (r4 == 0) goto L1a
            r4 = 2
            r2.f57493b = r4     // Catch: java.lang.Throwable -> L18
            r4 = 1065353216(0x3f800000, float:1.0)
            r2.f57497f = r4     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r3 = move-exception
            goto L3c
        L1a:
            java.lang.Object r4 = r2.f57495d     // Catch: java.lang.Throwable -> L18
            if (r4 == r3) goto L25
            r2.f57495d = r3     // Catch: java.lang.Throwable -> L22
            r3 = r4
            goto L26
        L22:
            r3 = move-exception
            r5 = r4
            goto L3c
        L25:
            r3 = r5
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L36
        L29:
            r2.mo8092b(r3)
            goto L36
        L2d:
            r4 = move-exception
            r5 = r3
            r3 = r4
            goto L3c
        L31:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2d
            r1 = 0
            if (r3 == 0) goto L36
            goto L29
        L36:
            if (r1 == 0) goto L3b
            r2.m34534g()
        L3b:
            return r1
        L3c:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r3     // Catch: java.lang.Throwable -> L3e
        L3e:
            r3 = move-exception
            if (r5 == 0) goto L44
            r2.mo8092b(r5)
        L44:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC8140t0.m34537j(java.lang.Object, boolean, java.util.Map):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004d A[RETURN] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m34538k(p000.InterfaceC0487HK r5, java.util.concurrent.Executor r6) {
        /*
            r4 = this;
            r6.getClass()
            monitor-enter(r4)
            boolean r0 = r4.f57494c     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Lc
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La
            return
        La:
            r5 = move-exception
            goto L4e
        Lc:
            int r0 = r4.f57493b     // Catch: java.lang.Throwable -> La
            r1 = 1
            if (r0 != r1) goto L1a
            java.util.concurrent.ConcurrentLinkedQueue r0 = r4.f57498g     // Catch: java.lang.Throwable -> La
            android.util.Pair r2 = android.util.Pair.create(r5, r6)     // Catch: java.lang.Throwable -> La
            r0.add(r2)     // Catch: java.lang.Throwable -> La
        L1a:
            boolean r0 = r4.mo4920a()     // Catch: java.lang.Throwable -> La
            r2 = 0
            if (r0 != 0) goto L30
            boolean r0 = r4.m34533f()     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L30
            boolean r0 = r4.m34539l()     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto L2e
            goto L30
        L2e:
            r0 = r2
            goto L31
        L30:
            r0 = r1
        L31:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto L4d
            monitor-enter(r4)
            int r0 = r4.f57493b     // Catch: java.lang.Throwable -> L4a
            r3 = 3
            if (r0 != r3) goto L3b
            goto L3c
        L3b:
            r1 = r2
        L3c:
            monitor-exit(r4)
            boolean r0 = r4.m34539l()
            s0 r2 = new s0
            r2.<init>(r4, r1, r5, r0)
            r6.execute(r2)
            return
        L4a:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4a
            throw r5
        L4d:
            return
        L4e:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC8140t0.m34538k(HK, java.util.concurrent.Executor):void");
    }

    /* renamed from: l */
    public final synchronized boolean m34539l() {
        boolean z;
        if (m34532e()) {
            z = m34533f() ? false : true;
        }
        return z;
    }
}
