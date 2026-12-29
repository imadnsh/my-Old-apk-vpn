package p000;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.common.C1848C;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.concurrent.TimeUnit;

/* renamed from: uc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RunnableC13411uc0 implements Runnable {

    /* renamed from: e */
    public static final String f58555e = C13996y80.m35990l("ForceStopRunnable");

    /* renamed from: f */
    public static final long f58556f = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a */
    public final Context f58557a;

    /* renamed from: b */
    public final Zu2 f58558b;

    /* renamed from: c */
    public final C9010Gq0 f58559c;

    /* renamed from: d */
    public int f58560d = 0;

    public RunnableC13411uc0(Context context, Zu2 zu2) {
        this.f58557a = context.getApplicationContext();
        this.f58558b = zu2;
        this.f58559c = zu2.f19695g;
    }

    /* renamed from: c */
    public static void m34927c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i = Build.VERSION.SDK_INT >= 31 ? 167772160 : C1848C.BUFFER_FLAG_FIRST_SAMPLE;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i);
        long currentTimeMillis = System.currentTimeMillis() + f58556f;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m34928a() {
        /*
            Method dump skipped, instructions count: 627
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC13411uc0.m34928a():void");
    }

    /* renamed from: b */
    public final boolean m34929b() {
        C8087sD c8087sD = this.f58558b.f19690b;
        c8087sD.getClass();
        boolean isEmpty = TextUtils.isEmpty(null);
        String str = f58555e;
        if (isEmpty) {
            C13996y80.m35989h().m35991e(str, "The default process name was not specified.");
            return true;
        }
        boolean m33098a = AbstractC12482os1.m33098a(this.f58557a, c8087sD);
        C13996y80.m35989h().m35991e(str, "Is default app process = " + m33098a);
        return m33098a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f58557a;
        String str = f58555e;
        Zu2 zu2 = this.f58558b;
        try {
            if (!m34929b()) {
                return;
            }
            while (true) {
                try {
                    Ou2.m5434e(context);
                    C13996y80.m35989h().m35991e(str, "Performing cleanup operations.");
                    try {
                        m34928a();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e) {
                        int i = this.f58560d + 1;
                        this.f58560d = i;
                        if (i >= 3) {
                            String str2 = AbstractC11621je0.m31642C(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            C13996y80.m35989h().m35993g(str, str2, e);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e);
                            zu2.f19690b.getClass();
                            throw illegalStateException;
                        }
                        long j = i * 300;
                        String str3 = "Retrying after " + j;
                        if (C13996y80.m35989h().f60941b <= 3) {
                            Log.d(str, str3, e);
                        }
                        try {
                            Thread.sleep(this.f58560d * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e2) {
                    C13996y80.m35989h().m35992f(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e2);
                    zu2.f19690b.getClass();
                    throw illegalStateException2;
                }
            }
        } finally {
            zu2.m9096g();
        }
    }
}
