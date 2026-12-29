package p000;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* renamed from: I6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0536I6 {

    /* renamed from: a */
    public static final String f6190a = C13996y80.m35990l("Alarms");

    /* renamed from: a */
    public static void m3429a(Context context, Tu2 tu2, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = C8552zA.f61700f;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C8552zA.m36292d(intent, tu2);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        C13996y80.m35989h().m35991e(f6190a, "Cancelling existing alarm with (workSpecId, systemId) (" + tu2 + ", " + i + ")");
        alarmManager.cancel(service);
    }

    /* renamed from: b */
    public static void m3430b(Context context, WorkDatabase workDatabase, Tu2 tu2, long j) {
        RQ1 rq1 = (RQ1) workDatabase.systemIdInfoDao();
        I42 m6388f = rq1.m6388f(tu2);
        if (m6388f != null) {
            int i = m6388f.f6179c;
            m3429a(context, tu2, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = C8552zA.f61700f;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            C8552zA.m36292d(intent, tu2);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                AbstractC0470H6.m2967a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        Object runInTransaction = workDatabase.runInTransaction(new CallableC7767nr(new C9010Gq0(workDatabase, 0), 3));
        AbstractC10379bz0.m10864p(runInTransaction, "workDatabase.runInTransa…ANAGER_ID_KEY)\n        })");
        int intValue = ((Number) runInTransaction).intValue();
        rq1.m6391j(new I42(tu2.f15078a, tu2.f15079b, intValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = C8552zA.f61700f;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        C8552zA.m36292d(intent2, tu2);
        PendingIntent service2 = PendingIntent.getService(context, intValue, intent2, 201326592);
        if (alarmManager2 != null) {
            AbstractC0470H6.m2967a(alarmManager2, 0, j, service2);
        }
    }
}
