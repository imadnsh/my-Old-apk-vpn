package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;

/* renamed from: FQ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0355FQ implements InterfaceC9957Yd1, InterfaceC13633vv2 {

    /* renamed from: o */
    public static final String f4214o = C13996y80.m35990l("DelayMetCommandHandler");

    /* renamed from: a */
    public final Context f4215a;

    /* renamed from: b */
    public final int f4216b;

    /* renamed from: c */
    public final Tu2 f4217c;

    /* renamed from: d */
    public final B42 f4218d;

    /* renamed from: e */
    public final C12835r11 f4219e;

    /* renamed from: f */
    public final Object f4220f;

    /* renamed from: g */
    public int f4221g;

    /* renamed from: h */
    public final DQ1 f4222h;

    /* renamed from: i */
    public final ExecutorC7559kp f4223i;

    /* renamed from: j */
    public PowerManager.WakeLock f4224j;

    /* renamed from: k */
    public boolean f4225k;

    /* renamed from: l */
    public final RZ1 f4226l;

    /* renamed from: m */
    public final AbstractC0685KG f4227m;

    /* renamed from: n */
    public volatile C10089aB0 f4228n;

    public C0355FQ(Context context, int i, B42 b42, RZ1 rz1) {
        this.f4215a = context;
        this.f4216b = i;
        this.f4218d = b42;
        this.f4217c = rz1.f13213a;
        this.f4226l = rz1;
        C11620jd2 c11620jd2 = b42.f812e.f19698j;
        C10859ev2 c10859ev2 = (C10859ev2) b42.f809b;
        this.f4222h = c10859ev2.f44476a;
        this.f4223i = c10859ev2.f44479d;
        this.f4227m = c10859ev2.f44477b;
        this.f4219e = new C12835r11(c11620jd2);
        this.f4225k = false;
        this.f4221g = 0;
        this.f4220f = new Object();
    }

    /* renamed from: a */
    public static void m2275a(C0355FQ c0355fq) {
        int i = c0355fq.f4216b;
        ExecutorC7559kp executorC7559kp = c0355fq.f4223i;
        Context context = c0355fq.f4215a;
        B42 b42 = c0355fq.f4218d;
        Tu2 tu2 = c0355fq.f4217c;
        String str = tu2.f15078a;
        int i2 = c0355fq.f4221g;
        String str2 = f4214o;
        if (i2 >= 2) {
            C13996y80.m35989h().m35991e(str2, "Already stopped work for " + str);
            return;
        }
        c0355fq.f4221g = 2;
        C13996y80.m35989h().m35991e(str2, "Stopping work for WorkSpec " + str);
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        C8552zA.m36292d(intent, tu2);
        executorC7559kp.execute(new RunnableC1112Qf(b42, intent, i, 3));
        if (!b42.f811d.m33984e(str)) {
            C13996y80.m35989h().m35991e(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        C13996y80.m35989h().m35991e(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        C8552zA.m36292d(intent2, tu2);
        executorC7559kp.execute(new RunnableC1112Qf(b42, intent2, i, 3));
    }

    /* renamed from: b */
    public static void m2276b(C0355FQ c0355fq) {
        if (c0355fq.f4221g != 0) {
            C13996y80.m35989h().m35991e(f4214o, "Already started work for " + c0355fq.f4217c);
            return;
        }
        c0355fq.f4221g = 1;
        C13996y80.m35989h().m35991e(f4214o, "onAllConstraintsMet for " + c0355fq.f4217c);
        if (!c0355fq.f4218d.f811d.m33988i(c0355fq.f4226l, null)) {
            c0355fq.m2277c();
            return;
        }
        C13959xv2 c13959xv2 = c0355fq.f4218d.f810c;
        Tu2 tu2 = c0355fq.f4217c;
        synchronized (c13959xv2.f60754d) {
            C13996y80.m35989h().m35991e(C13959xv2.f60750e, "Starting timer for " + tu2);
            c13959xv2.m35893a(tu2);
            RunnableC13796wv2 runnableC13796wv2 = new RunnableC13796wv2(c13959xv2, tu2);
            c13959xv2.f60752b.put(tu2, runnableC13796wv2);
            c13959xv2.f60753c.put(tu2, c0355fq);
            ((Handler) c13959xv2.f60751a.f10640b).postDelayed(runnableC13796wv2, AbstractC5606d.f39666D);
        }
    }

    /* renamed from: c */
    public final void m2277c() {
        synchronized (this.f4220f) {
            try {
                if (this.f4228n != null) {
                    this.f4228n.mo8854c(null);
                }
                this.f4218d.f810c.m35893a(this.f4217c);
                PowerManager.WakeLock wakeLock = this.f4224j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    C13996y80.m35989h().m35991e(f4214o, "Releasing wakelock " + this.f4224j + "for WorkSpec " + this.f4217c);
                    this.f4224j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC9957Yd1
    /* renamed from: d */
    public final void mo1948d(C12655pv2 c12655pv2, AbstractC8355wE abstractC8355wE) {
        boolean z = abstractC8355wE instanceof C8223uE;
        DQ1 dq1 = this.f4222h;
        if (z) {
            dq1.execute(new RunnableC0290EQ(this, 1));
        } else {
            dq1.execute(new RunnableC0290EQ(this, 0));
        }
    }

    /* renamed from: e */
    public final void m2278e() {
        String str = this.f4217c.f15078a;
        Context context = this.f4215a;
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " (");
        m4816w.append(this.f4216b);
        m4816w.append(")");
        this.f4224j = Wq2.m8018a(context, m4816w.toString());
        C13996y80 m35989h = C13996y80.m35989h();
        String str2 = f4214o;
        m35989h.m35991e(str2, "Acquiring wakelock " + this.f4224j + "for WorkSpec " + str);
        this.f4224j.acquire();
        C12655pv2 m34478l = ((C13144sv2) this.f4218d.f812e.f19691c.workSpecDao()).m34478l(str);
        if (m34478l == null) {
            this.f4222h.execute(new RunnableC0290EQ(this, 0));
            return;
        }
        boolean m33447b = m34478l.m33447b();
        this.f4225k = m33447b;
        if (m33447b) {
            this.f4228n = Ju2.m3930a(this.f4219e, m34478l, this.f4227m, this);
            return;
        }
        C13996y80.m35989h().m35991e(str2, "No constraints for " + str);
        this.f4222h.execute(new RunnableC0290EQ(this, 1));
    }

    /* renamed from: f */
    public final void m2279f(boolean z) {
        C13996y80 m35989h = C13996y80.m35989h();
        StringBuilder sb = new StringBuilder("onExecuted ");
        Tu2 tu2 = this.f4217c;
        sb.append(tu2);
        sb.append(", ");
        sb.append(z);
        m35989h.m35991e(f4214o, sb.toString());
        m2277c();
        int i = this.f4216b;
        B42 b42 = this.f4218d;
        ExecutorC7559kp executorC7559kp = this.f4223i;
        Context context = this.f4215a;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C8552zA.m36292d(intent, tu2);
            executorC7559kp.execute(new RunnableC1112Qf(b42, intent, i, 3));
        }
        if (this.f4225k) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            executorC7559kp.execute(new RunnableC1112Qf(b42, intent2, i, 3));
        }
    }
}
