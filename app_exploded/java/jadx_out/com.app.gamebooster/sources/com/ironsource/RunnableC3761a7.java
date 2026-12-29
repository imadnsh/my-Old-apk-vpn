package com.ironsource;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.a7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class RunnableC3761a7 implements Runnable {

    /* renamed from: M */
    public static final String f30405M = "sdkVersion";

    /* renamed from: N */
    public static final String f30406N = "AdvIdOptOutReason";

    /* renamed from: O */
    private static final int f30407O = 15;

    /* renamed from: P */
    private static final int f30408P = 840;

    /* renamed from: Q */
    private static final int f30409Q = -720;

    /* renamed from: K */
    private Context f30420K;

    /* renamed from: a */
    private final String f30422a = getClass().getSimpleName();

    /* renamed from: b */
    private final String f30423b = "bundleId";

    /* renamed from: c */
    private final String f30424c = "advertisingId";

    /* renamed from: d */
    private final String f30425d = C5126m4.j.f36018M;

    /* renamed from: e */
    private final String f30426e = "appKey";

    /* renamed from: f */
    private final String f30427f = C5199nb.f36730o;

    /* renamed from: g */
    private final String f30428g = "osVersion";

    /* renamed from: h */
    private final String f30429h = "connectionType";

    /* renamed from: i */
    private final String f30430i = "rawConnectionType";

    /* renamed from: j */
    private final String f30431j = "language";

    /* renamed from: k */
    private final String f30432k = "deviceOEM";

    /* renamed from: l */
    private final String f30433l = "deviceModel";

    /* renamed from: m */
    private final String f30434m = C5126m4.j.f36065r;

    /* renamed from: n */
    private final String f30435n = C5199nb.f36733r;

    /* renamed from: o */
    private final String f30436o = C5199nb.f36734s;

    /* renamed from: p */
    private final String f30437p = "battery";

    /* renamed from: q */
    private final String f30438q = "gmtMinutesOffset";

    /* renamed from: r */
    private final String f30439r = "appVersion";

    /* renamed from: s */
    private final String f30440s = "sessionId";

    /* renamed from: t */
    private final String f30441t = "pluginType";

    /* renamed from: u */
    private final String f30442u = "pluginVersion";

    /* renamed from: v */
    private final String f30443v = "plugin_fw_v";

    /* renamed from: w */
    private final String f30444w = C5199nb.f36736u;

    /* renamed from: x */
    private final String f30445x = C5199nb.f36735t;

    /* renamed from: y */
    private final String f30446y = C4933c7.f34722p1;

    /* renamed from: z */
    private final String f30447z = C5199nb.f36738w;

    /* renamed from: A */
    private final String f30410A = "mcc";

    /* renamed from: B */
    private final String f30411B = "mnc";

    /* renamed from: C */
    private final String f30412C = "icc";

    /* renamed from: D */
    private final String f30413D = "tz";

    /* renamed from: E */
    private final String f30414E = "auid";

    /* renamed from: F */
    private final String f30415F = "userLat";

    /* renamed from: G */
    private final String f30416G = "publisherAPI";

    /* renamed from: H */
    private final String f30417H = "missingDependencies";

    /* renamed from: I */
    private final String f30418I = "missingManifest";

    /* renamed from: J */
    private final String f30419J = C5266r2.f37146d;

    /* renamed from: L */
    private final InterfaceC3528N7 f30421L = C4957dc.m21521o0().mo20255a();

    private RunnableC3761a7() {
    }

    /* renamed from: a */
    private Map<String, Object> m20421a() {
        boolean z;
        String str;
        HashMap hashMap = new HashMap();
        hashMap.put("sessionId", IronSourceUtils.m23056d());
        String m20426e = m20426e();
        if (!TextUtils.isEmpty(m20426e)) {
            hashMap.put("bundleId", m20426e);
            String m19832b = C3647U1.m19832b(this.f30420K, m20426e);
            if (!TextUtils.isEmpty(m19832b)) {
                hashMap.put("appVersion", m19832b);
            }
        }
        hashMap.put("appKey", m20424c());
        String mo19119I = this.f30421L.mo19119I(this.f30420K);
        String mo19134c = this.f30421L.mo19134c(this.f30420K);
        boolean z2 = false;
        if (TextUtils.isEmpty(mo19119I)) {
            mo19119I = this.f30421L.mo19127a(this.f30420K);
            z = true;
            str = !TextUtils.isEmpty(mo19119I) ? IronSourceConstants.TYPE_UUID : "";
        } else {
            str = IronSourceConstants.TYPE_GAID;
            z = false;
        }
        if (!TextUtils.isEmpty(mo19119I)) {
            hashMap.put("advertisingId", mo19119I);
            hashMap.put(C5199nb.f36735t, str);
        }
        if (!TextUtils.isEmpty(mo19134c)) {
            z2 = Boolean.parseBoolean(mo19134c);
            hashMap.put(C5126m4.j.f36018M, Boolean.valueOf(z2));
        }
        if (z || z2) {
            hashMap.put(f30406N, m20420a(mo19134c));
        }
        hashMap.put(C5199nb.f36730o, m20429h());
        if (!TextUtils.isEmpty(m20423b())) {
            hashMap.put("osVersion", m20423b());
        }
        String m23025a = IronSourceUtils.m23025a(this.f30420K);
        if (!TextUtils.isEmpty(m23025a)) {
            hashMap.put("connectionType", m23025a);
        }
        String m22087d = C5066j4.m22087d(this.f30420K);
        if (!TextUtils.isEmpty(m22087d)) {
            hashMap.put("rawConnectionType", m22087d);
        }
        hashMap.put("sdkVersion", m20439r());
        String m20433l = m20433l();
        if (!TextUtils.isEmpty(m20433l)) {
            hashMap.put("language", m20433l);
        }
        String m20428g = m20428g();
        if (!TextUtils.isEmpty(m20428g)) {
            hashMap.put("deviceOEM", m20428g);
        }
        String m20427f = m20427f();
        if (!TextUtils.isEmpty(m20427f)) {
            hashMap.put("deviceModel", m20427f);
        }
        String m20435n = m20435n();
        if (!TextUtils.isEmpty(m20435n)) {
            hashMap.put(C5126m4.j.f36065r, m20435n);
        }
        hashMap.put(C5199nb.f36734s, Long.valueOf(m20432k()));
        hashMap.put(C5199nb.f36733r, Long.valueOf(m20430i()));
        hashMap.put("battery", Integer.valueOf(m20425d()));
        int m20431j = m20431j();
        if (m20422a(m20431j)) {
            hashMap.put("gmtMinutesOffset", Integer.valueOf(m20431j));
        }
        String m20437p = m20437p();
        if (!TextUtils.isEmpty(m20437p)) {
            hashMap.put("pluginType", m20437p);
        }
        String m20438q = m20438q();
        if (!TextUtils.isEmpty(m20438q)) {
            hashMap.put("pluginVersion", m20438q);
        }
        String m20436o = m20436o();
        if (!TextUtils.isEmpty(m20436o)) {
            hashMap.put("plugin_fw_v", m20436o);
        }
        String valueOf = String.valueOf(this.f30421L.mo19160p());
        if (!TextUtils.isEmpty(valueOf)) {
            hashMap.put(C5199nb.f36736u, valueOf);
        }
        String m20434m = m20434m();
        if (!TextUtils.isEmpty(m20434m)) {
            hashMap.put(C4933c7.f34722p1, m20434m);
        }
        String valueOf2 = String.valueOf(IronSourceUtils.m23053c(this.f30420K));
        if (!TextUtils.isEmpty(valueOf2)) {
            hashMap.put(C5199nb.f36738w, valueOf2);
        }
        String mo19138e = this.f30421L.mo19138e(this.f30420K);
        if (!TextUtils.isEmpty(mo19138e)) {
            hashMap.put("auid", mo19138e);
        }
        hashMap.put("mcc", Integer.valueOf(C5047i4.m21993b(this.f30420K)));
        hashMap.put("mnc", Integer.valueOf(C5047i4.m21994c(this.f30420K)));
        String mo19118H = this.f30421L.mo19118H(this.f30420K);
        if (!TextUtils.isEmpty(mo19118H)) {
            hashMap.put("icc", mo19118H);
        }
        String mo19135d = this.f30421L.mo19135d();
        if (!TextUtils.isEmpty(mo19135d)) {
            hashMap.put("tz", mo19135d);
        }
        IronLog.INTERNAL.verbose("collecting data for events: " + hashMap);
        return hashMap;
    }

    /* renamed from: b */
    private String m20423b() {
        try {
            String str = Build.VERSION.RELEASE;
            return "" + Build.VERSION.SDK_INT + "(" + str + ")";
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: c */
    private String m20424c() {
        return C5176p.m22887g().m22928h();
    }

    /* renamed from: d */
    private int m20425d() {
        try {
            Intent registerReceiver = this.f30420K.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : 0;
            int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra != -1 && intExtra2 != -1) {
                return (int) ((intExtra / intExtra2) * 100.0f);
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, AbstractC0804Lz.m4595l(this.f30422a, ":getBatteryLevel()", new StringBuilder()), e);
        }
        return -1;
    }

    /* renamed from: e */
    private String m20426e() {
        try {
            return this.f30420K.getPackageName();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: f */
    private String m20427f() {
        try {
            return Build.MODEL;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: g */
    private String m20428g() {
        try {
            return Build.MANUFACTURER;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: h */
    private String m20429h() {
        return C5126m4.f35738d;
    }

    /* renamed from: i */
    private long m20430i() {
        if (!m20440s()) {
            return -1L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1048576;
    }

    /* renamed from: j */
    private int m20431j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return Math.round(((timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / 1000) / 60) / 15) * 15;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, AbstractC0804Lz.m4595l(this.f30422a, ":getGmtMinutesOffset()", new StringBuilder()), e);
            return 0;
        }
    }

    /* renamed from: k */
    private long m20432k() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (statFs.getAvailableBlocks() * statFs.getBlockSize()) / 1048576;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return -1L;
        }
    }

    /* renamed from: l */
    private String m20433l() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return "";
        }
    }

    /* renamed from: m */
    private String m20434m() {
        return C5176p.m22887g().m22931j();
    }

    /* renamed from: n */
    private String m20435n() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f30420K.getSystemService("phone");
            if (telephonyManager != null) {
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (!networkOperatorName.equals("")) {
                    return networkOperatorName;
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, AbstractC0804Lz.m4595l(this.f30422a, ":getMobileCarrier()", new StringBuilder()), e);
        }
        return "";
    }

    /* renamed from: o */
    private String m20436o() {
        try {
            return ConfigFile.getConfigFile().getPluginFrameworkVersion();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginFrameworkVersion()", e);
            return "";
        }
    }

    /* renamed from: p */
    private String m20437p() {
        try {
            return ConfigFile.getConfigFile().getPluginType();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginType()", e);
            return "";
        }
    }

    /* renamed from: q */
    private String m20438q() {
        try {
            return ConfigFile.getConfigFile().getPluginVersion();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginVersion()", e);
            return "";
        }
    }

    /* renamed from: r */
    private String m20439r() {
        LevelPlay.m27288a();
        return "9.8.0";
    }

    /* renamed from: s */
    private boolean m20440s() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C3742Z6.m20342a().m20345a(m20421a());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "Thread name = ".concat(getClass().getSimpleName()), e);
        }
    }

    public RunnableC3761a7(Context context) {
        this.f30420K = context.getApplicationContext();
    }

    /* renamed from: a */
    private boolean m20422a(int i) {
        return i <= f30408P && i >= f30409Q && i % 15 == 0;
    }

    /* renamed from: a */
    private String m20420a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "missingDependencies";
        }
        if (!C5105l5.f35448a.m22244b()) {
            return "publisherAPI";
        }
        if (this.f30421L.mo19144h(this.f30420K)) {
            return Boolean.parseBoolean(str) ? "userLat" : C5266r2.f37146d;
        }
        return "missingManifest";
    }
}
