package p000;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import androidx.media3.common.C1848C;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.onesignal.core.services.SyncJobService;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: zl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8590zl implements InterfaceC9810Vl0, InterfaceC9918Xl0, InterfaceC10839ep0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f62008a;

    /* renamed from: b */
    public final List f62009b;

    /* renamed from: c */
    public boolean f62010c;

    /* renamed from: d */
    public final Object f62011d;

    /* renamed from: e */
    public long f62012e;

    /* renamed from: f */
    public C14217zZ1 f62013f;

    /* renamed from: zl$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        new a(null);
    }

    public C8590zl(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC11817kp0 interfaceC11817kp0, List<? extends InterfaceC9972Yl0> list) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(list, "_backgroundServices");
        this.f62008a = interfaceC9864Wl0;
        this.f62009b = list;
        this.f62011d = new Object();
    }

    /* renamed from: a */
    public static final void m36354a(C8590zl c8590zl) {
        Iterator it = c8590zl.f62009b.iterator();
        Long l = null;
        while (it.hasNext()) {
            Long mo3145a = ((InterfaceC9972Yl0) it.next()).mo3145a();
            if (mo3145a != null && (l == null || mo3145a.longValue() < l.longValue())) {
                l = mo3145a;
            }
        }
        if (l != null) {
            long longValue = l.longValue();
            synchronized (c8590zl.f62011d) {
                if (c8590zl.f62012e != 0 && System.currentTimeMillis() + longValue > c8590zl.f62012e) {
                    PS0.m5634a("OSSyncService scheduleSyncTask already update scheduled nextScheduledSyncTimeMs: " + c8590zl.f62012e, null);
                } else {
                    if (longValue < C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS) {
                        longValue = 5000;
                    }
                    synchronized (c8590zl.f62011d) {
                        c8590zl.m36356c(longValue);
                    }
                    c8590zl.f62012e = System.currentTimeMillis() + longValue;
                }
            }
        }
    }

    /* renamed from: b */
    public final void m36355b() {
        PS0.m5634a(C8590zl.class.getSimpleName().concat(" cancel background sync"), null);
        synchronized (this.f62011d) {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f62008a).f38468e;
            AbstractC10379bz0.m10862n(context);
            Object systemService = context.getSystemService("jobscheduler");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).cancel(2071862118);
        }
    }

    /* renamed from: c */
    public final void m36356c(long j) {
        C14217zZ1 c14217zZ1;
        PS0.m5634a("OSBackgroundSync scheduleSyncServiceAsJob:atTime: " + j, null);
        ViewTreeObserverOnGlobalLayoutListenerC5477a viewTreeObserverOnGlobalLayoutListenerC5477a = (ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f62008a;
        Context context = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context);
        Object systemService = context.getSystemService("jobscheduler");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        Iterator<JobInfo> it = ((JobScheduler) systemService).getAllPendingJobs().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == 2071862118 && (c14217zZ1 = this.f62013f) != null && c14217zZ1.isActive()) {
                PS0.m5639f("OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!");
                this.f62010c = true;
                return;
            }
        }
        Context context2 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context2);
        JobInfo.Builder builder = new JobInfo.Builder(2071862118, new ComponentName(context2, (Class<?>) SyncJobService.class));
        builder.setMinimumLatency(j).setRequiredNetworkType(1);
        Context context3 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context3);
        if (AbstractC6490eM.m29076n(context3, "android.permission.RECEIVE_BOOT_COMPLETED") == 0) {
            builder.setPersisted(true);
        }
        Context context4 = viewTreeObserverOnGlobalLayoutListenerC5477a.f38468e;
        AbstractC10379bz0.m10862n(context4);
        Object systemService2 = context4.getSystemService("jobscheduler");
        AbstractC10379bz0.m10863o(systemService2, "null cannot be cast to non-null type android.app.job.JobScheduler");
        try {
            PS0.m5636c("OSBackgroundSync scheduleSyncServiceAsJob:result: " + ((JobScheduler) systemService2).schedule(builder.build()), null);
        } catch (NullPointerException e) {
            PS0.m5636c("scheduleSyncServiceAsJob called JobScheduler.jobScheduler which triggered an internal null Android error. Skipping job.", e);
        }
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: g */
    public final void mo3149g() {
        LV1.m4370Z(new C0115Bl(this));
    }

    @Override // p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        LV1.m4370Z(new C0051Al(this));
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f62008a).m24992b(this);
    }
}
