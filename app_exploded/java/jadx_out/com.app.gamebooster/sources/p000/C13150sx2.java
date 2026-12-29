package p000;

import android.content.Context;
import android.location.Location;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Models.Config.Command;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.Config.ExGeofence;
import com.speedchecker.android.sdk.Models.Config.GridExGeofence;
import com.speedchecker.android.sdk.Models.Config.IgnoreArea;
import com.speedchecker.android.sdk.Models.Config.Job;
import com.speedchecker.android.sdk.Models.Config.MaxMobileMBPerApp;
import com.speedchecker.android.sdk.Models.Config.TestArea;
import com.speedchecker.android.sdk.Models.GeofenceTestAction;
import com.speedchecker.android.sdk.Models.SimpleLocation;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Workers.ConfigWorker;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: sx2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13150sx2 {

    /* renamed from: g */
    public static Config f57388g = null;

    /* renamed from: h */
    public static Location f57389h = null;

    /* renamed from: i */
    public static boolean f57390i = true;

    /* renamed from: a */
    public long f57391a;

    /* renamed from: b */
    public int f57392b;

    /* renamed from: c */
    public int f57393c;

    /* renamed from: d */
    public Context f57394d;

    /* renamed from: e */
    public C0941O5 f57395e;

    /* renamed from: f */
    public String f57396f;

    /* renamed from: c */
    public static GridExGeofence m34495c(String str, double d, double d2, double d3, double d4, long j) {
        double d5 = (j / 1000.0d) / 111.32d;
        if (d5 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            EDebug.m27038l("ConfigJobHelper::calcGridGeofence::gridSizeInLatLon == 0");
            return null;
        }
        int i = (int) ((d3 - d) / d5);
        double d6 = (i * d5) + d;
        int i2 = (int) ((d4 - d2) / d5);
        return new GridExGeofence(str, d6, (i2 * d5) + d2, j, i + ":" + i2);
    }

    /* renamed from: d */
    public static HashMap m34496d(Config config) {
        HashMap hashMap = new HashMap();
        int i = 0;
        for (Job job : config.getJobs()) {
            ArrayList arrayList = new ArrayList();
            List<TestArea> testAreas = job.getTestAreas();
            if (testAreas == null) {
                testAreas = new ArrayList<>();
            }
            int i2 = 0;
            for (TestArea testArea : testAreas) {
                ExGeofence exGeofence = new ExGeofence(job.getId() + "#" + i2, testArea.getLatitude(), testArea.getLongitude(), testArea.getRadius());
                arrayList.add(exGeofence);
                StringBuilder sb = new StringBuilder("ConfigJobHelper::initMainJobWithTestAreas():: ");
                sb.append(exGeofence.toString());
                EDebug.m27038l(sb.toString());
                i2++;
            }
            hashMap.put(job.getId(), arrayList);
            i += testAreas.size();
        }
        EDebug.m27038l("ConfigJobHelper::Main Geofences count: " + i);
        return hashMap;
    }

    /* renamed from: j */
    public static boolean m34497j(ExGeofence exGeofence, Location location) {
        float[] fArr = new float[3];
        Location.distanceBetween(exGeofence.getLat(), exGeofence.getLon(), location.getLatitude(), location.getLongitude(), fArr);
        return Math.abs(fArr[0]) < ((float) exGeofence.getRadius());
    }

    /* renamed from: a */
    public final Context m34498a() {
        if (this.f57394d == null) {
            EDebug.m27038l("@@@@ ConfigJobHelper::mainContext == null");
        }
        return this.f57394d;
    }

    /* renamed from: b */
    public final Location m34499b(String str) {
        SimpleLocation simpleLocation;
        HashMap m1695A = Dz2.m1692h(m34498a()).m1695A();
        if (m1695A == null || !m1695A.containsKey(str) || (simpleLocation = (SimpleLocation) m1695A.get(str)) == null) {
            return null;
        }
        return simpleLocation.generateLocation();
    }

    /* renamed from: e */
    public final void m34500e(Job job, Command command, GridExGeofence gridExGeofence) {
        long j;
        Boolean bool;
        if (command.getConnectionType().equalsIgnoreCase("mobile") && Sw2.m6824I(m34498a())) {
            EDebug.m27038l("ConfigJobHelper::makeGridTest()::SKIP MOBILE test with WIFI connection");
            return;
        }
        if (!Sw2.m6824I(m34498a())) {
            Config config = f57388g;
            if (config.nonAppIspMb != null && config.smTrafficMb != null) {
                Context m34498a = m34498a();
                if (Sw2.m6824I(m34498a)) {
                    bool = Boolean.TRUE;
                } else {
                    Boolean bool2 = Boolean.FALSE;
                    Server m5069a = Nx2.m5069a(m34498a, bool2);
                    bool = (m5069a == null || m5069a.Domain != null) ? Boolean.TRUE : bool2;
                }
                f57390i = bool.booleanValue();
                Dz2 m1692h = Dz2.m1692h(m34498a());
                if (!(f57390i ? Boolean.valueOf(((float) f57388g.smTrafficMb.longValue()) < m1692h.m1699e("USED_MB_INTERNAL")) : Boolean.valueOf(((float) f57388g.nonAppIspMb.longValue()) < m1692h.m1699e("USED_MB_EXTERNAL"))).booleanValue()) {
                    EDebug.m27038l("ConfigJobHelper::makeGridTest()::SKIP ISP traffic limit");
                    return;
                }
            }
        }
        String command2 = command.getCommand();
        if (command2.charAt(command2.length() - 1) != '|') {
            command2 = command2.concat(C5626m.f40461ad);
        }
        C13639vx2 c13639vx2 = new C13639vx2();
        System.currentTimeMillis();
        c13639vx2.f59415a = "PROBE|id=" + command.getId() + "<CMD>" + command2;
        c13639vx2.f59416b = "logc";
        c13639vx2.f59417c = command.isRunInRoaming();
        c13639vx2.f59419e = command.excludedHourRangesHHmm;
        c13639vx2.f59418d = command.minTrafficMb;
        Job job2 = null;
        String m35953b = AbstractC13968xy2.m35953b(m34498a(), c13639vx2, null);
        if (!Sw2.m6824I(m34498a())) {
            Dz2 m1692h2 = Dz2.m1692h(this.f57394d);
            float f = AbstractC13968xy2.f60851a;
            if (f57390i) {
                m1692h2.m1704n("USED_MB_INTERNAL", m1692h2.m1699e("USED_MB_INTERNAL") + f);
            } else {
                m1692h2.m1704n("USED_MB_EXTERNAL", m1692h2.m1699e("USED_MB_EXTERNAL") + f);
            }
            float f2 = AbstractC13968xy2.f60851a;
            Dz2 m1692h3 = Dz2.m1692h(m34498a());
            float m1699e = m1692h3.m1699e("SPROBE_USED_MB_MOBILE_CONNECTION_KEY");
            if (m1699e < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                m1692h3.m1704n("SPROBE_USED_MB_MOBILE_CONNECTION_KEY", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                m1699e = 0.0f;
            }
            float f3 = m1699e + f2;
            EDebug.m27038l("ConfigJobHelper::makeGridTest(): usedMb -> " + f3);
            Dz2.m1692h(m34498a()).m1704n("SPROBE_USED_MB_MOBILE_CONNECTION_KEY", f3);
        }
        if (m35953b != null && m35953b.contains("|RETRY")) {
            EDebug.m27038l("ConfigJobHelper::makeGridTest():: RETRY this task -> " + command.getId() + "<CMD>" + command2);
            return;
        }
        GeofenceTestAction geofenceTestAction = new GeofenceTestAction(gridExGeofence.getId(), gridExGeofence.getGridIndex(), command.getId(), System.currentTimeMillis());
        try {
            Context m34498a2 = m34498a();
            if (m34498a2 == null) {
                EDebug.m27038l("ConfigJobHelper::checkActionList():context != null");
            } else {
                Config m35549a = AbstractC13802wx2.m35549a(m34498a2, f57389h);
                if (m35549a != null && m35549a.getJobs() != null && !m35549a.getJobs().isEmpty()) {
                    HashMap hashMap = new HashMap();
                    Map m1697C = Dz2.m1692h(m34498a()).m1697C();
                    String idJob = geofenceTestAction.getIdJob();
                    for (Job job3 : m35549a.getJobs()) {
                        String id = job3.getId();
                        if (id.contentEquals(idJob)) {
                            job2 = job3;
                        }
                        if (m1697C != null && !id.isEmpty() && m1697C.containsKey(id) && m1697C.get(id) != null) {
                            hashMap.put(job3.getId(), (List) m1697C.get(id));
                        }
                    }
                    if (!hashMap.containsKey(idJob) || hashMap.get(idJob) == null) {
                        hashMap.put(idJob, new ArrayList());
                    }
                    if (job2 != null) {
                        j = 0;
                        for (Command command3 : job2.getCommands()) {
                            if (j < command3.getAreaInterval() * 1000) {
                                j = command3.getAreaInterval() * 1000;
                            }
                        }
                    } else {
                        j = 0;
                    }
                    if (j == 0) {
                        j = 432000000;
                    }
                    ArrayList arrayList = (ArrayList) hashMap.get(idJob);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        GeofenceTestAction geofenceTestAction2 = (GeofenceTestAction) it.next();
                        if (geofenceTestAction2.getTimestamp() > System.currentTimeMillis() - j) {
                            arrayList2.add(geofenceTestAction2);
                        }
                    }
                    arrayList2.add(geofenceTestAction);
                    hashMap.put(idJob, arrayList2);
                    m34504i(hashMap);
                }
                EDebug.m27038l("ConfigJobHelper::checkActionList():problem with config");
            }
        } catch (Throwable th) {
            EDebug.m27040l(th);
        }
        if (f57388g == null || f57389h == null) {
            return;
        }
        String id2 = job.getId();
        Dz2 m1692h4 = Dz2.m1692h(m34498a());
        m1692h4.getClass();
        m1692h4.m1706p(AbstractC8323vk.m35202m("SPROBE_JOB_SUCCESS_LAST_TIME", id2), System.currentTimeMillis());
        Dz2 m1692h5 = Dz2.m1692h(m34498a());
        m1692h5.getClass();
        HashMap hashMap2 = null;
        try {
            String m1701i = m1692h5.m1701i("SPROBE_LAST_TEST_LOCATIONS_KEY", "");
            if (m1701i.isEmpty()) {
                EDebug.m27038l("PREF:getLastSuccessfulTestJobsLocations:jsonStr.isEmpty()");
            } else {
                EDebug.m27039l("PREF:getLastSuccessfulTestJobsLocations: %s", m1701i);
                hashMap2 = (HashMap) new C9696Ti0().m7075e(m1701i, new C13645vz2().getType());
            }
        } catch (Throwable th2) {
            Dz2.m1694l(th2);
        }
        if (hashMap2 == null || hashMap2.isEmpty()) {
            HashMap hashMap3 = new HashMap();
            hashMap3.put(job.getId(), f57389h.getLatitude() + C5626m.f40461ad + f57389h.getLongitude());
            m34505k(hashMap3);
            return;
        }
        HashMap hashMap4 = new HashMap();
        for (Job job4 : f57388g.getJobs()) {
            if (hashMap2.containsKey(job4.getId())) {
                hashMap4.put(job4.getId(), (String) hashMap2.get(job4.getId()));
            }
        }
        hashMap4.put(job.getId(), f57389h.getLatitude() + C5626m.f40461ad + f57389h.getLongitude());
        m34505k(hashMap4);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m34501f(com.speedchecker.android.sdk.Models.Config.Job r24, com.speedchecker.android.sdk.Models.Config.GridExGeofence r25, long r26) {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13150sx2.m34501f(com.speedchecker.android.sdk.Models.Config.Job, com.speedchecker.android.sdk.Models.Config.GridExGeofence, long):void");
    }

    /* renamed from: g */
    public final void m34502g(String str, Location location) {
        Dz2 m1692h = Dz2.m1692h(m34498a());
        m1692h.getClass();
        try {
            if (location == null) {
                EDebug.m27038l("PREF:setGridStartLocationPoint:config == null");
                return;
            }
            SimpleLocation create = SimpleLocation.create(location);
            if (create == null) {
                return;
            }
            HashMap m1695A = m1692h.m1695A();
            if (m1695A == null) {
                m1695A = new HashMap();
            }
            m1695A.put(str, create);
            String m7080j = new C9696Ti0().m7080j(m1695A);
            EDebug.m27039l("PREF:setGridStartLocationPoint: %s", m7080j);
            m1692h.m1707q("SPROBE_GRID_START_LOCATION_POINT_KEY", m7080j);
        } catch (Throwable th) {
            Dz2.m1694l(th);
        }
    }

    /* renamed from: h */
    public final void m34503h(String str, Config config) {
        Job job;
        EDebug.m27038l("ConfigJobHelper::prepareTestForWholeCountry()");
        Iterator<Job> it = config.getJobs().iterator();
        while (true) {
            if (it.hasNext()) {
                job = it.next();
                if (job.getId().contentEquals(str)) {
                    break;
                }
            } else {
                job = null;
                break;
            }
        }
        if (job == null) {
            EDebug.m27038l("ConfigJobHelper::prepareTestForWholeCountry(): currentJob == null");
            return;
        }
        if (job.getIgnoreAreas() != null && !job.getIgnoreAreas().isEmpty()) {
            for (IgnoreArea ignoreArea : job.getIgnoreAreas()) {
                if (m34497j(new ExGeofence("", ignoreArea.getLatitude(), ignoreArea.getLongitude(), ignoreArea.getRadius()), f57389h)) {
                    EDebug.m27038l("ConfigJobHelper::prepareTestForWholeCountry(): Our location inside ignore area");
                    return;
                }
            }
        }
        Location m34499b = m34499b(str);
        if (m34499b == null) {
            m34502g(str, f57389h);
            m34499b = f57389h;
        }
        GridExGeofence m34495c = m34495c(job.getId(), m34499b.getLatitude(), m34499b.getLongitude(), f57389h.getLatitude(), f57389h.getLongitude(), job.getGridSize());
        if (m34495c == null) {
            EDebug.m27038l("ConfigJobHelper::prepareTestForWholeCountry::newGridGeofence == null");
            return;
        }
        Long valueOf = Long.valueOf(config.getMaxMobileMB());
        if (config.getMaxMobileMBPerApp() != null && !config.getMaxMobileMBPerApp().isEmpty()) {
            String packageName = m34498a().getPackageName();
            Iterator<MaxMobileMBPerApp> it2 = config.getMaxMobileMBPerApp().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                MaxMobileMBPerApp next = it2.next();
                if (packageName.contentEquals(next.getAppId()) && next.getLimit() != null) {
                    valueOf = next.getLimit();
                    break;
                }
            }
        }
        m34501f(job, m34495c, valueOf.longValue());
    }

    /* renamed from: i */
    public final void m34504i(HashMap hashMap) {
        Dz2 m1692h = Dz2.m1692h(m34498a());
        m1692h.getClass();
        try {
            if (hashMap.isEmpty()) {
                EDebug.m27038l("PREF:setMapGeofenceActions:emptyList");
                return;
            }
            String m7080j = new C9696Ti0().m7080j(hashMap);
            EDebug.m27039l("PREF:setMapGeofenceActions: %s", m7080j);
            m1692h.m1707q("SPROBE_GEOFENCE_ACTION_LIST_KEY", m7080j);
        } catch (Throwable th) {
            Dz2.m1694l(th);
        }
    }

    /* renamed from: k */
    public final void m34505k(HashMap hashMap) {
        Dz2 m1692h = Dz2.m1692h(m34498a());
        m1692h.getClass();
        try {
            String m7080j = new C9696Ti0().m7080j(hashMap);
            EDebug.m27039l("PREF:setLastSuccessfulTestJobsLocations: %s", m7080j);
            m1692h.m1707q("SPROBE_LAST_TEST_LOCATIONS_KEY", m7080j);
        } catch (Throwable th) {
            Dz2.m1694l(th);
        }
    }

    /* renamed from: l */
    public final void m34506l(Job job, GridExGeofence gridExGeofence, long j) {
        List<Command> commands = job.getCommands();
        if (commands == null || commands.isEmpty()) {
            EDebug.m27038l("ConfigJobHelper::makeGridTest( LIST )::commandList == null || commandList.isEmpty()");
            return;
        }
        boolean m6824I = Sw2.m6824I(m34498a());
        for (Command command : commands) {
            if (command.isAllowedByDateRange().booleanValue()) {
                if (command.getConnectionType().equalsIgnoreCase("mobile")) {
                    long currentTimeMillis = System.currentTimeMillis() - 2592000000L;
                    long m1700f = Dz2.m1692h(m34498a()).m1700f("SPROBE_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY", 0L);
                    float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    if (currentTimeMillis > m1700f) {
                        Dz2 m1692h = Dz2.m1692h(m34498a());
                        m1692h.getClass();
                        m1692h.m1706p("SPROBE_LAST_MONTHLY_UPDATE_TIME_USED_MB_MOBILE_CONNECTION_KEY", System.currentTimeMillis());
                        m1692h.m1704n("SPROBE_USED_MB_MOBILE_CONNECTION_KEY", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        m1692h.m1704n("USED_MB_INTERNAL", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        m1692h.m1704n("USED_MB_EXTERNAL", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    }
                    Dz2 m1692h2 = Dz2.m1692h(m34498a());
                    float m1699e = m1692h2.m1699e("SPROBE_USED_MB_MOBILE_CONNECTION_KEY");
                    if (m1699e < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        m1692h2.m1704n("SPROBE_USED_MB_MOBILE_CONNECTION_KEY", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    } else {
                        f = m1699e;
                    }
                    EDebug.m27038l("ConfigJobHelper::makeGridTest()::usedMb = " + f);
                    if (f >= j || m6824I) {
                        EDebug.m27038l("ConfigJobHelper::makeGridTest()::SKIP MOBILE test with WIFI connection or based on usedMB limit");
                    } else {
                        EDebug.m27038l("ConfigJobHelper::makeGridTest()::START COMMAND -> MOBILE");
                        m34500e(job, command, gridExGeofence);
                    }
                } else if (m6824I) {
                    EDebug.m27038l("ConfigJobHelper::makeGridTest()::START COMMAND -> WIFI");
                    m34500e(job, command, gridExGeofence);
                } else {
                    EDebug.m27038l("ConfigJobHelper::makeGridTest()::SKIP WIFI test with MOBILE connection");
                }
            }
        }
    }

    /* renamed from: m */
    public final void m34507m() {
        EDebug.m27038l("!!! -> ConfigJobHelper::exit()");
        if (AbstractC10684dr2.m28923a(m34498a()).m35943g()) {
            EDebug.m27038l("Outdoor detection: stop");
            Bz2.m946a(m34498a()).m951f();
        }
        C0941O5 c0941o5 = this.f57395e;
        if (c0941o5 != null) {
            c0941o5.getClass();
            EDebug.m27038l("ConfigWorker::Job finished");
            EDebug.m27038l("***************************************");
            ((ConfigWorker) c0941o5.f10640b).f41310b = true;
        }
    }
}
