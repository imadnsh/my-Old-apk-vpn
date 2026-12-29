package p000;

import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.engine.GlideException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.function.Supplier;

/* renamed from: yM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC8496yM implements InterfaceC8561zJ, Runnable, Comparable, F50 {

    /* renamed from: H */
    public static final C14075yg1 f61048H = new C14075yg1("glide_thread_priority_override", null, C14075yg1.f61328e);

    /* renamed from: A */
    public volatile InterfaceC0021AJ f61049A;

    /* renamed from: B */
    public volatile boolean f61050B;

    /* renamed from: C */
    public volatile boolean f61051C;

    /* renamed from: D */
    public boolean f61052D;

    /* renamed from: E */
    public int f61053E;

    /* renamed from: F */
    public int f61054F;

    /* renamed from: G */
    public int f61055G;

    /* renamed from: d */
    public final C13642vy2 f61059d;

    /* renamed from: e */
    public final InterfaceC13291tq1 f61060e;

    /* renamed from: h */
    public C13589vh0 f61063h;

    /* renamed from: i */
    public KF0 f61064i;

    /* renamed from: j */
    public EnumC10359bs1 f61065j;

    /* renamed from: k */
    public Y00 f61066k;

    /* renamed from: l */
    public int f61067l;

    /* renamed from: m */
    public int f61068m;

    /* renamed from: n */
    public C7741nU f61069n;

    /* renamed from: o */
    public C8721Bg1 f61070o;

    /* renamed from: p */
    public W00 f61071p;

    /* renamed from: q */
    public int f61072q;

    /* renamed from: r */
    public long f61073r;

    /* renamed from: s */
    public Object f61074s;

    /* renamed from: t */
    public C8668Ah0 f61075t;

    /* renamed from: u */
    public Supplier f61076u;

    /* renamed from: v */
    public Thread f61077v;

    /* renamed from: w */
    public KF0 f61078w;

    /* renamed from: x */
    public KF0 f61079x;

    /* renamed from: y */
    public Object f61080y;

    /* renamed from: z */
    public InterfaceC8493yJ f61081z;

    /* renamed from: a */
    public final C8297vM f61056a = new C8297vM();

    /* renamed from: b */
    public final ArrayList f61057b = new ArrayList();

    /* renamed from: c */
    public final C12996s02 f61058c = new C12996s02();

    /* renamed from: f */
    public final C0495HS f61061f = new C0495HS();

    /* renamed from: g */
    public final C0917Nj f61062g = new C0917Nj();

    public RunnableC8496yM(C13642vy2 c13642vy2, C7473jU c7473jU) {
        this.f61059d = c13642vy2;
        this.f61060e = c7473jU;
    }

    @Override // p000.InterfaceC8561zJ
    /* renamed from: a */
    public final void mo3818a(KF0 kf0, Object obj, InterfaceC8493yJ interfaceC8493yJ, int i, KF0 kf02) {
        this.f61078w = kf0;
        this.f61080y = obj;
        this.f61081z = interfaceC8493yJ;
        this.f61055G = i;
        this.f61079x = kf02;
        this.f61052D = kf0 != this.f61056a.m35120a().get(0);
        if (Thread.currentThread() != this.f61077v) {
            m36075l(3);
        } else {
            m36069f();
        }
    }

    @Override // p000.F50
    /* renamed from: b */
    public final C12996s02 mo1511b() {
        return this.f61058c;
    }

    @Override // p000.InterfaceC8561zJ
    /* renamed from: c */
    public final void mo3819c(KF0 kf0, Exception exc, InterfaceC8493yJ interfaceC8493yJ, int i) {
        interfaceC8493yJ.mo2371b();
        GlideException glideException = new GlideException("Fetching data failed", Collections.singletonList(exc));
        Class mo2370a = interfaceC8493yJ.mo2370a();
        glideException.f26597b = kf0;
        glideException.f26598c = i;
        glideException.f26599d = mo2370a;
        this.f61057b.add(glideException);
        if (Thread.currentThread() != this.f61077v) {
            m36075l(2);
        } else {
            m36077n();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        RunnableC8496yM runnableC8496yM = (RunnableC8496yM) obj;
        int ordinal = this.f61065j.ordinal() - runnableC8496yM.f61065j.ordinal();
        return ordinal == 0 ? this.f61072q - runnableC8496yM.f61072q : ordinal;
    }

    /* renamed from: d */
    public final JH1 m36067d(InterfaceC8493yJ interfaceC8493yJ, Object obj, int i) {
        if (obj == null) {
            return null;
        }
        try {
            int i2 = AbstractC13715wS0.f59737b;
            long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            JH1 m36068e = m36068e(i, obj);
            if (Log.isLoggable("DecodeJob", 2)) {
                m36072i(elapsedRealtimeNanos, "Decoded result " + m36068e, null);
            }
            return m36068e;
        } finally {
            interfaceC8493yJ.mo2371b();
        }
    }

    /* renamed from: e */
    public final JH1 m36068e(int i, Object obj) {
        Class<?> cls = obj.getClass();
        C8297vM c8297vM = this.f61056a;
        ZP0 m35122c = c8297vM.m35122c(cls);
        C8721Bg1 c8721Bg1 = this.f61070o;
        boolean z = i == 4 || c8297vM.f59013r;
        C14075yg1 c14075yg1 = C0295EV.f3425i;
        Boolean bool = (Boolean) c8721Bg1.m711a(c14075yg1);
        if (bool == null || (bool.booleanValue() && !z)) {
            c8721Bg1 = new C8721Bg1();
            C1452Vs c1452Vs = this.f61070o.f1209b;
            C1452Vs c1452Vs2 = c8721Bg1.f1209b;
            c1452Vs2.mo7766g(c1452Vs);
            c1452Vs2.put(c14075yg1, Boolean.valueOf(z));
        }
        C8721Bg1 c8721Bg12 = c8721Bg1;
        InterfaceC0549IJ m29413g = this.f61063h.m35184a().m29413g(obj);
        try {
            return m35122c.m8957a(this.f61067l, this.f61068m, new C6454dm(this, i, 4), m29413g, c8721Bg12);
        } finally {
            m29413g.mo3443b();
        }
    }

    /* renamed from: f */
    public final void m36069f() {
        JH1 jh1;
        boolean m5027b;
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            m36072i(this.f61073r, "Retrieved data", "data: " + this.f61080y + ", cache key: " + this.f61078w + ", fetcher: " + this.f61081z);
        }
        DR0 dr0 = null;
        if (this.f61075t.f452a.containsKey(AbstractC13263th0.class) && (supplier = this.f61076u) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), ((Integer) this.f61076u.get()).intValue());
            } catch (IllegalArgumentException | SecurityException e) {
                this.f61076u = null;
                if (Log.isLoggable("DecodeJob", 2)) {
                    Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
                }
            }
        }
        try {
            jh1 = m36067d(this.f61081z, this.f61080y, this.f61055G);
        } catch (GlideException e2) {
            KF0 kf0 = this.f61079x;
            int i = this.f61055G;
            e2.f26597b = kf0;
            e2.f26598c = i;
            e2.f26599d = null;
            this.f61057b.add(e2);
            jh1 = null;
        }
        if (jh1 == null) {
            m36077n();
            return;
        }
        int i2 = this.f61055G;
        boolean z = this.f61052D;
        if (jh1 instanceof InterfaceC9344Mv0) {
            ((InterfaceC9344Mv0) jh1).initialize();
        }
        if (((DR0) this.f61061f.f5795c) != null) {
            dr0 = (DR0) DR0.f2668e.mo3940b();
            dr0.f2672d = false;
            dr0.f2671c = true;
            dr0.f2670b = jh1;
            jh1 = dr0;
        }
        if (this.f61075t.f452a.containsKey(AbstractC13263th0.class)) {
            m36076m();
        }
        m36079p();
        W00 w00 = this.f61071p;
        synchronized (w00) {
            w00.f16632n = jh1;
            w00.f16633o = i2;
            w00.f16640v = z;
        }
        synchronized (w00) {
            try {
                w00.f16620b.m34045a();
                if (w00.f16639u) {
                    w00.f16632n.recycle();
                    w00.m7810g();
                } else {
                    if (w00.f16619a.f15945a.isEmpty()) {
                        throw new IllegalStateException("Received a resource without any callbacks to notify");
                    }
                    if (w00.f16634p) {
                        throw new IllegalStateException("Already have resource");
                    }
                    C8364wN c8364wN = w00.f16623e;
                    JH1 jh12 = w00.f16632n;
                    boolean z2 = w00.f16630l;
                    Y00 y00 = w00.f16629k;
                    Z00 z00 = w00.f16621c;
                    c8364wN.getClass();
                    w00.f16637s = new C10059a10(jh12, z2, true, y00, z00);
                    w00.f16634p = true;
                    V00 v00 = w00.f16619a;
                    v00.getClass();
                    ArrayList arrayList = new ArrayList(v00.f15945a);
                    w00.m7808e(arrayList.size() + 1);
                    ((S00) w00.f16624f).m6562d(w00, w00.f16629k, w00.f16637s);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        U00 u00 = (U00) it.next();
                        u00.f15131b.execute(new T00(w00, u00.f15130a, 1));
                    }
                    w00.m7807d();
                }
            } finally {
            }
        }
        this.f61053E = 5;
        try {
            C0495HS c0495hs = this.f61061f;
            if (((DR0) c0495hs.f5795c) != null) {
                C13642vy2 c13642vy2 = this.f61059d;
                C8721Bg1 c8721Bg1 = this.f61070o;
                c0495hs.getClass();
                try {
                    c13642vy2.m35259f().mo10890j((KF0) c0495hs.f5793a, new C0495HS((SH1) c0495hs.f5794b, (DR0) c0495hs.f5795c, c8721Bg1));
                    ((DR0) c0495hs.f5795c).m1512c();
                } catch (Throwable th) {
                    ((DR0) c0495hs.f5795c).m1512c();
                    throw th;
                }
            }
            C0917Nj c0917Nj = this.f61062g;
            synchronized (c0917Nj) {
                c0917Nj.f10401b = true;
                m5027b = c0917Nj.m5027b();
            }
            if (m5027b) {
                m36074k();
            }
        } finally {
            if (dr0 != null) {
                dr0.m1512c();
            }
        }
    }

    /* renamed from: g */
    public final InterfaceC0021AJ m36070g() {
        int m4582A = AbstractC0804Lz.m4582A(this.f61053E);
        C8297vM c8297vM = this.f61056a;
        if (m4582A == 1) {
            return new KH1(c8297vM, this);
        }
        if (m4582A == 2) {
            return new C8228uJ(c8297vM.m35120a(), c8297vM, this);
        }
        if (m4582A == 3) {
            return new JX1(c8297vM, this);
        }
        if (m4582A == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(AbstractC8432xM.m35738x(this.f61053E)));
    }

    /* renamed from: h */
    public final int m36071h(int i) {
        boolean z;
        boolean z2;
        int m4582A = AbstractC0804Lz.m4582A(i);
        if (m4582A == 0) {
            switch (this.f61069n.f53229a) {
                case 0:
                case 1:
                    z = false;
                    break;
                default:
                    z = true;
                    break;
            }
            if (z) {
                return 2;
            }
            return m36071h(2);
        }
        if (m4582A != 1) {
            if (m4582A == 2) {
                return 4;
            }
            if (m4582A == 3 || m4582A == 5) {
                return 6;
            }
            throw new IllegalArgumentException("Unrecognized stage: ".concat(AbstractC8432xM.m35738x(i)));
        }
        switch (this.f61069n.f53229a) {
            case 0:
                z2 = false;
                break;
            case 1:
            default:
                z2 = true;
                break;
        }
        if (z2) {
            return 3;
        }
        return m36071h(3);
    }

    /* renamed from: i */
    public final void m36072i(long j, String str, String str2) {
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " in ");
        m4816w.append(AbstractC13715wS0.m35396a(j));
        m4816w.append(", load key: ");
        m4816w.append(this.f61066k);
        m4816w.append(str2 != null ? ", ".concat(str2) : "");
        m4816w.append(", thread: ");
        m4816w.append(Thread.currentThread().getName());
        Log.v("DecodeJob", m4816w.toString());
    }

    /* renamed from: j */
    public final void m36073j() {
        boolean m5027b;
        if (this.f61075t.f452a.containsKey(AbstractC13263th0.class)) {
            m36076m();
        }
        m36079p();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.f61057b));
        W00 w00 = this.f61071p;
        synchronized (w00) {
            w00.f16635q = glideException;
        }
        synchronized (w00) {
            try {
                w00.f16620b.m34045a();
                if (w00.f16639u) {
                    w00.m7810g();
                } else {
                    if (w00.f16619a.f15945a.isEmpty()) {
                        throw new IllegalStateException("Received an exception without any callbacks to notify");
                    }
                    if (w00.f16636r) {
                        throw new IllegalStateException("Already failed once");
                    }
                    w00.f16636r = true;
                    Y00 y00 = w00.f16629k;
                    V00 v00 = w00.f16619a;
                    v00.getClass();
                    ArrayList arrayList = new ArrayList(v00.f15945a);
                    w00.m7808e(arrayList.size() + 1);
                    ((S00) w00.f16624f).m6562d(w00, y00, null);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        U00 u00 = (U00) it.next();
                        u00.f15131b.execute(new T00(w00, u00.f15130a, 0));
                    }
                    w00.m7807d();
                }
            } finally {
            }
        }
        C0917Nj c0917Nj = this.f61062g;
        synchronized (c0917Nj) {
            c0917Nj.f10402c = true;
            m5027b = c0917Nj.m5027b();
        }
        if (m5027b) {
            m36074k();
        }
    }

    /* renamed from: k */
    public final void m36074k() {
        C0917Nj c0917Nj = this.f61062g;
        synchronized (c0917Nj) {
            c0917Nj.f10401b = false;
            c0917Nj.f10400a = false;
            c0917Nj.f10402c = false;
        }
        C0495HS c0495hs = this.f61061f;
        c0495hs.f5793a = null;
        c0495hs.f5794b = null;
        c0495hs.f5795c = null;
        C8297vM c8297vM = this.f61056a;
        c8297vM.f58998c = null;
        c8297vM.f58999d = null;
        c8297vM.f59009n = null;
        c8297vM.f59002g = null;
        c8297vM.f59006k = null;
        c8297vM.f59004i = null;
        c8297vM.f59010o = null;
        c8297vM.f59005j = null;
        c8297vM.f59011p = null;
        c8297vM.f58996a.clear();
        c8297vM.f59007l = false;
        c8297vM.f58997b.clear();
        c8297vM.f59008m = false;
        this.f61050B = false;
        this.f61063h = null;
        this.f61064i = null;
        this.f61070o = null;
        this.f61065j = null;
        this.f61066k = null;
        this.f61071p = null;
        this.f61053E = 0;
        this.f61049A = null;
        this.f61077v = null;
        this.f61078w = null;
        this.f61080y = null;
        this.f61055G = 0;
        this.f61081z = null;
        this.f61073r = 0L;
        this.f61051C = false;
        this.f61074s = null;
        this.f61057b.clear();
        this.f61060e.mo3939a(this);
    }

    /* renamed from: l */
    public final void m36075l(int i) {
        this.f61054F = i;
        W00 w00 = this.f61071p;
        (w00.f16631m ? w00.f16627i : w00.f16626h).execute(this);
    }

    /* renamed from: m */
    public final void m36076m() {
        if (!this.f61075t.f452a.containsKey(AbstractC13263th0.class)) {
            throw new IllegalStateException("OverrideGlideThreadPriority experiment is not enabled.");
        }
        Supplier supplier = this.f61076u;
        if (supplier == null || supplier.get() == null) {
            return;
        }
        try {
            Process.setThreadPriority(Process.myTid(), 9);
        } catch (IllegalArgumentException | SecurityException e) {
            this.f61076u = null;
            if (Log.isLoggable("DecodeJob", 2)) {
                Log.v("DecodeJob", "Failed to set thread priority; using default priority for any subsequent jobs.", e);
            }
        }
    }

    /* renamed from: n */
    public final void m36077n() {
        this.f61077v = Thread.currentThread();
        int i = AbstractC13715wS0.f59737b;
        this.f61073r = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        while (!this.f61051C && this.f61049A != null && !(z = this.f61049A.mo136b())) {
            this.f61053E = m36071h(this.f61053E);
            this.f61049A = m36070g();
            if (this.f61053E == 4) {
                m36075l(2);
                return;
            }
        }
        if ((this.f61053E == 6 || this.f61051C) && !z) {
            m36073j();
        }
    }

    /* renamed from: o */
    public final void m36078o() {
        int m4582A = AbstractC0804Lz.m4582A(this.f61054F);
        if (m4582A == 0) {
            this.f61053E = m36071h(1);
            this.f61049A = m36070g();
            m36077n();
        } else if (m4582A == 1) {
            m36077n();
        } else if (m4582A == 2) {
            m36069f();
        } else {
            int i = this.f61054F;
            throw new IllegalStateException("Unrecognized run reason: ".concat(i != 1 ? i != 2 ? i != 3 ? "null" : "DECODE_DATA" : "SWITCH_TO_SOURCE_SERVICE" : "INITIALIZE"));
        }
    }

    /* renamed from: p */
    public final void m36079p() {
        this.f61058c.m34045a();
        if (this.f61050B) {
            throw new IllegalStateException("Already notified", this.f61057b.isEmpty() ? null : (Throwable) AbstractC8323vk.m35196g(1, this.f61057b));
        }
        this.f61050B = true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC8493yJ interfaceC8493yJ = this.f61081z;
        try {
            try {
                if (this.f61051C) {
                    m36073j();
                    if (interfaceC8493yJ != null) {
                        interfaceC8493yJ.mo2371b();
                        return;
                    }
                    return;
                }
                m36078o();
                if (interfaceC8493yJ != null) {
                    interfaceC8493yJ.mo2371b();
                }
            } catch (Throwable th) {
                if (interfaceC8493yJ != null) {
                    interfaceC8493yJ.mo2371b();
                }
                throw th;
            }
        } catch (C7986qt e) {
            throw e;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f61051C + ", stage: " + AbstractC8432xM.m35738x(this.f61053E), th2);
            }
            if (this.f61053E != 5) {
                this.f61057b.add(th2);
                m36073j();
            }
            if (!this.f61051C) {
                throw th2;
            }
            throw th2;
        }
    }
}
