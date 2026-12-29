package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import java.util.Arrays;
import java.util.HashMap;
import p000.C11254hL1;
import p000.C12555pI1;
import p000.C12971rs1;
import p000.C13996y80;
import p000.InterfaceC13503v62;
import p000.N20;
import p000.P42;
import p000.PH1;
import p000.Q42;
import p000.R42;
import p000.RZ1;
import p000.RunnableC8478y4;
import p000.Tu2;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SystemJobService extends JobService implements N20 {

    /* renamed from: e */
    public static final String f21512e = C13996y80.m35990l("SystemJobService");

    /* renamed from: a */
    public Zu2 f21513a;

    /* renamed from: b */
    public final HashMap f21514b = new HashMap();

    /* renamed from: c */
    public final PH1 f21515c = new PH1(3);

    /* renamed from: d */
    public C11254hL1 f21516d;

    /* renamed from: b */
    public static Tu2 m10460b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new Tu2(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p000.N20
    /* renamed from: a */
    public final void mo441a(Tu2 tu2, boolean z) {
        JobParameters jobParameters;
        C13996y80.m35989h().m35991e(f21512e, tu2.f15078a + " executed on JobScheduler");
        synchronized (this.f21514b) {
            jobParameters = (JobParameters) this.f21514b.remove(tu2);
        }
        this.f21515c.m5583j(tu2);
        if (jobParameters != null) {
            jobFinished(jobParameters, z);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            Zu2 m9092e = Zu2.m9092e(getApplicationContext());
            this.f21513a = m9092e;
            C12971rs1 c12971rs1 = m9092e.f19694f;
            this.f21516d = new C11254hL1(c12971rs1, m9092e.f19692d);
            c12971rs1.m33981a(this);
        } catch (IllegalStateException e) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
            }
            C13996y80.m35989h().m35996m(f21512e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        Zu2 zu2 = this.f21513a;
        if (zu2 != null) {
            zu2.f19694f.m33985f(this);
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (this.f21513a == null) {
            C13996y80.m35989h().m35991e(f21512e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        Tu2 m10460b = m10460b(jobParameters);
        if (m10460b == null) {
            C13996y80.m35989h().m35992f(f21512e, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f21514b) {
            try {
                if (this.f21514b.containsKey(m10460b)) {
                    C13996y80.m35989h().m35991e(f21512e, "Job is already being executed by SystemJobService: " + m10460b);
                    return false;
                }
                C13996y80.m35989h().m35991e(f21512e, "onStartJob for " + m10460b);
                this.f21514b.put(m10460b, jobParameters);
                int i = Build.VERSION.SDK_INT;
                C12555pI1 c12555pI1 = new C12555pI1(13);
                if (P42.m5533b(jobParameters) != null) {
                    c12555pI1.f54707c = Arrays.asList(P42.m5533b(jobParameters));
                }
                if (P42.m5532a(jobParameters) != null) {
                    c12555pI1.f54706b = Arrays.asList(P42.m5532a(jobParameters));
                }
                if (i >= 28) {
                    c12555pI1.f54708d = Q42.m5873a(jobParameters);
                }
                C11254hL1 c11254hL1 = this.f21516d;
                ((InterfaceC13503v62) c11254hL1.f46235b).m35079a(new RunnableC8478y4((C12971rs1) c11254hL1.f46234a, this.f21515c.m5586m(m10460b), c12555pI1));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        if (this.f21513a == null) {
            C13996y80.m35989h().m35991e(f21512e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        Tu2 m10460b = m10460b(jobParameters);
        if (m10460b == null) {
            C13996y80.m35989h().m35992f(f21512e, "WorkSpec id not found!");
            return false;
        }
        C13996y80.m35989h().m35991e(f21512e, "onStopJob for " + m10460b);
        synchronized (this.f21514b) {
            this.f21514b.remove(m10460b);
        }
        RZ1 m5583j = this.f21515c.m5583j(m10460b);
        if (m5583j != null) {
            int m6197a = Build.VERSION.SDK_INT >= 31 ? R42.m6197a(jobParameters) : -512;
            C11254hL1 c11254hL1 = this.f21516d;
            c11254hL1.getClass();
            c11254hL1.m30044g(m5583j, m6197a);
        }
        C12971rs1 c12971rs1 = this.f21513a.f19694f;
        String str = m10460b.f15078a;
        synchronized (c12971rs1.f56509k) {
            contains = c12971rs1.f56507i.contains(str);
        }
        return !contains;
    }
}
