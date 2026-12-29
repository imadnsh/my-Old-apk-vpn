package p000;

import android.graphics.Bitmap;
import com.facebook.common.references.SharedReference$NullReferenceException;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: AN */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0025AN implements Cloneable, Closeable {

    /* renamed from: e */
    public static final X81 f203e;

    /* renamed from: f */
    public static final Y81 f204f;

    /* renamed from: a */
    public boolean f205a = false;

    /* renamed from: b */
    public final BT1 f206b;

    /* renamed from: c */
    public final InterfaceC1587Xy f207c;

    /* renamed from: d */
    public final Throwable f208d;

    static {
        int i = 15;
        f203e = new X81(i);
        f204f = new Y81(i);
    }

    public C0025AN(BT1 bt1, InterfaceC1587Xy interfaceC1587Xy, Throwable th) {
        int i;
        boolean z;
        bt1.getClass();
        this.f206b = bt1;
        synchronized (bt1) {
            synchronized (bt1) {
                i = bt1.f1085b;
                z = i > 0;
            }
            this.f207c = interfaceC1587Xy;
            this.f208d = th;
        }
        if (!z) {
            throw new SharedReference$NullReferenceException();
        }
        bt1.f1085b = i + 1;
        this.f207c = interfaceC1587Xy;
        this.f208d = th;
    }

    /* renamed from: C */
    public static boolean m160C(C0025AN c0025an) {
        return c0025an != null && c0025an.m166A();
    }

    /* renamed from: D */
    public static C0025AN m161D(Closeable closeable) {
        return m162G(closeable, f203e, f204f);
    }

    /* renamed from: G */
    public static C0025AN m162G(Object obj, YH1 yh1, InterfaceC1587Xy interfaceC1587Xy) {
        if (obj == null) {
            return null;
        }
        interfaceC1587Xy.mo5156h();
        if (!(obj instanceof Bitmap)) {
            boolean z = obj instanceof InterfaceC1458Vy;
        }
        return new C0025AN(obj, yh1, interfaceC1587Xy, null, true);
    }

    /* renamed from: g */
    public static C0025AN m163g(C0025AN c0025an) {
        if (c0025an != null) {
            return c0025an.m168e();
        }
        return null;
    }

    /* renamed from: h */
    public static void m164h(C0025AN c0025an) {
        if (c0025an != null) {
            c0025an.close();
        }
    }

    /* renamed from: i */
    public static void m165i(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m164h((C0025AN) it.next());
            }
        }
    }

    /* renamed from: A */
    public synchronized boolean m166A() {
        return !this.f205a;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C0025AN clone() {
        AbstractC8978Ga2.m2710o(m166A());
        return new C0025AN(this.f206b, this.f207c, this.f208d != null ? new Throwable() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0075 A[ORIG_RETURN, RETURN] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.f205a     // Catch: java.lang.Throwable -> L7
            if (r0 == 0) goto La
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            goto L89
        La:
            r0 = 1
            r5.f205a = r0     // Catch: java.lang.Throwable -> L7
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7
            BT1 r0 = r5.f206b
            monitor-enter(r0)
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L76
            int r1 = r0.f1085b     // Catch: java.lang.Throwable -> L84
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L1a
            r4 = r3
            goto L1b
        L1a:
            r4 = r2
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L7e
            if (r1 <= 0) goto L21
            r2 = r3
        L21:
            if (r2 == 0) goto L78
            int r1 = r0.f1085b     // Catch: java.lang.Throwable -> L76
            int r1 = r1 - r3
            r0.f1085b = r1     // Catch: java.lang.Throwable -> L76
            monitor-exit(r0)
            if (r1 != 0) goto L75
            monitor-enter(r0)
            java.lang.Object r1 = r0.f1084a     // Catch: java.lang.Throwable -> L72
            r2 = 0
            r0.f1084a = r2     // Catch: java.lang.Throwable -> L72
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L72
            if (r1 == 0) goto L75
            YH1 r0 = r0.f1086c
            if (r0 == 0) goto L3b
            r0.mo836a(r1)
        L3b:
            java.util.IdentityHashMap r0 = p000.BT1.f1083d
            monitor-enter(r0)
            java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L56
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L56
            if (r2 != 0) goto L58
            java.lang.String r2 = "SharedReference"
            java.lang.String r3 = "No entry in sLiveObjects for value of type %s"
            java.lang.Class r1 = r1.getClass()     // Catch: java.lang.Throwable -> L56
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.Throwable -> L56
            p000.AbstractC13498v50.m35077w(r2, r3, r1)     // Catch: java.lang.Throwable -> L56
            goto L6e
        L56:
            r1 = move-exception
            goto L70
        L58:
            int r4 = r2.intValue()     // Catch: java.lang.Throwable -> L56
            if (r4 != r3) goto L62
            r0.remove(r1)     // Catch: java.lang.Throwable -> L56
            goto L6e
        L62:
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L56
            int r2 = r2 - r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L56
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L56
        L6e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            goto L75
        L70:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r1
        L72:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L72
            throw r1
        L75:
            return
        L76:
            r1 = move-exception
            goto L87
        L78:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L76
            r1.<init>()     // Catch: java.lang.Throwable -> L76
            throw r1     // Catch: java.lang.Throwable -> L76
        L7e:
            com.facebook.common.references.SharedReference$NullReferenceException r1 = new com.facebook.common.references.SharedReference$NullReferenceException     // Catch: java.lang.Throwable -> L76
            r1.<init>()     // Catch: java.lang.Throwable -> L76
            throw r1     // Catch: java.lang.Throwable -> L76
        L84:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L84
            throw r1     // Catch: java.lang.Throwable -> L76
        L87:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L76
            throw r1
        L89:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0025AN.close():void");
    }

    /* renamed from: e */
    public synchronized C0025AN m168e() {
        if (!m166A()) {
            return null;
        }
        return clone();
    }

    public final void finalize() {
        try {
            synchronized (this) {
                if (this.f205a) {
                    super.finalize();
                    return;
                }
                Object m642a = this.f206b.m642a();
                AbstractC13498v50.m35075u("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f206b)), m642a == null ? null : m642a.getClass().getName());
                InterfaceC1587Xy interfaceC1587Xy = this.f207c;
                if (interfaceC1587Xy != null) {
                    interfaceC1587Xy.mo5152d(this.f206b, this.f208d);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    /* renamed from: p */
    public final synchronized Object m169p() {
        Object m642a;
        AbstractC8978Ga2.m2710o(!this.f205a);
        m642a = this.f206b.m642a();
        m642a.getClass();
        return m642a;
    }

    public C0025AN(Object obj, YH1 yh1, InterfaceC1587Xy interfaceC1587Xy, Throwable th, boolean z) {
        this.f206b = new BT1(obj, yh1, z);
        this.f207c = interfaceC1587Xy;
        this.f208d = th;
    }
}
