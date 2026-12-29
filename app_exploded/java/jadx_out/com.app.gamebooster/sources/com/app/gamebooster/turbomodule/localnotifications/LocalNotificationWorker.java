package com.app.gamebooster.turbomodule.localnotifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.util.Log;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.adjust.sdk.Constants;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AP0;
import p000.AbstractC10379bz0;
import p000.AbstractC1609YI;
import p000.AbstractC8997Gj1;
import p000.C13080sa1;
import p000.C13872xP0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/app/gamebooster/turbomodule/localnotifications/LocalNotificationWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LocalNotificationWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalNotificationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(workerParameters, "params");
    }

    @Override // androidx.work.Worker
    public final AP0 doWork() {
        String m34215d;
        String m34215d2;
        String m34215d3;
        String m34215d4;
        String m34215d5 = getInputData().m34215d(C5126m4.i.f35925G0);
        if (m34215d5 != null && (m34215d = getInputData().m34215d("body")) != null) {
            String m34215d6 = getInputData().m34215d(Constants.DEEPLINK);
            if (m34215d6 == null) {
                m34215d6 = "";
            }
            String str = m34215d6;
            String m34215d7 = getInputData().m34215d("tap_notification_id");
            if (m34215d7 != null && (m34215d2 = getInputData().m34215d("owner_user_id")) != null && (m34215d3 = getInputData().m34215d("source")) != null && (m34215d4 = getInputData().m34215d("notification_type")) != null) {
                Context applicationContext = getApplicationContext();
                AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
                Object systemService = applicationContext.getSystemService("notification");
                AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationManager notificationManager = (NotificationManager) systemService;
                if (notificationManager.getNotificationChannel("appRN") == null) {
                    notificationManager.createNotificationChannel(new NotificationChannel("appRN", "app Notifications", 4));
                    Log.d("NotificationHelper", "Channel created — id=appRN");
                }
                int m2784g = AbstractC8997Gj1.m2784g("local-scheduled", m34215d2, m34215d7);
                Context applicationContext2 = getApplicationContext();
                AbstractC10379bz0.m10864p(applicationContext2, "getApplicationContext(...)");
                PendingIntent m2778a = AbstractC8997Gj1.m2778a(applicationContext2, m2784g, m34215d7, m34215d2, m34215d3, m34215d4, m34215d5, m34215d, str);
                Context applicationContext3 = getApplicationContext();
                AbstractC10379bz0.m10864p(applicationContext3, "getApplicationContext(...)");
                return AbstractC1609YI.m8498G(applicationContext3, m2784g, new C13080sa1("appRN", m34215d5, m34215d, m2778a, 24)) ? AP0.m171a() : new C13872xP0();
            }
            return new C13872xP0();
        }
        return new C13872xP0();
    }
}
