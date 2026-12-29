package p000;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: rs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12971rs1 implements InterfaceC13900xc0 {

    /* renamed from: l */
    public static final String f56498l = C13996y80.m35990l("Processor");

    /* renamed from: b */
    public final Context f56500b;

    /* renamed from: c */
    public final C8087sD f56501c;

    /* renamed from: d */
    public final C10859ev2 f56502d;

    /* renamed from: e */
    public final WorkDatabase f56503e;

    /* renamed from: g */
    public final HashMap f56505g = new HashMap();

    /* renamed from: f */
    public final HashMap f56504f = new HashMap();

    /* renamed from: i */
    public final HashSet f56507i = new HashSet();

    /* renamed from: j */
    public final ArrayList f56508j = new ArrayList();

    /* renamed from: a */
    public PowerManager.WakeLock f56499a = null;

    /* renamed from: k */
    public final Object f56509k = new Object();

    /* renamed from: h */
    public final HashMap f56506h = new HashMap();

    public C12971rs1(Context context, C8087sD c8087sD, C10859ev2 c10859ev2, WorkDatabase workDatabase) {
        this.f56500b = context;
        this.f56501c = c8087sD;
        this.f56502d = c10859ev2;
        this.f56503e = workDatabase;
    }

    /* renamed from: d */
    public static boolean m33980d(String str, Av2 av2, int i) {
        if (av2 == null) {
            C13996y80.m35989h().m35991e(f56498l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        av2.f689r = i;
        av2.m382i();
        av2.f688q.cancel(true);
        if (av2.f676e == null || !(av2.f688q.f19765a instanceof C0199D0)) {
            C13996y80.m35989h().m35991e(Av2.f671s, "WorkSpec " + av2.f675d + " is already done. Not interrupting.");
        } else {
            av2.f676e.stop(i);
        }
        C13996y80.m35989h().m35991e(f56498l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* renamed from: a */
    public final void m33981a(N20 n20) {
        synchronized (this.f56509k) {
            this.f56508j.add(n20);
        }
    }

    /* renamed from: b */
    public final Av2 m33982b(String str) {
        Av2 av2 = (Av2) this.f56504f.remove(str);
        boolean z = av2 != null;
        if (!z) {
            av2 = (Av2) this.f56505g.remove(str);
        }
        this.f56506h.remove(str);
        if (z) {
            synchronized (this.f56509k) {
                try {
                    if (this.f56504f.isEmpty()) {
                        Context context = this.f56500b;
                        String str2 = F42.f3956j;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.f56500b.startService(intent);
                        } catch (Throwable th) {
                            C13996y80.m35989h().m35993g(f56498l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.f56499a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f56499a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return av2;
    }

    /* renamed from: c */
    public final Av2 m33983c(String str) {
        Av2 av2 = (Av2) this.f56504f.get(str);
        return av2 == null ? (Av2) this.f56505g.get(str) : av2;
    }

    /* renamed from: e */
    public final boolean m33984e(String str) {
        boolean z;
        synchronized (this.f56509k) {
            z = m33983c(str) != null;
        }
        return z;
    }

    /* renamed from: f */
    public final void m33985f(N20 n20) {
        synchronized (this.f56509k) {
            this.f56508j.remove(n20);
        }
    }

    /* renamed from: g */
    public final void m33986g(Tu2 tu2) {
        this.f56502d.f44479d.execute(new RunnableC10383c01(16, this, tu2));
    }

    /* renamed from: h */
    public final void m33987h(String str, C13574vc0 c13574vc0) {
        synchronized (this.f56509k) {
            try {
                C13996y80.m35989h().m35995k(f56498l, "Moving WorkSpec (" + str + ") to the foreground");
                Av2 av2 = (Av2) this.f56505g.remove(str);
                if (av2 != null) {
                    if (this.f56499a == null) {
                        PowerManager.WakeLock m8018a = Wq2.m8018a(this.f56500b, "ProcessorForegroundLck");
                        this.f56499a = m8018a;
                        m8018a.acquire();
                    }
                    this.f56504f.put(str, av2);
                    this.f56500b.startForegroundService(F42.m2080c(this.f56500b, Xo2.m8272a(av2.f675d), c13574vc0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public final boolean m33988i(RZ1 rz1, C12555pI1 c12555pI1) {
        Tu2 tu2 = rz1.f13213a;
        String str = tu2.f15078a;
        ArrayList arrayList = new ArrayList();
        C12655pv2 c12655pv2 = (C12655pv2) this.f56503e.runInTransaction(new CallableC7701mr(this, arrayList, str, 1));
        if (c12655pv2 == null) {
            C13996y80.m35989h().m35996m(f56498l, "Didn't find WorkSpec for id " + tu2);
            m33986g(tu2);
            return false;
        }
        synchronized (this.f56509k) {
            try {
                if (m33984e(str)) {
                    Set set = (Set) this.f56506h.get(str);
                    if (((RZ1) set.iterator().next()).f13213a.f15079b == tu2.f15079b) {
                        set.add(rz1);
                        C13996y80.m35989h().m35991e(f56498l, "Work " + tu2 + " is already enqueued for processing");
                    } else {
                        m33986g(tu2);
                    }
                    return false;
                }
                if (c12655pv2.f55206t != tu2.f15079b) {
                    m33986g(tu2);
                    return false;
                }
                Context context = this.f56500b;
                C8087sD c8087sD = this.f56501c;
                C10859ev2 c10859ev2 = this.f56502d;
                WorkDatabase workDatabase = this.f56503e;
                C6773ig c6773ig = new C6773ig();
                c6773ig.f47242h = new C12555pI1(13);
                c6773ig.f47235a = context.getApplicationContext();
                c6773ig.f47237c = c10859ev2;
                c6773ig.f47236b = this;
                c6773ig.f47238d = c8087sD;
                c6773ig.f47239e = workDatabase;
                c6773ig.f47240f = c12655pv2;
                c6773ig.f47241g = arrayList;
                if (c12555pI1 != null) {
                    c6773ig.f47242h = c12555pI1;
                }
                Av2 av2 = new Av2(c6773ig);
                C12246nS1 c12246nS1 = av2.f687p;
                c12246nS1.addListener(new RunnableC12808qs1(this, c12246nS1, av2, 0), this.f56502d.f44479d);
                this.f56505g.put(str, av2);
                HashSet hashSet = new HashSet();
                hashSet.add(rz1);
                this.f56506h.put(str, hashSet);
                this.f56502d.f44476a.execute(av2);
                C13996y80.m35989h().m35991e(f56498l, C12971rs1.class.getSimpleName() + ": processing " + tu2);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
