package com.speedchecker.android.sdk;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.util.Log;
import com.ironsource.C5047i4;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Models.Config.Command;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.Config.LaunchJob;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.INetworkTypeCallback;
import com.speedchecker.android.sdk.Public.IReportConnectionIssue;
import com.speedchecker.android.sdk.Public.IVoIPTestListener;
import com.speedchecker.android.sdk.Public.PayloadType;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Public.SpeedTestListener;
import com.speedchecker.android.sdk.Public.SpeedTestOptions;
import com.speedchecker.android.sdk.Public.SpeedTestResult;
import com.speedchecker.android.sdk.Public.WifiSpeedTestListener;
import com.speedchecker.android.sdk.Public.YouTubeTestListener;
import com.speedchecker.android.sdk.Workers.BackupWorker;
import com.speedchecker.android.sdk.Workers.ConfigWorker;
import com.speedchecker.android.sdk.Workers.PassiveWorker;
import io.sentry.android.core.AbstractC6925S;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import p000.AbstractC10684dr2;
import p000.AbstractC12661px2;
import p000.AbstractC13802wx2;
import p000.AbstractC13968xy2;
import p000.AbstractC6490eM;
import p000.C10647df1;
import p000.C10810ef1;
import p000.C11707k62;
import p000.C13316ty2;
import p000.C13639vx2;
import p000.C8093sJ;
import p000.Dz2;
import p000.Fw2;
import p000.HandlerC11520iy2;
import p000.Iz2;
import p000.K82;
import p000.Lz2;
import p000.Nr2;
import p000.Oz2;
import p000.QI1;
import p000.RunnableC11031fy2;
import p000.RunnableC11336hr2;
import p000.RunnableC12529p80;
import p000.RunnableC12987rx2;
import p000.RunnableC13153sy2;
import p000.Sw2;
import p000.Sx2;
import p000.Sy2;
import p000.Ur2;
import p000.Zu2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class SpeedcheckerSDK {
    private static final String notSupportedInFreeVersionMessage = "Not supported in free version. Use startTest(context) method or purchase license key";

    public static final class Probe {
        public static void startBackupWorkerOnce(Context context) {
            if (context == null) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            C11707k62 c11707k62 = Fw2.f4649a;
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("IS_FORCE_KEY", Boolean.TRUE);
                C8093sJ c8093sJ = new C8093sJ(hashMap);
                C8093sJ.m34212e(c8093sJ);
                C10647df1 c10647df1 = new C10647df1(BackupWorker.class);
                ((LinkedHashSet) c10647df1.f16772d).add("BackupWorker_ONE_TIME");
                C10810ef1 c10810ef1 = (C10810ef1) ((C10647df1) c10647df1.m7867h(c8093sJ)).m7862b();
                Zu2.m9092e(applicationContext).m9094c("BackupWorker_ONE_TIME");
                Zu2.m9092e(applicationContext).m10458b("BackupWorker_ONE_TIME", 1, c10810ef1);
                Log.d(EDebug.VISIBLE_LOG_TAG, "SpeedcheckerSDK - 07 successfully initialized");
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }

        public static void startConfigWorkerOnce(Context context) {
            if (context == null) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            C11707k62 c11707k62 = Fw2.f4649a;
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("IS_FORCE_KEY", Boolean.TRUE);
                C8093sJ c8093sJ = new C8093sJ(hashMap);
                C8093sJ.m34212e(c8093sJ);
                C10647df1 c10647df1 = (C10647df1) new C10647df1(ConfigWorker.class).m7867h(c8093sJ);
                ((LinkedHashSet) c10647df1.f16772d).add("CONFIG_COMMAND_WORKER_ONE_TIME");
                C10810ef1 c10810ef1 = (C10810ef1) c10647df1.m7862b();
                Zu2.m9092e(applicationContext).m9094c("CONFIG_COMMAND_WORKER_ONE_TIME");
                Zu2.m9092e(applicationContext).m10458b("CONFIG_COMMAND_WORKER_ONE_TIME", 1, c10810ef1);
            } catch (Exception e) {
                EDebug.m27038l("### BASE:startJobManually() MAIN CRASH ### -> " + e.getMessage());
            }
        }

        public static void startForegroundMode(Context context) {
            if (context == null) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            C11707k62 c11707k62 = Fw2.f4649a;
            C13316ty2 m34775a = C13316ty2.m34775a();
            m34775a.getClass();
            EDebug.m27038l("ForegroundModeHelper::start()");
            EDebug.m27038l("ForegroundModeHelper::stop()");
            Thread thread = (Thread) m34775a.f58126a;
            if (thread != null) {
                thread.interrupt();
            }
            Thread thread2 = new Thread(new RunnableC11031fy2(applicationContext));
            m34775a.f58126a = thread2;
            thread2.start();
        }

        public static void startPassiveWorkerOnce(Context context) {
            if (context == null) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            C11707k62 c11707k62 = Fw2.f4649a;
            try {
                if (!AbstractC10684dr2.m28923a(applicationContext).f60823d) {
                    EDebug.m27038l("BaseProbe::initPassiveWorker: PassiveWorker - permission denied");
                    Log.d(EDebug.VISIBLE_LOG_TAG, "06 - permission denied!");
                    return;
                }
                HashMap hashMap = new HashMap();
                hashMap.put("IS_FORCE_KEY", Boolean.TRUE);
                C8093sJ c8093sJ = new C8093sJ(hashMap);
                C8093sJ.m34212e(c8093sJ);
                C10647df1 c10647df1 = new C10647df1(PassiveWorker.class);
                ((LinkedHashSet) c10647df1.f16772d).add("PASSIVE_WORKER_ONE_TIME");
                C10810ef1 c10810ef1 = (C10810ef1) ((C10647df1) c10647df1.m7867h(c8093sJ)).m7862b();
                Zu2.m9092e(applicationContext).m9094c("PASSIVE_WORKER_ONE_TIME");
                Zu2.m9092e(applicationContext).m10458b("PASSIVE_WORKER_ONE_TIME", 1, c10810ef1);
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }

        public static void stopForegroundMode() {
            C11707k62 c11707k62 = Fw2.f4649a;
            C13316ty2 m34775a = C13316ty2.m34775a();
            m34775a.getClass();
            EDebug.m27038l("ForegroundModeHelper::stop()");
            Thread thread = (Thread) m34775a.f58126a;
            if (thread != null) {
                thread.interrupt();
            }
        }
    }

    public static final class VoIPTest {
        public static void startTest(Context context, String str, long j, int i, long j2, PayloadType payloadType, IVoIPTestListener iVoIPTestListener) {
            Fw2.m2466a(context, str, j, i, j2, payloadType, iVoIPTestListener);
        }

        public static void startTest(Context context, long j, int i, long j2, IVoIPTestListener iVoIPTestListener) {
            Fw2.m2466a(context, "159.223.21.76", j, i, j2, PayloadType.G723_2, iVoIPTestListener);
        }

        public static void startTest(Context context, IVoIPTestListener iVoIPTestListener) {
            Fw2.m2466a(context, "159.223.21.76", 2000L, 3, 10000L, PayloadType.G723_2, iVoIPTestListener);
        }
    }

    public static final class WifiSpeedTest {
        public static void interruptTest() {
            RunnableC12987rx2 runnableC12987rx2 = Nr2.f10495c;
            if (runnableC12987rx2 != null) {
                EDebug.m27038l("!!! WifiSpeedTest::stopTest()");
                runnableC12987rx2.f56575d = true;
            }
        }

        public static void setOnWifiSpeedTestListener(WifiSpeedTestListener wifiSpeedTestListener) {
            Nr2.f10494b = wifiSpeedTestListener;
            RunnableC12987rx2 runnableC12987rx2 = Nr2.f10495c;
            if (runnableC12987rx2 != null) {
                runnableC12987rx2.f56592u = wifiSpeedTestListener;
            }
        }

        public static void startTest(Context context) {
            if (context != null) {
                Nr2.m5050a(context.getApplicationContext(), null, null);
            }
        }

        public static void startTest(Context context, int i) {
            if (context != null) {
                Nr2.m5050a(context.getApplicationContext(), Integer.valueOf(i), null);
            }
        }

        public static void startTest(Context context, double d) {
            if (context != null) {
                Nr2.m5050a(context.getApplicationContext(), 60, Double.valueOf(d));
            }
        }

        public static void startTest(Context context, int i, double d) {
            if (context != null) {
                Nr2.m5050a(context.getApplicationContext(), Integer.valueOf(i), Double.valueOf(d));
            }
        }
    }

    public static void askPermissions(Activity activity) {
        if (activity == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 29) {
            if (AbstractC6490eM.m29076n(activity, "android.permission.ACCESS_COARSE_LOCATION") == 0 && AbstractC6490eM.m29076n(activity, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                return;
            }
            AbstractC6490eM.m29073l0(activity, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 9876);
            return;
        }
        if (AbstractC6490eM.m29076n(activity, "android.permission.ACCESS_COARSE_LOCATION") != 0 || AbstractC6490eM.m29076n(activity, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            AbstractC6490eM.m29073l0(activity, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 9876);
        } else if (AbstractC6490eM.m29076n(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") != 0) {
            AbstractC6490eM.m29073l0(activity, new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 9876);
        }
    }

    private static void executeCommand(Context context, Command command) {
        if (command.getConnectionType() != null) {
            if (Sw2.m6824I(context)) {
                if (command.getConnectionType().equalsIgnoreCase("mobile")) {
                    return;
                }
            } else if (command.getConnectionType().equalsIgnoreCase(C5047i4.f35225b)) {
                return;
            }
        }
        String command2 = command.getCommand();
        if (command2.charAt(command2.length() - 1) != '|') {
            command2 = command2.concat(C5626m.f40461ad);
        }
        C13639vx2 c13639vx2 = new C13639vx2();
        System.currentTimeMillis();
        c13639vx2.f59415a = "PROBE|id=" + command.getId() + "|type=LaunchTest<CMD>" + command2;
        c13639vx2.f59416b = "logc";
        c13639vx2.f59417c = false;
        AbstractC13968xy2.m35953b(context, c13639vx2, null);
    }

    public static final void getCurrentNetwork(Context context, INetworkTypeCallback iNetworkTypeCallback) {
        if (context == null || iNetworkTypeCallback == null) {
            return;
        }
        C11707k62 c11707k62 = Fw2.f4649a;
        new Thread(new RunnableC12529p80(context, false, iNetworkTypeCallback, 26)).start();
    }

    public static String getCustomerID(Context context) {
        if (context == null) {
            return null;
        }
        return Dz2.m1692h(context.getApplicationContext()).m1713w();
    }

    public static String getCustomerTag(Context context) {
        if (context == null) {
            return null;
        }
        return Dz2.m1692h(context.getApplicationContext()).m1710t();
    }

    public static final String getMSISDN(Context context) {
        return Dz2.m1692h(context.getApplicationContext()).m1711u();
    }

    public static String getUniqueId(Context context) {
        return Dz2.m1692h(context.getApplicationContext()).m1715y();
    }

    public static final void getUserId(Context context) {
        Dz2.m1692h(context.getApplicationContext()).m1712v();
    }

    public static Boolean hasRequiredPermissions(Context context) {
        return Boolean.valueOf(AbstractC6490eM.m29076n(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") == 0);
    }

    public static final void init(Context context, String str) {
        PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context).f3088b).edit().putString("key_license_key", str).commit();
        init(context);
    }

    public static boolean isBackgroundNetworkTesting(Context context) {
        return Dz2.m1692h(context.getApplicationContext()).m1716z();
    }

    public static final void isGDPR(Context context, boolean z) {
        Boolean bool = Sy2.f14279a;
        if (context == null) {
            return;
        }
        Dz2 m1692h = Dz2.m1692h(context.getApplicationContext());
        m1692h.getClass();
        EDebug.m27039l("PREF:setGDPR: %b", Boolean.valueOf(z));
        m1692h.m1708r("SPROBE_IS_GDPR", z);
    }

    public static boolean isShareLocation(Context context) {
        boolean z = PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context.getApplicationContext()).f3088b).getBoolean("SPROBE_SETTINGS_SHARE_LOCATION_KEY", true);
        EDebug.m27039l("PREF:getSettingsUseLocation: %b", Boolean.valueOf(z));
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$init$0(Context context, Location location) {
        LaunchJob launchJob;
        Config m35549a = AbstractC13802wx2.m35549a(context, location);
        if (m35549a == null || (launchJob = m35549a.getLaunchJob(context)) == null || launchJob.commands.isEmpty()) {
            return;
        }
        String str = launchJob.launchMode;
        Double d = launchJob.launchFrequency;
        if (d != null && d.doubleValue() < 1.0d) {
            if (PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context).f3088b).getInt("key_launch_count", 0) % ((int) (1.0d / d.doubleValue())) > 0) {
                return;
            }
        }
        List<String> list = launchJob.countries;
        if (list != null && !list.isEmpty()) {
            String m7437f = Ur2.m7437f(context, location);
            if (m7437f != null) {
                Iterator<String> it = launchJob.countries.iterator();
                while (it.hasNext()) {
                    if (it.next().equalsIgnoreCase(m7437f)) {
                    }
                }
                return;
            }
            return;
        }
        if (str == null || !str.equalsIgnoreCase("all")) {
            executeCommand(context, launchJob.commands.get(new Random().nextInt(launchJob.commands.size())));
            return;
        }
        Iterator<Command> it2 = launchJob.commands.iterator();
        while (it2.hasNext()) {
            executeCommand(context, it2.next());
        }
    }

    public static void reportConnectionIssue(Context context, int i, String str, String str2, IReportConnectionIssue iReportConnectionIssue) {
        C11707k62 c11707k62 = Fw2.f4649a;
        Oz2.m5474b().m5478d(context, Lz2.f9071c, null);
        new Thread(new Iz2(new Dz2(context, 4), iReportConnectionIssue, i, null, str, str2)).start();
    }

    public static void setAuthToken(Context context, String str) {
        if (AbstractC10684dr2.m28924b()) {
            return;
        }
        Context context2 = Dz2.m1692h(context).f3088b;
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (!Character.isWhitespace(codePointAt)) {
                PreferenceManager.getDefaultSharedPreferences(context2).edit().putString("key_auth_token", "Bearer ".concat(str)).commit();
                return;
            }
            i += Character.charCount(codePointAt);
        }
        PreferenceManager.getDefaultSharedPreferences(context2).edit().putString("key_auth_token", str).commit();
    }

    public static void setBackgroundNetworkTesting(Context context, boolean z) {
        if (context == null) {
            return;
        }
        AbstractC10684dr2.m28923a(context);
        Dz2 m1692h = Dz2.m1692h(context.getApplicationContext());
        m1692h.getClass();
        EDebug.m27039l("PREF:setSettingsBackgroundNetworkTesting: %b", Boolean.valueOf(z));
        if (!AbstractC10684dr2.m28924b() || z) {
            m1692h.m1708r("SPROBE_BACKGROUND_NETWORK_TESTS_KEY", z);
        } else {
            Log.e(EDebug.VISIBLE_LOG_TAG, "Unavailable for free user");
        }
    }

    public static void setClientName(Context context, String str) {
        Dz2.m1692h(context.getApplicationContext()).m1707q("key_client_name", str);
    }

    public static void setCustomerID(Context context, String str) {
        if (context == null) {
            return;
        }
        Dz2 m1692h = Dz2.m1692h(context.getApplicationContext());
        m1692h.getClass();
        EDebug.m27039l("PREF:setCustomerID: %s", str);
        m1692h.m1707q("SPROBE_CUSTOMER_ID_KEY", str);
    }

    public static void setCustomerTag(Context context, String str) {
        if (context == null) {
            return;
        }
        Dz2 m1692h = Dz2.m1692h(context.getApplicationContext());
        m1692h.getClass();
        EDebug.m27039l("PREF:setCustomerTag: %s", str);
        m1692h.m1707q("SPROBE_CUSTOMER_TAG_KEY", str);
    }

    public static void setLicenseKey(Context context, String str) {
        PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context).f3088b).edit().putString("key_license_key", str).commit();
        if (Sw2.m6821F("android.speedchecker." + context.getApplicationContext().getPackageName()).equalsIgnoreCase(str)) {
            return;
        }
        AbstractC6925S.m30751h("Speedchecker", "Invalid license key");
    }

    public static final void setMSISDN(Context context, String str) {
        Dz2 m1692h = Dz2.m1692h(context.getApplicationContext());
        m1692h.getClass();
        EDebug.m27039l("PREF:setMSISDN: %s", str);
        m1692h.m1707q("SPROBE_MSISDN_KEY", str);
    }

    public static void setPassiveMeasurementsEnabled(Context context, boolean z) {
        if (AbstractC10684dr2.m28924b()) {
            return;
        }
        Dz2.m1692h(context.getApplicationContext()).m1708r("key_disable_passive_measurements", z);
    }

    public static void setSendResultsToServerEnabled(Context context, boolean z) {
        if (AbstractC10684dr2.m28924b()) {
            return;
        }
        Dz2.m1692h(context.getApplicationContext()).m1708r("key_disable_send_results", z);
    }

    public static void setSendResultsURL(Context context, String str) {
        if (AbstractC10684dr2.m28924b()) {
            return;
        }
        PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context).f3088b).edit().putString("key_send_results_url", str).commit();
    }

    public static void setShareLocation(Context context, boolean z) {
        if (context == null) {
            return;
        }
        Dz2 m1692h = Dz2.m1692h(context.getApplicationContext());
        m1692h.getClass();
        EDebug.m27039l("PREF:setSettingsShareLocation: %b", Boolean.valueOf(z));
        m1692h.m1708r("SPROBE_SETTINGS_SHARE_LOCATION_KEY", z);
    }

    public static final void setUserId(Context context, String str) {
        Dz2 m1692h = Dz2.m1692h(context.getApplicationContext());
        m1692h.getClass();
        EDebug.m27039l("PREF:setUserId: %s", str);
        m1692h.m1707q("SPROBE_USERID_STRING_KEY", str);
    }

    public static void startYoutubeTest(Context context, YouTubeTestListener youTubeTestListener) {
        C11707k62 c11707k62 = Fw2.f4649a;
        EDebug.m27038l("BaseProbe:startYoutubeTest()");
        if (context == null) {
            youTubeTestListener.onError("Context is null.");
            return;
        }
        if (!AbstractC10684dr2.m28923a(context).f60824e) {
            EDebug.m27038l("StartYoutubeTest - permission denied");
            Log.d(EDebug.VISIBLE_LOG_TAG, "08 - permission denied!");
            return;
        }
        if (youTubeTestListener == null) {
            return;
        }
        Thread thread = Fw2.f4651c;
        if (thread != null && thread.getState() != Thread.State.TERMINATED) {
            youTubeTestListener.onError("The previous task is not completed. Closing... Please, wait and start the new test later.");
            return;
        }
        Thread thread2 = new Thread(new RunnableC12529p80(context, false, youTubeTestListener, 25));
        Fw2.f4651c = thread2;
        thread2.start();
    }

    public static final class SpeedTest {
        public static void getBestServer(Context context, SpeedTestListener.GetBestServer getBestServer) {
            if (getBestServer != null) {
                if (!AbstractC10684dr2.m28923a(context).f60821b) {
                    EDebug.m27038l("SpeedTest - permission denied");
                    Log.d(EDebug.VISIBLE_LOG_TAG, "04 - permission denied!");
                } else {
                    SpeedTestResult speedTestResult = RunnableC13153sy2.f57400Y;
                    new Thread(new RunnableC11336hr2(19, context, new HandlerC11520iy2(Looper.getMainLooper(), getBestServer))).start();
                }
            }
        }

        public static void interruptTest() {
            RunnableC13153sy2 runnableC13153sy2 = AbstractC12661px2.f55232b;
            if (runnableC13153sy2 != null) {
                EDebug.m27038l("!!! SpeedTest::stopTest()");
                runnableC13153sy2.f57430d = true;
            }
        }

        public static void setOnSpeedTestListener(SpeedTestListener speedTestListener) {
            AbstractC12661px2.f55231a = speedTestListener;
            RunnableC13153sy2 runnableC13153sy2 = AbstractC12661px2.f55232b;
            if (runnableC13153sy2 != null) {
                runnableC13153sy2.f57436j = speedTestListener;
            }
        }

        public static void startTest(Context context, SpeedTestOptions speedTestOptions) {
            if (AbstractC10684dr2.m28924b()) {
                throw new RuntimeException(SpeedcheckerSDK.notSupportedInFreeVersionMessage);
            }
            startTest(context, (Server) null, speedTestOptions);
        }

        public static void startTest(Context context) {
            AbstractC12661px2.m33455a(context.getApplicationContext(), null, new SpeedTestOptions());
        }

        public static void startTest(Context context, Server server) {
            if (!AbstractC10684dr2.m28924b()) {
                AbstractC12661px2.m33455a(context.getApplicationContext(), server, null);
                return;
            }
            throw new RuntimeException(SpeedcheckerSDK.notSupportedInFreeVersionMessage);
        }

        public static void startTest(Context context, Server server, SpeedTestOptions speedTestOptions) {
            if (!AbstractC10684dr2.m28924b()) {
                AbstractC12661px2.m33455a(context.getApplicationContext(), server, speedTestOptions);
                return;
            }
            throw new RuntimeException(SpeedcheckerSDK.notSupportedInFreeVersionMessage);
        }

        public static void startTest(Context context, String str, String str2) {
            if (!AbstractC10684dr2.m28924b()) {
                AbstractC12661px2.m33456b(context.getApplicationContext(), str, str2, null);
                return;
            }
            throw new RuntimeException(SpeedcheckerSDK.notSupportedInFreeVersionMessage);
        }

        public static void startTest(Context context, String str, String str2, SpeedTestOptions speedTestOptions) {
            if (!AbstractC10684dr2.m28924b()) {
                AbstractC12661px2.m33456b(context.getApplicationContext(), str, str2, speedTestOptions);
                return;
            }
            throw new RuntimeException(SpeedcheckerSDK.notSupportedInFreeVersionMessage);
        }
    }

    public static final void init(Context context) {
        Location m6881b;
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        C11707k62 c11707k62 = Fw2.f4649a;
        int i = 8;
        new Thread(new K82(applicationContext, i)).start();
        if (!Dz2.m1692h(applicationContext).m1716z() || (m6881b = Sx2.m6880e(applicationContext).m6881b()) == null) {
            return;
        }
        Dz2 m1692h = Dz2.m1692h(applicationContext);
        m1692h.m1705o("key_launch_count", PreferenceManager.getDefaultSharedPreferences(m1692h.f3088b).getInt("key_launch_count", 0) + 1);
        new Thread(new QI1(i, applicationContext, m6881b)).start();
    }

    public static void reportConnectionIssue(Context context, int i, String str, String str2, HashMap<String, Object> hashMap, IReportConnectionIssue iReportConnectionIssue) {
        C11707k62 c11707k62 = Fw2.f4649a;
        Oz2.m5474b().m5478d(context, Lz2.f9071c, null);
        new Thread(new Iz2(new Dz2(context, 4), iReportConnectionIssue, i, hashMap, str, str2)).start();
    }
}
