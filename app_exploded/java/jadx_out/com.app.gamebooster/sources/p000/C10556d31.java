package p000;

import android.util.Pair;
import com.unity3d.services.UnityAdsConstants;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: d31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10556d31 {

    /* renamed from: a */
    public final Object f43040a;

    /* renamed from: b */
    public final CopyOnWriteArraySet f43041b = new CopyOnWriteArraySet();

    /* renamed from: c */
    public Closeable f43042c;

    /* renamed from: d */
    public float f43043d;

    /* renamed from: e */
    public int f43044e;

    /* renamed from: f */
    public C0249Dm f43045f;

    /* renamed from: g */
    public C0807M1 f43046g;

    /* renamed from: h */
    public final /* synthetic */ C0380Fo f43047h;

    public C10556d31(C0380Fo c0380Fo, Object obj) {
        this.f43047h = c0380Fo;
        this.f43040a = obj;
    }

    /* renamed from: b */
    public static void m28681b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* renamed from: a */
    public final boolean m28682a(AbstractC7491jm abstractC7491jm, InterfaceC13623vs1 interfaceC13623vs1) {
        C10556d31 c10556d31;
        Pair create = Pair.create(abstractC7491jm, interfaceC13623vs1);
        synchronized (this) {
            try {
                C0380Fo c0380Fo = this.f43047h;
                Object obj = this.f43040a;
                synchronized (c0380Fo) {
                    c10556d31 = (C10556d31) c0380Fo.f4525a.get(obj);
                }
                if (c10556d31 != this) {
                    return false;
                }
                this.f43041b.add(create);
                ArrayList m28691k = m28691k();
                ArrayList m28692l = m28692l();
                ArrayList m28690j = m28690j();
                Closeable closeable = this.f43042c;
                float f = this.f43043d;
                int i = this.f43044e;
                C0249Dm.m1587c(m28691k);
                C0249Dm.m1588d(m28692l);
                C0249Dm.m1586b(m28690j);
                synchronized (create) {
                    try {
                        synchronized (this) {
                            if (closeable != this.f43042c) {
                                closeable = null;
                            } else if (closeable != null) {
                                closeable = this.f43047h.m2384c(closeable);
                            }
                        }
                        if (closeable != null) {
                            if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                abstractC7491jm.m31769i(f);
                            }
                            abstractC7491jm.m31768g(i, closeable);
                            m28681b(closeable);
                        }
                    } catch (Throwable th) {
                        throw th;
                    } finally {
                    }
                }
                ((C0249Dm) interfaceC13623vs1).m1589a(new C8784Cl0(this, false, create, 1));
                return true;
            } finally {
            }
        }
    }

    /* renamed from: c */
    public final synchronized boolean m28683c() {
        Iterator it = this.f43041b.iterator();
        while (it.hasNext()) {
            if (((C0249Dm) ((InterfaceC13623vs1) ((Pair) it.next()).second)).m1591f()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public final synchronized boolean m28684d() {
        Iterator it = this.f43041b.iterator();
        while (it.hasNext()) {
            if (!((C0249Dm) ((InterfaceC13623vs1) ((Pair) it.next()).second)).m1592g()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: e */
    public final synchronized EnumC10039Zr1 m28685e() {
        EnumC10039Zr1 enumC10039Zr1;
        EnumC10039Zr1 enumC10039Zr12;
        enumC10039Zr1 = EnumC10039Zr1.f19650b;
        Iterator it = this.f43041b.iterator();
        while (it.hasNext()) {
            C0249Dm c0249Dm = (C0249Dm) ((InterfaceC13623vs1) ((Pair) it.next()).second);
            synchronized (c0249Dm) {
                enumC10039Zr12 = c0249Dm.f2894h;
            }
            EnumC10039Zr1.f19649a.getClass();
            AbstractC10379bz0.m10865q(enumC10039Zr12, "priority2");
            if (enumC10039Zr1.ordinal() <= enumC10039Zr12.ordinal()) {
                enumC10039Zr1 = enumC10039Zr12;
            }
        }
        return enumC10039Zr1;
    }

    /* renamed from: f */
    public final void m28686f(C0807M1 c0807m1, Throwable th) {
        synchronized (this) {
            try {
                if (this.f43046g != c0807m1) {
                    return;
                }
                Iterator it = this.f43041b.iterator();
                this.f43041b.clear();
                this.f43047h.m2386e(this.f43040a, this);
                m28681b(this.f43042c);
                this.f43042c = null;
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        try {
                            Object obj = pair.second;
                            ((C0249Dm) ((InterfaceC13623vs1) obj)).f2889c.mo3614h((InterfaceC13623vs1) obj, this.f43047h.f4527c, th, null);
                            C0249Dm c0249Dm = this.f43045f;
                            if (c0249Dm != null) {
                                ((C0249Dm) ((InterfaceC13623vs1) pair.second)).m1594i(c0249Dm.f2892f);
                            }
                            ((AbstractC7491jm) pair.first).m31767e(th);
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: g */
    public final void m28687g(C0807M1 c0807m1, Closeable closeable, int i) {
        synchronized (this) {
            try {
                if (this.f43046g != c0807m1) {
                    return;
                }
                m28681b(this.f43042c);
                this.f43042c = null;
                Iterator it = this.f43041b.iterator();
                int size = this.f43041b.size();
                if (AbstractC7491jm.m31764b(i)) {
                    this.f43042c = this.f43047h.m2384c(closeable);
                    this.f43044e = i;
                } else {
                    this.f43041b.clear();
                    this.f43047h.m2386e(this.f43040a, this);
                }
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        try {
                            if (AbstractC7491jm.m31763a(i)) {
                                Object obj = pair.second;
                                ((C0249Dm) ((InterfaceC13623vs1) obj)).f2889c.mo3607a((InterfaceC13623vs1) obj, this.f43047h.f4527c, null);
                                C0249Dm c0249Dm = this.f43045f;
                                if (c0249Dm != null) {
                                    ((C0249Dm) ((InterfaceC13623vs1) pair.second)).m1594i(c0249Dm.f2892f);
                                }
                                InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) pair.second;
                                C0249Dm c0249Dm2 = (C0249Dm) interfaceC13623vs1;
                                c0249Dm2.m1593h(Integer.valueOf(size), this.f43047h.f4528d);
                            }
                            ((AbstractC7491jm) pair.first).m31768g(i, closeable);
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: h */
    public final void m28688h(C0807M1 c0807m1, float f) {
        synchronized (this) {
            try {
                if (this.f43046g != c0807m1) {
                    return;
                }
                this.f43043d = f;
                Iterator it = this.f43041b.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    synchronized (pair) {
                        ((AbstractC7491jm) pair.first).m31769i(f);
                    }
                }
            } finally {
            }
        }
    }

    /* renamed from: i */
    public final void m28689i(int i) {
        synchronized (this) {
            try {
                boolean z = false;
                if (!(this.f43045f == null)) {
                    throw new IllegalArgumentException();
                }
                if (!(this.f43046g == null)) {
                    throw new IllegalArgumentException();
                }
                if (this.f43041b.isEmpty()) {
                    this.f43047h.m2386e(this.f43040a, this);
                    return;
                }
                InterfaceC13623vs1 interfaceC13623vs1 = (InterfaceC13623vs1) ((Pair) this.f43041b.iterator().next()).second;
                C0249Dm c0249Dm = new C0249Dm(((C0249Dm) interfaceC13623vs1).f2887a, ((C0249Dm) interfaceC13623vs1).f2888b, null, ((C0249Dm) interfaceC13623vs1).f2889c, ((C0249Dm) interfaceC13623vs1).f2890d, ((C0249Dm) interfaceC13623vs1).f2891e, m28684d(), m28683c(), m28685e(), ((C0249Dm) interfaceC13623vs1).f2898l);
                this.f43045f = c0249Dm;
                c0249Dm.m1594i(((C0249Dm) interfaceC13623vs1).f2892f);
                if (i == 0) {
                    throw null;
                }
                if (i != 3) {
                    C0249Dm c0249Dm2 = this.f43045f;
                    int m4582A = AbstractC0804Lz.m4582A(i);
                    if (m4582A == 0) {
                        z = true;
                    } else if (m4582A != 1) {
                        if (m4582A == 2) {
                            throw new IllegalStateException("No boolean equivalent for UNSET");
                        }
                        throw new IllegalStateException("Unrecognized TriState value: ".concat(i != 1 ? i != 2 ? i != 3 ? "null" : "UNSET" : "NO" : "YES"));
                    }
                    c0249Dm2.m1593h(Boolean.valueOf(z), "started_as_prefetch");
                }
                C0807M1 c0807m1 = new C0807M1(this, 1);
                this.f43046g = c0807m1;
                this.f43047h.f4526b.mo1850b(c0807m1, this.f43045f);
            } finally {
            }
        }
    }

    /* renamed from: j */
    public final synchronized ArrayList m28690j() {
        C0249Dm c0249Dm = this.f43045f;
        ArrayList arrayList = null;
        if (c0249Dm == null) {
            return null;
        }
        boolean m28683c = m28683c();
        synchronized (c0249Dm) {
            if (m28683c != c0249Dm.f2895i) {
                c0249Dm.f2895i = m28683c;
                arrayList = new ArrayList(c0249Dm.f2897k);
            }
        }
        return arrayList;
    }

    /* renamed from: k */
    public final synchronized ArrayList m28691k() {
        C0249Dm c0249Dm = this.f43045f;
        ArrayList arrayList = null;
        if (c0249Dm == null) {
            return null;
        }
        boolean m28684d = m28684d();
        synchronized (c0249Dm) {
            if (m28684d != c0249Dm.f2893g) {
                c0249Dm.f2893g = m28684d;
                arrayList = new ArrayList(c0249Dm.f2897k);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public final synchronized ArrayList m28692l() {
        ArrayList arrayList;
        C0249Dm c0249Dm = this.f43045f;
        if (c0249Dm == null) {
            return null;
        }
        EnumC10039Zr1 m28685e = m28685e();
        synchronized (c0249Dm) {
            if (m28685e == c0249Dm.f2894h) {
                arrayList = null;
            } else {
                c0249Dm.f2894h = m28685e;
                arrayList = new ArrayList(c0249Dm.f2897k);
            }
        }
        return arrayList;
    }
}
