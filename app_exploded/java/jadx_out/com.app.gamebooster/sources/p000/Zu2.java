package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.WorkManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Zu2 extends WorkManager {

    /* renamed from: k */
    public static Zu2 f19686k;

    /* renamed from: l */
    public static Zu2 f19687l;

    /* renamed from: m */
    public static final Object f19688m;

    /* renamed from: a */
    public final Context f19689a;

    /* renamed from: b */
    public final C8087sD f19690b;

    /* renamed from: c */
    public final WorkDatabase f19691c;

    /* renamed from: d */
    public final InterfaceC13503v62 f19692d;

    /* renamed from: e */
    public final List f19693e;

    /* renamed from: f */
    public final C12971rs1 f19694f;

    /* renamed from: g */
    public final C9010Gq0 f19695g;

    /* renamed from: h */
    public boolean f19696h = false;

    /* renamed from: i */
    public BroadcastReceiver.PendingResult f19697i;

    /* renamed from: j */
    public final C11620jd2 f19698j;

    static {
        C13996y80.m35990l("WorkManagerImpl");
        f19686k = null;
        f19687l = null;
        f19688m = new Object();
    }

    public Zu2(Context context, final C8087sD c8087sD, InterfaceC13503v62 interfaceC13503v62, final WorkDatabase workDatabase, final List list, C12971rs1 c12971rs1, C11620jd2 c11620jd2) {
        Context applicationContext = context.getApplicationContext();
        if (Yu2.m8729a(applicationContext)) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        C13996y80 c13996y80 = new C13996y80(c8087sD.f56815g, 1);
        synchronized (C13996y80.f60937c) {
            C13996y80.f60938d = c13996y80;
        }
        this.f19689a = applicationContext;
        this.f19692d = interfaceC13503v62;
        this.f19691c = workDatabase;
        this.f19694f = c12971rs1;
        this.f19698j = c11620jd2;
        this.f19690b = c8087sD;
        this.f19693e = list;
        this.f19695g = new C9010Gq0(workDatabase, 1);
        final DQ1 dq1 = ((C10859ev2) interfaceC13503v62).f44476a;
        String str = AbstractC12071mM1.f52372a;
        c12971rs1.m33981a(new N20() { // from class: lM1
            @Override // p000.N20
            /* renamed from: a */
            public final void mo441a(Tu2 tu2, boolean z) {
                dq1.execute(new RunnableC1397V5(list, tu2, c8087sD, workDatabase, 18));
            }
        });
        interfaceC13503v62.m35079a(new RunnableC13411uc0(applicationContext, this));
    }

    /* renamed from: e */
    public static Zu2 m9092e(Context context) {
        Zu2 zu2;
        Object obj = f19688m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    zu2 = f19686k;
                    if (zu2 == null) {
                        zu2 = f19687l;
                    }
                }
                return zu2;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (zu2 != null) {
            return zu2;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (p000.Zu2.f19687l != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        p000.Zu2.f19687l = p000.AbstractC10369bv2.m10797s(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        p000.Zu2.f19686k = p000.Zu2.f19687l;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m9093f(android.content.Context r3, p000.C8087sD r4) {
        /*
            java.lang.Object r0 = p000.Zu2.f19688m
            monitor-enter(r0)
            Zu2 r1 = p000.Zu2.f19686k     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            Zu2 r2 = p000.Zu2.f19687l     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto Lc
            goto L16
        Lc:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r4 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L14
        L14:
            r3 = move-exception
            goto L2c
        L16:
            if (r1 != 0) goto L2a
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            Zu2 r1 = p000.Zu2.f19687l     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L26
            Zu2 r3 = p000.AbstractC10369bv2.m10797s(r3, r4)     // Catch: java.lang.Throwable -> L14
            p000.Zu2.f19687l = r3     // Catch: java.lang.Throwable -> L14
        L26:
            Zu2 r3 = p000.Zu2.f19687l     // Catch: java.lang.Throwable -> L14
            p000.Zu2.f19686k = r3     // Catch: java.lang.Throwable -> L14
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Zu2.m9093f(android.content.Context, sD):void");
    }

    /* renamed from: c */
    public final C11197gz2 m9094c(String str) {
        C6659gu c6659gu = new C6659gu(this, str, 1);
        this.f19692d.m35079a(c6659gu);
        return (C11197gz2) c6659gu.f49609b;
    }

    /* renamed from: d */
    public final C11197gz2 m9095d(String str, C10344bn1 c10344bn1) {
        return new Lu2(this, str, 2, Collections.singletonList(c10344bn1), 0).m4579d();
    }

    /* renamed from: g */
    public final void m9096g() {
        synchronized (f19688m) {
            try {
                this.f19696h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f19697i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f19697i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: h */
    public final void m9097h() {
        ArrayList m5143d;
        String str = O42.f10631f;
        Context context = this.f19689a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (m5143d = O42.m5143d(context, jobScheduler)) != null && !m5143d.isEmpty()) {
            Iterator it = m5143d.iterator();
            while (it.hasNext()) {
                O42.m5142a(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.f19691c;
        C13144sv2 c13144sv2 = (C13144sv2) workDatabase.workSpecDao();
        K42 k42 = c13144sv2.f57378m;
        WorkDatabase_Impl workDatabase_Impl = c13144sv2.f57366a;
        InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
        InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.WorkSpecDao") : null;
        workDatabase_Impl.assertNotSuspendingTransaction();
        A32 m2469a = k42.m2469a();
        workDatabase_Impl.beginTransaction();
        try {
            m2469a.mo76n();
            workDatabase_Impl.setTransactionSuccessful();
            if (mo31093w != null) {
                mo31093w.mo31071a(EnumC7236l3.OK);
            }
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
            AbstractC12071mM1.m32453b(this.f19690b, workDatabase, this.f19693e);
        } catch (Throwable th) {
            workDatabase_Impl.endTransaction();
            if (mo31093w != null) {
                mo31093w.mo31075e();
            }
            k42.m2474l(m2469a);
            throw th;
        }
    }
}
