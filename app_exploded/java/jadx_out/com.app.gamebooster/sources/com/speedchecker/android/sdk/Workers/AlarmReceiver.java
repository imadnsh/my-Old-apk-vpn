package com.speedchecker.android.sdk.Workers;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.speedchecker.android.sdk.BroadcastReceivers.BootReceiver;
import com.speedchecker.android.sdk.Models.Config.AlarmWakeupIntervalPerApp;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p000.AbstractC10684dr2;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C8093sJ;
import p000.Dz2;
import p000.Lz2;
import p000.Oz2;
import p000.Sw2;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AlarmReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public static void m27064a(Context context) {
        PendingIntent broadcast;
        Config m1696B;
        long j;
        if (!AbstractC10684dr2.m28923a(context).f60831l) {
            EDebug.m27038l("AlarmReceiver::setAlarm: Alarm - permission denied");
            Log.d(EDebug.VISIBLE_LOG_TAG, "09 - permission denied!");
            return;
        }
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (alarmManager != null) {
            Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
            intent.setAction("com.speedchecker.android.action.ALARM");
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, intent, 1275068416));
        }
        context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) BootReceiver.class), 1, 1);
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        try {
            Intent intent2 = new Intent(context, (Class<?>) AlarmReceiver.class);
            intent2.setAction("com.speedchecker.android.action.ALARM");
            broadcast = PendingIntent.getBroadcast(context, 0, intent2, 1275068416);
            m1696B = Dz2.m1692h(context).m1696B();
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        if (m1696B != null && m1696B.getSettings() != null && m1696B.getSettings().getGeneral() != null && m1696B.getSettings().getGeneral().getPackageAlarmWakeupInterval(context.getPackageName()) != null) {
            AlarmWakeupIntervalPerApp packageAlarmWakeupInterval = m1696B.getSettings().getGeneral().getPackageAlarmWakeupInterval(context.getPackageName());
            if (packageAlarmWakeupInterval.getValue() != null) {
                j = packageAlarmWakeupInterval.getValue().longValue() * 1000;
                EDebug.m27038l("AlarmReceiver::setAlarm(): wakeUpInterval: " + j);
                alarmManager2.set(0, Calendar.getInstance().getTimeInMillis() + j, broadcast);
                EDebug.m27038l("AlarmReceiver::setRepeating()");
            }
        }
        j = 1800000;
        EDebug.m27038l("AlarmReceiver::setAlarm(): wakeUpInterval: " + j);
        alarmManager2.set(0, Calendar.getInstance().getTimeInMillis() + j, broadcast);
        EDebug.m27038l("AlarmReceiver::setRepeating()");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00b0 -> B:14:0x00b3). Please report as a decompilation issue!!! */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (Dz2.m1692h(context).m1716z()) {
            EDebug.initWritableLogs(context);
            EDebug.m27038l("AlarmReceiver:" + intent.toString());
            Context applicationContext = context.getApplicationContext();
            Oz2.m5474b().m5478d(applicationContext, Lz2.f9074f, null);
            try {
                Dz2 m1692h = Dz2.m1692h(applicationContext);
                m1692h.getClass();
                EDebug.m27038l("PREF:getLatestPassiveWorkerStartTimestamp");
                long m1700f = m1692h.m1700f("LATEST_START_PASSIVE_WORK_TIMESTAMP", 0L);
                if (Sw2.m6819D(applicationContext, "PASSIVE_WORKER") || Sw2.m6819D(applicationContext, "PASSIVE_WORKER_ONE_TIME") || System.currentTimeMillis() - m1700f <= 1500000) {
                    EDebug.m27038l("! AlarmReceiver::onReceive(): PassiveWorker SKIPPED by ALARM");
                } else {
                    HashMap hashMap = new HashMap();
                    hashMap.put("IS_FORCE_KEY", Boolean.TRUE);
                    C8093sJ c8093sJ = new C8093sJ(hashMap);
                    C8093sJ.m34212e(c8093sJ);
                    C10647df1 c10647df1 = (C10647df1) new C10647df1(PassiveWorker.class).m7867h(c8093sJ);
                    ((LinkedHashSet) c10647df1.f16772d).add("PASSIVE_WORKER_ONE_TIME");
                    C10810ef1 c10810ef1 = (C10810ef1) c10647df1.m7862b();
                    Zu2.m9092e(applicationContext).m9094c("PASSIVE_WORKER_ONE_TIME");
                    Zu2.m9092e(applicationContext).m10458b("PASSIVE_WORKER_ONE_TIME", 1, c10810ef1);
                    EDebug.m27038l("! AlarmReceiver::onReceive(): PassiveWorker STARTED by ALARM");
                }
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            try {
                long m1700f2 = Dz2.m1692h(applicationContext).m1700f("LATEST_CONFIG_WORK_TIMESTAMP", 0L);
                if (Sw2.m6819D(applicationContext, "CONFIG_COMMAND_WORKER") || Sw2.m6819D(applicationContext, "CONFIG_COMMAND_WORKER_ONE_TIME") || System.currentTimeMillis() - m1700f2 <= 1500000) {
                    EDebug.m27038l("! AlarmReceiver::onReceive(): ConfigWorker SKIPPED by ALARM");
                } else {
                    ConfigWorker.f41308d = 1;
                    C10647df1 c10647df12 = new C10647df1(ConfigWorker.class);
                    ((LinkedHashSet) c10647df12.f16772d).add("CONFIG_COMMAND_WORKER_ONE_TIME");
                    C10810ef1 c10810ef12 = (C10810ef1) c10647df12.m7862b();
                    Zu2.m9092e(applicationContext).m9094c("CONFIG_COMMAND_WORKER_ONE_TIME");
                    Zu2.m9092e(applicationContext).m10458b("CONFIG_COMMAND_WORKER_ONE_TIME", 1, c10810ef12);
                    EDebug.m27038l("! AlarmReceiver::onReceive(): ConfigWorker STARTED by ALARM");
                }
            } catch (Exception e2) {
                EDebug.m27040l(e2);
            }
            try {
                Dz2 m1692h2 = Dz2.m1692h(applicationContext);
                m1692h2.getClass();
                EDebug.m27038l("PREF:getLatestBackupWorkerTimestamp");
                long m1700f3 = m1692h2.m1700f("LATEST_BACKUP_WORK_TIMESTAMP", 0L);
                if (!Sw2.m6819D(applicationContext, "BackupWorker") && !Sw2.m6819D(applicationContext, "BackupWorker_ONE_TIME") && System.currentTimeMillis() - m1700f3 > 3600000 && Sw2.m6824I(applicationContext)) {
                    C10647df1 c10647df13 = new C10647df1(BackupWorker.class);
                    ((LinkedHashSet) c10647df13.f16772d).add("BackupWorker_ONE_TIME");
                    C10810ef1 c10810ef13 = (C10810ef1) c10647df13.m7862b();
                    Zu2.m9092e(applicationContext).m9094c("BackupWorker_ONE_TIME");
                    Zu2.m9092e(applicationContext).m10458b("BackupWorker_ONE_TIME", 1, c10810ef13);
                    EDebug.m27038l("! AlarmReceiver::onReceive(): BackupWorker STARTED by ALARM");
                } else if (System.currentTimeMillis() - m1700f3 <= 3600000) {
                    EDebug.m27038l("! AlarmReceiver::onReceive(): BackupWorker SKIPPED by ALARM [BW_false_interval]");
                } else if (!Sw2.m6824I(applicationContext)) {
                    EDebug.m27038l("! AlarmReceiver::onReceive(): BackupWorker SKIPPED by ALARM [BW_wifi_not_connected1]");
                }
            } catch (Exception e3) {
                EDebug.m27040l(e3);
            }
            m27064a(applicationContext);
        }
    }
}
