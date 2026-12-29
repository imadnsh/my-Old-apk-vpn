package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p000.C13996y80;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f21508a = C13996y80.m35990l("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C13996y80.m35989h().m35991e(f21508a, "Received intent " + intent);
        try {
            Zu2 m9092e = Zu2.m9092e(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (Zu2.f19688m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = m9092e.f19697i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    m9092e.f19697i = goAsync;
                    if (m9092e.f19696h) {
                        goAsync.finish();
                        m9092e.f19697i = null;
                    }
                } finally {
                }
            }
        } catch (IllegalStateException e) {
            C13996y80.m35989h().m35993g(f21508a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
