package p000;

import io.sentry.config.AbstractC7152a;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* renamed from: or */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7841or {

    /* renamed from: a */
    public final Q60 f54311a;

    /* renamed from: b */
    public final C9076Hw0 f54312b;

    /* renamed from: c */
    public final C6454dm f54313c;

    /* renamed from: d */
    public final Executor f54314d;

    /* renamed from: e */
    public final Executor f54315e;

    /* renamed from: f */
    public final X81 f54316f;

    /* renamed from: g */
    public final C13893xZ1 f54317g;

    public C7841or(Q60 q60, C9076Hw0 c9076Hw0, C6454dm c6454dm, Executor executor, Executor executor2, X81 x81) {
        AbstractC10379bz0.m10865q(q60, "fileCache");
        AbstractC10379bz0.m10865q(executor, "readExecutor");
        AbstractC10379bz0.m10865q(executor2, "writeExecutor");
        AbstractC10379bz0.m10865q(x81, "imageCacheStatsTracker");
        this.f54311a = q60;
        this.f54312b = c9076Hw0;
        this.f54313c = c6454dm;
        this.f54314d = executor;
        this.f54315e = executor2;
        this.f54316f = x81;
        C13893xZ1 c13893xZ1 = new C13893xZ1(0);
        c13893xZ1.f60442b = new HashMap();
        this.f54317g = c13893xZ1;
    }

    /* renamed from: a */
    public final void m33087a() {
        this.f54317g.m35798O();
        try {
            C13177t62.m34573a(new CallableC7767nr(this, 0), this.f54315e);
        } catch (Exception e) {
            AbstractC13498v50.m35072r(e, "Failed to schedule disk-cache clear", new Object[0]);
            C13177t62.m34574b(e);
        }
    }

    /* renamed from: b */
    public final boolean m33088b(C13231tU1 c13231tU1) {
        C13893xZ1 c13893xZ1 = this.f54317g;
        synchronized (c13893xZ1) {
            if (((HashMap) c13893xZ1.f60442b).containsKey(c13231tU1)) {
                F00 f00 = (F00) ((HashMap) c13893xZ1.f60442b).get(c13231tU1);
                synchronized (f00) {
                    if (F00.m2048G(f00)) {
                        return true;
                    }
                    ((HashMap) c13893xZ1.f60442b).remove(c13231tU1);
                    AbstractC13498v50.m35071q(C13893xZ1.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(f00)), c13231tU1.f57777a, Integer.valueOf(System.identityHashCode(c13231tU1)));
                }
            }
            if (((C0165CU) this.f54311a).m1202e(c13231tU1)) {
                return true;
            }
            X81 x81 = this.f54316f;
            F00 m35800Q = this.f54317g.m35800Q(c13231tU1);
            if (m35800Q != null) {
                m35800Q.close();
                AbstractC13498v50.m35066l(C7841or.class, "Found image for %s in staging area", c13231tU1.f57777a);
                x81.getClass();
                return true;
            }
            AbstractC13498v50.m35066l(C7841or.class, "Did not find image for %s in staging area", c13231tU1.f57777a);
            x81.getClass();
            try {
                return ((C0165CU) this.f54311a).m1201d(c13231tU1);
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* renamed from: c */
    public final C11607jZ0 m33089c(C13231tU1 c13231tU1) {
        String str = c13231tU1.f57777a;
        X81 x81 = this.f54316f;
        try {
            AbstractC13498v50.m35066l(C7841or.class, "Disk cache read for %s", str);
            P60 m1199b = ((C0165CU) this.f54311a).m1199b(c13231tU1);
            if (m1199b == null) {
                AbstractC13498v50.m35066l(C7841or.class, "Disk cache miss for %s", str);
                x81.getClass();
                return null;
            }
            AbstractC13498v50.m35066l(C7841or.class, "Found entry in disk cache for %s", str);
            x81.getClass();
            File file = m1199b.f11344a;
            FileInputStream m31037g = AbstractC7152a.m31037g(new FileInputStream(file), file);
            try {
                C9076Hw0 c9076Hw0 = this.f54312b;
                C11770kZ0 c11770kZ0 = new C11770kZ0((AbstractC11281hZ0) c9076Hw0.f6090b, (int) m1199b.f11344a.length());
                try {
                    ((C6454dm) c9076Hw0.f6091c).m28903u(m31037g, c11770kZ0);
                    C11607jZ0 m32010e = c11770kZ0.m32010e();
                    m31037g.close();
                    AbstractC13498v50.m35066l(C7841or.class, "Successful read from disk cache for %s", str);
                    return m32010e;
                } finally {
                    c11770kZ0.close();
                }
            } catch (Throwable th) {
                m31037g.close();
                throw th;
            }
        } catch (IOException e) {
            AbstractC13498v50.m35072r(e, "Exception reading from cache for %s", str);
            x81.getClass();
            throw e;
        }
    }

    /* renamed from: d */
    public final void m33090d(C13231tU1 c13231tU1) {
        AbstractC10379bz0.m10865q(c13231tU1, "key");
        this.f54317g.m35806W(c13231tU1);
        try {
            C13177t62.m34573a(new CallableC6414d9(1, this, c13231tU1), this.f54315e);
        } catch (Exception e) {
            AbstractC13498v50.m35072r(e, "Failed to schedule disk-cache remove for %s", c13231tU1.f57777a);
            C13177t62.m34574b(e);
        }
    }

    /* renamed from: e */
    public final void m33091e(InterfaceC0993Os interfaceC0993Os, F00 f00) {
        AbstractC13498v50.m35066l(C7841or.class, "About to write to disk-cache for key %s", interfaceC0993Os.mo2003a());
        try {
            ((C0165CU) this.f54311a).m1203f(interfaceC0993Os, new C8585zg(1, f00, this));
            this.f54316f.getClass();
            AbstractC13498v50.m35066l(C7841or.class, "Successful disk-cache write for key %s", interfaceC0993Os.mo2003a());
        } catch (IOException e) {
            AbstractC13498v50.m35072r(e, "Failed to write to disk-cache for key %s", interfaceC0993Os.mo2003a());
        }
    }
}
