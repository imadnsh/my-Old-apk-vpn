package p000;

import android.os.SystemClock;
import io.sentry.C6864U2;
import io.sentry.C6871W1;
import io.sentry.C7319r2;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import io.sentry.instrumentation.file.InterfaceC7203a;
import io.sentry.protocol.C7271A;
import io.sentry.util.AbstractC7401q;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ZU0 implements InterfaceC1942bH, InterfaceC10629dZ0 {

    /* renamed from: a */
    public long f19291a;

    /* renamed from: b */
    public final Object f19292b;

    /* renamed from: c */
    public final Object f19293c;

    /* renamed from: d */
    public final Object f19294d;

    /* renamed from: e */
    public Object f19295e;

    /* renamed from: f */
    public Object f19296f;

    public ZU0(InterfaceC7262p0 interfaceC7262p0, File file, C6864U2 c6864u2) {
        this.f19295e = EnumC7236l3.OK;
        this.f19292b = interfaceC7262p0;
        this.f19293c = file;
        this.f19294d = c6864u2;
        this.f19296f = new C6871W1(c6864u2, 1);
        C7319r2.m31227d().m31228a("FileIO");
    }

    /* renamed from: i */
    public static void m8972i(C1741aH c1741aH) {
        T41 t41;
        if (c1741aH == null || (t41 = c1741aH.f19922e) == null) {
            return;
        }
        t41.m6929z(c1741aH.f19918a, false);
    }

    @Override // p000.InterfaceC10629dZ0
    /* renamed from: a */
    public int mo8973a(InterfaceC9605Rq1 interfaceC9605Rq1) {
        ArrayList m3003v;
        ArrayList m3003v2;
        synchronized (this) {
            m3003v = ((C0473H9) this.f19292b).m3003v(interfaceC9605Rq1);
            m3003v2 = ((C0473H9) this.f19293c).m3003v(interfaceC9605Rq1);
            m8978f(m3003v2);
        }
        Iterator it = m3003v2.iterator();
        while (it.hasNext()) {
            C0025AN.m164h(m8984m((C1741aH) it.next()));
        }
        Iterator it2 = m3003v.iterator();
        while (it2.hasNext()) {
            m8972i((C1741aH) it2.next());
        }
        m8981j();
        m8979g();
        return m3003v2.size();
    }

    @Override // p000.InterfaceC10629dZ0
    /* renamed from: b */
    public synchronized boolean mo8974b(C7647m c7647m) {
        return !((C0473H9) this.f19293c).m2995m(c7647m).isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        if (r5 <= (((p000.C10792eZ0) r7.f19296f).f44229a - r4)) goto L44;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C0025AN m8975c(java.lang.Object r8, p000.C0025AN r9, p000.T41 r10) {
        /*
            r7 = this;
            r8.getClass()
            r9.getClass()
            r7.m8981j()
            monitor-enter(r7)
            java.lang.Object r0 = r7.f19292b     // Catch: java.lang.Throwable -> L31
            H9 r0 = (p000.C0473H9) r0     // Catch: java.lang.Throwable -> L31
            java.lang.Object r0 = r0.m3002u(r8)     // Catch: java.lang.Throwable -> L31
            aH r0 = (p000.C1741aH) r0     // Catch: java.lang.Throwable -> L31
            java.lang.Object r1 = r7.f19293c     // Catch: java.lang.Throwable -> L31
            H9 r1 = (p000.C0473H9) r1     // Catch: java.lang.Throwable -> L31
            java.lang.Object r1 = r1.m3002u(r8)     // Catch: java.lang.Throwable -> L31
            aH r1 = (p000.C1741aH) r1     // Catch: java.lang.Throwable -> L31
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L37
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L31
            boolean r4 = r1.f19921d     // Catch: java.lang.Throwable -> L34
            r4 = r4 ^ r2
            p000.AbstractC8978Ga2.m2710o(r4)     // Catch: java.lang.Throwable -> L34
            r1.f19921d = r2     // Catch: java.lang.Throwable -> L34
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L31
            AN r1 = r7.m8984m(r1)     // Catch: java.lang.Throwable -> L31
            goto L38
        L31:
            r8 = move-exception
            goto Lb0
        L34:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L34
            throw r8     // Catch: java.lang.Throwable -> L31
        L37:
            r1 = r3
        L38:
            java.lang.Object r4 = r9.m169p()     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r7.f19294d     // Catch: java.lang.Throwable -> L31
            Cl2 r5 = (p000.Cl2) r5     // Catch: java.lang.Throwable -> L31
            int r4 = r5.mo1386g(r4)     // Catch: java.lang.Throwable -> L31
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r7.f19296f     // Catch: java.lang.Throwable -> L86
            eZ0 r5 = (p000.C10792eZ0) r5     // Catch: java.lang.Throwable -> L86
            int r5 = r5.f44232d     // Catch: java.lang.Throwable -> L86
            if (r4 > r5) goto L8e
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L86
            java.lang.Object r5 = r7.f19293c     // Catch: java.lang.Throwable -> L8b
            H9 r5 = (p000.C0473H9) r5     // Catch: java.lang.Throwable -> L8b
            int r5 = r5.m2992j()     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r6 = r7.f19292b     // Catch: java.lang.Throwable -> L8b
            H9 r6 = (p000.C0473H9) r6     // Catch: java.lang.Throwable -> L8b
            int r6 = r6.m2992j()     // Catch: java.lang.Throwable -> L8b
            int r5 = r5 - r6
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L86
            java.lang.Object r6 = r7.f19296f     // Catch: java.lang.Throwable -> L86
            eZ0 r6 = (p000.C10792eZ0) r6     // Catch: java.lang.Throwable -> L86
            int r6 = r6.f44230b     // Catch: java.lang.Throwable -> L86
            int r6 = r6 - r2
            if (r5 > r6) goto L8e
            monitor-enter(r7)     // Catch: java.lang.Throwable -> L86
            java.lang.Object r5 = r7.f19293c     // Catch: java.lang.Throwable -> L88
            H9 r5 = (p000.C0473H9) r5     // Catch: java.lang.Throwable -> L88
            int r5 = r5.m2997o()     // Catch: java.lang.Throwable -> L88
            java.lang.Object r6 = r7.f19292b     // Catch: java.lang.Throwable -> L88
            H9 r6 = (p000.C0473H9) r6     // Catch: java.lang.Throwable -> L88
            int r6 = r6.m2997o()     // Catch: java.lang.Throwable -> L88
            int r5 = r5 - r6
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L86
            java.lang.Object r6 = r7.f19296f     // Catch: java.lang.Throwable -> L86
            eZ0 r6 = (p000.C10792eZ0) r6     // Catch: java.lang.Throwable -> L86
            int r6 = r6.f44229a     // Catch: java.lang.Throwable -> L86
            int r6 = r6 - r4
            if (r5 > r6) goto L8e
            goto L8f
        L86:
            r8 = move-exception
            goto Lae
        L88:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L88
            throw r8     // Catch: java.lang.Throwable -> L86
        L8b:
            r8 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L8b
            throw r8     // Catch: java.lang.Throwable -> L86
        L8e:
            r2 = 0
        L8f:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto La3
            aH r2 = new aH     // Catch: java.lang.Throwable -> L31
            r3 = -1
            r2.<init>(r8, r9, r10, r3)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r9 = r7.f19293c     // Catch: java.lang.Throwable -> L31
            H9 r9 = (p000.C0473H9) r9     // Catch: java.lang.Throwable -> L31
            r9.m3001t(r8, r2)     // Catch: java.lang.Throwable -> L31
            AN r3 = r7.m8982k(r2)     // Catch: java.lang.Throwable -> L31
        La3:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L31
            p000.C0025AN.m164h(r1)
            m8972i(r0)
            r7.m8979g()
            return r3
        Lae:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L86
            throw r8     // Catch: java.lang.Throwable -> L31
        Lb0:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L31
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZU0.m8975c(java.lang.Object, AN, T41):AN");
    }

    /* renamed from: d */
    public void m8976d(Closeable closeable) {
        InterfaceC7262p0 interfaceC7262p0 = (InterfaceC7262p0) this.f19292b;
        try {
            try {
                closeable.close();
            } catch (IOException e) {
                this.f19295e = EnumC7236l3.INTERNAL_ERROR;
                if (interfaceC7262p0 != null) {
                    interfaceC7262p0.mo31078h(e);
                }
                throw e;
            }
        } finally {
            m8977e();
        }
    }

    /* renamed from: e */
    public void m8977e() {
        List list;
        String m35203n;
        File file = (File) this.f19293c;
        C6864U2 c6864u2 = (C6864U2) this.f19294d;
        InterfaceC7262p0 interfaceC7262p0 = (InterfaceC7262p0) this.f19292b;
        if (interfaceC7262p0 != null) {
            String m31305a = AbstractC7401q.m31305a(this.f19291a);
            if (file != null) {
                String m31305a2 = AbstractC7401q.m31305a(this.f19291a);
                if (c6864u2.isSendDefaultPii()) {
                    m35203n = file.getName() + " (" + m31305a2 + ")";
                } else {
                    int lastIndexOf = file.getName().lastIndexOf(46);
                    m35203n = (lastIndexOf <= 0 || lastIndexOf >= file.getName().length() + (-1)) ? AbstractC8323vk.m35203n("*** (", m31305a2, ")") : AbstractC0804Lz.m4594k("***", file.getName().substring(lastIndexOf), " (", m31305a2, ")");
                }
                interfaceC7262p0.mo31076f(m35203n);
                if (c6864u2.isSendDefaultPii()) {
                    interfaceC7262p0.mo31083m(file.getAbsolutePath(), "file.path");
                }
            } else {
                interfaceC7262p0.mo31076f(m31305a);
            }
            interfaceC7262p0.mo31083m(Long.valueOf(this.f19291a), "file.size");
            boolean mo30837a = c6864u2.getThreadChecker().mo30837a();
            interfaceC7262p0.mo31083m(Boolean.valueOf(mo30837a), "blocked_main_thread");
            if (mo30837a) {
                C6871W1 c6871w1 = (C6871W1) this.f19296f;
                c6871w1.getClass();
                ArrayList m30638i = c6871w1.m30638i(new Exception().getStackTrace(), false);
                if (m30638i == null) {
                    list = Collections.EMPTY_LIST;
                } else {
                    ArrayList arrayList = new ArrayList(m30638i.size());
                    Iterator it = m30638i.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (Boolean.TRUE.equals(((C7271A) next).f48930k)) {
                            arrayList.add(next);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = new ArrayList(m30638i.size());
                        Iterator it2 = m30638i.iterator();
                        while (it2.hasNext()) {
                            Object next2 = it2.next();
                            String str = ((C7271A) next2).f48925f;
                            if (str == null || (!str.startsWith("sun.") && !str.startsWith("java.") && !str.startsWith("android.") && !str.startsWith("com.android."))) {
                                arrayList.add(next2);
                            }
                        }
                    }
                    list = arrayList;
                }
                interfaceC7262p0.mo31083m(list, "call_stack");
            }
            interfaceC7262p0.mo31082l((EnumC7236l3) this.f19295e);
        }
    }

    /* renamed from: f */
    public synchronized void m8978f(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1741aH c1741aH = (C1741aH) it.next();
                synchronized (this) {
                    c1741aH.getClass();
                    AbstractC8978Ga2.m2710o(!c1741aH.f19921d);
                    c1741aH.f19921d = true;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[ORIG_RETURN, RETURN] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m8979g() {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.Object r0 = r5.f19296f     // Catch: java.lang.Throwable -> L82
            eZ0 r0 = (p000.C10792eZ0) r0     // Catch: java.lang.Throwable -> L82
            r0.getClass()     // Catch: java.lang.Throwable -> L82
            java.lang.Object r0 = r5.f19296f     // Catch: java.lang.Throwable -> L82
            eZ0 r0 = (p000.C10792eZ0) r0     // Catch: java.lang.Throwable -> L82
            int r0 = r0.f44230b     // Catch: java.lang.Throwable -> L82
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r5.f19293c     // Catch: java.lang.Throwable -> L87
            H9 r1 = (p000.C0473H9) r1     // Catch: java.lang.Throwable -> L87
            int r1 = r1.m2992j()     // Catch: java.lang.Throwable -> L87
            java.lang.Object r2 = r5.f19292b     // Catch: java.lang.Throwable -> L87
            H9 r2 = (p000.C0473H9) r2     // Catch: java.lang.Throwable -> L87
            int r2 = r2.m2992j()     // Catch: java.lang.Throwable -> L87
            int r1 = r1 - r2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            int r0 = r0 - r1
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r0 = java.lang.Math.min(r1, r0)     // Catch: java.lang.Throwable -> L82
            java.lang.Object r1 = r5.f19296f     // Catch: java.lang.Throwable -> L82
            eZ0 r1 = (p000.C10792eZ0) r1     // Catch: java.lang.Throwable -> L82
            int r2 = r1.f44231c     // Catch: java.lang.Throwable -> L82
            int r1 = r1.f44229a     // Catch: java.lang.Throwable -> L82
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L82
            java.lang.Object r3 = r5.f19293c     // Catch: java.lang.Throwable -> L84
            H9 r3 = (p000.C0473H9) r3     // Catch: java.lang.Throwable -> L84
            int r3 = r3.m2997o()     // Catch: java.lang.Throwable -> L84
            java.lang.Object r4 = r5.f19292b     // Catch: java.lang.Throwable -> L84
            H9 r4 = (p000.C0473H9) r4     // Catch: java.lang.Throwable -> L84
            int r4 = r4.m2997o()     // Catch: java.lang.Throwable -> L84
            int r3 = r3 - r4
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            int r1 = r1 - r3
            int r1 = java.lang.Math.min(r2, r1)     // Catch: java.lang.Throwable -> L82
            java.util.ArrayList r0 = r5.m8985n(r0, r1)     // Catch: java.lang.Throwable -> L82
            r5.m8978f(r0)     // Catch: java.lang.Throwable -> L82
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L6b
            java.util.Iterator r1 = r0.iterator()
        L57:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6b
            java.lang.Object r2 = r1.next()
            aH r2 = (p000.C1741aH) r2
            AN r2 = r5.m8984m(r2)
            p000.C0025AN.m164h(r2)
            goto L57
        L6b:
            if (r0 == 0) goto L81
            java.util.Iterator r0 = r0.iterator()
        L71:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L81
            java.lang.Object r1 = r0.next()
            aH r1 = (p000.C1741aH) r1
            m8972i(r1)
            goto L71
        L81:
            return
        L82:
            r0 = move-exception
            goto L8a
        L84:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L84
            throw r0     // Catch: java.lang.Throwable -> L82
        L87:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L87
            throw r0     // Catch: java.lang.Throwable -> L82
        L8a:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L82
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ZU0.m8979g():void");
    }

    @Override // p000.InterfaceC10629dZ0
    public C0025AN get(Object obj) {
        C1741aH c1741aH;
        Object obj2;
        C0025AN m8982k;
        obj.getClass();
        synchronized (this) {
            try {
                c1741aH = (C1741aH) ((C0473H9) this.f19292b).m3002u(obj);
                C0473H9 c0473h9 = (C0473H9) this.f19293c;
                synchronized (c0473h9) {
                    obj2 = ((LinkedHashMap) c0473h9.f5505d).get(obj);
                }
                C1741aH c1741aH2 = (C1741aH) obj2;
                m8982k = c1741aH2 != null ? m8982k(c1741aH2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        m8972i(c1741aH);
        m8981j();
        m8979g();
        return m8982k;
    }

    @Override // p000.InterfaceC10629dZ0
    /* renamed from: h */
    public C0025AN mo8980h(Object obj, C0025AN c0025an) {
        return m8975c(obj, c0025an, null);
    }

    /* renamed from: j */
    public synchronized void m8981j() {
        if (this.f19291a + ((C10792eZ0) this.f19296f).f44233e > SystemClock.uptimeMillis()) {
            return;
        }
        this.f19291a = SystemClock.uptimeMillis();
        C10792eZ0 c10792eZ0 = (C10792eZ0) ((InterfaceC12024m32) this.f19295e).get();
        AbstractC8978Ga2.m2708n(c10792eZ0, "mMemoryCacheParamsSupplier returned null");
        this.f19296f = c10792eZ0;
    }

    /* renamed from: k */
    public synchronized C0025AN m8982k(C1741aH c1741aH) {
        synchronized (this) {
            AbstractC8978Ga2.m2710o(!c1741aH.f19921d);
            c1741aH.f19920c++;
        }
        return C0025AN.m162G(c1741aH.f19919b.m169p(), new C9568Qz0(false, this, c1741aH), C0025AN.f204f);
        return C0025AN.m162G(c1741aH.f19919b.m169p(), new C9568Qz0(false, this, c1741aH), C0025AN.f204f);
    }

    /* renamed from: l */
    public Object m8983l(InterfaceC7203a interfaceC7203a) {
        try {
            Object call = interfaceC7203a.call();
            if (call instanceof Integer) {
                int intValue = ((Integer) call).intValue();
                if (intValue != -1) {
                    this.f19291a += intValue;
                    return call;
                }
            } else if (call instanceof Long) {
                long longValue = ((Long) call).longValue();
                if (longValue != -1) {
                    this.f19291a += longValue;
                }
            }
            return call;
        } catch (IOException e) {
            this.f19295e = EnumC7236l3.INTERNAL_ERROR;
            InterfaceC7262p0 interfaceC7262p0 = (InterfaceC7262p0) this.f19292b;
            if (interfaceC7262p0 != null) {
                interfaceC7262p0.mo31078h(e);
            }
            throw e;
        }
    }

    /* renamed from: m */
    public synchronized C0025AN m8984m(C1741aH c1741aH) {
        c1741aH.getClass();
        return (c1741aH.f19921d && c1741aH.f19920c == 0) ? c1741aH.f19919b : null;
    }

    /* renamed from: n */
    public synchronized ArrayList m8985n(int i, int i2) {
        Object next;
        int max = Math.max(i, 0);
        int max2 = Math.max(i2, 0);
        if (((C0473H9) this.f19292b).m2992j() <= max && ((C0473H9) this.f19292b).m2997o() <= max2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (((C0473H9) this.f19292b).m2992j() <= max && ((C0473H9) this.f19292b).m2997o() <= max2) {
                return arrayList;
            }
            C0473H9 c0473h9 = (C0473H9) this.f19292b;
            synchronized (c0473h9) {
                next = ((LinkedHashMap) c0473h9.f5505d).isEmpty() ? null : ((LinkedHashMap) c0473h9.f5505d).keySet().iterator().next();
            }
            if (next == null) {
                throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(((C0473H9) this.f19292b).m2992j()), Integer.valueOf(((C0473H9) this.f19292b).m2997o())));
            }
            ((C0473H9) this.f19292b).m3002u(next);
            arrayList.add((C1741aH) ((C0473H9) this.f19293c).m3002u(next));
        }
    }

    public ZU0(Cl2 cl2, InterfaceC12024m32 interfaceC12024m32) {
        new WeakHashMap();
        this.f19294d = cl2;
        this.f19292b = new C0473H9(new Q71(this, cl2));
        this.f19293c = new C0473H9(new Q71(this, cl2));
        this.f19295e = interfaceC12024m32;
        C10792eZ0 c10792eZ0 = (C10792eZ0) interfaceC12024m32.get();
        AbstractC8978Ga2.m2708n(c10792eZ0, "mMemoryCacheParamsSupplier returned null");
        this.f19296f = c10792eZ0;
        this.f19291a = SystemClock.uptimeMillis();
    }
}
