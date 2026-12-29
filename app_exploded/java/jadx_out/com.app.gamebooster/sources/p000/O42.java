package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class O42 implements InterfaceC11419iM1 {

    /* renamed from: f */
    public static final String f10631f = C13996y80.m35990l("SystemJobScheduler");

    /* renamed from: a */
    public final Context f10632a;

    /* renamed from: b */
    public final JobScheduler f10633b;

    /* renamed from: c */
    public final N42 f10634c;

    /* renamed from: d */
    public final WorkDatabase f10635d;

    /* renamed from: e */
    public final C8087sD f10636e;

    public O42(Context context, WorkDatabase workDatabase, C8087sD c8087sD) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        N42 n42 = new N42(context, c8087sD.f56811c);
        this.f10632a = context;
        this.f10633b = jobScheduler;
        this.f10634c = n42;
        this.f10635d = workDatabase;
        this.f10636e = c8087sD;
    }

    /* renamed from: a */
    public static void m5142a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            C13996y80.m35989h().m35993g(f10631f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    /* renamed from: d */
    public static ArrayList m5143d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            C13996y80.m35989h().m35993g(f10631f, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static Tu2 m5144f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new Tu2(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p000.InterfaceC11419iM1
    /* renamed from: b */
    public final void mo1946b(String str) {
        ArrayList arrayList;
        Context context = this.f10632a;
        JobScheduler jobScheduler = this.f10633b;
        ArrayList m5143d = m5143d(context, jobScheduler);
        if (m5143d == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(2);
            Iterator it = m5143d.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                Tu2 m5144f = m5144f(jobInfo);
                if (m5144f != null && str.equals(m5144f.f15078a)) {
                    arrayList.add(Integer.valueOf(jobInfo.getId()));
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m5142a(jobScheduler, ((Integer) it2.next()).intValue());
        }
        RQ1 rq1 = (RQ1) this.f10635d.systemIdInfoDao();
        K42 k42 = (K42) rq1.f13112d;
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rq1.f13109a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.SystemIdInfoDao") : null;
        workDatabase_Impl.assertNotSuspendingTransaction();
        A32 m2469a = k42.m2469a();
        if (str == null) {
            m2469a.mo30087a0(1);
        } else {
            m2469a.mo30084J(1, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
        } finally {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
        }
    }

    @Override // p000.InterfaceC11419iM1
    /* renamed from: c */
    public final void mo1947c(C12655pv2... c12655pv2Arr) {
        int intValue;
        C8087sD c8087sD = this.f10636e;
        WorkDatabase workDatabase = this.f10635d;
        C9010Gq0 c9010Gq0 = new C9010Gq0(workDatabase, 0);
        for (C12655pv2 c12655pv2 : c12655pv2Arr) {
            workDatabase.beginTransaction();
            try {
                InterfaceC12818qv2 workSpecDao = workDatabase.workSpecDao();
                String str = c12655pv2.f55187a;
                C12655pv2 m34478l = ((C13144sv2) workSpecDao).m34478l(str);
                String str2 = f10631f;
                if (m34478l == null) {
                    C13996y80.m35989h().m35996m(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.setTransactionSuccessful();
                } else if (m34478l.f55188b != Vu2.f16571a) {
                    C13996y80.m35989h().m35996m(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.setTransactionSuccessful();
                } else {
                    Tu2 m8272a = Xo2.m8272a(c12655pv2);
                    I42 m6388f = ((RQ1) workDatabase.systemIdInfoDao()).m6388f(m8272a);
                    if (m6388f != null) {
                        intValue = m6388f.f6179c;
                    } else {
                        c8087sD.getClass();
                        Object runInTransaction = c9010Gq0.f5298a.runInTransaction(new CallableC8956Fq0(c9010Gq0, c8087sD.f56816h, 0));
                        AbstractC10379bz0.m10864p(runInTransaction, "workDatabase.runInTransa…            id\n        })");
                        intValue = ((Number) runInTransaction).intValue();
                    }
                    if (m6388f == null) {
                        ((RQ1) workDatabase.systemIdInfoDao()).m6391j(new I42(m8272a.f15078a, m8272a.f15079b, intValue));
                    }
                    m5145g(c12655pv2, intValue);
                    workDatabase.setTransactionSuccessful();
                }
            } finally {
                workDatabase.endTransaction();
            }
        }
    }

    @Override // p000.InterfaceC11419iM1
    /* renamed from: e */
    public final boolean mo1949e() {
        return true;
    }

    /* renamed from: g */
    public final void m5145g(C12655pv2 c12655pv2, int i) {
        int i2;
        JobScheduler jobScheduler = this.f10633b;
        N42 n42 = this.f10634c;
        n42.getClass();
        C7876pE c7876pE = c12655pv2.f55196j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = c12655pv2.f55187a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c12655pv2.f55206t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c12655pv2.m33448c());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i, n42.f9864a).setRequiresCharging(c7876pE.f54648b);
        boolean z = c7876pE.f54649c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z).setExtras(persistableBundle);
        int i3 = c7876pE.f54647a;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30 || i3 != 6) {
            int m4582A = AbstractC0804Lz.m4582A(i3);
            if (m4582A != 0) {
                if (m4582A != 1) {
                    if (m4582A != 2) {
                        i2 = 3;
                        if (m4582A != 3) {
                            i2 = 4;
                            if (m4582A != 4) {
                                C13996y80.m35989h().m35991e(N42.f9863c, "API version too low. Cannot convert network type value ".concat(GD0.m2543y(i3)));
                            }
                        }
                    } else {
                        i2 = 2;
                    }
                }
                i2 = 1;
            } else {
                i2 = 0;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z) {
            extras.setBackoffCriteria(c12655pv2.f55199m, c12655pv2.f55198l == 2 ? 0 : 1);
        }
        long m33446a = c12655pv2.m33446a();
        ((C13252td1) n42.f9865b).getClass();
        long max = Math.max(m33446a - System.currentTimeMillis(), 0L);
        if (i4 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!c12655pv2.f55203q) {
            extras.setImportantWhileForeground(true);
        }
        if (c7876pE.m33189a()) {
            for (C7792oE c7792oE : c7876pE.f54654h) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(c7792oE.f53871a, c7792oE.f53872b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(c7876pE.f54652f);
            extras.setTriggerContentMaxDelay(c7876pE.f54653g);
        }
        extras.setPersisted(false);
        int i5 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(c7876pE.f54650d);
        extras.setRequiresStorageNotLow(c7876pE.f54651e);
        boolean z2 = c12655pv2.f55197k > 0;
        boolean z3 = max > 0;
        if (i5 >= 31 && c12655pv2.f55203q && !z2 && !z3) {
            extras.setExpedited(true);
        }
        JobInfo build = extras.build();
        String str2 = f10631f;
        C13996y80.m35989h().m35991e(str2, "Scheduling work ID " + str + "Job ID " + i);
        try {
            if (jobScheduler.schedule(build) == 0) {
                C13996y80.m35989h().m35996m(str2, "Unable to schedule work ID " + str);
                if (c12655pv2.f55203q && c12655pv2.f55204r == 1) {
                    c12655pv2.f55203q = false;
                    C13996y80.m35989h().m35991e(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                    m5145g(c12655pv2, i);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList m5143d = m5143d(this.f10632a, jobScheduler);
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(m5143d != null ? m5143d.size() : 0), Integer.valueOf(((C13144sv2) this.f10635d.workSpecDao()).m34474h().size()), Integer.valueOf(this.f10636e.f56818j));
            C13996y80.m35989h().m35992f(str2, format);
            throw new IllegalStateException(format, e);
        } catch (Throwable th) {
            C13996y80.m35989h().m35993g(str2, "Unable to schedule " + c12655pv2, th);
        }
    }
}
