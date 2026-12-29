package com.speedchecker.android.sdk.Workers;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import androidx.media3.common.C1848C;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C4933c7;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.SimpleLocation;
import com.speedchecker.android.sdk.Public.EDebug;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.LinkedHashSet;
import p000.AP0;
import p000.AbstractC10684dr2;
import p000.AbstractC13802wx2;
import p000.AbstractC14007yB2;
import p000.C0941O5;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C11523iz2;
import p000.C13150sx2;
import p000.C13642vy2;
import p000.C13872xP0;
import p000.C7647m;
import p000.C8093sJ;
import p000.C9696Ti0;
import p000.Dz2;
import p000.Lz2;
import p000.Oz2;
import p000.RunnableC12605pf0;
import p000.Sw2;
import p000.V92;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ConfigWorker extends Worker {

    /* renamed from: d */
    public static int f41308d = 1;

    /* renamed from: a */
    public boolean f41309a;

    /* renamed from: b */
    public boolean f41310b;

    /* renamed from: c */
    public boolean f41311c;

    public ConfigWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f41309a = false;
        this.f41310b = false;
        this.f41311c = false;
        EDebug.initWritableLogs(context);
    }

    /* renamed from: a */
    public final void m27065a() {
        EDebug.m27038l("ConfigWorker::startPassiveWorker()");
        if (Sw2.m6819D(getApplicationContext(), "PASSIVE_WORKER") || Sw2.m6819D(getApplicationContext(), "PASSIVE_WORKER_ONE_TIME")) {
            return;
        }
        try {
            String m34215d = getInputData().m34215d("LOCATION_KEY");
            EDebug.m27038l("ConfigWorker::startPassiveWorker(): locationStr -> " + m34215d);
            HashMap hashMap = new HashMap();
            hashMap.put("IS_FORCE_KEY", Boolean.TRUE);
            hashMap.put("LOCATION_KEY", m34215d);
            C8093sJ c8093sJ = new C8093sJ(hashMap);
            C8093sJ.m34212e(c8093sJ);
            C10647df1 c10647df1 = new C10647df1(PassiveWorker.class);
            ((LinkedHashSet) c10647df1.f16772d).add("PASSIVE_WORKER_ONE_TIME");
            C10810ef1 c10810ef1 = (C10810ef1) ((C10647df1) c10647df1.m7867h(c8093sJ)).m7862b();
            Zu2.m9092e(getApplicationContext()).m9094c("PASSIVE_WORKER_ONE_TIME");
            Zu2.m9092e(getApplicationContext()).m10458b("PASSIVE_WORKER_ONE_TIME", 1, c10810ef1);
            this.f41311c = true;
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: b */
    public final void m27066b(long j) {
        EDebug.m27038l("ConfigWorker::sendMsgChangeServiceLivingTimeMs() -> " + j);
        Bundle bundle = new Bundle();
        bundle.putString("state", "PM_CLT");
        bundle.putLong(C4933c7.f34641N0, j);
        Sw2.m6850o(getApplicationContext(), bundle);
    }

    /* renamed from: c */
    public final void m27067c() {
        EDebug.m27038l("ConfigWorker::finishPassiveService()");
        try {
            if (this.f41311c) {
                if (C13642vy2.m35254b().m35255a(getApplicationContext()).f14997b) {
                    EDebug.m27038l("! ConfigWorker::finishPassiveService(): isAggressiveLocationRequest == true. PM collect not enough data. No need switch it off");
                    return;
                }
                if (Sw2.m6824I(getApplicationContext())) {
                    EDebug.m27038l("ConfigWorker::finishPassiveService(): Wifi active connection");
                    m27066b(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
                    return;
                }
                EDebug.m27038l("ConfigWorker::finishPassiveService(): Cellular active connection");
                Location location = null;
                try {
                    String m34215d = getInputData().m34215d("LOCATION_KEY");
                    if (m34215d != null && !m34215d.isEmpty()) {
                        location = ((SimpleLocation) new C9696Ti0().m7074d(m34215d, SimpleLocation.class)).generateLocation();
                    }
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
                Config m35549a = AbstractC13802wx2.m35549a(getApplicationContext(), location);
                Dz2 m1692h = Dz2.m1692h(getApplicationContext());
                float m1699e = m1692h.m1699e("SPROBE_USED_MB_MOBILE_CONNECTION_KEY");
                if (m1699e < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    m1692h.m1704n("SPROBE_USED_MB_MOBILE_CONNECTION_KEY", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    m1699e = 0.0f;
                }
                if (m1699e > m35549a.getMaxMobileMB()) {
                    m27066b(60000L);
                } else {
                    m27066b(UnityAdsConstants.Timeout.INIT_TIMEOUT_MS);
                }
            }
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
    }

    @Override // androidx.work.Worker
    public final AP0 doWork() {
        Integer num;
        try {
            EDebug.m27038l("ConfigWorker::Start()");
            getApplicationContext();
            Thread.setDefaultUncaughtExceptionHandler(new V92(1));
        } catch (Exception e) {
            this.f41309a = true;
            EDebug.m27038l("### ConfigWorker MAIN CRASH ### -> " + e.getMessage());
        }
        if (!AbstractC10684dr2.m28923a(getApplicationContext()).f60820a) {
            EDebug.m27038l("ConfigWorker::doWork():ProbeConfig - permission denied");
            Log.d(EDebug.VISIBLE_LOG_TAG, "03 - permission denied!");
            return AP0.m171a();
        }
        if (AbstractC10684dr2.m28923a(getApplicationContext()).f60828i && !Sw2.m6824I(getApplicationContext())) {
            EDebug.m27038l("ConfigWorker::doWork():ProbeConfig - TestsWithWifiConnectionOnly");
            return AP0.m171a();
        }
        if (!Dz2.m1692h(getApplicationContext()).m1716z()) {
            EDebug.m27038l("ConfigWorker::doWork():BackgroundNetworkTesting:DISABLED");
            return AP0.m171a();
        }
        Config m1696B = Dz2.m1692h(getApplicationContext()).m1696B();
        if ((m1696B == null || m1696B.getSettings() == null || m1696B.getSettings().getGeneral() == null) ? false : m1696B.getSettings().getGeneral().isConfigDisabled(getApplicationContext().getPackageName())) {
            EDebug.m27038l("@ ConfigWorker::doWork() isConfigDisabled == TRUE");
            return AP0.m171a();
        }
        if (m1696B != null && (num = m1696B.minBatteryPercent) != null && num.intValue() > Sw2.m6835T(getApplicationContext())) {
            EDebug.m27038l("ConfigWorker::doWork():ProbeConfig - Battery is below min level");
            return AP0.m171a();
        }
        boolean m34213b = getInputData().m34213b("IS_FORCE_KEY", false);
        long m1700f = Dz2.m1692h(getApplicationContext()).m1700f("LATEST_CONFIG_WORK_TIMESTAMP", 0L);
        if (!m34213b && System.currentTimeMillis() - m1700f < AbstractC5606d.f39666D) {
            EDebug.m27038l("! ConfigWorker::doWork: ConfigWorker finished a few minutes ago. -> " + (((System.currentTimeMillis() - m1700f) / 1000.0d) / 60.0d));
            return AP0.m171a();
        }
        Oz2.m5474b().m5478d(getApplicationContext(), Lz2.f9076h, null);
        Dz2 m1692h = Dz2.m1692h(getApplicationContext());
        long currentTimeMillis = System.currentTimeMillis();
        m1692h.getClass();
        EDebug.m27039l("PREF:setLatestConfigWorkerTimestamp: %d", Long.valueOf(currentTimeMillis));
        m1692h.m1706p("LATEST_CONFIG_WORK_TIMESTAMP", currentTimeMillis);
        EDebug.m27038l("***************************************");
        EDebug.m27038l("ConfigWorker::onStartJob");
        Dz2.m1692h(getApplicationContext()).m1705o("STAT_CONFIG_START_COUNT", PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(getApplicationContext()).f3088b).getInt("STAT_CONFIG_START_COUNT", 0) + 1);
        m27065a();
        m27068e();
        long currentTimeMillis2 = System.currentTimeMillis();
        while (System.currentTimeMillis() - currentTimeMillis2 < 300000 && !this.f41309a && !this.f41310b) {
            try {
                Thread.sleep(C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS);
                EDebug.m27038l("ConfigWorker: working... ");
            } catch (Exception e2) {
                EDebug.m27040l(e2);
            }
        }
        m27067c();
        StringBuilder sb = new StringBuilder("ConfigWorker: FINISHED! isSuccess: ");
        sb.append(this.f41310b);
        sb.append(" | isError: ");
        sb.append(this.f41309a);
        sb.append(" | timeout: ");
        sb.append(System.currentTimeMillis() - currentTimeMillis2 > 300000);
        EDebug.m27038l(sb.toString());
        return this.f41310b ? AP0.m171a() : new C13872xP0();
    }

    /* renamed from: e */
    public final void m27068e() {
        C13150sx2 c13150sx2 = new C13150sx2();
        c13150sx2.f57395e = new C0941O5(this, 10);
        Location location = null;
        try {
            String m34215d = getInputData().m34215d("LOCATION_KEY");
            if (m34215d != null && !m34215d.isEmpty()) {
                location = ((SimpleLocation) new C9696Ti0().m7074d(m34215d, SimpleLocation.class)).generateLocation();
            }
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
        new C11523iz2(getApplicationContext()).m31392c(location);
        new Thread(new RunnableC12605pf0(this, c13150sx2, location)).start();
    }

    @Override // androidx.work.Worker, p000.BP0
    public final ListenableFuture getForegroundInfoAsync() {
        return AbstractC14007yB2.m36045v(new C7647m(this, 9));
    }

    @Override // p000.BP0
    public final void onStopped() {
        super.onStopped();
        m27067c();
    }
}
