package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.app.ApplicationStartInfo;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.InstrumentationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import androidx.media3.common.C1848C;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.utils.HashingHelper;
import com.applovin.impl.AbstractC2710p0;
import com.applovin.impl.AbstractC2727q0;
import com.applovin.impl.AbstractC2734q7;
import com.applovin.impl.AbstractC2745r8;
import com.applovin.impl.AbstractC2747s0;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2829v;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2597h4;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2612j;
import com.applovin.impl.C2737r0;
import com.applovin.impl.C2754s7;
import com.applovin.impl.C2815t5;
import com.applovin.impl.C2854x6;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.sentry.android.core.RunnableC6909J0;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC1204S2;
import p000.AbstractC13097sg0;
import p000.C10868ey2;
import p000.RunnableC12700qA2;
import p000.RunnableC6535f;

/* renamed from: com.applovin.impl.sdk.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2783m {

    /* renamed from: j */
    private static String f25785j;

    /* renamed from: k */
    private static String f25786k;

    /* renamed from: l */
    private static final AtomicReference f25787l = new AtomicReference();

    /* renamed from: m */
    private static final AtomicReference f25788m = new AtomicReference();

    /* renamed from: a */
    private final C2782l f25789a;

    /* renamed from: b */
    private final C2803p f25790b;

    /* renamed from: c */
    private final Context f25791c;

    /* renamed from: d */
    private final Map f25792d;

    /* renamed from: f */
    private final Map f25794f;

    /* renamed from: h */
    private boolean f25796h;

    /* renamed from: e */
    private final Object f25793e = new Object();

    /* renamed from: g */
    private final Object f25795g = new Object();

    /* renamed from: i */
    private final AtomicReference f25797i = new AtomicReference();

    /* renamed from: com.applovin.impl.sdk.m$a */
    public class a implements C2815t5.a {
        public a() {
        }

        @Override // com.applovin.impl.C2815t5.a
        /* renamed from: a */
        public void mo14809a(AbstractC2829v.a aVar) {
            C2783m.f25787l.set(aVar);
        }
    }

    /* renamed from: com.applovin.impl.sdk.m$b */
    public static class b {

        /* renamed from: a */
        public final String f25799a;

        /* renamed from: b */
        public final int f25800b;

        public b(String str, int i) {
            this.f25799a = str;
            this.f25800b = i;
        }
    }

    /* renamed from: com.applovin.impl.sdk.m$c */
    public static class c {

        /* renamed from: a */
        public int f25801a = -1;

        /* renamed from: b */
        public int f25802b = -1;

        /* renamed from: c */
        public Boolean f25803c = null;
    }

    /* renamed from: com.applovin.impl.sdk.m$d */
    public interface d {
        /* renamed from: a */
        String mo14810a(ContentResolver contentResolver, String str);
    }

    public C2783m(C2782l c2782l) {
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f25789a = c2782l;
        this.f25790b = c2782l.m14635Q();
        this.f25791c = C2782l.m14609p();
        this.f25792d = m14725D();
        this.f25794f = m14724C();
    }

    /* renamed from: B */
    private String m14723B() {
        AudioManager audioManager = (AudioManager) this.f25791c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
            sb.append(audioDeviceInfo.getType());
            sb.append(",");
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String sb2 = sb.toString();
        if (TextUtils.isEmpty(sb2) && C2803p.m15039a()) {
            this.f25790b.m15050a("DataCollector", "No sound outputs detected");
        }
        return sb2;
    }

    /* renamed from: C */
    private Map m14724C() {
        HashMap hashMap = new HashMap();
        PackageManager packageManager = this.f25791c.getPackageManager();
        ApplicationInfo applicationInfo = this.f25791c.getApplicationInfo();
        long lastModified = new File(applicationInfo.sourceDir).lastModified();
        int i = AbstractC2710p0.m13663e() ? 134238224 : 20560;
        PackageInfo m15144a = AbstractC2817t7.m15144a(this.f25791c, 0);
        PackageInfo m15144a2 = AbstractC2817t7.m15144a(this.f25791c, i);
        String m14744a = m14744a(applicationInfo.packageName, packageManager, this.f25789a);
        String m14743a = m14743a(applicationInfo.packageName, packageManager);
        hashMap.put("app_name", packageManager.getApplicationLabel(applicationInfo));
        hashMap.put("app_version", m15144a != null ? m15144a.versionName : "");
        hashMap.put("app_version_code", Integer.valueOf(m15144a != null ? m15144a.versionCode : -1));
        hashMap.put("installer_name", StringUtils.emptyIfNull(m14744a));
        hashMap.put("originating_name", StringUtils.emptyIfNull(m14743a));
        hashMap.put("tg", C2754s7.m14124a(this.f25789a));
        hashMap.put("debug", Boolean.valueOf(AbstractC2817t7.m15214c(this.f25789a)));
        hashMap.put("ia", Long.valueOf(lastModified));
        hashMap.put("alts_ms", Long.valueOf(C2782l.m14608o()));
        hashMap.put(AnalyticsEventTypeAdapter.SESSION_ID, this.f25789a.m14699o0().getSessionId());
        hashMap.put("j8", Boolean.valueOf(C2782l.m14561H0()));
        hashMap.put("app_info_flags", Integer.valueOf(applicationInfo.flags));
        hashMap.put("last_update_ms", Long.valueOf(m15144a != null ? m15144a.lastUpdateTime : 0L));
        List m14772d = m14772d(m15144a2);
        if (!CollectionUtils.isEmpty(m14772d)) {
            hashMap.put("signing_info", m14772d);
        }
        List m14745a = m14745a(m15144a2);
        if (!CollectionUtils.isEmpty(m14745a)) {
            hashMap.put("instrumentation", m14745a);
        }
        hashMap.put("install_location", Integer.valueOf(m15144a != null ? m15144a.installLocation : 0));
        hashMap.put("split_names", m15144a != null ? m15144a.splitNames : Collections.EMPTY_LIST);
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23579T4)).booleanValue()) {
            Map m14767c = m14767c(m15144a2);
            if (!CollectionUtils.isEmpty(m14767c)) {
                hashMap.put("req_p", m14767c);
            }
            List m14760b = m14760b(m15144a2);
            if (!CollectionUtils.isEmpty(m14760b)) {
                hashMap.put("req_f", m14760b);
            }
        }
        C2782l c2782l = this.f25789a;
        C2568e5 c2568e5 = C2568e5.f24014h;
        Long l = (Long) c2782l.m14653a(c2568e5);
        if (l != null) {
            hashMap.put("ia_v2", l);
        } else {
            this.f25789a.m14671b(c2568e5, Long.valueOf(lastModified));
        }
        hashMap.put("sdk_version", AppLovinSdk.VERSION);
        hashMap.put("omid_sdk_version", this.f25789a.m14684g0().m13604c());
        CollectionUtils.putStringIfValid("ad_review_sdk_version", C2612j.m12675b(), hashMap);
        hashMap.put("api_did", this.f25789a.m14652a(C2548c5.f23673f));
        hashMap.put("first_install_v3_ms", m15144a != null ? Long.valueOf(m15144a.firstInstallTime) : "");
        hashMap.put("target_sdk", Integer.valueOf(applicationInfo.targetSdkVersion));
        hashMap.put("min_sdk", Integer.valueOf(applicationInfo.minSdkVersion));
        if (this.f25789a.m14627J0()) {
            hashMap.put("unity_version", AbstractC2817t7.m15153a(this.f25789a.m14700p0()));
        }
        List m14777i = m14777i();
        if (!CollectionUtils.isEmpty(m14777i)) {
            hashMap.put("application_start_info", m14777i);
        }
        List m14775g = m14775g();
        if (!CollectionUtils.isEmpty(m14775g)) {
            hashMap.put("application_exit_info", m14775g);
        }
        if (AbstractC2710p0.m13662d()) {
            hashMap.put("instant_app", Boolean.valueOf(packageManager.isInstantApp()));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23595V4)).booleanValue()) {
            List m14726E = m14726E();
            if (!CollectionUtils.isEmpty(m14726E)) {
                hashMap.put("tps", m14726E);
            }
        }
        return hashMap;
    }

    /* renamed from: D */
    private Map m14725D() {
        HashMap hashMap = new HashMap(35);
        hashMap.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        hashMap.put("brand", Build.MANUFACTURER);
        hashMap.put("brand_name", Build.BRAND);
        hashMap.put("hardware", Build.HARDWARE);
        hashMap.put("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()));
        hashMap.put("aida", Boolean.valueOf(AbstractC2829v.m15381a()));
        hashMap.put("locale", Locale.getDefault().toString());
        hashMap.put(C4933c7.f34604B, Build.MODEL);
        hashMap.put(C4933c7.f34616F, Build.VERSION.RELEASE);
        hashMap.put("platform", m14793A());
        hashMap.put("revision", Build.DEVICE);
        hashMap.put("tz_offset", Double.valueOf(m14727F()));
        hashMap.put("gy", Boolean.valueOf(m14787u()));
        hashMap.put("country_code", m14781n());
        hashMap.put("mcc", m14791y());
        hashMap.put("mnc", m14792z());
        hashMap.put(C4933c7.f34692f1, m14780l());
        hashMap.put("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.f25791c)));
        hashMap.put("pc", Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        hashMap.put("hdr", m14735T());
        hashMap.put("supported_abis", CollectionUtils.toJSONArray(Build.SUPPORTED_ABIS));
        hashMap.put("type", Build.TYPE);
        hashMap.put("product", Build.PRODUCT);
        DisplayMetrics displayMetrics = this.f25791c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            hashMap.put("adns", Float.valueOf(displayMetrics.density));
            hashMap.put("adnsd", Integer.valueOf(displayMetrics.densityDpi));
            hashMap.put("xdpi", Float.valueOf(displayMetrics.xdpi));
            hashMap.put("ydpi", Float.valueOf(displayMetrics.ydpi));
            AbstractC2710p0.b m13647a = AbstractC2710p0.m13647a(this.f25791c, this.f25789a);
            if (m13647a != null) {
                hashMap.put("tl_cr", Integer.valueOf(m13647a.m13677c()));
                hashMap.put("tr_cr", Integer.valueOf(m13647a.m13678d()));
                hashMap.put("bl_cr", Integer.valueOf(m13647a.m13674a()));
                hashMap.put("br_cr", Integer.valueOf(m13647a.m13676b()));
            }
        }
        hashMap.put("bt_ms", Long.valueOf(m14779k()));
        hashMap.put("tbalsi_ms", Long.valueOf(this.f25789a.m14630M() - C2782l.m14608o()));
        CollectionUtils.putStringIfValid("process_name", AbstractC2817t7.m15210c(this.f25791c), hashMap);
        CollectionUtils.putBooleanIfValid("is_main_process", AbstractC2817t7.m15234i(this.f25791c), hashMap);
        try {
            PackageInfo packageInfo = this.f25791c.getPackageManager().getPackageInfo("com.android.vending", 0);
            hashMap.put("ps_version", packageInfo.versionName);
            hashMap.put("ps_version_code", Integer.valueOf(packageInfo.versionCode));
        } catch (Throwable unused) {
            hashMap.put("ps_version", "");
            hashMap.put("ps_version_code", -1);
        }
        CollectionUtils.putBooleanIfValid("play_store_disabled", AbstractC2734q7.m13858a(this.f25791c), hashMap);
        m14757a(hashMap);
        return hashMap;
    }

    /* renamed from: E */
    private List m14726E() {
        JSONObject deserialize = JsonUtils.deserialize((String) this.f25789a.m14652a(C2548c5.f23587U4));
        if (!JsonUtils.isValid(deserialize)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = deserialize.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (AbstractC2817t7.m15190a((List) JsonUtils.getStringList(deserialize, next, Collections.EMPTY_LIST))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* renamed from: F */
    private double m14727F() {
        return Math.round((TimeZone.getDefault().getOffset(new Date().getTime()) * 10.0d) / 3600000.0d) / 10.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e7 A[SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONArray m14728G() {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C2783m.m14728G():org.json.JSONArray");
    }

    /* renamed from: K */
    public static String m14729K() {
        return f25786k;
    }

    /* renamed from: M */
    private Map m14730M() {
        return AbstractC2817t7.m15163a(m14801a((Map) null, true, false));
    }

    /* renamed from: P */
    private boolean m14731P() {
        try {
            if (!m14764b()) {
                if (!m14769c()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: Q */
    private Boolean m14732Q() {
        if (AbstractC2710p0.m13664f()) {
            return null;
        }
        return Boolean.valueOf(!CollectionUtils.isEmpty(AbstractC2817t7.m15158a("/proc/net/tcp", Collections.singletonList(":69A2"), this.f25789a)));
    }

    /* renamed from: R */
    private boolean m14733R() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f25791c.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                return connectivityManager.getRestrictBackgroundStatus() == 3;
            } catch (Throwable th) {
                this.f25789a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f25789a.m14635Q().m15051a("DataCollector", "Unable to collect constrained network info.", th);
                }
            }
        }
        return false;
    }

    /* renamed from: S */
    private boolean m14734S() {
        boolean z = this.f25791c.getResources().getConfiguration().keyboard == 2;
        PackageManager packageManager = this.f25791c.getPackageManager();
        return z && (packageManager.hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE") || packageManager.hasSystemFeature("android.hardware.type.pc"));
    }

    /* renamed from: T */
    private Boolean m14735T() {
        if (AbstractC2710p0.m13662d()) {
            return Boolean.valueOf(this.f25791c.getResources().getConfiguration().isScreenHdr());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void m14736V() {
        this.f25797i.set(m14785s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public /* synthetic */ void m14737W() {
        Map m14740Z = m14740Z();
        List m14739Y = m14739Y();
        List m14726E = m14726E();
        synchronized (this.f25795g) {
            if (m14740Z != null) {
                try {
                    this.f25794f.putAll(m14740Z);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (m14739Y != null) {
                this.f25794f.put("dl", m14739Y);
            }
            if (!CollectionUtils.isEmpty(m14726E)) {
                this.f25794f.put("tps", m14726E);
            }
        }
        if (CollectionUtils.isEmpty(m14726E)) {
            return;
        }
        this.f25789a.m14716x0().m12568d(C2595h2.f24305h, CollectionUtils.map(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, TextUtils.join(",", m14726E)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public /* synthetic */ void m14738X() {
        JSONArray m14728G = m14728G();
        synchronized (this.f25793e) {
            this.f25792d.put("video_decoders", m14728G);
        }
    }

    /* renamed from: Y */
    private List m14739Y() {
        List m14674c = this.f25789a.m14674c(C2548c5.f23547P4);
        if (CollectionUtils.isEmpty(m14674c)) {
            return null;
        }
        return AbstractC2817t7.m15158a("/proc/self/maps", m14674c, this.f25789a);
    }

    /* renamed from: Z */
    private Map m14740Z() {
        boolean z;
        int i;
        Throwable th;
        if (!((Boolean) this.f25789a.m14652a(C2548c5.f23539O4)).booleanValue()) {
            return null;
        }
        HashMap hashMap = new HashMap();
        try {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator();
            z = false;
            i = 0;
            while (it.hasNext()) {
                try {
                    for (StackTraceElement stackTraceElement : it.next().getValue()) {
                        String stackTraceElement2 = stackTraceElement.toString();
                        if (!z && stackTraceElement2.contains("de.robv.android.xposed")) {
                            z = true;
                        }
                        if (stackTraceElement.getClassName().equals("com.android.internal.os.ZygoteInit")) {
                            i++;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.f25789a.m14617E().m14057b("DataCollector", "collectHookingSignals", th);
                    hashMap.put("xpd", Boolean.valueOf(z));
                    hashMap.put("zi_count", Integer.valueOf(i));
                    CollectionUtils.putBooleanIfValid("fpd", m14732Q(), hashMap);
                    return hashMap;
                }
            }
        } catch (Throwable th3) {
            z = false;
            i = 0;
            th = th3;
        }
        hashMap.put("xpd", Boolean.valueOf(z));
        hashMap.put("zi_count", Integer.valueOf(i));
        CollectionUtils.putBooleanIfValid("fpd", m14732Q(), hashMap);
        return hashMap;
    }

    /* renamed from: b0 */
    private void m14765b0() {
        this.f25789a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25789a, "collectPostInitAppInfo", new RunnableC12700qA2(this, 0)), C2609i6.b.OTHER);
    }

    /* renamed from: c0 */
    private void m14770c0() {
        this.f25789a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25789a, "collectVideoDecodersInfo", new RunnableC12700qA2(this, 1)), C2609i6.b.OTHER);
    }

    /* renamed from: g */
    private List m14775g() {
        ActivityManager activityManager;
        List historicalProcessExitReasons;
        int reason;
        String description;
        long timestamp;
        int status;
        int importance;
        long pss;
        long rss;
        String processName;
        int pid;
        int realUid;
        int packageUid;
        int definingUid;
        if (AbstractC2710p0.m13656b()) {
            Integer num = (Integer) this.f25789a.m14652a(C2548c5.f23491I4);
            if (num.intValue() >= 0 && (activityManager = (ActivityManager) this.f25791c.getSystemService("activity")) != null) {
                historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(((Boolean) this.f25789a.m14652a(C2548c5.f23499J4)).booleanValue() ? this.f25791c.getPackageName() : null, 0, num.intValue());
                if (CollectionUtils.isEmpty(historicalProcessExitReasons)) {
                    return Collections.EMPTY_LIST;
                }
                ArrayList arrayList = new ArrayList(historicalProcessExitReasons.size());
                Iterator it = historicalProcessExitReasons.iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo m6585i = AbstractC1204S2.m6585i(it.next());
                    HashMap hashMap = new HashMap(13);
                    reason = m6585i.getReason();
                    hashMap.put("reason", Integer.valueOf(reason));
                    description = m6585i.getDescription();
                    CollectionUtils.putStringIfValid("description", description, hashMap);
                    timestamp = m6585i.getTimestamp();
                    hashMap.put("timestamp", Long.valueOf(timestamp));
                    status = m6585i.getStatus();
                    hashMap.put("status", Integer.valueOf(status));
                    importance = m6585i.getImportance();
                    hashMap.put("importance", Integer.valueOf(importance));
                    pss = m6585i.getPss();
                    hashMap.put("pss", Long.valueOf(pss));
                    rss = m6585i.getRss();
                    hashMap.put("rss", Long.valueOf(rss));
                    processName = m6585i.getProcessName();
                    CollectionUtils.putStringIfValid("process_name", processName, hashMap);
                    pid = m6585i.getPid();
                    hashMap.put("pid", Integer.valueOf(pid));
                    realUid = m6585i.getRealUid();
                    hashMap.put("ruid", Integer.valueOf(realUid));
                    packageUid = m6585i.getPackageUid();
                    hashMap.put("puid", Integer.valueOf(packageUid));
                    definingUid = m6585i.getDefiningUid();
                    hashMap.put("duid", Integer.valueOf(definingUid));
                    String m14741a = m14741a(m6585i, reason);
                    if (StringUtils.isValidString(m14741a)) {
                        hashMap.put("stack_trace", m14741a);
                        m14763b(m14741a, reason, description);
                    }
                    arrayList.add(hashMap);
                }
                return arrayList;
            }
        }
        return null;
    }

    /* renamed from: h */
    private String m14776h() {
        int orientation = AppLovinSdkUtils.getOrientation(this.f25791c);
        return orientation == 1 ? C5126m4.i.f35924G : orientation == 2 ? C5126m4.i.f35922F : "none";
    }

    /* renamed from: i */
    private List m14777i() {
        ActivityManager activityManager;
        List historicalProcessStartReasons;
        int reason;
        int startupState;
        int startType;
        boolean wasForceStopped;
        Map startupTimestamps;
        String processName;
        int pid;
        int realUid;
        int packageUid;
        int definingUid;
        int launchMode;
        Intent intent;
        if (!AbstractC2710p0.m13660c()) {
            return null;
        }
        Integer num = (Integer) this.f25789a.m14652a(C2548c5.f23483H4);
        if (num.intValue() < 0 || (activityManager = (ActivityManager) this.f25791c.getSystemService("activity")) == null) {
            return null;
        }
        historicalProcessStartReasons = activityManager.getHistoricalProcessStartReasons(num.intValue());
        if (CollectionUtils.isEmpty(historicalProcessStartReasons)) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(historicalProcessStartReasons.size());
        Iterator it = historicalProcessStartReasons.iterator();
        while (it.hasNext()) {
            ApplicationStartInfo m34289c = AbstractC13097sg0.m34289c(it.next());
            HashMap hashMap = new HashMap(11);
            reason = m34289c.getReason();
            hashMap.put("reason", Integer.valueOf(reason));
            startupState = m34289c.getStartupState();
            hashMap.put("startup_state", Integer.valueOf(startupState));
            startType = m34289c.getStartType();
            hashMap.put("start_type", Integer.valueOf(startType));
            wasForceStopped = m34289c.wasForceStopped();
            hashMap.put("was_force_stopped", Boolean.valueOf(wasForceStopped));
            startupTimestamps = m34289c.getStartupTimestamps();
            hashMap.put("startup_timestamps", startupTimestamps);
            processName = m34289c.getProcessName();
            CollectionUtils.putStringIfValid("process_name", processName, hashMap);
            pid = m34289c.getPid();
            hashMap.put("pid", Integer.valueOf(pid));
            realUid = m34289c.getRealUid();
            hashMap.put("ruid", Integer.valueOf(realUid));
            packageUid = m34289c.getPackageUid();
            hashMap.put("puid", Integer.valueOf(packageUid));
            definingUid = m34289c.getDefiningUid();
            hashMap.put("duid", Integer.valueOf(definingUid));
            launchMode = m34289c.getLaunchMode();
            hashMap.put("launch_mode", Integer.valueOf(launchMode));
            intent = m34289c.getIntent();
            hashMap.put("intent", m14747a(intent));
            arrayList.add(hashMap);
        }
        return arrayList;
    }

    /* renamed from: j */
    private c m14778j() {
        c cVar = new c();
        Intent registerReceiver = this.f25791c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
        int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", -1) : -1;
        if (intExtra <= 0 || intExtra2 <= 0) {
            cVar.f25802b = -1;
        } else {
            cVar.f25802b = (int) ((intExtra / intExtra2) * 100.0f);
        }
        cVar.f25801a = registerReceiver != null ? registerReceiver.getIntExtra("status", -1) : -1;
        cVar.f25803c = Boolean.valueOf(Settings.Global.getInt(this.f25791c.getContentResolver(), "stay_on_while_plugged_in", -1) > 0);
        return cVar;
    }

    /* renamed from: k */
    private long m14779k() {
        long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        Long l = (Long) this.f25789a.m14652a(C2548c5.f23531N4);
        return l.longValue() * (currentTimeMillis / l.longValue());
    }

    /* renamed from: l */
    private String m14780l() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f25791c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            return telephonyManager.getNetworkOperatorName();
        } catch (Throwable th) {
            if (!C2803p.m15039a()) {
                return "";
            }
            this.f25790b.m15051a("DataCollector", "Unable to collect carrier", th);
            return "";
        }
    }

    /* renamed from: n */
    private String m14781n() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f25791c.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH) : "";
    }

    /* renamed from: o */
    private String m14782o() {
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(AbstractC5606d.f39678u));
        ResolveInfo resolveActivity = this.f25791c.getPackageManager().resolveActivity(intent, C1848C.DEFAULT_BUFFER_SEGMENT_SIZE);
        if (resolveActivity != null && (activityInfo = resolveActivity.activityInfo) != null) {
            f25786k = activityInfo.packageName;
        }
        return f25786k;
    }

    /* renamed from: q */
    private String m14783q() {
        try {
            StringBuilder sb = new StringBuilder();
            LocaleList locales = this.f25791c.getResources().getConfiguration().getLocales();
            for (int i = 0; i < locales.size(); i++) {
                sb.append(locales.get(i));
                sb.append(",");
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: r */
    private Map m14784r() {
        HashMap hashMap = new HashMap();
        JSONObject deserialize = JsonUtils.deserialize((String) this.f25789a.m14652a(C2548c5.f23555Q4));
        if (JsonUtils.isValid(deserialize)) {
            hashMap.putAll(m14749a(deserialize, new C10868ey2(1)));
        }
        JSONObject deserialize2 = JsonUtils.deserialize((String) this.f25789a.m14652a(C2548c5.f23563R4));
        if (JsonUtils.isValid(deserialize2)) {
            hashMap.putAll(m14749a(deserialize2, new C10868ey2(2)));
        }
        JSONObject deserialize3 = JsonUtils.deserialize((String) this.f25789a.m14652a(C2548c5.f23571S4));
        if (JsonUtils.isValid(deserialize3)) {
            hashMap.putAll(m14749a(deserialize3, new C10868ey2(3)));
        }
        return hashMap;
    }

    /* renamed from: s */
    private Float m14785s() {
        Float f = (Float) this.f25789a.m14652a(C2548c5.f23705i4);
        Float m14540b = this.f25789a.m14701q().m14540b();
        if (m14540b == null) {
            return null;
        }
        return Float.valueOf(f.floatValue() * m14540b.floatValue());
    }

    /* renamed from: t */
    private float m14786t() {
        try {
            return Settings.System.getFloat(this.f25791c.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e) {
            if (!C2803p.m15039a()) {
                return -1.0f;
            }
            this.f25790b.m15051a("DataCollector", "Error collecting font scale", e);
            return -1.0f;
        }
    }

    /* renamed from: u */
    private boolean m14787u() {
        SensorManager sensorManager = (SensorManager) this.f25791c.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    /* renamed from: v */
    private Map m14788v() {
        HashMap hashMap = new HashMap();
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.f25789a.m14708t0().m12299g(), hashMap);
        CollectionUtils.putStringIfValid(AndroidTcfDataSource.TCF_TCSTRING_KEY, this.f25789a.m14708t0().m12301j(), hashMap);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.f25789a.m14708t0().m12294c(), hashMap);
        return hashMap;
    }

    /* renamed from: w */
    private Boolean m14789w() {
        AudioManager audioManager = (AudioManager) this.f25791c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isMusicActive());
    }

    /* renamed from: x */
    private Boolean m14790x() {
        AudioManager audioManager = (AudioManager) this.f25791c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isSpeakerphoneOn());
    }

    /* renamed from: y */
    private String m14791y() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f25791c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(0, Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!C2803p.m15039a()) {
                return "";
            }
            this.f25790b.m15051a("DataCollector", "Unable to collect mobile country code", th);
            return "";
        }
    }

    /* renamed from: z */
    private String m14792z() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f25791c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!C2803p.m15039a()) {
                return "";
            }
            this.f25790b.m15051a("DataCollector", "Unable to collect mobile network code", th);
            return "";
        }
    }

    /* renamed from: A */
    public String m14793A() {
        return AppLovinSdkUtils.isFireOS(this.f25791c) ? "fireos" : "android";
    }

    /* renamed from: H */
    public Map m14794H() {
        Map map;
        synchronized (this.f25795g) {
            map = CollectionUtils.map(this.f25794f);
        }
        String str = StringUtils.isValidString(f25785j) ? f25785j : this.f25791c.getApplicationInfo().packageName;
        map.put(C5126m4.i.f35952Y, str);
        map.put("vz", StringUtils.toShortSHA1Hash(str));
        map.put("first_install", Boolean.valueOf(this.f25789a.m14618E0()));
        map.put("first_install_v2", Boolean.valueOf(!this.f25789a.m14613B0()));
        map.put("app_launch_count", Long.valueOf(this.f25789a.m14632O()));
        CollectionUtils.putLongIfValid("last_launch_ms", this.f25789a.m14631N(), map);
        map.put("test_ads", Boolean.valueOf(this.f25796h));
        map.put("test_mode", Integer.valueOf(this.f25789a.m14710u0().m12941c() ? 1 : 0));
        map.put("muted", Boolean.valueOf(this.f25789a.m14700p0().isMuted()));
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23490I3)).booleanValue()) {
            CollectionUtils.putStringIfValid("cuid", this.f25789a.m14718y0().m14133e(), map);
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23514L3)).booleanValue()) {
            map.put("compass_random_token", this.f25789a.m14711v());
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23530N3)).booleanValue()) {
            map.put("applovin_random_token", this.f25789a.m14690j0());
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23562R3)).booleanValue()) {
            map.put("art", this.f25789a.m14705s());
        }
        map.putAll(m14788v());
        CollectionUtils.putStringIfValid("template_browser_package_name", (String) this.f25789a.m14704r0().m12277a(C2568e5.f24008V, null), map);
        return map;
    }

    /* renamed from: I */
    public b m14795I() {
        return (b) f25788m.get();
    }

    /* renamed from: J */
    public String m14796J() {
        String encodeToString = Base64.encodeToString(new JSONObject(m14730M()).toString().getBytes(Charset.defaultCharset()), 2);
        return ((Boolean) this.f25789a.m14652a(C2548c5.f23832w5)).booleanValue() ? AbstractC2870z4.m15867b(encodeToString, AbstractC2817t7.m15141a(this.f25789a), AbstractC2870z4.a.m15871a(((Integer) this.f25789a.m14652a(C2548c5.f23841x5)).intValue()), this.f25789a) : encodeToString;
    }

    /* renamed from: L */
    public String m14797L() {
        ActivityManager activityManager = (ActivityManager) this.f25791c.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        return activityManager.getDeviceConfigurationInfo().getGlEsVersion();
    }

    /* renamed from: N */
    public Map m14798N() {
        Map map;
        synchronized (this.f25795g) {
            map = CollectionUtils.map(this.f25794f);
        }
        return map;
    }

    /* renamed from: O */
    public Map m14799O() {
        Map map;
        synchronized (this.f25793e) {
            map = CollectionUtils.map(this.f25792d);
        }
        return map;
    }

    /* renamed from: U */
    public boolean m14800U() {
        return this.f25796h;
    }

    /* renamed from: a0 */
    public void m14803a0() {
        C2609i6 m14706s0 = this.f25789a.m14706s0();
        C2815t5 c2815t5 = new C2815t5(this.f25789a, new a());
        C2609i6.b bVar = C2609i6.b.OTHER;
        m14706s0.m12642a((AbstractRunnableC2695n5) c2815t5, bVar);
        this.f25789a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25789a, true, "setDeviceVolume", new RunnableC12700qA2(this, 2)), bVar);
    }

    /* renamed from: d0 */
    public void m14804d0() {
        synchronized (this.f25793e) {
            m14757a(this.f25792d);
        }
        m14765b0();
    }

    /* renamed from: f */
    public AbstractC2829v.a m14806f() {
        AbstractC2829v.a m15382b = AbstractC2829v.m15382b(this.f25791c);
        if (m15382b == null) {
            return new AbstractC2829v.a();
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23474G3)).booleanValue()) {
            if (m15382b.m15390c() && !((Boolean) this.f25789a.m14652a(C2548c5.f23466F3)).booleanValue()) {
                m15382b.m15386a("");
            }
            f25787l.set(m15382b);
        } else {
            m15382b = new AbstractC2829v.a();
        }
        List<String> testDeviceAdvertisingIds = this.f25789a.m14629L() != null ? this.f25789a.m14629L().getTestDeviceAdvertisingIds() : null;
        if (testDeviceAdvertisingIds == null) {
            this.f25796h = false;
            return m15382b;
        }
        String m15384a = m15382b.m15384a();
        if (StringUtils.isValidString(m15384a)) {
            this.f25796h = testDeviceAdvertisingIds.contains(m15384a);
        }
        b m14795I = m14795I();
        String str = m14795I != null ? m14795I.f25799a : null;
        if (StringUtils.isValidString(str)) {
            this.f25796h = testDeviceAdvertisingIds.contains(str) | this.f25796h;
        }
        return m15382b;
    }

    /* renamed from: m */
    public Map m14807m() {
        HashMap hashMap = new HashMap();
        C2597h4 m14682f0 = this.f25789a.m14682f0();
        List m12500b = m14682f0.m12500b();
        if (!CollectionUtils.isEmpty(m12500b)) {
            hashMap.put("network_throughput_info", m12500b);
        }
        CollectionUtils.putLongIfValid("network_throughput_kbps", m14682f0.m12498a(), hashMap);
        C2737r0.d m13915a = this.f25789a.m14715x().m13915a();
        if (m13915a != null) {
            hashMap.put("lrm_ts_ms", String.valueOf(m13915a.m13929c()));
            hashMap.put("lrm_url", m13915a.m13930d());
            hashMap.put("lrm_ct_ms", String.valueOf(m13915a.m13926a()));
            hashMap.put("lrm_rs", String.valueOf(m13915a.m13928b()));
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    /* renamed from: p */
    public Map m14808p() {
        return m14750a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14762b(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        try {
            String m14796J = m14796J();
            if (StringUtils.isValidString(m14796J)) {
                this.f25789a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f25789a.m14635Q().m15050a("DataCollector", "Successfully retrieved bid token");
                }
                AbstractC2850x2.m15565a(appLovinBidTokenCollectionListener, m14796J);
                return;
            }
            this.f25789a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25789a.m14635Q().m15053b("DataCollector", "Empty bid token");
            }
            AbstractC2850x2.m15596b(appLovinBidTokenCollectionListener, "Empty bid token");
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25790b.m15051a("DataCollector", "Failed to collect bid token", th);
            }
            this.f25789a.m14617E().m14049a("DataCollector", "collectBidToken", th);
            AbstractC2850x2.m15596b(appLovinBidTokenCollectionListener, "Failed to collect bid token");
        }
    }

    /* renamed from: c */
    private Map m14767c(PackageInfo packageInfo) {
        HashMap hashMap = null;
        if (packageInfo == null) {
            return null;
        }
        String[] strArr = packageInfo.requestedPermissions;
        int[] iArr = packageInfo.requestedPermissionsFlags;
        if (strArr != null && iArr != null && strArr.length != 0 && strArr.length == iArr.length) {
            hashMap = new HashMap();
            for (int i = 0; i < strArr.length; i++) {
                CollectionUtils.putIntegerIfValid(strArr[i], Integer.valueOf(iArr[i]), hashMap);
            }
        }
        return hashMap;
    }

    /* renamed from: d */
    private List m14772d(PackageInfo packageInfo) {
        SigningInfo signingInfo;
        boolean hasMultipleSigners;
        if (packageInfo == null) {
            return null;
        }
        if (!AbstractC2710p0.m13663e()) {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr != null) {
                return m14746a(signatureArr);
            }
            return null;
        }
        signingInfo = packageInfo.signingInfo;
        if (signingInfo == null) {
            return null;
        }
        hasMultipleSigners = signingInfo.hasMultipleSigners();
        return m14746a(hasMultipleSigners ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory());
    }

    /* renamed from: e */
    public Map m14805e() {
        HashMap hashMap = new HashMap();
        hashMap.put("sc", this.f25789a.m14652a(C2548c5.f23727l));
        hashMap.put("sc2", this.f25789a.m14652a(C2548c5.f23736m));
        hashMap.put("sc3", this.f25789a.m14652a(C2548c5.f23745n));
        hashMap.put("server_installed_at", this.f25789a.m14652a(C2548c5.f23754o));
        CollectionUtils.putStringIfValid("persisted_data", (String) this.f25789a.m14653a(C2568e5.f23994H), hashMap);
        return hashMap;
    }

    /* renamed from: a */
    public void m14802a(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        this.f25789a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25789a, ((Boolean) this.f25789a.m14652a(C2548c5.f23594V3)).booleanValue(), "DataCollector", new RunnableC6909J0(24, this, appLovinBidTokenCollectionListener)), C2609i6.b.CORE);
    }

    /* renamed from: a */
    public Map m14801a(Map map, boolean z, boolean z2) {
        HashMap hashMap = new HashMap(64);
        Map m14750a = m14750a(z);
        Map m14794H = m14794H();
        Map m14807m = m14807m();
        Map m14696m0 = this.f25789a.m14696m0();
        if (z2) {
            hashMap.put("device_info", m14750a);
            hashMap.put("app_info", m14794H);
            if (m14807m != null) {
                hashMap.put("connection_info", m14807m);
            }
            if (map != null) {
                hashMap.put("ad_info", map);
            }
            if (!CollectionUtils.isEmpty(m14696m0)) {
                hashMap.put("segments", m14696m0);
            }
        } else {
            hashMap.putAll(m14750a);
            hashMap.putAll(m14794H);
            if (m14807m != null) {
                hashMap.putAll(m14807m);
            }
            if (map != null) {
                hashMap.putAll(map);
            }
            if (!CollectionUtils.isEmpty(m14696m0)) {
                hashMap.putAll(m14696m0);
            }
        }
        hashMap.put("accept", "custom_size,launch_app,video");
        hashMap.put("format", "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.f25789a.m14647X(), hashMap);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.f25789a.m14615D(), hashMap);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.f25789a.m14652a(C2548c5.f23578T3), hashMap);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.f25789a.m14712v0()), hashMap);
        if (!((Boolean) this.f25789a.m14652a(C2548c5.f23814u5)).booleanValue()) {
            hashMap.put("sdk_key", this.f25789a.m14692k0());
        }
        CollectionUtils.putStringIfValid("connectEventKey", this.f25789a.m14703r(), hashMap);
        hashMap.putAll(m14805e());
        hashMap.put(C5626m.f40488x, UUID.randomUUID().toString());
        return hashMap;
    }

    /* renamed from: c */
    private boolean m14769c() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i = 0; i < 9; i++) {
            if (new File(m14766c(strArr[i])).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b1  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long m14771d() {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C2783m.m14771d():long");
    }

    /* renamed from: b */
    private List m14760b(PackageInfo packageInfo) {
        FeatureInfo[] featureInfoArr;
        if (packageInfo == null || (featureInfoArr = packageInfo.reqFeatures) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (FeatureInfo featureInfo : featureInfoArr) {
            arrayList.add(featureInfo.name);
        }
        return arrayList;
    }

    /* renamed from: c */
    private String m14766c(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = str.charAt(i);
            for (int i2 = 9; i2 >= 0; i2--) {
                cArr[i] = (char) (cArr[i] ^ iArr[i2]);
            }
        }
        return new String(cArr);
    }

    /* renamed from: b */
    private void m14763b(String str, int i, String str2) {
        this.f25789a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25789a, "reportAppExitInfoStackTrace", new RunnableC6535f(this, str, i, str2)), C2609i6.b.OTHER);
    }

    /* renamed from: b */
    private int m14759b(String str) {
        try {
            return Settings.Secure.getInt(this.f25791c.getContentResolver(), str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* renamed from: b */
    private boolean m14764b() {
        String str = Build.TAGS;
        return str != null && str.contains(m14766c("lz}$blpz"));
    }

    /* renamed from: a */
    private Map m14750a(boolean z) {
        Map map;
        synchronized (this.f25793e) {
            map = CollectionUtils.map(this.f25792d);
        }
        return m14748a(map, z);
    }

    /* renamed from: a */
    private void m14757a(Map map) {
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23651c4)).booleanValue() && !map.containsKey("af")) {
            map.put("af", Long.valueOf(m14771d()));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23660d4)).booleanValue() && !map.containsKey("font")) {
            map.put("font", Float.valueOf(m14786t()));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23723k4)).booleanValue() && AbstractC2817t7.m15220d(this.f25789a)) {
            AbstractC2745r8.m14009a(this.f25789a);
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23831w4)).booleanValue()) {
            AbstractC2745r8.m14012b(this.f25789a);
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23714j4)).booleanValue() && !map.containsKey("sua")) {
            map.put("sua", System.getProperty("http.agent"));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23678f4)).booleanValue() && !map.containsKey("network_restricted")) {
            map.put("network_restricted", Boolean.valueOf(m14733R()));
        }
        map.put("is_pc", Boolean.valueOf(m14734S()));
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23849y4)).booleanValue()) {
            CollectionUtils.putStringIfValid("oglv", m14797L(), map);
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23565R6)).booleanValue()) {
            CollectionUtils.putStringIfValid("dbpn", m14782o(), map);
        }
        if (!((Boolean) this.f25789a.m14652a(C2548c5.f23573S6)).booleanValue() || map.containsKey("video_decoders")) {
            return;
        }
        m14770c0();
    }

    /* renamed from: a */
    private Map m14748a(Map map, boolean z) {
        AbstractC2829v.a m14806f;
        Map map2 = CollectionUtils.map(map);
        Point m13652b = AbstractC2710p0.m13652b(this.f25791c);
        map2.put("dx", Integer.valueOf(m13652b.x));
        map2.put("dy", Integer.valueOf(m13652b.y));
        if (this.f25791c.getResources().getDisplayMetrics() != null) {
            map2.put("screen_size_in", Double.valueOf(Math.sqrt(Math.pow(m13652b.y, 2.0d) + Math.pow(m13652b.x, 2.0d)) / r5.xdpi));
        }
        map2.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.f25791c)));
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23523M4)).booleanValue()) {
            String m15198b = AbstractC2817t7.m15198b(this.f25791c);
            Map m13648a = AbstractC2710p0.m13648a(m15198b);
            if (m13648a != null) {
                map2.put("display_cutout_insets", m13648a);
            }
            Map m13658c = AbstractC2710p0.m13658c(m15198b);
            if (m13658c != null) {
                map2.put("status_bar_insets", m13658c);
            }
            Map m13654b = AbstractC2710p0.m13654b(m15198b);
            if (m13654b != null) {
                map2.put("nav_bar_insets", m13654b);
            }
        }
        if (z) {
            m14806f = (AbstractC2829v.a) f25787l.get();
            if (m14806f != null) {
                m14803a0();
            } else if (AbstractC2817t7.m15235i()) {
                m14806f = new AbstractC2829v.a();
                map2.put("inc", Boolean.TRUE);
            } else {
                m14806f = m14806f();
            }
        } else {
            m14806f = m14806f();
        }
        String m15384a = m14806f.m15384a();
        if (StringUtils.isValidString(m15384a)) {
            map2.put("idfa", m15384a);
        }
        map2.put("dnt", Boolean.valueOf(m14806f.m15390c()));
        map2.put("dnt_code", m14806f.m15389b().m15392b());
        b bVar = (b) f25788m.get();
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23482H3)).booleanValue() && bVar != null) {
            map2.put("idfv", bVar.f25799a);
            map2.put("idfv_scope", Integer.valueOf(bVar.f25800b));
        }
        Boolean m13775b = AbstractC2727q0.m13769b().m13775b(this.f25791c);
        if (m13775b != null) {
            map2.put("huc", m13775b);
        }
        Boolean m13775b2 = AbstractC2727q0.m13771c().m13775b(this.f25791c);
        if (m13775b2 != null) {
            map2.put("aru", m13775b2);
        }
        Boolean m13775b3 = AbstractC2727q0.m13764a().m13775b(this.f25791c);
        if (m13775b3 != null) {
            map2.put("dns", m13775b3);
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23602W3)).booleanValue()) {
            c m14778j = m14778j();
            CollectionUtils.putIntegerIfValid("act", Integer.valueOf(m14778j.f25801a), map2);
            CollectionUtils.putIntegerIfValid("acm", Integer.valueOf(m14778j.f25802b), map2);
            CollectionUtils.putBooleanIfValid("sowpie", m14778j.f25803c, map2);
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23669e4)).booleanValue()) {
            map2.put("mtl", Integer.valueOf(this.f25789a.m14699o0().getLastTrimMemoryLevel()));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23696h4)).booleanValue()) {
            map2.put(C5626m.f40433C, Boolean.valueOf(m14731P()));
        }
        Float m14785s = z ? (Float) this.f25797i.get() : m14785s();
        if (m14785s != null) {
            map2.put("volume", m14785s);
        }
        CollectionUtils.putBooleanIfValid("ma", m14789w(), map2);
        CollectionUtils.putBooleanIfValid("spo", m14790x(), map2);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.f25789a.m14699o0().isApplicationPaused()), map2);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.f25789a.m14699o0().getAppEnteredForegroundTimeMillis()), map2);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.f25789a.m14699o0().getAppEnteredBackgroundTimeMillis()), map2);
        CollectionUtils.putLongIfValid("abd_ms", Long.valueOf(this.f25789a.m14699o0().getTotalBackgroundDurationMillis()), map2);
        try {
            map2.put("sb", Integer.valueOf((int) ((Settings.System.getInt(this.f25791c.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)));
        } catch (Settings.SettingNotFoundException e) {
            if (C2803p.m15039a()) {
                this.f25790b.m15051a("DataCollector", "Unable to collect screen brightness", e);
            }
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23723k4)).booleanValue() && AbstractC2817t7.m15220d(this.f25789a)) {
            AbstractC2745r8.m14009a(this.f25789a);
            String m14008a = AbstractC2745r8.m14008a();
            if (StringUtils.isValidString(m14008a)) {
                map2.put(C4933c7.f34685d0, m14008a);
            }
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23831w4)).booleanValue()) {
            AbstractC2745r8.m14012b(this.f25789a);
            CollectionUtils.putIntegerIfValid("wvvc", Integer.valueOf(AbstractC2745r8.m14015d()), map2);
            CollectionUtils.putStringIfValid("wvv", AbstractC2745r8.m14014c(), map2);
            CollectionUtils.putStringIfValid("wvpn", AbstractC2745r8.m14011b(), map2);
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23618Y3)).booleanValue()) {
            try {
                map2.put(C4933c7.f34707k1, Long.valueOf(Environment.getDataDirectory().getFreeSpace()));
                map2.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));
            } catch (Throwable th) {
                map2.put(C4933c7.f34707k1, -1);
                map2.put("tds", -1);
                if (C2803p.m15039a()) {
                    this.f25790b.m15051a("DataCollector", "Unable to collect total & free space.", th);
                }
            }
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23626Z3)).booleanValue()) {
            ActivityManager.MemoryInfo m15143a = AbstractC2817t7.m15143a((ActivityManager) this.f25791c.getSystemService("activity"));
            if (m15143a != null) {
                map2.put("fm", Long.valueOf(m15143a.availMem));
                map2.put("tm", Long.valueOf(m15143a.totalMem));
                map2.put("lmt", Long.valueOf(m15143a.threshold));
                map2.put("lm", Boolean.valueOf(m15143a.lowMemory));
            } else {
                map2.put("fm", -1);
                map2.put("tm", -1);
                map2.put("lmt", -1);
            }
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23634a4)).booleanValue() && AbstractC2710p0.m13651a("android.permission.READ_PHONE_STATE", this.f25791c)) {
            map2.put("rat", Integer.valueOf(((TelephonyManager) this.f25791c.getSystemService("phone")).getDataNetworkType()));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23610X3)).booleanValue()) {
            String m14723B = m14723B();
            if (!TextUtils.isEmpty(m14723B)) {
                map2.put("so", m14723B);
            }
        }
        map2.put(BrandSafetyEvent.f40630aw, AbstractC2817t7.m15198b(this.f25791c));
        map2.put("orientation_lock", m14776h());
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23642b4)).booleanValue()) {
            map2.put("vs", Boolean.valueOf(AbstractC2817t7.m15238k()));
        }
        PowerManager powerManager = (PowerManager) this.f25791c.getSystemService("power");
        if (powerManager != null) {
            map2.put(C4933c7.f34719o1, Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23750n4)).booleanValue() && this.f25789a.m14698n0() != null) {
            map2.put("da", Float.valueOf(this.f25789a.m14698n0().m11844a()));
        }
        if (((Boolean) this.f25789a.m14652a(C2548c5.f23759o4)).booleanValue() && this.f25789a.m14698n0() != null) {
            map2.put("dm", Float.valueOf(this.f25789a.m14698n0().m11845b()));
        }
        map2.put("mute_switch", Integer.valueOf(this.f25789a.m14701q().m14542c()));
        map2.put("network", AbstractC2747s0.m14047g(this.f25789a));
        String m14783q = m14783q();
        if (StringUtils.isValidString(m14783q)) {
            map2.put("kb", m14783q);
        }
        Map m14784r = m14784r();
        if (!CollectionUtils.isEmpty(m14784r)) {
            map2.put("ds", m14784r);
        }
        return map2;
    }

    /* renamed from: a */
    private List m14746a(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(HashingHelper.SHA_256);
            for (Signature signature : signatureArr) {
                messageDigest.update(signature.toByteArray());
                arrayList.add(StringUtils.toHexString(messageDigest.digest()));
            }
            return arrayList;
        } catch (Throwable th) {
            this.f25789a.m14617E().m14057b("DataCollector", "parseSignatures", th);
            return arrayList;
        }
    }

    /* renamed from: a */
    private List m14745a(PackageInfo packageInfo) {
        InstrumentationInfo[] instrumentationInfoArr;
        if (packageInfo == null || (instrumentationInfoArr = packageInfo.instrumentation) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (InstrumentationInfo instrumentationInfo : instrumentationInfoArr) {
            HashMap hashMap = new HashMap();
            hashMap.put("name", instrumentationInfo.name);
            hashMap.put("hp", Boolean.valueOf(instrumentationInfo.handleProfiling));
            hashMap.put("ft", Boolean.valueOf(instrumentationInfo.functionalTest));
            hashMap.put("t_pa", instrumentationInfo.targetPackage);
            if (AbstractC2710p0.m13662d()) {
                hashMap.put("t_pr", instrumentationInfo.targetProcesses);
            }
            arrayList.add(hashMap);
        }
        return arrayList;
    }

    /* renamed from: a */
    private Map m14747a(Intent intent) {
        if (intent == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(5);
        hashMap.put("action", StringUtils.emptyIfNull(intent.getAction()));
        hashMap.put("data", StringUtils.emptyIfNull(intent.getDataString()));
        hashMap.put(HandleInvocationsFromAdViewer.KEY_FLAGS, Integer.valueOf(intent.getFlags()));
        ComponentName component = intent.getComponent();
        hashMap.put("component", component != null ? component.flattenToString() : "");
        Set<String> categories = intent.getCategories();
        hashMap.put("categories", categories != null ? new ArrayList(categories) : Collections.EMPTY_LIST);
        return hashMap;
    }

    /* renamed from: a */
    private String m14741a(ApplicationExitInfo applicationExitInfo, int i) {
        InputStream inputStream;
        String readLine;
        if (!this.f25789a.m14674c(C2548c5.f23515L4).contains(Integer.toString(i))) {
            Integer num = (Integer) this.f25789a.m14652a(C2548c5.f23507K4);
            if (num.intValue() > 0) {
                try {
                    inputStream = applicationExitInfo.getTraceInputStream();
                } catch (Throwable th) {
                    this.f25789a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25789a.m14635Q().m15051a("DataCollector", "Failed to obtain trace input stream from application exit info", th);
                    }
                    this.f25789a.m14617E().m14057b("DataCollector", "getTraceInputStream", th);
                    inputStream = null;
                }
                if (inputStream != null) {
                    StringBuilder sb = new StringBuilder();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                        for (int i2 = 0; i2 < num.intValue() && (readLine = bufferedReader.readLine()) != null; i2++) {
                            try {
                                sb.append(readLine);
                                sb.append('\n');
                            } finally {
                            }
                        }
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        this.f25789a.m14635Q();
                        if (C2803p.m15039a()) {
                            this.f25789a.m14635Q().m15051a("DataCollector", "Failed to read stack trace from input stream", th2);
                        }
                        this.f25789a.m14617E().m14057b("DataCollector", "readStackTraceFromInputStream", th2);
                    }
                    return sb.toString();
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14755a(String str, int i, String str2) {
        HashMap<String, String> hashMap = CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str);
        CollectionUtils.putStringIfValid("error_code", String.valueOf(i), hashMap);
        CollectionUtils.putStringIfValid("error_message", str2, hashMap);
        this.f25789a.m14617E().m12568d(C2595h2.f24271S0, hashMap);
    }

    /* renamed from: a */
    public static void m14754a(AbstractC2829v.a aVar) {
        f25787l.set(aVar);
    }

    /* renamed from: a */
    public static void m14752a(b bVar) {
        f25788m.set(bVar);
    }

    /* renamed from: a */
    public static void m14756a(String str, C2782l c2782l) {
        String m14744a = m14744a(C2782l.m14609p().getApplicationInfo().packageName, C2782l.m14609p().getPackageManager(), c2782l);
        List m14674c = c2782l.m14674c(C2548c5.f23717j7);
        if (!StringUtils.isValidString(m14744a) || m14674c.contains(m14744a)) {
            f25785j = str;
        }
    }

    /* renamed from: a */
    private boolean m14758a(String str) {
        return m14759b(str) == 1;
    }

    /* renamed from: a */
    private Map m14749a(JSONObject jSONObject, d dVar) {
        ContentResolver contentResolver = this.f25791c.getContentResolver();
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String string = JsonUtils.getString(jSONObject, next, null);
            if (StringUtils.isValidString(string)) {
                hashMap.put(next, StringUtils.emptyIfNull(m14742a(dVar, contentResolver, string)));
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private String m14742a(d dVar, ContentResolver contentResolver, String str) {
        try {
            return dVar.mo14810a(contentResolver, str);
        } catch (Throwable th) {
            this.f25789a.m14617E().m14053a("DataCollector", "retrieveSystemSettingValue", th, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, str));
            return null;
        }
    }

    /* renamed from: a */
    private String m14743a(String str, PackageManager packageManager) {
        InstallSourceInfo installSourceInfo;
        String originatingPackageName;
        if (!AbstractC2710p0.m13656b()) {
            return null;
        }
        try {
            installSourceInfo = packageManager.getInstallSourceInfo(str);
            originatingPackageName = installSourceInfo.getOriginatingPackageName();
            return originatingPackageName;
        } catch (Throwable th) {
            this.f25789a.m14617E().m14057b("DataCollector", "getOriginatingName", th);
            return null;
        }
    }

    /* renamed from: a */
    private static String m14744a(String str, PackageManager packageManager, C2782l c2782l) {
        InstallSourceInfo installSourceInfo;
        String installingPackageName;
        try {
            if (AbstractC2710p0.m13656b()) {
                installSourceInfo = packageManager.getInstallSourceInfo(str);
                installingPackageName = installSourceInfo.getInstallingPackageName();
                return installingPackageName;
            }
            return packageManager.getInstallerPackageName(str);
        } catch (Throwable th) {
            c2782l.m14617E().m14057b("DataCollector", "getInstallerName", th);
            return null;
        }
    }
}
