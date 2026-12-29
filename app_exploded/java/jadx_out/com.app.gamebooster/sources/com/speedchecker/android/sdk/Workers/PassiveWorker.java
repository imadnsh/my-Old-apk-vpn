package com.speedchecker.android.sdk.Workers;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p000.AP0;
import p000.AbstractC10684dr2;
import p000.AbstractC12809qs2;
import p000.AbstractC13802wx2;
import p000.AbstractC14007yB2;
import p000.C13642vy2;
import p000.C7623lf;
import p000.Dz2;
import p000.Lz2;
import p000.Oz2;
import p000.ServiceConnectionC10994fm1;
import p000.Sw2;
import p000.Tw2;
import p000.Ur2;
import p000.V92;
import p000.WX0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class PassiveWorker extends Worker {

    /* renamed from: g */
    public static int f41312g = 540;

    /* renamed from: h */
    public static int f41313h = 540;

    /* renamed from: i */
    public static float f41314i = 100.0f;

    /* renamed from: a */
    public Messenger f41315a;

    /* renamed from: b */
    public boolean f41316b;

    /* renamed from: c */
    public Messenger f41317c;

    /* renamed from: d */
    public ServiceConnectionC10994fm1 f41318d;

    /* renamed from: e */
    public volatile boolean f41319e;

    /* renamed from: f */
    public C7623lf f41320f;

    public PassiveWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f41315a = null;
        this.f41317c = null;
        this.f41319e = false;
        this.f41320f = null;
        EDebug.initWritableLogs(context);
    }

    /* renamed from: a */
    public static boolean m27069a(Context context, String str) {
        int i;
        String m33709c = AbstractC12809qs2.m33709c(str);
        String str2 = AbstractC10684dr2.m28923a(context).f60835p;
        String m35551c = AbstractC13802wx2.m35551c(context);
        if (m35551c != null) {
            str2 = m35551c;
        }
        if (str2.contains("probeapilogger.speedcheckerapi.com") && !AbstractC10684dr2.m28923a(context).f60830k) {
            EDebug.m27038l("PassiveWorker::SendToLogPM - permission denied");
            return false;
        }
        if (!Sw2.m6817B(context)) {
            EDebug.m27038l("PassiveWorker::SendToLogPM - only wifi send allowed");
            return false;
        }
        EDebug.m27038l("SpeedTest::sendToLogPM: ".concat(str2));
        try {
            RequestBody create = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), m33709c);
            String m1701i = Dz2.m1692h(context).m1701i("key_auth_token", "");
            int length = m1701i.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i = Tw2.m7164a().f15095a.m7202d(str2 + "/logPM", create).execute().code();
                    break;
                }
                int codePointAt = m1701i.codePointAt(i2);
                if (!Character.isWhitespace(codePointAt)) {
                    i = Tw2.m7164a().f15095a.m7198b(str2 + "/logPM", create, m1701i).execute().code();
                    break;
                }
                i2 += Character.charCount(codePointAt);
            }
        } catch (Exception e) {
            EDebug.m27038l("Error send LogPM: " + e);
            i = 0;
        }
        return i == 200;
    }

    @Override // androidx.work.Worker
    public final AP0 doWork() {
        Context applicationContext;
        long j;
        ResolveInfo resolveInfo;
        Integer num;
        try {
            this.f41320f = new C7623lf(this, 5);
            applicationContext = getApplicationContext();
            Thread.setDefaultUncaughtExceptionHandler(new V92(1));
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        if (!AbstractC10684dr2.m28923a(applicationContext).f60823d) {
            EDebug.m27038l("PassiveWorker::doWork: PassiveWorker - permission denied");
            return AP0.m171a();
        }
        if (!Ur2.m7441j(applicationContext)) {
            EDebug.m27038l("@ PassiveWorker::doWork() LocationPermission not allowed");
            return AP0.m171a();
        }
        EDebug.m27038l("! PassiveWorker::doWork() IS_FORCE_KEY -> " + getInputData().m34213b("IS_FORCE_KEY", false));
        boolean m34213b = getInputData().m34213b("IS_FORCE_KEY", false);
        boolean z = C13642vy2.m35254b().m35255a(getApplicationContext()).f14997b;
        if (!m34213b && !z) {
            EDebug.m27038l("! PassiveWorker::doWork: we have enough data (expected samples)");
            return AP0.m171a();
        }
        Config m35549a = AbstractC13802wx2.m35549a(getApplicationContext(), null);
        boolean isPassiveDisabled = (m35549a == null || m35549a.getSettings() == null || m35549a.getSettings().getGeneral() == null) ? false : m35549a.getSettings().getGeneral().isPassiveDisabled(getApplicationContext().getPackageName());
        EDebug.m27038l("PassiveWorker::doWork() isPassiveDisabled -> " + isPassiveDisabled);
        if (isPassiveDisabled) {
            EDebug.m27038l("PassiveWorker::doWork() isPassiveDisabled == TRUE");
            return AP0.m171a();
        }
        if (m35549a != null && (num = m35549a.minBatteryPercent) != null && num.intValue() > Sw2.m6835T(getApplicationContext())) {
            EDebug.m27038l("PassiveWorker::doWork(): Battery is below min level");
            return AP0.m171a();
        }
        Oz2.m5474b().m5478d(getApplicationContext(), Lz2.f9077i, null);
        EDebug.m27038l("PassiveWorker::doWork()");
        Dz2 m1692h = Dz2.m1692h(applicationContext);
        long currentTimeMillis = System.currentTimeMillis();
        m1692h.getClass();
        EDebug.m27039l("PREF:setLatestPassiveWorkerStartTimestamp: %d", Long.valueOf(currentTimeMillis));
        m1692h.m1706p("LATEST_START_PASSIVE_WORK_TIMESTAMP", currentTimeMillis);
        long currentTimeMillis2 = System.currentTimeMillis();
        if (m35549a != null) {
            try {
                if (m35549a.getSettings() != null && m35549a.getSettings().getPassiveMeasurement() != null) {
                    f41312g = m35549a.getSettings().getPassiveMeasurement().getMaxWorkerSessionTime(applicationContext).intValue();
                    f41313h = m35549a.getSettings().getPassiveMeasurement().getMaxWorkerSessionTimeInCharging(applicationContext);
                    f41314i = m35549a.getSettings().getPassiveMeasurement().maxSendLimitMB.intValue();
                }
            } catch (Exception unused) {
            }
        }
        long j2 = (f41312g * 1000) + currentTimeMillis2;
        this.f41318d = new ServiceConnectionC10994fm1(this, Dz2.m1692h(applicationContext).m1715y(), getInputData().m34215d("LOCATION_KEY"), Dz2.m1692h(applicationContext).m1710t(), Dz2.m1692h(applicationContext).m1713w());
        Intent intent = new Intent("com.speedchecker.android.sdk.passive.START_SERVICE");
        List<ResolveInfo> queryIntentServices = applicationContext.getPackageManager().queryIntentServices(intent, 128);
        if (queryIntentServices.isEmpty()) {
            j = 1000;
            resolveInfo = null;
        } else {
            resolveInfo = null;
            j = 1000;
            int i = 0;
            for (ResolveInfo resolveInfo2 : queryIntentServices) {
                Bundle bundle = resolveInfo2.serviceInfo.metaData;
                if (bundle != null && bundle.containsKey("version") && resolveInfo2.serviceInfo.metaData.getInt("version") > i) {
                    i = resolveInfo2.serviceInfo.metaData.getInt("version");
                    resolveInfo = resolveInfo2;
                }
            }
        }
        if (resolveInfo == null && !queryIntentServices.isEmpty()) {
            resolveInfo = queryIntentServices.get(0);
        }
        if (resolveInfo != null) {
            ServiceInfo serviceInfo = resolveInfo.serviceInfo;
            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            Bundle bundle2 = resolveInfo.serviceInfo.metaData;
            EDebug.m27038l("PassiveWorker::doWork(): Launch intent -> " + resolveInfo.serviceInfo.packageName + " | v." + ((bundle2 == null || !bundle2.containsKey("version")) ? 0 : resolveInfo.serviceInfo.metaData.getInt("version")));
            intent = intent2;
        }
        applicationContext.bindService(intent, this.f41318d, 1);
        Sw2.m6849n(getApplicationContext(), 300000L);
        this.f41319e = true;
        while (System.currentTimeMillis() <= j2 && this.f41319e) {
            Sw2.m6848m(10000L);
            Boolean m6832Q = Sw2.m6832Q(applicationContext);
            EDebug.m27038l("PassiveWorker::isCharging -> " + m6832Q);
            long j3 = (((m6832Q == null || !m6832Q.booleanValue()) ? f41312g : f41313h) * j) + currentTimeMillis2;
            if (this.f41316b) {
                try {
                    Message obtain = Message.obtain((Handler) null, 4);
                    obtain.replyTo = this.f41317c;
                    this.f41315a.send(obtain);
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                    this.f41319e = false;
                }
            } else {
                this.f41319e = false;
            }
            EDebug.m27038l("PassiveWorker::Timeout: " + System.currentTimeMillis() + " | " + j3);
            j2 = j3;
        }
        EDebug.m27038l("PassiveWorker::EXIT! Execution time: " + (((System.currentTimeMillis() - currentTimeMillis2) / 1000.0f) / 60.0f) + " min.");
        Bundle bundle3 = new Bundle();
        bundle3.putString("state", "PW_FINISHED");
        Sw2.m6850o(getApplicationContext(), bundle3);
        try {
            getApplicationContext().unbindService(this.f41318d);
        } catch (Exception unused2) {
        }
        try {
            if (this.f41320f != null) {
                getApplicationContext().unregisterReceiver(this.f41320f);
            }
        } catch (Exception unused3) {
        }
        Dz2 m1692h2 = Dz2.m1692h(getApplicationContext());
        long currentTimeMillis3 = System.currentTimeMillis();
        m1692h2.getClass();
        EDebug.m27039l("PREF:setLatestPassiveWorkerStartTimestamp: %d", Long.valueOf(currentTimeMillis3));
        m1692h2.m1706p("LATEST_START_PASSIVE_WORK_TIMESTAMP", currentTimeMillis3);
        return AP0.m171a();
    }

    @Override // androidx.work.Worker, p000.BP0
    public final ListenableFuture getForegroundInfoAsync() {
        return AbstractC14007yB2.m36045v(new WX0(this, 6));
    }

    @Override // p000.BP0
    public final void onStopped() {
        EDebug.m27038l("PassiveWorker::onStopped()");
        try {
            getApplicationContext().unregisterReceiver(this.f41320f);
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        Message obtain = Message.obtain(null, 2, 0, 0);
        obtain.replyTo = this.f41317c;
        try {
            this.f41315a.send(obtain);
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
        try {
            getApplicationContext().unbindService(this.f41318d);
        } catch (Exception e3) {
            EDebug.m27040l(e3);
        }
        this.f41316b = false;
        super.onStopped();
    }
}
