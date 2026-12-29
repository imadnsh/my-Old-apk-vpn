package com.safedk.android;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.app.gamebooster.BuildConfig;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.analytics.brandsafety.AbstractC5572b;
import com.safedk.android.analytics.brandsafety.BannerFinder;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5620g;
import com.safedk.android.analytics.brandsafety.C5622i;
import com.safedk.android.analytics.brandsafety.C5631r;
import com.safedk.android.analytics.brandsafety.C5637x;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.analytics.brandsafety.InterfaceC5571a;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import com.safedk.android.analytics.brandsafety.NativeFinder;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.C5649b;
import com.safedk.android.internal.C5651d;
import com.safedk.android.internal.DeviceData;
import com.safedk.android.utils.C5668j;
import com.safedk.android.utils.C5670l;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.Api;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SafeDK {

    /* renamed from: a */
    public static final String f38535a = "com.safedk";

    /* renamed from: c */
    private static final String f38537c = "SafeDKMain";

    /* renamed from: d */
    private static final String f38538d = "SafeDK";

    /* renamed from: e */
    private static final String f38539e = "https://config.safedk.com/";

    /* renamed from: f */
    private static final String f38540f = "com.safedk.AppID";

    /* renamed from: g */
    private static final String f38541g = "com.safedk.ConfigPrefix";

    /* renamed from: h */
    private static final String f38542h = "com.safedk.APIPrefix";

    /* renamed from: i */
    private static final String f38543i = "com.safedk.DebugMode";

    /* renamed from: j */
    private static final String f38544j = "com.safedk.MaximumStatsSetSize";

    /* renamed from: k */
    private static final String f38545k = "com.safedk.AggregationThreshold";

    /* renamed from: m */
    private static final boolean f38547m = false;

    /* renamed from: n */
    private static int f38548n;

    /* renamed from: o */
    private static boolean f38549o;

    /* renamed from: q */
    private static boolean f38550q;

    /* renamed from: p */
    private boolean f38554p;

    /* renamed from: s */
    private final Context f38555s;

    /* renamed from: v */
    private String f38556v;

    /* renamed from: w */
    private DeviceData f38557w;

    /* renamed from: x */
    private final Map<BrandSafetyUtils.AdType, AbstractC5572b> f38558x;

    /* renamed from: y */
    private C5668j f38559y;

    /* renamed from: z */
    private final AtomicBoolean f38560z;

    /* renamed from: l */
    private static final List<String> f38546l = Arrays.asList("com.android.vending", "com.amazon.venezia", "com.sec.android.app.samsungapps");

    /* renamed from: r */
    private static SafeDK f38551r = null;

    /* renamed from: t */
    private static final C5651d f38552t = new C5651d();

    /* renamed from: u */
    private static final AtomicBoolean f38553u = new AtomicBoolean(false);

    /* renamed from: A */
    private static final AtomicBoolean f38531A = new AtomicBoolean(false);

    /* renamed from: B */
    private static final AtomicBoolean f38532B = new AtomicBoolean(false);

    /* renamed from: C */
    private static Boolean f38533C = false;

    /* renamed from: D */
    private static Boolean f38534D = false;

    /* renamed from: b */
    static final ExecutorService f38536b = Executors.newFixedThreadPool(2);

    public static String getSdkKey() {
        return BuildConfig.APPLOVIN_SDK_KEY;
    }

    /* renamed from: a */
    public static boolean m25064a() {
        return f38550q;
    }

    /* renamed from: b */
    public static boolean m25080b() {
        return f38553u.get();
    }

    private SafeDK(Context context) {
        this.f38556v = null;
        this.f38558x = new HashMap();
        this.f38560z = new AtomicBoolean(false);
        Logger.m26788d(f38537c, "SafeDK ctor started");
        this.f38555s = context;
        AppLovinBridge.init(context);
        Logger.m26788d(f38537c, "LifecycleManager initialized : ", C5649b.getInstance());
        if (m25129c()) {
            Logger.m26788d(f38537c, "Before reading shared prefs");
            this.f38557w = new DeviceData(context, this.f38559y);
        }
    }

    /* renamed from: c */
    public boolean m25129c() {
        try {
            synchronized (f38534D) {
                if (!f38534D.booleanValue() && f38531A != null && !f38531A.get()) {
                    Logger.m26788d(f38537c, "loading config from prefs");
                    this.f38559y = new C5668j(this.f38555s.getSharedPreferences("SafeDKToggles", 0), false);
                }
                f38534D = true;
            }
        } catch (IllegalStateException e) {
            Logger.m26788d(f38537c, "IllegalStateException caught during loading of configuration from prefs, device may be locked", e);
        } catch (Throwable th) {
            Logger.m26788d(f38537c, "Exception during loading of configuration from prefs : ", th.getMessage(), th);
        }
        return f38534D.booleanValue();
    }

    /* renamed from: ak */
    private void m25070ak() {
        try {
            ApplicationInfo applicationInfo = this.f38555s.getPackageManager().getApplicationInfo(this.f38555s.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                m25061a(applicationInfo);
                m25077b(applicationInfo);
                m25082c(applicationInfo);
                m25085d(applicationInfo);
                return;
            }
            Logger.m26790e(f38537c, "SafeDK meta data is missing from manifest file");
        } catch (PackageManager.NameNotFoundException e) {
            Logger.m26788d(f38537c, "Couldn't get application's meta data");
        }
    }

    /* renamed from: a */
    private void m25061a(ApplicationInfo applicationInfo) {
        try {
            try {
                PackageInfo packageInfo = this.f38555s.getPackageManager().getPackageInfo(this.f38555s.getPackageName(), 0);
                Logger.m26788d(f38537c, "package is: ", packageInfo.packageName, ", Installer Package Name is ", this.f38555s.getPackageManager().getInstallerPackageName(packageInfo.packageName));
                f38550q = f38546l.contains(this.f38555s.getPackageManager().getInstallerPackageName(packageInfo.packageName));
                f38549o = (applicationInfo.flags & 2) != 0;
                Uri.Builder appendQueryParameter = new Uri.Builder().appendPath("apps").appendPath("cfg").appendPath(extractAppIdentifier(applicationInfo.metaData)).appendPath(String.valueOf(packageInfo.versionCode)).appendQueryParameter(C5126m4.i.f35951X, String.valueOf(f38550q));
                if (f38550q) {
                    appendQueryParameter = appendQueryParameter.appendQueryParameter("versionName", packageInfo.versionName);
                }
                String uri = appendQueryParameter.build().toString();
                String extractUrlPrefix = extractUrlPrefix(applicationInfo.metaData);
                if (extractUrlPrefix != null && !extractUrlPrefix.isEmpty()) {
                    Logger.m26788d(f38537c, "apiURL Value from manifest is ", extractUrlPrefix, ". Setting new edge urls");
                    AppLovinBridge.receiveEdgeUrls(extractUrlPrefix, extractUrlPrefix);
                } else {
                    Logger.m26788d(f38537c, "no apiURL Value in manifest");
                }
                f38548n = packageInfo.versionCode;
                String string = applicationInfo.metaData.getString(f38541g);
                if (string == null) {
                    String str = getDefaultConfig() + uri;
                } else {
                    if (!string.endsWith(File.separator)) {
                        string = string + File.separator;
                    }
                    if (uri.startsWith(File.separator)) {
                        uri = uri.substring(1);
                    }
                    Logger.m26788d(f38537c, "basePrefix != null, configUrl:", string + uri);
                }
            } catch (PackageManager.NameNotFoundException e) {
                Logger.m26788d(f38537c, "Bad URL; won't update toggles");
            }
        } catch (Throwable th) {
            Logger.m26790e(f38537c, "Caught exception", th);
            new CrashReporter().caughtException(th);
        }
    }

    private static String extractAppIdentifier(Bundle metaData) {
        return metaData.getString(f38540f);
    }

    private static String extractUrlPrefix(Bundle metaData) {
        return metaData.getString(f38542h, "https://edge.safedk.com");
    }

    private static String getDefaultConfig() {
        return f38539e;
    }

    public static String getProguardMD5() {
        return "";
    }

    /* renamed from: b */
    private void m25077b(ApplicationInfo applicationInfo) {
        boolean z = false;
        if (f38552t.m26691G() && (applicationInfo.metaData.getBoolean(f38543i, false) || m25075ap())) {
            z = true;
        }
        Logger.setDebugMode(z);
    }

    /* renamed from: d */
    public boolean m25131d() {
        try {
            ApplicationInfo applicationInfo = SafeDKApplication.getAppContext().getPackageManager().getApplicationInfo(this.f38555s.getPackageName(), 128);
            if (f38552t.m26691G()) {
                return applicationInfo.metaData.getBoolean(f38543i, false) || m25075ap();
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    /* renamed from: c */
    private void m25082c(ApplicationInfo applicationInfo) {
        f38552t.m26708a(applicationInfo.metaData.getInt(f38544j, 5000));
    }

    /* renamed from: d */
    private void m25085d(ApplicationInfo applicationInfo) {
        f38552t.m26712b(applicationInfo.metaData.getInt(f38545k, 500));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: al */
    public void m25071al() {
        if (this.f38559y != null) {
            this.f38556v = UUID.randomUUID().toString();
            this.f38559y.m26888a(this.f38556v);
        }
    }

    /* renamed from: a */
    public static void m25060a(final Context context, final Application application) {
        Logger.m26788d(f38537c, "start started");
        C5670l.m26938a(f38536b, new Runnable() { // from class: com.safedk.android.SafeDK.1
            @Override // java.lang.Runnable
            public void run() {
                if (SafeDK.f38551r == null) {
                    DetectTouchUtils.m25467a();
                    SafeDK unused = SafeDK.f38551r = new SafeDK(context);
                    SafeDK.f38551r.m25076aq();
                    SafeDK.f38551r.m25119a(false);
                    SafeDK.f38551r.m25079b(true);
                } else {
                    Logger.m26788d(SafeDK.f38537c, "SafeDK already started");
                }
                SafeDK.m25059a(application);
            }
        });
    }

    /* renamed from: a */
    public static void m25059a(Application application) {
        if (getInstance() != null && getInstance().m25143p() && Build.VERSION.SDK_INT >= 14) {
            application.registerActivityLifecycleCallbacks(C5649b.getInstance());
            Logger.m26788d(f38537c, "registerActivityLifecycleCallbacks finished, application = ", application);
        }
    }

    /* renamed from: am */
    private void m25072am() {
        try {
            if (!f38532B.get() && this.f38559y != null) {
                String m26903o = this.f38559y.m26903o();
                Logger.m26788d(f38537c, "setIsFirstSession Current safedk version : ", C5507a.f38566a, " , stored version is ", m26903o);
                if (m26903o == null || !C5507a.f38566a.equals(m26903o)) {
                    Logger.m26788d(f38537c, "setIsFirstSession setting is_first_session to true");
                    this.f38554p = true;
                    this.f38559y.m26891c(C5507a.f38566a);
                }
                f38532B.set(true);
                return;
            }
            Logger.m26788d(f38537c, "setIsFirstSession already executed, value is ", Boolean.valueOf(this.f38554p));
        } catch (Throwable th) {
            Logger.m26788d(f38537c, "setIsFirstSession Exception : ", th.getMessage(), th);
        }
    }

    /* renamed from: e */
    public boolean m25133e() {
        return this.f38554p;
    }

    public static SafeDK getInstance() {
        return f38551r;
    }

    /* renamed from: f */
    public int m25134f() {
        return f38552t.m26707a();
    }

    /* renamed from: a */
    public void m25115a(int i) {
        f38552t.f40982K = i;
    }

    /* renamed from: g */
    public int m25135g() {
        return f38552t.m26711b();
    }

    /* renamed from: h */
    public int m25136h() {
        return f38552t.m26714c();
    }

    /* renamed from: i */
    public boolean m25137i() {
        return f38552t.m26715d();
    }

    /* renamed from: an */
    private void m25073an() {
        synchronized (this.f38558x) {
            if (!this.f38558x.containsKey(BrandSafetyUtils.AdType.INTERSTITIAL)) {
                this.f38558x.put(BrandSafetyUtils.AdType.INTERSTITIAL, new InterstitialFinder());
            }
            if (!this.f38558x.containsKey(BrandSafetyUtils.AdType.BANNER) && m25144q()) {
                this.f38558x.put(BrandSafetyUtils.AdType.BANNER, new BannerFinder(getInstance().m25112Y()));
                if (Logger.getDebugMode()) {
                    try {
                        Class.forName("com.safedk.android.analytics.brandsafety.shakemenu.ShakeMenuManager");
                    } catch (ClassNotFoundException e) {
                    } catch (Exception e2) {
                    }
                }
            }
            if (!this.f38558x.containsKey(BrandSafetyUtils.AdType.MREC) && m25144q()) {
                this.f38558x.put(BrandSafetyUtils.AdType.MREC, new C5631r(getInstance().m25112Y()));
            }
            if (!this.f38558x.containsKey(BrandSafetyUtils.AdType.NATIVE)) {
                this.f38558x.put(BrandSafetyUtils.AdType.NATIVE, new NativeFinder(getInstance().m25112Y()));
            }
        }
    }

    /* renamed from: j */
    public void m25138j() {
        f38531A.set(true);
        CreativeInfoManager.m25926d();
        m25074ao();
        m25072am();
        Logger.m26788d(f38537c, "Loading singletons");
        C5620g.m26478a();
        FileUploadManager.m25472a();
        C5622i.m26487a();
        m25073an();
        this.f38560z.set(true);
    }

    /* renamed from: k */
    public void m25139k() {
        if (StatsCollector.m25205b()) {
            synchronized (this.f38558x) {
                for (AbstractC5572b abstractC5572b : this.f38558x.values()) {
                    if (abstractC5572b.m25704d() > 0) {
                        abstractC5572b.m25707e();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m25120a(boolean z, boolean z2) {
        try {
            if (f38552t.m26691G()) {
                Logger.m26792i("SafeDK", "SafeDK Device ID: ", f38551r.f38556v, ", SafeDK version: ", getVersion(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            }
            if (f38551r == null) {
                Logger.m26788d(f38537c, "instance is null, existing");
                return;
            }
            f38551r.m25079b(false);
            if (!f38552t.m26691G()) {
                Logger.m26788d(f38537c, "SafeDK is disabled.");
                Logger.setDebugMode(false);
                C5649b.getInstance().clearBackgroundForegroundListeners();
                return;
            }
            m25070ak();
            if (m25075ap()) {
                Logger.setDebugMode(true);
            }
            Logger.m26788d(f38537c, "Configuration download completed, configurationDownloadedSuccessfully=", Boolean.valueOf(z), ", isMaxProcess ", Boolean.valueOf(z2), ", isActive ", Boolean.valueOf(f38552t.m26691G()), ", packageId = ", getInstance().m25140m().getPackageName());
            if (f38552t.m26691G() && z2 && !f38531A.get()) {
                f38531A.set(true);
                CreativeInfoManager.m25926d();
                CreativeInfoManager.m25906b();
                m25074ao();
                Logger.m26788d(f38537c, "Will attempt to load events from storage");
                if (StatsCollector.m25206c() != null) {
                    StatsCollector.m25206c().m25219d();
                }
                if (!z) {
                    m25072am();
                }
                m25072am();
                Logger.m26788d(f38537c, "Loading singletons");
                C5620g.m26478a();
                FileUploadManager.m25472a();
                C5622i.m26487a();
                C5637x.m26572a();
                m25073an();
            }
            this.f38560z.set(true);
        } catch (Throwable th) {
            Logger.m26790e(f38537c, "Exception handling configuration event", th);
        }
    }

    /* renamed from: ao */
    private static void m25074ao() {
        if (!f38553u.get()) {
            Logger.m26788d(f38537c, "Starting reporter thread");
            StatsCollector.m25200a(true);
            int m26693I = f38552t.m26693I();
            int m26696L = f38552t.m26696L();
            StatsReporter.m25225a();
            StatsCollector.m25206c().m25213a(m26693I, C5649b.getInstance().isInBackground(), m26696L, StatsReporter.m25226b());
            StatsCollector.m25200a(false);
            StatsCollector.m25204b(getInstance().m25146s());
            f38553u.set(true);
            Logger.m26788d(f38537c, "Reporter thread started");
            return;
        }
        Logger.m26788d(f38537c, "Reporter thread already initialized, skipping");
    }

    /* renamed from: a */
    public void m25117a(Bundle bundle, boolean z) {
        Logger.m26788d(f38537c, "Updating configuration");
        boolean m26710a = f38552t.m26710a(bundle, true);
        if (m26710a) {
            m25062a(bundle);
        }
        m25120a(m26710a, z);
    }

    /* renamed from: a */
    private void m25062a(Bundle bundle) {
        if (this.f38559y != null) {
            Logger.m26788d(f38537c, "Writing to shared preferences: ", bundle.toString());
            this.f38559y.m26887a(bundle);
        }
    }

    /* renamed from: l */
    public static int m25087l() {
        return f38548n;
    }

    /* renamed from: m */
    public Context m25140m() {
        return this.f38555s;
    }

    /* renamed from: n */
    public boolean m25141n() {
        return f38552t.m26692H() || m25075ap();
    }

    /* renamed from: o */
    public boolean m25142o() {
        return f38549o;
    }

    /* renamed from: p */
    public boolean m25143p() {
        return f38552t.m26691G();
    }

    /* renamed from: q */
    public boolean m25144q() {
        return f38552t.m26734w();
    }

    /* renamed from: r */
    public boolean m25145r() {
        return f38552t.m26735x();
    }

    /* renamed from: s */
    public boolean m25146s() {
        return !m25147t() && f38552t.m26691G();
    }

    /* renamed from: t */
    public boolean m25147t() {
        if (this.f38559y == null) {
            return true;
        }
        return this.f38559y.m26889b();
    }

    /* renamed from: ap */
    private boolean m25075ap() {
        try {
            Set<String> m26700P = f38552t.m26700P();
            if (!m26700P.contains("*")) {
                if (!m26700P.contains(this.f38556v)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            Logger.m26790e(f38537c, "Caught exception", th);
            new CrashReporter().caughtException(th);
            return false;
        }
    }

    /* renamed from: u */
    public static boolean m25088u() {
        return f38552t.m26695K();
    }

    /* renamed from: v */
    public List<String> m25148v() {
        return f38552t.m26736y();
    }

    /* renamed from: w */
    public List<String> m25149w() {
        return f38552t.m26737z();
    }

    /* renamed from: x */
    public DeviceData m25150x() {
        return this.f38557w;
    }

    /* renamed from: y */
    public Set<AbstractC5572b> m25151y() {
        return new HashSet(this.f38558x.values());
    }

    /* renamed from: a */
    public InterfaceC5571a m25114a(BrandSafetyUtils.AdType adType) {
        return this.f38558x.get(adType);
    }

    /* renamed from: z */
    public InterstitialFinder m25152z() {
        return (InterstitialFinder) m25114a(BrandSafetyUtils.AdType.INTERSTITIAL);
    }

    /* renamed from: A */
    public BannerFinder m25089A() {
        return (BannerFinder) m25114a(BrandSafetyUtils.AdType.BANNER);
    }

    /* renamed from: B */
    public C5631r m25090B() {
        return (C5631r) m25114a(BrandSafetyUtils.AdType.MREC);
    }

    /* renamed from: C */
    public NativeFinder m25091C() {
        return (NativeFinder) m25114a(BrandSafetyUtils.AdType.NATIVE);
    }

    /* renamed from: D */
    public int m25092D() {
        return f38552t.m26716e();
    }

    /* renamed from: E */
    public int m25093E() {
        return f38552t.m26717f();
    }

    /* renamed from: F */
    public float m25094F() {
        return f38552t.m26718g();
    }

    /* renamed from: G */
    public float m25095G() {
        return f38552t.m26719h();
    }

    /* renamed from: H */
    public float m25096H() {
        return f38552t.m26720i();
    }

    /* renamed from: I */
    public boolean m25097I() {
        return f38552t.m26721j();
    }

    /* renamed from: J */
    public int m25098J() {
        return f38552t.m26722k();
    }

    /* renamed from: K */
    public long m25099K() {
        return f38552t.m26723l();
    }

    /* renamed from: L */
    public int m25100L() {
        return f38552t.m26724m();
    }

    /* renamed from: M */
    public int m25101M() {
        return f38552t.m26725n();
    }

    /* renamed from: N */
    public int m25102N() {
        return f38552t.m26727p();
    }

    /* renamed from: O */
    public boolean m25103O() {
        return f38552t.m26728q();
    }

    /* renamed from: P */
    public boolean m25104P() {
        return f38552t.m26726o();
    }

    /* renamed from: Q */
    public boolean m25105Q() {
        return f38552t.m26703S();
    }

    /* renamed from: a */
    public void m25119a(final boolean z) {
        try {
            C5670l.m26938a(f38536b, new Runnable() { // from class: com.safedk.android.SafeDK.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Logger.m26788d(SafeDK.f38537c, "Reading configuration from shared preferences, isMaxProcess = ", Boolean.valueOf(z));
                        if (SafeDK.this.f38559y != null) {
                            SafeDK.this.f38556v = SafeDK.this.f38559y.m26884a();
                            if (SafeDK.this.f38556v == null) {
                                SafeDK.this.m25071al();
                            }
                            Bundle m26893e = SafeDK.this.f38559y.m26893e();
                            Logger.m26788d(SafeDK.f38537c, "configurationBundle loaded : ", m26893e.toString());
                            if (m26893e != null && !m26893e.isEmpty()) {
                                Logger.m26788d(SafeDK.f38537c, "Parsing configuration from shared preferences");
                                SafeDK.f38552t.m26710a(m26893e, false);
                            } else {
                                Logger.m26788d(SafeDK.f38537c, "Configuration bundle from storage is empty");
                            }
                            SafeDK.this.m25120a(false, z);
                        }
                    } catch (Throwable th) {
                        Logger.m26790e(SafeDK.f38537c, th.getMessage(), th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.m26790e(f38537c, "Caught exception", th);
            new CrashReporter().caughtException(th);
        }
    }

    /* renamed from: a */
    public void m25116a(Activity activity) {
        Logger.m26788d(f38537c, "Starting interstitial finder in activity ", activity.getClass().getName());
        synchronized (this.f38558x) {
            for (AbstractC5572b abstractC5572b : this.f38558x.values()) {
                if (abstractC5572b != null) {
                    switch (abstractC5572b.mo25666a()) {
                        case INTERSTITIAL:
                            ((InterstitialFinder) abstractC5572b).m25595c(activity);
                            break;
                        case BANNER:
                        case NATIVE:
                            abstractC5572b.mo25324b();
                            break;
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public void m25127b(Activity activity) {
        Logger.m26788d(f38537c, "Stopping interstitial finder in activity ", activity.getClass().getName());
        synchronized (this.f38558x) {
            for (AbstractC5572b abstractC5572b : this.f38558x.values()) {
                if (abstractC5572b != null) {
                    if (abstractC5572b.mo25666a() == BrandSafetyUtils.AdType.INTERSTITIAL) {
                        ((InterstitialFinder) abstractC5572b).m25598e(activity);
                    } else {
                        abstractC5572b.mo25329c();
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public void m25128c(Activity activity) {
        Logger.m26788d(f38537c, "Starting redirect monitoring in activity ", activity.getClass().getName());
        BannerFinder bannerFinder = (BannerFinder) m25114a(BrandSafetyUtils.AdType.BANNER);
        if (bannerFinder != null) {
            bannerFinder.m25330c(activity);
        }
    }

    /* renamed from: a */
    public void m25118a(String str) {
        synchronized (this.f38558x) {
            for (AbstractC5572b abstractC5572b : this.f38558x.values()) {
                if (abstractC5572b != null) {
                    abstractC5572b.mo25332e(str);
                }
            }
        }
    }

    /* renamed from: d */
    public void m25130d(Activity activity) {
        if (m25143p()) {
            Logger.m26788d(f38537c, "onForegroundActivity ", activity.getClass().getName());
            if (getInstance().m25129c() && this.f38557w == null) {
                Logger.m26788d(f38537c, "Before reading shared prefs");
                this.f38557w = new DeviceData(this.f38555s, this.f38559y);
            }
        }
    }

    /* renamed from: e */
    public void m25132e(Activity activity) {
        if (m25143p()) {
            Logger.m26788d(f38537c, "onBackgroundActivity ", activity.getClass().getName());
        }
    }

    /* renamed from: b */
    public String m25126b(String str) {
        String str2;
        JSONObject jSONObject;
        if (this.f38559y == null) {
            return null;
        }
        Logger.m26788d(f38537c, "getSdkVersion getSdkVersion: ", str);
        JSONObject m26898j = this.f38559y.m26898j();
        if (m26898j != null) {
            Logger.m26788d(f38537c, "getSdkVersion sdkVersionsJson=", m26898j.toString());
        }
        try {
            jSONObject = m26898j.getJSONObject(str);
        } catch (Throwable th) {
            str2 = null;
        }
        if (jSONObject == null) {
            Logger.m26788d(f38537c, "getSdkVersion sdkData is null");
            return null;
        }
        Logger.m26788d(f38537c, "getSdkVersion sdkData : ", jSONObject.toString());
        str2 = jSONObject.getString("sdk_version");
        try {
            Logger.m26788d(f38537c, "getSdkVersion version : ", str2);
        } catch (Throwable th2) {
        }
        Logger.m26788d(f38537c, "return sdk version: ", str2);
        return str2;
    }

    /* renamed from: R */
    public JSONObject m25106R() {
        if (this.f38559y == null) {
            return null;
        }
        return this.f38559y.m26898j();
    }

    @Api
    public String getUserId() {
        return this.f38556v;
    }

    public static String getVersion() {
        return C5507a.f38566a;
    }

    /* renamed from: S */
    public static boolean m25056S() {
        return C5507a.f38566a.contains("rc");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m25079b(boolean z) {
        boolean m25146s = m25146s();
        Logger.m26788d(f38537c, "notifyMonitorUserActivityUpdate shouldMonitorUser is ", Boolean.valueOf(m25146s));
        CreativeInfoManager.m25900a(m25146s);
        C5649b.setActiveMode(m25146s);
        C5622i.m26493a(m25146s);
        if (z && !m25146s()) {
            synchronized (this.f38558x) {
                for (AbstractC5572b abstractC5572b : this.f38558x.values()) {
                    if (abstractC5572b != null) {
                        abstractC5572b.mo25314a((String) null);
                    }
                }
                this.f38558x.clear();
            }
        }
    }

    /* renamed from: T */
    public long m25107T() {
        return f38552t.m26704T();
    }

    /* renamed from: U */
    public int m25108U() {
        return f38552t.m26705U();
    }

    /* renamed from: V */
    public ArrayList<String> m25109V() {
        return f38552t.m26706V();
    }

    /* renamed from: W */
    public float m25110W() {
        return f38552t.m26729r();
    }

    /* renamed from: X */
    public float m25111X() {
        return f38552t.m26730s();
    }

    /* renamed from: Y */
    public int m25112Y() {
        return f38552t.m26731t();
    }

    /* renamed from: Z */
    public int m25113Z() {
        return f38552t.m26732u();
    }

    /* renamed from: aa */
    public int m25121aa() {
        return f38552t.m26733v();
    }

    /* renamed from: ab */
    public static boolean m25065ab() {
        return f38533C.booleanValue();
    }

    /* renamed from: ac */
    public static void m25066ac() {
        Logger.m26788d(f38537c, "setMaxInitialized started");
        f38533C = true;
        if (!m25080b()) {
            m25074ao();
        }
    }

    /* renamed from: ad */
    public static boolean m25067ad() {
        boolean z = f38551r != null && f38552t != null && f38552t.m26691G() && f38533C.booleanValue();
        if (!z) {
            Logger.m26788d(f38537c, "isSafeDKFullyInitialized returned false , instance = ", f38551r, ",config = ", f38552t, ", config.isActive() = ", Boolean.valueOf(f38552t.m26691G()), ", SafeDK.isMaxInitialized = ", f38533C);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aq */
    public void m25076aq() {
        for (BrandSafetyUtils.AdType adType : BrandSafetyUtils.AdType.values()) {
            m25083c(adType.toString());
        }
        m25083c("Files");
    }

    /* renamed from: c */
    private void m25083c(String str) {
        File dir = m25140m().getDir("SafeDK_" + str, 0);
        if (dir.exists() && dir.isDirectory()) {
            File file = new File(m25122ae() + str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File[] listFiles = dir.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    file2.renameTo(new File(file, file2.getName()));
                }
            }
            dir.delete();
        }
    }

    /* renamed from: ae */
    public String m25122ae() {
        return m25140m().getFilesDir() + File.separator + "safedk" + File.separator;
    }

    /* renamed from: af */
    public String m25123af() {
        return m25122ae() + "video_frame" + File.separator;
    }

    /* renamed from: ag */
    public String m25124ag() {
        return m25123af() + "videos" + File.separator;
    }

    /* renamed from: ah */
    public String m25125ah() {
        return m25123af() + "images" + File.separator;
    }
}
