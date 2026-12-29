package p000;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import org.apache.commons.net.ftp.FTPReply;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class S00 implements X00, Z00 {

    /* renamed from: h */
    public static final boolean f13577h = Log.isLoggable("Engine", 2);

    /* renamed from: a */
    public final Q71 f13578a;

    /* renamed from: b */
    public final C6505eZ f13579b;

    /* renamed from: c */
    public final C10294bV0 f13580c;

    /* renamed from: d */
    public final C0983Ok f13581d;

    /* renamed from: e */
    public final C0990Op f13582e;

    /* renamed from: f */
    public final C0473H9 f13583f;

    /* renamed from: g */
    public final C1320Ts f13584g;

    public S00(C10294bV0 c10294bV0, C13316ty2 c13316ty2, ExecutorServiceC14239zh0 executorServiceC14239zh0, ExecutorServiceC14239zh0 executorServiceC14239zh02, ExecutorServiceC14239zh0 executorServiceC14239zh03, ExecutorServiceC14239zh0 executorServiceC14239zh04) {
        this.f13580c = c10294bV0;
        C13642vy2 c13642vy2 = new C13642vy2(c13316ty2);
        C1320Ts c1320Ts = new C1320Ts(5);
        this.f13584g = c1320Ts;
        synchronized (this) {
            synchronized (c1320Ts) {
                c1320Ts.f15041e = this;
            }
        }
        this.f13579b = new C6505eZ(21);
        this.f13578a = new Q71(18);
        C0983Ok c0983Ok = new C0983Ok();
        c0983Ok.f11086g = AbstractC10075a61.m9133D0(FTPReply.FILE_STATUS_OK, new Q71(c0983Ok));
        c0983Ok.f11080a = executorServiceC14239zh0;
        c0983Ok.f11081b = executorServiceC14239zh02;
        c0983Ok.f11082c = executorServiceC14239zh03;
        c0983Ok.f11083d = executorServiceC14239zh04;
        c0983Ok.f11084e = this;
        c0983Ok.f11085f = this;
        this.f13581d = c0983Ok;
        this.f13583f = new C0473H9(c13642vy2);
        this.f13582e = new C0990Op(6);
        c10294bV0.f21816d = this;
    }

    /* renamed from: c */
    public static void m6558c(String str, long j, Y00 y00) {
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " in ");
        m4816w.append(AbstractC13715wS0.m35396a(j));
        m4816w.append("ms, key: ");
        m4816w.append(y00);
        Log.v("Engine", m4816w.toString());
    }

    /* renamed from: f */
    public static void m6559f(JH1 jh1) {
        if (!(jh1 instanceof C10059a10)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C10059a10) jh1).m9112c();
    }

    /* renamed from: a */
    public final C7473jU m6560a(C13589vh0 c13589vh0, Object obj, KF0 kf0, int i, int i2, Class cls, Class cls2, EnumC10359bs1 enumC10359bs1, C7741nU c7741nU, C1452Vs c1452Vs, boolean z, boolean z2, C8721Bg1 c8721Bg1, boolean z3, boolean z4, WU1 wu1, ExecutorC8284v9 executorC8284v9) {
        long j;
        if (f13577h) {
            int i3 = AbstractC13715wS0.f59737b;
            j = SystemClock.elapsedRealtimeNanos();
        } else {
            j = 0;
        }
        this.f13579b.getClass();
        Y00 y00 = new Y00(obj, kf0, i, i2, c1452Vs, cls, cls2, c8721Bg1);
        synchronized (this) {
            try {
                C10059a10 m6561b = m6561b(y00, z3, j);
                if (m6561b == null) {
                    return m6564g(c13589vh0, obj, kf0, i, i2, cls, cls2, enumC10359bs1, c7741nU, c1452Vs, z, z2, c8721Bg1, z3, z4, wu1, executorC8284v9, y00, j);
                }
                wu1.m7949i(m6561b, 5, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    public final C10059a10 m6561b(Y00 y00, boolean z, long j) {
        Throwable th;
        C10059a10 c10059a10;
        Object obj;
        S00 s00;
        Y00 y002;
        C10059a10 c10059a102;
        if (z) {
            C1320Ts c1320Ts = this.f13584g;
            synchronized (c1320Ts) {
                try {
                    C1529X3 c1529x3 = (C1529X3) ((HashMap) c1320Ts.f15039c).get(y00);
                    if (c1529x3 == null) {
                        c10059a10 = null;
                    } else {
                        c10059a10 = (C10059a10) c1529x3.get();
                        if (c10059a10 == null) {
                            try {
                                c1320Ts.m7117S(c1529x3);
                            } catch (Throwable th2) {
                                th = th2;
                                while (true) {
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    th = th3;
                                }
                            }
                        }
                    }
                    if (c10059a10 != null) {
                        c10059a10.m9111b();
                    }
                    if (c10059a10 != null) {
                        if (f13577h) {
                            m6558c("Loaded resource from active resources", j, y00);
                        }
                        return c10059a10;
                    }
                    C10294bV0 c10294bV0 = this.f13580c;
                    synchronized (c10294bV0) {
                        try {
                            WU0 wu0 = (WU0) ((LinkedHashMap) c10294bV0.f17698c).remove(y00);
                            if (wu0 == null) {
                                obj = null;
                            } else {
                                c10294bV0.f17697b -= wu0.f16960b;
                                obj = wu0.f16959a;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            }
                        }
                    }
                    JH1 jh1 = (JH1) obj;
                    if (jh1 == null) {
                        s00 = this;
                        y002 = y00;
                        c10059a102 = null;
                    } else if (jh1 instanceof C10059a10) {
                        c10059a102 = (C10059a10) jh1;
                        s00 = this;
                        y002 = y00;
                    } else {
                        s00 = this;
                        y002 = y00;
                        c10059a102 = new C10059a10(jh1, true, true, y002, s00);
                    }
                    if (c10059a102 != null) {
                        c10059a102.m9111b();
                        s00.f13584g.m7113O(y002, c10059a102);
                    }
                    if (c10059a102 != null) {
                        if (f13577h) {
                            m6558c("Loaded resource from cache", j, y002);
                        }
                        return c10059a102;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public final synchronized void m6562d(W00 w00, KF0 kf0, C10059a10 c10059a10) {
        if (c10059a10 != null) {
            try {
                if (c10059a10.f19768a) {
                    this.f13584g.m7113O(kf0, c10059a10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Q71 q71 = this.f13578a;
        q71.getClass();
        w00.getClass();
        HashMap hashMap = (HashMap) q71.f12243a;
        if (w00.equals(hashMap.get(kf0))) {
            hashMap.remove(kf0);
        }
    }

    /* renamed from: e */
    public final void m6563e(KF0 kf0, C10059a10 c10059a10) {
        C1320Ts c1320Ts = this.f13584g;
        synchronized (c1320Ts) {
            C1529X3 c1529x3 = (C1529X3) ((HashMap) c1320Ts.f15039c).remove(kf0);
            if (c1529x3 != null) {
                c1529x3.f17375c = null;
                c1529x3.clear();
            }
        }
        if (c10059a10.f19768a) {
        } else {
            this.f13582e.m5406u(c10059a10, false);
        }
    }

    /* renamed from: g */
    public final C7473jU m6564g(C13589vh0 c13589vh0, Object obj, KF0 kf0, int i, int i2, Class cls, Class cls2, EnumC10359bs1 enumC10359bs1, C7741nU c7741nU, Map map, boolean z, boolean z2, C8721Bg1 c8721Bg1, boolean z3, boolean z4, WU1 wu1, Executor executor, Y00 y00, long j) {
        ExecutorServiceC14239zh0 executorServiceC14239zh0;
        W00 w00 = (W00) ((HashMap) this.f13578a.f12243a).get(y00);
        if (w00 != null) {
            w00.m7805a(wu1, executor);
            if (f13577h) {
                m6558c("Added to existing load", j, y00);
            }
            return new C7473jU(this, wu1, w00);
        }
        W00 w002 = (W00) ((C7473jU) this.f13581d.f11086g).mo3940b();
        synchronized (w002) {
            w002.f16629k = y00;
            w002.f16630l = z3;
            w002.f16631m = z4;
        }
        C0473H9 c0473h9 = this.f13583f;
        RunnableC8496yM runnableC8496yM = (RunnableC8496yM) ((C7473jU) c0473h9.f5505d).mo3940b();
        int i3 = c0473h9.f5503b;
        c0473h9.f5503b = i3 + 1;
        C8297vM c8297vM = runnableC8496yM.f61056a;
        C13642vy2 c13642vy2 = runnableC8496yM.f61059d;
        c8297vM.f58998c = c13589vh0;
        c8297vM.f58999d = obj;
        c8297vM.f59009n = kf0;
        c8297vM.f59000e = i;
        c8297vM.f59001f = i2;
        c8297vM.f59011p = c7741nU;
        c8297vM.f59002g = cls;
        c8297vM.f59003h = c13642vy2;
        c8297vM.f59006k = cls2;
        c8297vM.f59010o = enumC10359bs1;
        c8297vM.f59004i = c8721Bg1;
        c8297vM.f59005j = map;
        c8297vM.f59012q = z;
        c8297vM.f59013r = z2;
        runnableC8496yM.f61063h = c13589vh0;
        runnableC8496yM.f61064i = kf0;
        runnableC8496yM.f61065j = enumC10359bs1;
        runnableC8496yM.f61066k = y00;
        runnableC8496yM.f61067l = i;
        runnableC8496yM.f61068m = i2;
        runnableC8496yM.f61069n = c7741nU;
        runnableC8496yM.f61070o = c8721Bg1;
        runnableC8496yM.f61071p = w002;
        runnableC8496yM.f61072q = i3;
        runnableC8496yM.f61054F = 1;
        runnableC8496yM.f61074s = obj;
        runnableC8496yM.f61075t = c13589vh0.f59280h;
        runnableC8496yM.f61076u = (Supplier) c8721Bg1.m711a(RunnableC8496yM.f61048H);
        Q71 q71 = this.f13578a;
        q71.getClass();
        ((HashMap) q71.f12243a).put(y00, w002);
        w002.m7805a(wu1, executor);
        synchronized (w002) {
            w002.f16638t = runnableC8496yM;
            int m36071h = runnableC8496yM.m36071h(1);
            if (m36071h != 2 && m36071h != 3) {
                executorServiceC14239zh0 = w002.f16631m ? w002.f16627i : w002.f16626h;
                executorServiceC14239zh0.execute(runnableC8496yM);
            }
            executorServiceC14239zh0 = w002.f16625g;
            executorServiceC14239zh0.execute(runnableC8496yM);
        }
        if (f13577h) {
            m6558c("Started new load", j, y00);
        }
        return new C7473jU(this, wu1, w002);
    }
}
