package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.preference.PreferenceManager;
import android.telephony.TelephonyManager;
import android.util.SparseIntArray;
import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.DebugCounters;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Models.SignalStrengthValues;
import com.speedchecker.android.sdk.Models.SpeedTestSamples;
import com.speedchecker.android.sdk.Public.EDebug;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Public.SpeedTestListener;
import com.speedchecker.android.sdk.Public.SpeedTestOptions;
import com.speedchecker.android.sdk.Public.SpeedTestResult;
import com.speedchecker.android.sdk.Room.AppDatabase;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: sy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class RunnableC13153sy2 implements Runnable {

    /* renamed from: Y */
    public static SpeedTestResult f57400Y;

    /* renamed from: Z */
    public static C11556jA2 f57401Z;

    /* renamed from: a0 */
    public static final SpeedTestSamples f57402a0 = new SpeedTestSamples();

    /* renamed from: A */
    public ArrayList f57403A;

    /* renamed from: B */
    public SparseIntArray f57404B;

    /* renamed from: C */
    public HashMap f57405C;

    /* renamed from: D */
    public HashMap f57406D;

    /* renamed from: E */
    public SignalStrengthValues f57407E;

    /* renamed from: F */
    public C9645Sj1 f57408F;

    /* renamed from: I */
    public ArrayList f57411I;

    /* renamed from: J */
    public Thread f57412J;

    /* renamed from: L */
    public Thread f57414L;

    /* renamed from: M */
    public Thread f57415M;

    /* renamed from: N */
    public Thread f57416N;

    /* renamed from: O */
    public boolean f57417O;

    /* renamed from: P */
    public boolean f57418P;

    /* renamed from: U */
    public TelephonyManager f57423U;

    /* renamed from: V */
    public Integer f57424V;

    /* renamed from: f */
    public Server f57432f;

    /* renamed from: h */
    public Context f57434h;

    /* renamed from: i */
    public HandlerC0745L6 f57435i;

    /* renamed from: j */
    public SpeedTestListener f57436j;

    /* renamed from: l */
    public int f57438l;

    /* renamed from: m */
    public int f57439m;

    /* renamed from: n */
    public double f57440n;

    /* renamed from: o */
    public double f57441o;

    /* renamed from: p */
    public double f57442p;

    /* renamed from: q */
    public long f57443q;

    /* renamed from: r */
    public long f57444r;

    /* renamed from: s */
    public double f57445s;

    /* renamed from: t */
    public double f57446t;

    /* renamed from: u */
    public int f57447u;

    /* renamed from: v */
    public int f57448v;

    /* renamed from: w */
    public ArrayList f57449w;

    /* renamed from: x */
    public ArrayList f57450x;

    /* renamed from: y */
    public ArrayList f57451y;

    /* renamed from: z */
    public ArrayList f57452z;

    /* renamed from: a */
    public SpeedTestOptions f57427a = new SpeedTestOptions();

    /* renamed from: b */
    public final TreeMap f57428b = new TreeMap();

    /* renamed from: c */
    public final TreeMap f57429c = new TreeMap();

    /* renamed from: d */
    public volatile boolean f57430d = false;

    /* renamed from: e */
    public final double f57431e = 15.0d;

    /* renamed from: G */
    public String f57409G = "";

    /* renamed from: H */
    public String f57410H = "";

    /* renamed from: K */
    public final Looper[] f57413K = new Looper[1];

    /* renamed from: Q */
    public final long[] f57419Q = new long[4];

    /* renamed from: R */
    public String f57420R = "";

    /* renamed from: S */
    public boolean f57421S = false;

    /* renamed from: T */
    public boolean f57422T = false;

    /* renamed from: W */
    public final ArrayList f57425W = new ArrayList();

    /* renamed from: X */
    public final ArrayList f57426X = new ArrayList();

    /* renamed from: g */
    public Thread f57433g = null;

    /* renamed from: k */
    public int f57437k = 0;

    public RunnableC13153sy2(Server server) {
        this.f57432f = server;
    }

    /* renamed from: e */
    public static void m34508e(Context context, JSONObject jSONObject) {
        int code;
        String str = AbstractC10684dr2.m28923a(context).f60835p;
        String m35551c = AbstractC13802wx2.m35551c(context);
        if (m35551c != null) {
            str = m35551c;
        }
        if (str.contains("probeapilogger.speedcheckerapi.com") && !AbstractC10684dr2.m28923a(context).f60830k) {
            EDebug.m27038l("SpeedTest::sendToLogS - permission denied");
            return;
        }
        EDebug.m27038l("SpeedTest::sendToLogS: ".concat(str));
        int i = 0;
        try {
            RequestBody create = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), jSONObject.toString());
            String m1701i = Dz2.m1692h(context).m1701i("key_auth_token", "");
            int length = m1701i.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    code = Tw2.m7164a().f15095a.m7202d(str + "/logs", create).execute().code();
                    break;
                }
                int codePointAt = m1701i.codePointAt(i2);
                if (!Character.isWhitespace(codePointAt)) {
                    code = Tw2.m7164a().f15095a.m7198b(str + "/logs", create, m1701i).execute().code();
                    break;
                }
                i2 += Character.charCount(codePointAt);
            }
            i = code;
        } catch (Exception e) {
            EDebug.m27038l("Error send logS : " + e);
        }
        if (i == 200) {
            EDebug.m27038l("SpeedTest::sendToLogS:Success");
            Bundle bundle = new Bundle();
            bundle.putString("state", "ST_SENT");
            if (Sw2.m6834S(context)) {
                bundle.putString("data", jSONObject.toString());
            }
            Oz2.m5474b().m5478d(context, Lz2.f9079k, null);
            Oz2.m5474b().m5477c(context, DebugCounters.Counter.SENT_LOG_S);
            Sw2.m6850o(context, bundle);
            return;
        }
        try {
            EDebug.m27038l("! SpeedTest::sendToLogs:BACKUP! -> " + jSONObject.toString());
            jSONObject.put("Backup", System.currentTimeMillis());
            Gw2 gw2 = new Gw2();
            gw2.f5374b = System.currentTimeMillis();
            gw2.f5375c = "logS";
            gw2.f5376d = jSONObject.toString();
            AppDatabase.m27046d(context).mo27047c().m8354n(gw2);
            Oz2.m5474b().m5478d(context, Lz2.f9084p, null);
            Oz2.m5474b().m5477c(context, DebugCounters.Counter.DB_LOG_S);
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
    }

    /* renamed from: g */
    public static boolean m34509g(Context context, String str) {
        int i;
        EDebug.m27038l("SpeedTest:SendBackupToLogS - START");
        String str2 = AbstractC10684dr2.m28923a(context).f60835p;
        String m35551c = AbstractC13802wx2.m35551c(context);
        if (m35551c != null) {
            str2 = m35551c;
        }
        if (str2.contains("probeapilogger.speedcheckerapi.com") && !AbstractC10684dr2.m28923a(context).f60830k) {
            EDebug.m27038l("SpeedTest::sendToLogS - permission denied");
            return false;
        }
        EDebug.m27038l("SpeedTest::sendToLogS: ".concat(str2));
        try {
            RequestBody create = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), str);
            String m1701i = Dz2.m1692h(context).m1701i("key_auth_token", "");
            int length = m1701i.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i = Tw2.m7164a().f15095a.m7202d(str2 + "/logs", create).execute().code();
                    break;
                }
                int codePointAt = m1701i.codePointAt(i2);
                if (!Character.isWhitespace(codePointAt)) {
                    i = Tw2.m7164a().f15095a.m7198b(str2 + "/logs", create, m1701i).execute().code();
                    break;
                }
                i2 += Character.charCount(codePointAt);
            }
        } catch (Exception e) {
            EDebug.m27038l("Error send logS : " + e);
            i = 0;
        }
        return i == 200;
    }

    /* renamed from: a */
    public final void m34510a(int i) {
        if (Sw2.m6824I(this.f57434h)) {
            C6454dm c6454dm = new C6454dm(this, i, 19);
            C11556jA2 c11556jA2 = f57401Z;
            c11556jA2.f49853e = c6454dm;
            Thread thread = new Thread(new K82(c11556jA2, 12));
            thread.start();
            try {
                thread.join();
            } catch (Exception e) {
                c11556jA2.f49849a += "[UPnPIS:2]" + e.getMessage() + ";";
            }
        }
    }

    /* renamed from: b */
    public final void m34511b(int i, Serializable serializable) {
        Message message = new Message();
        message.what = i;
        message.obj = serializable;
        HandlerC0745L6 handlerC0745L6 = this.f57435i;
        if (handlerC0745L6 != null) {
            handlerC0745L6.sendMessage(message);
        }
    }

    /* renamed from: c */
    public final void m34512c(Context context) {
        C10381bz2.m10882t().getClass();
        this.f57423U = C10381bz2.m10876A(context);
        C10381bz2.m10882t().getClass();
        this.f57424V = C10381bz2.m10877B();
        this.f57434h = context.getApplicationContext();
        this.f57435i = new HandlerC0745L6(this, Looper.getMainLooper(), 7);
        if (this.f57433g != null) {
            EDebug.m27038l("startAsync:testThread != null");
            return;
        }
        Rx2.f13543a = "";
        this.f57430d = false;
        this.f57437k = 1;
        m34511b(1, Boolean.TRUE);
        this.f57438l = 0;
        this.f57439m = 0;
        this.f57440n = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f57441o = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f57442p = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f57443q = 0L;
        this.f57444r = 0L;
        this.f57445s = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f57446t = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f57447u = 0;
        this.f57448v = 0;
        Thread thread = new Thread(this);
        this.f57433g = thread;
        thread.start();
    }

    /* renamed from: d */
    public final void m34513d(Context context, SpeedTestResult speedTestResult, SparseIntArray sparseIntArray, HashMap hashMap, HashMap hashMap2, SignalStrengthValues signalStrengthValues) {
        String str;
        SpeedTestResult speedTestResult2;
        Context context2 = context;
        EDebug.m27038l("SpeedTest:prepareDataForLogs - START");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Version", "4.2.299|" + AbstractC13968xy2.m35960i(context2));
            Location m6882c = Sx2.m6880e(context2).m6882c(Dz2.m1692h(context2).m1698d(), PreferenceManager.getDefaultSharedPreferences(Dz2.m1692h(context2).f3088b).getInt("LOCATION_HELPER_MAX_VALID_ACCURACY", 500), Dz2.m1692h(context2).m1700f("LOCATION_HELPER_TIMEOUT", 10000L), Dz2.m1692h(context2).m1700f("LOCATION_HELPER_VALID_TIME_MS", C1848C.DEFAULT_SEEK_FORWARD_INCREMENT_MS));
            if (m6882c == null) {
                m6882c = Sx2.m6880e(context2).m6881b();
            }
            String m6860y = Sw2.m6860y();
            AbstractC10696dv2.m28944b(context2, jSONObject);
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    jSONObject.put("DownstreamBandwidth", networkCapabilities.getLinkDownstreamBandwidthKbps());
                    jSONObject.put("UpstreamBandwidth", networkCapabilities.getLinkUpstreamBandwidthKbps());
                }
            } catch (Exception unused) {
            }
            String m7437f = Ur2.m7437f(context2, m6882c);
            String m7434c = Ur2.m7434c(context2, m6882c);
            Object obj = Build.MANUFACTURER + C5626m.f40461ad + Build.MODEL;
            Object packageName = context2.getPackageName();
            Boolean m6832Q = Sw2.m6832Q(context2);
            String m6820E = Sw2.m6820E(context2, this.f57423U);
            Integer m6839d = Sw2.m6839d(this.f57423U);
            if (m6839d != null && !m6820E.equals("WIFI") && m6839d.intValue() > 2) {
                m6820E = "5G";
            }
            jSONObject.put("OverrideNetworkType", m6839d);
            jSONObject.put("isVpnActive", Sw2.m6854s());
            if (m6832Q != null) {
                jSONObject.put("Charging", m6832Q.booleanValue() ? 1 : 0);
            }
            if (m6882c != null) {
                JSONObject jSONObject2 = new JSONObject();
                str = m6860y;
                jSONObject2.put("Latitude", Sw2.m6836a(5, m6882c.getLatitude()));
                jSONObject2.put("Longitude", Sw2.m6836a(5, m6882c.getLongitude()));
                jSONObject2.put("Accuracy", Sw2.m6836a(2, m6882c.getAccuracy()));
                jSONObject2.put("Provider", m6882c.getProvider());
                jSONObject2.put("Altitude", Sw2.m6836a(5, m6882c.getAltitude()));
                jSONObject2.put("Speed", Sw2.m6836a(2, m6882c.getSpeed()));
                jSONObject2.put("Time", m6882c.getTime());
                jSONObject2.put("LocationSeconds", Sx2.m6879a(m6882c));
                jSONObject.put("Location", jSONObject2);
            } else {
                str = m6860y;
            }
            if (m7437f != null && !m7437f.isEmpty()) {
                jSONObject.put("CountryCode", m7437f);
            }
            if (m7434c != null && !m7434c.isEmpty()) {
                jSONObject.put("CityName", m7434c);
            }
            if (!Rx2.f13543a.isEmpty()) {
                jSONObject.put("CF", Rx2.f13543a);
            }
            if (this.f57421S) {
                jSONObject.put("isUnstableWifi", true);
            }
            if (this.f57422T) {
                jSONObject.put("isCrossTraffic", true);
            }
            JSONObject m10878C = C10381bz2.m10878C(context2);
            if (m10878C != null && m10878C.length() > 0) {
                C10381bz2.m10882t().getClass();
                Integer m10877B = C10381bz2.m10877B();
                if (m10878C.has(PState.SUB_PREFIX_STR + m10877B)) {
                    JSONObject jSONObject3 = (JSONObject) m10878C.get(PState.SUB_PREFIX_STR + m10877B);
                    try {
                        if (!hashMap.isEmpty()) {
                            jSONObject3.put("ServiceStateMap", Sw2.m6846k(new HashMap(hashMap)));
                        }
                    } catch (Exception e) {
                        EDebug.m27040l(e);
                    }
                    try {
                        Config m1696B = Dz2.m1692h(context2).m1696B();
                        if (!hashMap2.isEmpty() && m1696B != null && m1696B.sendSignalStrengthDetails) {
                            jSONObject3.put("SignalStrengthsMap", Sw2.m6846k(new HashMap(hashMap2)));
                        }
                        jSONObject3.put("SignalStrengthsSummary", signalStrengthValues.getJsonValue());
                    } catch (Exception e2) {
                        EDebug.m27040l(e2);
                    }
                }
                jSONObject.put("Subscriptions", m10878C);
            }
            Object m1715y = Sy2.m6885b(context2, m7437f) ? "NONE" : Dz2.m1692h(context2).m1715y();
            if (AbstractC10684dr2.m28923a(context2).m35943g()) {
                Bz2.m947b(context2, m6882c, jSONObject);
            }
            jSONObject.put("DownloadTransferredMb", speedTestResult.getDownloadTransferredMb());
            jSONObject.put("UploadTransferredMb", speedTestResult.getUploadTransferredMb());
            if (speedTestResult.getServer().CustomDownloadURL != null) {
                jSONObject.put("CustomServerDownloadURL", speedTestResult.getServer().CustomDownloadURL);
            }
            if (speedTestResult.getServer().CustomUploadURL != null) {
                jSONObject.put("CustomServerUploadURL", speedTestResult.getServer().CustomUploadURL);
            }
            if (speedTestResult.getDownloadCrossTrafficSpeed() != null) {
                jSONObject.put("DownloadCrossTrafficSpeed", speedTestResult.getDownloadCrossTrafficSpeed());
            }
            if (speedTestResult.getUploadCrossTrafficSpeed() != null) {
                jSONObject.put("UploadCrossTrafficSpeed", speedTestResult.getUploadCrossTrafficSpeed());
            }
            if (speedTestResult.getDownloadCrossTrafficTransferredMb() != null) {
                jSONObject.put("DownloadCrossTrafficMb", speedTestResult.getDownloadCrossTrafficTransferredMb());
            }
            if (speedTestResult.getUploadCrossTrafficTransferredMb() != null) {
                jSONObject.put("UploadCrossTrafficMb", speedTestResult.getUploadCrossTrafficTransferredMb());
            }
            if (speedTestResult.getCrossTrafficStatsErrors() != null && !speedTestResult.getCrossTrafficStatsErrors().isEmpty()) {
                jSONObject.put("CrossTrafficStatsErrors", speedTestResult.getCrossTrafficStatsErrors());
            }
            jSONObject.put("DownloadThreadsUsed", speedTestResult.getDownloadThreadsUsed());
            jSONObject.put("UploadThreadsUsed", speedTestResult.getUploadThreadsUsed());
            if (sparseIntArray.size() > 0) {
                jSONObject.put("PoorDominance", Sw2.m6845j(sparseIntArray));
            }
            Iterator<Float> it = speedTestResult.getPreTestPingSamples().iterator();
            String str2 = "";
            String str3 = "";
            while (it.hasNext()) {
                str3 = str3 + it.next() + C5626m.f40461ad;
            }
            Iterator<Long> it2 = speedTestResult.getDownloadSamples().iterator();
            String str4 = "";
            while (it2.hasNext()) {
                str4 = str4 + it2.next() + C5626m.f40461ad;
            }
            Iterator<Long> it3 = speedTestResult.getUploadSamples().iterator();
            String str5 = "";
            while (it3.hasNext()) {
                str5 = str5 + it3.next() + C5626m.f40461ad;
            }
            Iterator<Double> it4 = speedTestResult.getLinkSpeedSamples().iterator();
            String str6 = "";
            while (it4.hasNext()) {
                str6 = str6 + it4.next() + C5626m.f40461ad;
            }
            String str7 = "";
            for (Iterator<Double> it5 = speedTestResult.getPingToRouterSamples().iterator(); it5.hasNext(); it5 = it5) {
                str7 = str7 + it5.next() + C5626m.f40461ad;
            }
            Iterator<Integer> it6 = speedTestResult.getDownloadUsedThreadSamples().iterator();
            String str8 = "";
            while (it6.hasNext()) {
                str8 = str8 + it6.next() + C5626m.f40461ad;
                it6 = it6;
                str2 = str2;
            }
            String str9 = str2;
            Iterator<Integer> it7 = speedTestResult.getUploadUsedThreadSamples().iterator();
            String str10 = str9;
            while (it7.hasNext()) {
                str10 = str10 + it7.next() + C5626m.f40461ad;
                it7 = it7;
                packageName = packageName;
            }
            Object obj2 = packageName;
            Iterator<Integer> it8 = speedTestResult.getRSSISamples().iterator();
            String str11 = str9;
            String str12 = str11;
            while (it8.hasNext()) {
                Object obj3 = obj;
                Integer next = it8.next();
                str11 = str11 + next + C5626m.f40461ad;
                str12 = str12 + WifiManager.calculateSignalLevel(next.intValue(), 11) + C5626m.f40461ad;
                m6820E = m6820E;
                obj = obj3;
            }
            Object obj4 = obj;
            Object obj5 = m6820E;
            Iterator it9 = this.f57425W.iterator();
            String str13 = str9;
            while (it9.hasNext()) {
                try {
                    str13 = str13 + ((Long) it9.next()) + C5626m.f40461ad;
                    it9 = it9;
                } catch (Exception e3) {
                    e = e3;
                    context2 = context;
                    Exception exc = e;
                    try {
                        jSONObject.put("ERROR", exc.getMessage());
                    } catch (JSONException e4) {
                        EDebug.m27040l(e4);
                    }
                    EDebug.m27040l(exc);
                    m34508e(context2, jSONObject);
                }
            }
            if (!str13.isEmpty()) {
                jSONObject.put("FilteredDownloadSamples", str13);
            }
            Iterator it10 = this.f57426X.iterator();
            String str14 = str9;
            while (it10.hasNext()) {
                str14 = str14 + ((Long) it10.next()) + C5626m.f40461ad;
            }
            if (!str14.isEmpty()) {
                jSONObject.put("FilteredUploadSamples", str14);
            }
            if (!str8.isEmpty()) {
                jSONObject.put("DownloadUsedThreadSamples", str8);
            }
            if (!str10.isEmpty()) {
                jSONObject.put("UploadUsedThreadSamples", str10);
            }
            if (!str3.isEmpty()) {
                jSONObject.put("PreTestPingSamples", str3);
            }
            if (!str4.isEmpty()) {
                jSONObject.put("DownloadSamples2", str4);
            }
            if (!str5.isEmpty()) {
                jSONObject.put("UploadSamples2", str5);
            }
            if (!str6.isEmpty()) {
                jSONObject.put("WifiLinkSpeedSamples", str6);
            }
            if (!str7.isEmpty()) {
                jSONObject.put("PingToRouterSamples", str7);
            }
            if (!str11.isEmpty()) {
                jSONObject.put("WifiRSSISamples", str11);
            }
            if (!str12.isEmpty()) {
                jSONObject.put("WifiRSSISamplesLevels", str12);
            }
            if (speedTestResult.getTestOptions() != null && speedTestResult.getTestOptions().getJsonObject().length() > 0) {
                jSONObject.put("TestOptions", speedTestResult.getTestOptions().getJsonObject());
            }
            String m1710t = Dz2.m1692h(context).m1710t();
            if (m1710t != null && !m1710t.isEmpty()) {
                jSONObject.put("CustomerTag", m1710t);
            }
            String m1713w = Dz2.m1692h(context).m1713w();
            if (m1713w != null && !m1713w.isEmpty()) {
                jSONObject.put("CustomerID", m1713w);
            }
            C10381bz2.m10882t().getClass();
            jSONObject.put("DefaultSubId", C10381bz2.m10887y());
            C10381bz2.m10882t().getClass();
            jSONObject.put("DefaultDataSubId", C10381bz2.m10877B());
            C10381bz2.m10882t().getClass();
            Object m10883u = C10381bz2.m10883u(context);
            if (m10883u != null) {
                jSONObject.put("PhoneCount", m10883u);
            }
            context2 = context;
            Sw2.m6851p(context2, jSONObject);
            jSONObject.put("MSISDN", Dz2.m1692h(context2).m1711u());
            jSONObject.put("UserID", Dz2.m1692h(context2).m1712v());
            jSONObject.put("BatteryLev", Sw2.m6835T(context2));
            ActivityManager activityManager = (ActivityManager) context2.getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            jSONObject.put("AvailableRAM", Long.valueOf(memoryInfo.availMem));
            jSONObject.put("TestID", speedTestResult.getTestUUID());
            jSONObject.put("Timestamp", speedTestResult.getDate().getTime());
            jSONObject.put("Brand", Build.BRAND);
            jSONObject.put("Device", Build.DEVICE);
            jSONObject.put("Hardware", Build.HARDWARE);
            jSONObject.put("BuildId", Build.ID);
            jSONObject.put("ActiveConnection", obj5);
            jSONObject.put("DeviceInfo", obj4);
            jSONObject.put("PackageName", obj2);
            jSONObject.put("UniqueID", m1715y);
            jSONObject.put("OSVersion", Build.VERSION.SDK_INT + C5626m.f40461ad + Build.VERSION.RELEASE);
            if (str != null && !str.isEmpty()) {
                jSONObject.put("OS", str);
            }
            String str15 = "Time=" + speedTestResult.getDate().getTime() + "|PacketLoss=" + speedTestResult.getPacketLoss() + "|PacketLossUL=" + speedTestResult.getPacketLossUL() + "|PacketLossDL=" + speedTestResult.getPacketLossDL() + "|Ping=" + speedTestResult.getPing() + "|Jitter=" + speedTestResult.getJitter() + "|DownloadSpeed=" + speedTestResult.getDownloadSpeed() + "|UploadSpeed=" + speedTestResult.getUploadSpeed() + "|TestLength=" + speedTestResult.getLength();
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(str15);
                sb.append("|Domain=");
                sb.append(speedTestResult.getServer().Domain);
                sb.append("|Server=");
                sb.append(speedTestResult.getServer().printInfo());
                sb.append("|ServerID=");
                sb.append(speedTestResult.getServer().f41267Id);
                sb.append("|IP=");
                speedTestResult2 = speedTestResult;
                try {
                    sb.append(speedTestResult2.UserIP);
                    str15 = sb.toString();
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                speedTestResult2 = speedTestResult;
            }
            jSONObject.put("TestResult", speedTestResult2.isValid() ? str15 + "|TestStatus=OK" : str15 + "|TestStatus=ERROR");
        } catch (Exception e5) {
            e = e5;
        }
        m34508e(context2, jSONObject);
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02ec, code lost:
    
        r4 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0101, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0103, code lost:
    
        if (r0 >= r5) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0105, code lost:
    
        r6[r0].f8288e = java.lang.Boolean.TRUE;
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0115, code lost:
    
        r34.f57437k = r10;
        m34511b(r10, "No connection or 'stop threads' action. DOWNLOAD stage");
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x011c, code lost:
    
        return false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02fe A[LOOP:7: B:63:0x02fc->B:64:0x02fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0328 A[LOOP:8: B:67:0x0322->B:69:0x0328, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.io.Serializable, java.lang.Double[]] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m34514f(int r35, java.util.ArrayList r36) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC13153sy2.m34514f(int, java.util.ArrayList):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x035c, code lost:
    
        m34511b(11, new java.lang.Double[]{java.lang.Double.valueOf(100.0d), java.lang.Double.valueOf(r41.f57442p), java.lang.Double.valueOf(r4)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0375, code lost:
    
        r5 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0163, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0165, code lost:
    
        if (r0 >= r6) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0167, code lost:
    
        r7[r0].mo409b();
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0175, code lost:
    
        r41.f57437k = r13;
        m34511b(r13, "No connection or 'stop threads' action. UPLOAD stage");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017c, code lost:
    
        return false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0311 A[Catch: Exception -> 0x02c6, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x02c6, blocks: (B:174:0x028e, B:145:0x0311), top: B:173:0x028e }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0378 A[LOOP:8: B:61:0x0143->B:157:0x0378, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x035c A[EDGE_INSN: B:158:0x035c->B:159:0x035c BREAK  A[LOOP:8: B:61:0x0143->B:157:0x0378], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03a3 A[LOOP:11: B:95:0x03a1->B:96:0x03a3, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r10v28, types: [java.io.Serializable, java.lang.Double[]] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m34515h(java.util.ArrayList r42, int r43, int r44) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC13153sy2.m34515h(java.util.ArrayList, int, int):boolean");
    }

    /* renamed from: i */
    public final void m34516i() {
        try {
            try {
                this.f57423U.listen(this.f57408F, 0);
                this.f57408F = null;
                this.f57413K[0].quit();
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
            try {
                Thread thread = this.f57412J;
                if (thread != null) {
                    thread.interrupt();
                }
            } catch (Exception e2) {
                EDebug.m27040l(e2);
            }
            this.f57418P = false;
            Thread thread2 = this.f57415M;
            if (thread2 != null) {
                thread2.interrupt();
            }
            this.f57417O = false;
            Thread thread3 = this.f57414L;
            if (thread3 != null) {
                thread3.interrupt();
            }
            Thread thread4 = this.f57416N;
            if (thread4 != null) {
                thread4.interrupt();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:74|75|76|77|(3:78|79|80)|81|82|83|84|85|(1:87)(1:229)|88|(2:90|91)(56:92|93|94|95|96|(1:98)|99|(1:101)|102|(1:104)|105|(2:108|106)|109|110|(1:225)|114|115|116|118|119|120|121|122|123|124|125|126|127|128|129|(1:133)|(1:137)|138|(1:142)|(1:146)|147|148|149|(4:152|(2:156|157)|158|150)|161|162|163|164|165|(1:167)(3:200|(1:204)|205)|168|(7:183|184|186|187|189|190|191)(1:170)|171|172|(1:174)|175|(1:177)|178|(1:180)|181|182)) */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x02fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x02fb, code lost:
    
        com.speedchecker.android.sdk.Public.EDebug.m27040l(r0);
        r11 = com.google.firebase.remoteconfig.FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05aa A[Catch: Exception -> 0x05ca, TryCatch #1 {Exception -> 0x05ca, blocks: (B:149:0x05a0, B:150:0x05a4, B:152:0x05aa, B:154:0x05b4, B:158:0x05bd), top: B:148:0x05a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0650 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0335  */
    /* JADX WARN: Type inference failed for: r0v150, types: [java.io.Serializable, java.lang.Integer[]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 2005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC13153sy2.run():void");
    }
}
