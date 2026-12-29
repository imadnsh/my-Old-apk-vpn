package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import io.sentry.AbstractC6855S1;
import io.sentry.EnumC7236l3;
import io.sentry.InterfaceC7262p0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: zA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8552zA implements N20 {

    /* renamed from: f */
    public static final String f61700f = C13996y80.m35990l("CommandHandler");

    /* renamed from: a */
    public final Context f61701a;

    /* renamed from: b */
    public final HashMap f61702b = new HashMap();

    /* renamed from: c */
    public final Object f61703c = new Object();

    /* renamed from: d */
    public final InterfaceC0195Cy f61704d;

    /* renamed from: e */
    public final PH1 f61705e;

    public C8552zA(Context context, C13252td1 c13252td1, PH1 ph1) {
        this.f61701a = context;
        this.f61704d = c13252td1;
        this.f61705e = ph1;
    }

    /* renamed from: c */
    public static Tu2 m36291c(Intent intent) {
        return new Tu2(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* renamed from: d */
    public static void m36292d(Intent intent, Tu2 tu2) {
        intent.putExtra("KEY_WORKSPEC_ID", tu2.f15078a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", tu2.f15079b);
    }

    @Override // p000.N20
    /* renamed from: a */
    public final void mo441a(Tu2 tu2, boolean z) {
        synchronized (this.f61703c) {
            try {
                C0355FQ c0355fq = (C0355FQ) this.f61702b.remove(tu2);
                this.f61705e.m5583j(tu2);
                if (c0355fq != null) {
                    c0355fq.m2279f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m36293b(Intent intent, int i, B42 b42) {
        List<RZ1> list;
        String action = intent.getAction();
        int i2 = 3;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            C13996y80.m35989h().m35991e(f61700f, "Handling constraints changed " + intent);
            Context context = this.f61701a;
            C8088sE c8088sE = new C8088sE(context, this.f61704d, i, b42);
            ArrayList m34474h = ((C13144sv2) b42.f812e.f19691c.workSpecDao()).m34474h();
            String str = AbstractC1938bE.f21714a;
            Iterator it = m34474h.iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            while (it.hasNext()) {
                C7876pE c7876pE = ((C12655pv2) it.next()).f55196j;
                z |= c7876pE.f54650d;
                z2 |= c7876pE.f54648b;
                z3 |= c7876pE.f54651e;
                z4 |= c7876pE.f54647a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f21507a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(m34474h.size());
            ((C13252td1) c8088sE.f56823a).getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it2 = m34474h.iterator();
            while (it2.hasNext()) {
                C12655pv2 c12655pv2 = (C12655pv2) it2.next();
                if (currentTimeMillis >= c12655pv2.m33446a() && (!c12655pv2.m33447b() || c8088sE.f56825c.m33747a(c12655pv2))) {
                    arrayList.add(c12655pv2);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C12655pv2 c12655pv22 = (C12655pv2) it3.next();
                String str3 = c12655pv22.f55187a;
                Tu2 m8272a = Xo2.m8272a(c12655pv22);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                m36292d(intent3, m8272a);
                C13996y80.m35989h().m35991e(C8088sE.f56822d, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                ((C10859ev2) b42.f809b).f44479d.execute(new RunnableC1112Qf(b42, intent3, c8088sE.f56824b, i2));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            C13996y80.m35989h().m35991e(f61700f, "Handling reschedule " + intent + ", " + i);
            b42.f812e.m9097h();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            C13996y80.m35989h().m35992f(f61700f, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.f61701a;
            Tu2 m36291c = m36291c(intent);
            C13996y80 m35989h = C13996y80.m35989h();
            String str4 = f61700f;
            m35989h.m35991e(str4, "Handling schedule work for " + m36291c);
            WorkDatabase workDatabase = b42.f812e.f19691c;
            workDatabase.beginTransaction();
            try {
                C12655pv2 m34478l = ((C13144sv2) workDatabase.workSpecDao()).m34478l(m36291c.f15078a);
                if (m34478l == null) {
                    C13996y80.m35989h().m35996m(str4, "Skipping scheduling " + m36291c + " because it's no longer in the DB");
                    return;
                }
                if (m34478l.f55188b.m7782a()) {
                    C13996y80.m35989h().m35996m(str4, "Skipping scheduling " + m36291c + "because it is finished.");
                    return;
                }
                long m33446a = m34478l.m33446a();
                if (m34478l.m33447b()) {
                    C13996y80.m35989h().m35991e(str4, "Opportunistically setting an alarm for " + m36291c + "at " + m33446a);
                    AbstractC0536I6.m3430b(context2, workDatabase, m36291c, m33446a);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((C10859ev2) b42.f809b).f44479d.execute(new RunnableC1112Qf(b42, intent4, i, i2));
                } else {
                    C13996y80.m35989h().m35991e(str4, "Setting up Alarms for " + m36291c + "at " + m33446a);
                    AbstractC0536I6.m3430b(context2, workDatabase, m36291c, m33446a);
                }
                workDatabase.setTransactionSuccessful();
                return;
            } finally {
                workDatabase.endTransaction();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f61703c) {
                try {
                    Tu2 m36291c2 = m36291c(intent);
                    C13996y80 m35989h2 = C13996y80.m35989h();
                    String str5 = f61700f;
                    m35989h2.m35991e(str5, "Handing delay met for " + m36291c2);
                    if (this.f61702b.containsKey(m36291c2)) {
                        C13996y80.m35989h().m35991e(str5, "WorkSpec " + m36291c2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        C0355FQ c0355fq = new C0355FQ(this.f61701a, i, b42, this.f61705e.m5586m(m36291c2));
                        this.f61702b.put(m36291c2, c0355fq);
                        c0355fq.m2278e();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                C13996y80.m35989h().m35996m(f61700f, "Ignoring intent " + intent);
                return;
            }
            Tu2 m36291c3 = m36291c(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            C13996y80.m35989h().m35991e(f61700f, "Handling onExecutionCompleted " + intent + ", " + i);
            mo441a(m36291c3, z5);
            return;
        }
        PH1 ph1 = this.f61705e;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i3 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            RZ1 m5583j = ph1.m5583j(new Tu2(string, i3));
            list = arrayList2;
            if (m5583j != null) {
                arrayList2.add(m5583j);
                list = arrayList2;
            }
        } else {
            list = ph1.m5584k(string);
        }
        for (RZ1 rz1 : list) {
            C13996y80.m35989h().m35991e(f61700f, "Handing stopWork work for " + string);
            C11254hL1 c11254hL1 = b42.f817j;
            c11254hL1.getClass();
            AbstractC10379bz0.m10865q(rz1, "workSpecId");
            c11254hL1.m30044g(rz1, -512);
            Tu2 tu2 = rz1.f13213a;
            Context context3 = this.f61701a;
            WorkDatabase workDatabase2 = b42.f812e.f19691c;
            String str6 = AbstractC0536I6.f6190a;
            RQ1 rq1 = (RQ1) workDatabase2.systemIdInfoDao();
            I42 m6388f = rq1.m6388f(tu2);
            if (m6388f != null) {
                AbstractC0536I6.m3429a(context3, tu2, m6388f.f6179c);
                C13996y80.m35989h().m35991e(AbstractC0536I6.f6190a, "Removing SystemIdInfo for workSpecId (" + tu2 + ")");
                String str7 = tu2.f15078a;
                int i4 = tu2.f15079b;
                K42 k42 = (K42) rq1.f13111c;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) rq1.f13109a;
                InterfaceC7262p0 m30602e = AbstractC6855S1.m30602e();
                InterfaceC7262p0 mo31093w = m30602e != null ? m30602e.mo31093w("db.sql.room", "androidx.work.impl.model.SystemIdInfoDao") : null;
                workDatabase_Impl.assertNotSuspendingTransaction();
                A32 m2469a = k42.m2469a();
                if (str7 == null) {
                    m2469a.mo30087a0(1);
                } else {
                    m2469a.mo30084J(1, str7);
                }
                m2469a.mo30085R(2, i4);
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
            b42.mo441a(tu2, false);
        }
    }
}
