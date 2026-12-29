package p000;

import android.os.StatFs;
import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: CU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0165CU implements Q60 {

    /* renamed from: m */
    public static final long f1923m = TimeUnit.HOURS.toMillis(2);

    /* renamed from: n */
    public static final long f1924n = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a */
    public final long f1925a;

    /* renamed from: b */
    public final long f1926b;

    /* renamed from: c */
    public long f1927c;

    /* renamed from: d */
    public final HashSet f1928d;

    /* renamed from: e */
    public long f1929e;

    /* renamed from: f */
    public final C10058a02 f1930f;

    /* renamed from: g */
    public final C8108sY f1931g;

    /* renamed from: h */
    public final W81 f1932h;

    /* renamed from: i */
    public final U81 f1933i;

    /* renamed from: j */
    public final C0032AU f1934j;

    /* renamed from: k */
    public final X81 f1935k;

    /* renamed from: l */
    public final Object f1936l = new Object();

    public C0165CU(C8108sY c8108sY, W81 w81, C0098BU c0098bu, V81 v81, U81 u81, ExecutorService executorService) {
        C10058a02 c10058a02;
        this.f1925a = c0098bu.f1087a;
        long j = c0098bu.f1088b;
        this.f1926b = j;
        this.f1927c = j;
        C10058a02 c10058a022 = C10058a02.f19752h;
        synchronized (C10058a02.class) {
            try {
                if (C10058a02.f19752h == null) {
                    C10058a02.f19752h = new C10058a02();
                }
                c10058a02 = C10058a02.f19752h;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1930f = c10058a02;
        this.f1931g = c8108sY;
        this.f1932h = w81;
        this.f1929e = -1L;
        this.f1933i = u81;
        C0032AU c0032au = new C0032AU();
        c0032au.f227a = false;
        c0032au.f228b = -1L;
        c0032au.f229c = -1L;
        this.f1934j = c0032au;
        this.f1935k = X81.f17445k;
        this.f1928d = new HashSet();
        new CountDownLatch(0);
    }

    /* renamed from: a */
    public final void m1198a(long j) {
        C8108sY c8108sY = this.f1931g;
        try {
            ArrayList m1200c = m1200c(c8108sY.mo6360f());
            C0032AU c0032au = this.f1934j;
            long m180a = c0032au.m180a() - j;
            Iterator it = m1200c.iterator();
            int i = 0;
            long j2 = 0;
            while (it.hasNext()) {
                C1025PN c1025pn = (C1025PN) it.next();
                if (j2 > m180a) {
                    break;
                }
                long mo6359e = c8108sY.mo6359e(c1025pn);
                this.f1928d.remove(c1025pn.f11528a);
                if (mo6359e > 0) {
                    i++;
                    j2 += mo6359e;
                    Ow2.m5452u().m5471x();
                }
            }
            c0032au.m181b(-j2, -i);
            c8108sY.mo6355a();
        } catch (IOException e) {
            e.getMessage();
            this.f1933i.getClass();
            throw e;
        }
    }

    /* renamed from: b */
    public final P60 m1199b(C13231tU1 c13231tU1) {
        P60 p60;
        Ow2 m5452u = Ow2.m5452u();
        try {
            synchronized (this.f1936l) {
                try {
                    ArrayList m33625S = AbstractC12776qh2.m33625S(c13231tU1);
                    String str = null;
                    p60 = null;
                    for (int i = 0; i < m33625S.size() && (p60 = this.f1931g.mo6357c((str = (String) m33625S.get(i)), c13231tU1)) == null; i++) {
                    }
                    if (p60 == null) {
                        this.f1928d.remove(str);
                    } else {
                        str.getClass();
                        this.f1928d.add(str);
                    }
                } finally {
                }
            }
            return p60;
        } catch (IOException unused) {
            this.f1933i.getClass();
            return null;
        } finally {
            m5452u.m5471x();
        }
    }

    /* renamed from: c */
    public final ArrayList m1200c(Collection collection) {
        this.f1935k.getClass();
        long currentTimeMillis = System.currentTimeMillis() + f1923m;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C1025PN c1025pn = (C1025PN) it.next();
            if (c1025pn.m5606a() > currentTimeMillis) {
                arrayList.add(c1025pn);
            } else {
                arrayList2.add(c1025pn);
            }
        }
        this.f1932h.getClass();
        Collections.sort(arrayList2, new C12101mb0(12));
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* renamed from: d */
    public final boolean m1201d(C13231tU1 c13231tU1) {
        synchronized (this.f1936l) {
            if (m1202e(c13231tU1)) {
                return true;
            }
            try {
                ArrayList m33625S = AbstractC12776qh2.m33625S(c13231tU1);
                for (int i = 0; i < m33625S.size(); i++) {
                    String str = (String) m33625S.get(i);
                    if (this.f1931g.mo6358d(str, c13231tU1)) {
                        this.f1928d.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    /* renamed from: e */
    public final boolean m1202e(C13231tU1 c13231tU1) {
        synchronized (this.f1936l) {
            try {
                ArrayList m33625S = AbstractC12776qh2.m33625S(c13231tU1);
                for (int i = 0; i < m33625S.size(); i++) {
                    if (this.f1928d.contains((String) m33625S.get(i))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public final P60 m1203f(InterfaceC0993Os interfaceC0993Os, C8585zg c8585zg) {
        String m33648l0;
        P60 m3187t;
        Ow2 m5452u = Ow2.m5452u();
        synchronized (this.f1936l) {
            AbstractC10379bz0.m10865q(interfaceC0993Os, "key");
            try {
                if (interfaceC0993Os instanceof F21) {
                    Object obj = ((F21) interfaceC0993Os).f3924a.get(0);
                    AbstractC10379bz0.m10864p(obj, "get(...)");
                    m33648l0 = AbstractC12776qh2.m33648l0((InterfaceC0993Os) obj);
                } else {
                    m33648l0 = AbstractC12776qh2.m33648l0(interfaceC0993Os);
                }
                try {
                } finally {
                    m5452u.m5471x();
                }
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            C0495HS m1205h = m1205h(m33648l0, interfaceC0993Os);
            try {
                m1205h.m3178a0(c8585zg);
                synchronized (this.f1936l) {
                    m3187t = m1205h.m3187t();
                    this.f1928d.add(m33648l0);
                    this.f1934j.m181b(m3187t.f11344a.length(), 1L);
                }
                m3187t.f11344a.length();
                this.f1934j.m180a();
                return m3187t;
            } finally {
                File file = (File) m1205h.f5794b;
                if (!(!file.exists() || file.delete())) {
                    AbstractC13498v50.m35059e(C0165CU.class, "Failed to delete temp file");
                }
            }
        } catch (IOException e2) {
            AbstractC13498v50.m35060f(C0165CU.class, "Failed inserting a file into the cache", e2);
            throw e2;
        }
    }

    /* renamed from: g */
    public final boolean m1204g() {
        boolean z;
        boolean z2;
        Iterator it;
        boolean z3;
        int i;
        long j;
        long j2;
        this.f1935k.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C0032AU c0032au = this.f1934j;
        synchronized (c0032au) {
            z = c0032au.f227a;
        }
        boolean z4 = false;
        long j3 = -1;
        if (z) {
            long j4 = this.f1929e;
            if (j4 != -1 && currentTimeMillis - j4 <= f1924n) {
                return false;
            }
        }
        this.f1935k.getClass();
        long currentTimeMillis2 = System.currentTimeMillis();
        long j5 = f1923m + currentTimeMillis2;
        try {
            it = this.f1931g.mo6360f().iterator();
            z3 = false;
            i = 0;
            j = 0;
        } catch (IOException e) {
            e = e;
            z2 = z4;
        }
        while (true) {
            z2 = z4;
            if (!it.hasNext()) {
                break;
            }
            try {
                C1025PN c1025pn = (C1025PN) it.next();
                i++;
                if (c1025pn.f11530c < 0) {
                    c1025pn.f11530c = c1025pn.f11529b.f11344a.length();
                }
                j += c1025pn.f11530c;
                if (c1025pn.m5606a() > j5) {
                    if (c1025pn.f11530c < 0) {
                        c1025pn.f11530c = c1025pn.f11529b.f11344a.length();
                    }
                    j3 = Math.max(c1025pn.m5606a() - currentTimeMillis2, j3);
                    z3 = true;
                }
                z4 = z2;
            } catch (IOException e2) {
                e = e2;
            }
            e = e2;
            U81 u81 = this.f1933i;
            e.getMessage();
            u81.getClass();
            return z2;
        }
        if (z3) {
            this.f1933i.getClass();
        }
        C0032AU c0032au2 = this.f1934j;
        synchronized (c0032au2) {
            j2 = c0032au2.f229c;
        }
        long j6 = i;
        if (j2 != j6 || this.f1934j.m180a() != j) {
            C0032AU c0032au3 = this.f1934j;
            synchronized (c0032au3) {
                c0032au3.f229c = j6;
                c0032au3.f228b = j;
                c0032au3.f227a = true;
            }
        }
        this.f1929e = currentTimeMillis2;
        return true;
    }

    /* renamed from: h */
    public final C0495HS m1205h(String str, InterfaceC0993Os interfaceC0993Os) {
        synchronized (this.f1936l) {
            boolean m1204g = m1204g();
            m1206i();
            long m180a = this.f1934j.m180a();
            if (m180a > this.f1927c && !m1204g) {
                C0032AU c0032au = this.f1934j;
                synchronized (c0032au) {
                    c0032au.f227a = false;
                    c0032au.f229c = -1L;
                    c0032au.f228b = -1L;
                }
                m1204g();
            }
            long j = this.f1927c;
            if (m180a > j) {
                m1198a((j * 9) / 10);
            }
        }
        return this.f1931g.mo6356b(interfaceC0993Os, str);
    }

    /* renamed from: i */
    public final void m1206i() {
        char c = this.f1931g.isExternal() ? (char) 2 : (char) 1;
        C10058a02 c10058a02 = this.f1930f;
        long m180a = this.f1926b - this.f1934j.m180a();
        c10058a02.m9103a();
        c10058a02.m9103a();
        ReentrantLock reentrantLock = c10058a02.f19759f;
        if (reentrantLock.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - c10058a02.f19758e > C10058a02.f19753i) {
                    c10058a02.f19754a = C10058a02.m9102b(c10058a02.f19754a, c10058a02.f19755b);
                    c10058a02.f19756c = C10058a02.m9102b(c10058a02.f19756c, c10058a02.f19757d);
                    c10058a02.f19758e = SystemClock.uptimeMillis();
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        StatFs statFs = c == 1 ? c10058a02.f19754a : c10058a02.f19756c;
        long availableBlocksLong = statFs != null ? statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() : 0L;
        if (availableBlocksLong <= 0 || availableBlocksLong < m180a) {
            this.f1927c = this.f1925a;
        } else {
            this.f1927c = this.f1926b;
        }
    }
}
