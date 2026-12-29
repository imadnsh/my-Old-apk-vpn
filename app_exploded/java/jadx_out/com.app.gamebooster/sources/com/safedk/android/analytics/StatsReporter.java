package com.safedk.android.analytics;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.AbstractC5572b;
import com.safedk.android.analytics.brandsafety.C5573c;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class StatsReporter implements AppLovinCommunicatorPublisher {

    /* renamed from: a */
    private static final String f38680a = "StatsReporter";

    /* renamed from: b */
    private static StatsReporter f38681b;

    /* renamed from: c */
    private static final ExecutorService f38682c = Executors.newSingleThreadExecutor();

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return AppLovinBridge.f38617a;
    }

    /* renamed from: a */
    public static synchronized void m25225a() {
        synchronized (StatsReporter.class) {
            f38681b = new StatsReporter();
        }
    }

    /* renamed from: b */
    public static synchronized StatsReporter m25226b() {
        StatsReporter statsReporter;
        synchronized (StatsReporter.class) {
            statsReporter = f38681b;
        }
        return statsReporter;
    }

    /* renamed from: a */
    public void m25228a(final ArrayList<Bundle> arrayList) {
        try {
            f38682c.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsReporter.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (arrayList.size() > 0) {
                            Logger.m26788d(StatsReporter.f38680a, "Starting report stats events!", ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                            AppLovinBridge.m25191a((ArrayList<Bundle>) arrayList, StatsReporter.this);
                            PersistentConcurrentHashMap.m26799a();
                        }
                    } catch (Throwable th) {
                        Logger.m26790e(StatsReporter.f38680a, "Caught exception while creating json data", th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m26790e(f38680a, "failed during report events: ", arrayList, th);
            new CrashReporter().caughtException(th);
        }
    }

    /* renamed from: a */
    public ArrayList<Bundle> m25227a(Set<StatsEvent> set) {
        Object[] objArr = new Object[4];
        objArr[0] = "filters reports and bundle started, events to send : ";
        objArr[1] = set == null ? "null" : Integer.valueOf(set.size());
        objArr[2] = ", isOnUiThread = ";
        objArr[3] = Boolean.valueOf(C5672n.m26997c());
        Logger.m26788d(f38680a, objArr);
        ArrayList<Bundle> arrayList = new ArrayList<>();
        try {
            for (StatsEvent statsEvent : set) {
                boolean z = SafeDK.m25080b() && (statsEvent.mo26601a().equals(StatsCollector.EventType.BrandSafety) || statsEvent.mo26601a().equals(StatsCollector.EventType.redirect));
                Logger.m26788d(f38680a, "filters reports and bundle Event type = ", statsEvent.mo26601a(), "; should report = " + z);
                Bundle mo26606d = statsEvent.mo26606d();
                Logger.printFullVerboseLog(f38680a, "filters reports and bundle ", statsEvent.mo26601a(), " event:", C5672n.m26966a(mo26606d));
                if (z) {
                    Set<String> mo26607e = statsEvent.mo26607e();
                    if (mo26607e != null) {
                        HashSet hashSet = new HashSet();
                        for (String str : mo26607e) {
                            if (!mo26606d.containsKey(str)) {
                                hashSet.add(str);
                            }
                        }
                        if (hashSet.size() > 0) {
                            Logger.m26788d(f38680a, "filters reports and bundle *** missing fields: ", hashSet);
                        }
                    }
                    arrayList.add(statsEvent.mo26600a(mo26606d));
                    Logger.printFullVerboseLog(f38680a, "filters reports and bundle event to be reported : ", mo26606d.toString());
                }
            }
        } catch (Exception e) {
            Logger.m26790e(f38680a, "Exception filtering events for report", e);
        }
        return arrayList;
    }

    /* renamed from: a */
    public synchronized boolean m25229a(CreativeInfo creativeInfo, C5573c c5573c) {
        Bundle bundle = c5573c.f39135A;
        Logger.m26788d(f38680a, "notify Max started , CI = ", creativeInfo, ", applovin data = ", bundle, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (creativeInfo != null && creativeInfo.mo26351af() != null && bundle != null) {
            String m25764z = AbstractC5572b.m25679a(c5573c, creativeInfo) ? c5573c.m25764z() : creativeInfo.mo26351af();
            Logger.m26788d(f38680a, "Will notify Max about match, creative id = ", m25764z);
            AppLovinBridge.reportMaxCreativeId(bundle, m25764z, m25226b());
            return true;
        }
        Logger.m26788d(f38680a, "Cannot notify Max about match");
        return false;
    }
}
