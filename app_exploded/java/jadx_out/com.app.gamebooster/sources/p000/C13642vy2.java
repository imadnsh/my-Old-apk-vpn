package p000;

import android.content.Context;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Room.AppDatabase;
import io.sentry.C6787B0;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: vy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13642vy2 implements InterfaceC8722Bh0 {

    /* renamed from: c */
    public static long f59432c = 3600;

    /* renamed from: d */
    public static long f59433d = 43200;

    /* renamed from: e */
    public static C13642vy2 f59434e;

    /* renamed from: a */
    public Object f59435a;

    /* renamed from: b */
    public volatile Object f59436b;

    public /* synthetic */ C13642vy2(Object obj) {
        this.f59435a = obj;
    }

    /* renamed from: b */
    public static C13642vy2 m35254b() {
        if (f59434e == null) {
            synchronized (C13642vy2.class) {
                try {
                    if (f59434e == null) {
                        C13642vy2 c13642vy2 = new C13642vy2();
                        c13642vy2.f59435a = null;
                        c13642vy2.f59436b = new C1317Tp(2);
                        f59434e = c13642vy2;
                    }
                } finally {
                }
            }
        }
        return f59434e;
    }

    /* renamed from: a */
    public synchronized C1317Tp m35255a(Context context) {
        try {
            Config m35549a = AbstractC13802wx2.m35549a(context, null);
            if (m35549a != null && m35549a.getSettings() != null && m35549a.getSettings().getPassiveMeasurement() != null) {
                if (m35549a.getSettings().getPassiveMeasurement().getExpectedCollectionTimeSec(context) != null) {
                    f59432c = m35549a.getSettings().getPassiveMeasurement().getExpectedCollectionTimeSec(context).intValue();
                }
                if (m35549a.getSettings().getPassiveMeasurement().getMaxCollectionTimeSec(context) != null) {
                    f59433d = m35549a.getSettings().getPassiveMeasurement().getMaxCollectionTimeSec(context).intValue();
                }
            }
            m35258e(context, m35257d(context));
        } catch (Throwable th) {
            throw th;
        }
        return (C1317Tp) this.f59436b;
    }

    /* renamed from: c */
    public synchronized void m35256c(Context context, JSONObject jSONObject) {
        try {
            if (((Xx2) this.f59435a) == null) {
                this.f59435a = AppDatabase.m27046d(context).mo27047c();
            }
            Gw2 gw2 = new Gw2();
            gw2.f5376d = jSONObject.toString();
            gw2.f5375c = "pm_total_active_time";
            gw2.f5374b = System.currentTimeMillis();
            ((Xx2) this.f59435a).m8324A("pm_total_active_time");
            ((Xx2) this.f59435a).m8354n(gw2);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: d */
    public synchronized JSONObject m35257d(Context context) {
        JSONObject jSONObject;
        try {
            if (((Xx2) this.f59435a) == null) {
                this.f59435a = AppDatabase.m27046d(context).mo27047c();
            }
            ArrayList m8352j = ((Xx2) this.f59435a).m8352j("pm_total_active_time");
            jSONObject = new JSONObject();
            try {
                if (!m8352j.isEmpty()) {
                    jSONObject = new JSONObject(((Gw2) m8352j.get(0)).f5376d);
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            if (!jSONObject.has("init_time")) {
                try {
                    jSONObject.put("init_time", System.currentTimeMillis());
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                }
            }
            if (!jSONObject.has(AnalyticsEventTypeAdapter.COUNTER)) {
                try {
                    jSONObject.put(AnalyticsEventTypeAdapter.COUNTER, 0);
                } catch (Exception e3) {
                    EDebug.m27040l(e3);
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            try {
                currentTimeMillis = jSONObject.getLong("init_time");
            } catch (Exception e4) {
                EDebug.m27040l(e4);
            }
            if (currentTimeMillis + 86400000 < System.currentTimeMillis()) {
                try {
                    jSONObject.put("init_time", System.currentTimeMillis());
                    jSONObject.put(AnalyticsEventTypeAdapter.COUNTER, 0);
                    m35256c(context, jSONObject);
                } catch (Exception e5) {
                    EDebug.m27040l(e5);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return jSONObject;
    }

    /* renamed from: e */
    public void m35258e(Context context, JSONObject jSONObject) {
        long j;
        this.f59436b = new C1317Tp(2);
        try {
            j = jSONObject.getLong(AnalyticsEventTypeAdapter.COUNTER);
        } catch (Exception e) {
            EDebug.m27040l(e);
            j = 0;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            currentTimeMillis = jSONObject.getLong("init_time");
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
        double currentTimeMillis2 = (((System.currentTimeMillis() + 1) - currentTimeMillis) * 1.0d) / 8.64E7d;
        double d = f59432c * currentTimeMillis2;
        double d2 = f59433d * currentTimeMillis2;
        StringBuilder sb = new StringBuilder("setNewMode(): percentDay = ");
        sb.append(currentTimeMillis2);
        sb.append(" | expectedCollectionTimeNow = ");
        sb.append(d);
        AbstractC0804Lz.m4607x(sb, " | collectedTimeSec = ", j, " | maxCollectionTimeNow = ");
        sb.append(d2);
        AbstractC0804Lz.m4607x(sb, " | initTimestamp: ", currentTimeMillis, " | EXPECTED_COLLECTION_TIME_SEC: ");
        sb.append(f59432c);
        sb.append(" | MAX_COLLECTION_TIME_SEC: ");
        sb.append(f59433d);
        String sb2 = sb.toString();
        EDebug.m27038l("PMModeHelper::" + sb2);
        Oz2.m5474b().m5478d(context, Lz2.f9090v, sb2);
        Boolean m6832Q = Sw2.m6832Q(context);
        if ((m6832Q != null ? m6832Q.booleanValue() : false) || j < d) {
            ((C1317Tp) this.f59436b).f14997b = true;
        } else {
            ((C1317Tp) this.f59436b).f14997b = false;
        }
        if (j >= d2) {
            ((C1317Tp) this.f59436b).f14998c = true;
        } else {
            ((C1317Tp) this.f59436b).f14998c = false;
        }
    }

    /* renamed from: f */
    public InterfaceC6697hU m35259f() {
        if (((InterfaceC6697hU) this.f59436b) == null) {
            synchronized (this) {
                try {
                    if (((InterfaceC6697hU) this.f59436b) == null) {
                        File cacheDir = ((C12825qy0) ((C13316ty2) this.f59435a).f58126a).f55866a.getCacheDir();
                        C8508yU c8508yU = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            c8508yU = new C8508yU(file);
                        }
                        this.f59436b = c8508yU;
                    }
                    if (((InterfaceC6697hU) this.f59436b) == null) {
                        this.f59436b = new C10381bz2(19);
                    }
                } finally {
                }
            }
        }
        return (InterfaceC6697hU) this.f59436b;
    }

    /* renamed from: g */
    public Object m35260g(Context context) {
        if (this.f59436b == null) {
            synchronized (this) {
                try {
                    if (this.f59436b == null) {
                        this.f59436b = ((C6787B0) this.f59435a).m30438c(context);
                    }
                } finally {
                }
            }
        }
        return this.f59436b;
    }

    @Override // p000.InterfaceC8722Bh0, javax.inject.Provider
    public Object get() {
        if (this.f59436b == null) {
            synchronized (this) {
                try {
                    if (this.f59436b == null) {
                        Object obj = ((InterfaceC8722Bh0) this.f59435a).get();
                        H02.m2941p(obj, "Argument must not be null");
                        this.f59436b = obj;
                    }
                } finally {
                }
            }
        }
        return this.f59436b;
    }

    public C13642vy2(C6787B0 c6787b0) {
        this.f59436b = null;
        this.f59435a = c6787b0;
    }
}
