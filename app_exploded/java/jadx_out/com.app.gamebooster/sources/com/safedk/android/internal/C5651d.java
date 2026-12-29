package com.safedk.android.internal;

import android.os.Bundle;
import com.ironsource.C5125m3;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.C5601b;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.internal.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5651d {

    /* renamed from: A */
    public static final String f40887A = "disableWebViewTracking";

    /* renamed from: B */
    public static final String f40888B = "imageMimeTypesList";

    /* renamed from: C */
    public static final String f40889C = "videoMimeTypesList";

    /* renamed from: D */
    public static final String f40890D = "audioMimeTypesList";

    /* renamed from: E */
    public static final String f40891E = "maxBannerUniformPixelsPercentageToStopSampling";

    /* renamed from: F */
    public static final String f40892F = "minBannerUniformPixelsPercentageForUniformImage";

    /* renamed from: G */
    public static final String f40893G = "maxAttemptsToCaptureBannerImage";

    /* renamed from: H */
    public static final String f40894H = "bannerImageSamplingInterval";

    /* renamed from: I */
    public static final String f40895I = "bannerDimensionsMaxSize";

    /* renamed from: J */
    public static final String f40896J = "isBannersEnabled";

    /* renamed from: L */
    public static final String f40897L = "https://edge.safedk.com";

    /* renamed from: M */
    public static final String f40898M = "https://edge.safedk.com";

    /* renamed from: N */
    public static final long f40899N = 1200000;

    /* renamed from: O */
    public static final int f40900O = 20;

    /* renamed from: P */
    public static final String f40901P = "apng;bmp;gif;x-icon;x-icon;png;svg+xml;tiff";

    /* renamed from: Q */
    public static final String f40902Q = "wave;wav;x-wav;x-pn-wav;webm;ogg;";

    /* renamed from: R */
    public static final String f40903R = "webViewAnalysisIntervals";

    /* renamed from: S */
    public static final String f40904S = "webViewVideoObserverIntervals";

    /* renamed from: V */
    public static final String f40907V = "bannersWebViewAnalysisIntervals";

    /* renamed from: a */
    public static final int f40912a = 300;

    /* renamed from: aH */
    private static final int f40913aH = 8192;

    /* renamed from: aJ */
    private static final int f40914aJ = 540;

    /* renamed from: aL */
    private static final float f40915aL = 2.5f;

    /* renamed from: aN */
    private static final float f40916aN = 40.0f;

    /* renamed from: aP */
    private static final float f40917aP = 90.0f;

    /* renamed from: aR */
    private static final int f40918aR = 5;

    /* renamed from: aT */
    private static final int f40919aT = 25000;

    /* renamed from: aV */
    private static final boolean f40920aV = false;

    /* renamed from: aX */
    private static final int f40921aX = 10000;

    /* renamed from: aZ */
    private static final int f40922aZ = 15000;

    /* renamed from: ab */
    public static final String f40924ab = "webViewMergeNetworkResources";

    /* renamed from: ac */
    private static final String f40925ac = "SafeDKConfiguration";

    /* renamed from: ad */
    private static final String f40926ad = "settings";

    /* renamed from: ae */
    private static final String f40927ae = "android";

    /* renamed from: af */
    private static final String f40928af = "images";

    /* renamed from: ag */
    private static final String f40929ag = "banners";

    /* renamed from: ah */
    private static final String f40930ah = "adCaching";

    /* renamed from: ai */
    private static final String f40931ai = "general";

    /* renamed from: aj */
    private static final String f40932aj = "timers";

    /* renamed from: ak */
    private static final String f40933ak = "redirectClickTimeout";

    /* renamed from: al */
    private static final String f40934al = "sdkSpecificMinUniformPixelsPercentageForUniformImage";

    /* renamed from: am */
    private static final String f40935am = "sdkSpecificCachedCIMaxAge";

    /* renamed from: an */
    private static final String f40936an = "sdkSpecificCachedCIExpiration";

    /* renamed from: ao */
    private static final String f40937ao = "handleSVForPC";

    /* renamed from: ap */
    private static final int f40938ap = 30000;

    /* renamed from: aq */
    private static final int f40939aq = 30000;

    /* renamed from: ar */
    private static final int f40940ar = 15000;

    /* renamed from: b */
    public static final int f40941b = 5000;

    /* renamed from: bA */
    private static final boolean f40942bA = true;

    /* renamed from: bC */
    private static final boolean f40943bC = true;

    /* renamed from: bG */
    private static final boolean f40944bG = true;

    /* renamed from: bI */
    private static final String f40945bI = "maxFileItemsToStoreOnDevice";

    /* renamed from: bJ */
    private static final int f40946bJ = 40;

    /* renamed from: bL */
    private static final String f40948bL = "mur";

    /* renamed from: bb */
    private static final int f40950bb = 15000;

    /* renamed from: bd */
    private static final boolean f40951bd = true;

    /* renamed from: bn */
    private static final int f40952bn = 100;

    /* renamed from: bq */
    private static final float f40953bq = 40.0f;

    /* renamed from: bs */
    private static final float f40954bs = 90.0f;

    /* renamed from: bu */
    private static final int f40955bu = 5;

    /* renamed from: bw */
    private static final int f40956bw = 2;

    /* renamed from: by */
    private static final int f40957by = 480;

    /* renamed from: c */
    public static final int f40958c = 500;

    /* renamed from: d */
    public static final String f40959d = "minValidImageSize";

    /* renamed from: e */
    public static final String f40960e = "interstitialDimensionsMaxSize";

    /* renamed from: f */
    public static final String f40961f = "idsf";

    /* renamed from: g */
    public static final String f40962g = "maxUniformPixelsPercentageToStopSampling";

    /* renamed from: h */
    public static final String f40963h = "maxImagesToStoreOnDevice";

    /* renamed from: i */
    public static final String f40964i = "minImageSizeToStopSampling";

    /* renamed from: j */
    public static final String f40965j = "minUniformPixelsPercentageForUniformImage";

    /* renamed from: k */
    public static final String f40966k = "awsUploadTimeout";

    /* renamed from: l */
    public static final String f40967l = "resolveUrlTimeout";

    /* renamed from: m */
    public static final String f40968m = "clickValidityTimeout";

    /* renamed from: n */
    public static final String f40969n = "interstitialActivitiesToInclude";

    /* renamed from: o */
    public static final String f40970o = "interstitialActivitiesToExclude";

    /* renamed from: p */
    public static final String f40971p = "edgeServerUrl";

    /* renamed from: q */
    public static final String f40972q = "backupEdgeServerUrl";

    /* renamed from: r */
    public static final String f40973r = "devicesWithDebugLog";

    /* renamed from: s */
    public static final String f40974s = "cachedCreativeInfoMaxAge";

    /* renamed from: t */
    public static final String f40975t = "cachedMaxNumberOfItems";

    /* renamed from: u */
    public static final String f40976u = "cachedNumberOfItemsThreshold";

    /* renamed from: v */
    public static final String f40977v = "cacheSupportingSdkUUIDs";

    /* renamed from: w */
    public static final String f40978w = "safeDKDeactivation";

    /* renamed from: x */
    public static final String f40979x = "activePercentage";

    /* renamed from: y */
    public static final String f40980y = "deactivated";

    /* renamed from: z */
    public static final String f40981z = "alwaysTakeScreenshot";

    /* renamed from: T */
    public static final List<Integer> f40905T = Arrays.asList(0, 2, 4, 8, 16, 32, 64);

    /* renamed from: U */
    public static List<Integer> f40906U = f40905T;

    /* renamed from: W */
    public static final List<Integer> f40908W = Arrays.asList(0, 2, 4, 8, 16, 32, 64);

    /* renamed from: X */
    public static List<Integer> f40909X = f40908W;

    /* renamed from: Y */
    public static final List<Integer> f40910Y = Arrays.asList(0, 2, 4, 8, 16, 32, 64);

    /* renamed from: Z */
    public static List<Integer> f40911Z = f40905T;

    /* renamed from: aa */
    public static List<Integer> f40923aa = f40910Y;

    /* renamed from: bK */
    private static int f40947bK = 40;

    /* renamed from: bM */
    private static boolean f40949bM = false;

    /* renamed from: as */
    private boolean f40999as = false;

    /* renamed from: at */
    private int f41000at = f40912a;

    /* renamed from: au */
    private boolean f41001au = false;

    /* renamed from: av */
    private int f41002av = 5000;

    /* renamed from: aw */
    private int f41003aw = 500;

    /* renamed from: K */
    public int f40982K = 30000;

    /* renamed from: ax */
    private int f41004ax = 30000;

    /* renamed from: ay */
    private int f41005ay = 15000;

    /* renamed from: az */
    private boolean f41006az = false;

    /* renamed from: aA */
    private boolean f40983aA = true;

    /* renamed from: aB */
    private boolean f40984aB = false;

    /* renamed from: aC */
    private boolean f40985aC = false;

    /* renamed from: aD */
    private JSONObject f40986aD = new JSONObject();

    /* renamed from: aE */
    private JSONObject f40987aE = new JSONObject();

    /* renamed from: aF */
    private ArrayList<String> f40988aF = new ArrayList<>(Arrays.asList(C5666h.f41165d, C5666h.f41163b, C5666h.f41182u, C5666h.f41187z, C5666h.f41176o));

    /* renamed from: aG */
    private boolean f40989aG = false;

    /* renamed from: aI */
    private int f40990aI = 8192;

    /* renamed from: aK */
    private int f40991aK = f40914aJ;

    /* renamed from: aM */
    private float f40992aM = f40915aL;

    /* renamed from: aO */
    private float f40993aO = 40.0f;

    /* renamed from: aQ */
    private float f40994aQ = 90.0f;

    /* renamed from: aS */
    private int f40995aS = 5;

    /* renamed from: aU */
    private long f40996aU = C5125m3.f35733h;

    /* renamed from: aW */
    private boolean f40997aW = false;

    /* renamed from: aY */
    private int f40998aY = 10000;

    /* renamed from: ba */
    private int f41013ba = 15000;

    /* renamed from: bc */
    private int f41014bc = 15000;

    /* renamed from: be */
    private boolean f41015be = true;

    /* renamed from: bf */
    private ArrayList<String> f41016bf = new ArrayList<>();

    /* renamed from: bg */
    private ArrayList<String> f41017bg = new ArrayList<>();

    /* renamed from: bh */
    private String f41018bh = "https://edge.safedk.com";

    /* renamed from: bi */
    private String f41019bi = "https://edge.safedk.com";

    /* renamed from: bj */
    private ArrayList<String> f41020bj = new ArrayList<>();

    /* renamed from: bk */
    private ArrayList<String> f41021bk = new ArrayList<>();

    /* renamed from: bl */
    private long f41022bl = 1200000;

    /* renamed from: bm */
    private int f41023bm = 20;

    /* renamed from: bo */
    private int f41024bo = 100;

    /* renamed from: bp */
    private final boolean f41025bp = false;

    /* renamed from: br */
    private float f41026br = 40.0f;

    /* renamed from: bt */
    private float f41027bt = 90.0f;

    /* renamed from: bv */
    private int f41028bv = 5;

    /* renamed from: bx */
    private int f41029bx = 2;

    /* renamed from: bz */
    private int f41030bz = 480;

    /* renamed from: bB */
    private boolean f41007bB = true;

    /* renamed from: bD */
    private boolean f41008bD = true;

    /* renamed from: bE */
    private List<String> f41009bE = Arrays.asList(f40901P.split(";"));

    /* renamed from: bF */
    private List<String> f41010bF = Arrays.asList(f40902Q.split(";"));

    /* renamed from: bH */
    private boolean f41011bH = true;

    /* renamed from: bN */
    private boolean f41012bN = false;

    /* renamed from: a */
    public int m26707a() {
        return this.f40982K;
    }

    /* renamed from: b */
    public int m26711b() {
        return this.f41004ax;
    }

    /* renamed from: c */
    public int m26714c() {
        return this.f41005ay;
    }

    /* renamed from: d */
    public boolean m26715d() {
        return this.f40989aG;
    }

    /* renamed from: e */
    public int m26716e() {
        return this.f40990aI;
    }

    /* renamed from: f */
    public int m26717f() {
        return this.f40991aK;
    }

    /* renamed from: g */
    public float m26718g() {
        return this.f40992aM;
    }

    /* renamed from: h */
    public float m26719h() {
        return this.f40993aO;
    }

    /* renamed from: i */
    public float m26720i() {
        return this.f40994aQ;
    }

    /* renamed from: j */
    public boolean m26721j() {
        return this.f40997aW;
    }

    /* renamed from: k */
    public int m26722k() {
        return this.f40995aS;
    }

    /* renamed from: l */
    public long m26723l() {
        return this.f40996aU;
    }

    /* renamed from: m */
    public int m26724m() {
        return this.f40998aY;
    }

    /* renamed from: n */
    public int m26725n() {
        return this.f41013ba;
    }

    /* renamed from: o */
    public boolean m26726o() {
        return this.f41011bH;
    }

    /* renamed from: p */
    public int m26727p() {
        return this.f41014bc;
    }

    /* renamed from: q */
    public boolean m26728q() {
        return this.f41015be;
    }

    /* renamed from: r */
    public float m26729r() {
        return this.f41026br;
    }

    /* renamed from: s */
    public float m26730s() {
        return this.f41027bt;
    }

    /* renamed from: t */
    public int m26731t() {
        return this.f41028bv;
    }

    /* renamed from: u */
    public int m26732u() {
        return this.f41029bx;
    }

    /* renamed from: v */
    public int m26733v() {
        return this.f41030bz;
    }

    /* renamed from: w */
    public boolean m26734w() {
        return this.f41007bB;
    }

    /* renamed from: x */
    public boolean m26735x() {
        return this.f41008bD;
    }

    /* renamed from: y */
    public List<String> m26736y() {
        return this.f41009bE;
    }

    /* renamed from: z */
    public List<String> m26737z() {
        return this.f41010bF;
    }

    /* renamed from: A */
    public static int m26680A() {
        return f40947bK;
    }

    /* renamed from: B */
    public static List<Integer> m26681B() {
        return f40906U;
    }

    /* renamed from: C */
    public static List<Integer> m26682C() {
        return f40909X;
    }

    /* renamed from: D */
    public static List<Integer> m26683D() {
        return f40911Z;
    }

    /* renamed from: E */
    public static List<Integer> m26684E() {
        return f40923aa;
    }

    /* renamed from: a */
    public void m26709a(boolean z) {
        this.f41012bN = z;
    }

    /* renamed from: F */
    public boolean m26690F() {
        return this.f40985aC;
    }

    /* renamed from: G */
    public boolean m26691G() {
        return !this.f41012bN;
    }

    /* renamed from: b */
    public void m26713b(boolean z) {
        this.f40999as = z;
    }

    /* renamed from: H */
    public boolean m26692H() {
        return this.f40999as;
    }

    /* renamed from: I */
    public int m26693I() {
        return this.f41000at;
    }

    /* renamed from: a */
    public void m26708a(int i) {
        this.f41002av = i;
    }

    /* renamed from: b */
    public void m26712b(int i) {
        this.f41003aw = i;
    }

    /* renamed from: J */
    public boolean m26694J() {
        return this.f41006az;
    }

    /* renamed from: K */
    public boolean m26695K() {
        return this.f41001au;
    }

    /* renamed from: L */
    public int m26696L() {
        return this.f41002av;
    }

    /* renamed from: M */
    public int m26697M() {
        return this.f41003aw;
    }

    /* renamed from: N */
    public JSONObject m26698N() {
        return this.f40986aD;
    }

    /* renamed from: O */
    public JSONObject m26699O() {
        return this.f40987aE;
    }

    /* renamed from: P */
    public Set<String> m26700P() {
        return new HashSet(this.f41020bj);
    }

    /* renamed from: Q */
    public boolean m26701Q() {
        return this.f40984aB;
    }

    /* renamed from: R */
    public int m26702R() {
        return this.f41024bo;
    }

    /* renamed from: S */
    public boolean m26703S() {
        return f40949bM;
    }

    /* renamed from: a */
    public boolean m26710a(Bundle bundle, boolean z) {
        Object[] objArr = new Object[2];
        objArr[0] = "parseSettings started , bundle : ";
        objArr[1] = bundle == null ? "null" : bundle.toString();
        Logger.m26788d(f40925ac, objArr);
        Bundle bundle2 = bundle.getBundle("settings");
        if (bundle2 == null) {
            if (z) {
                Logger.m26790e(f40925ac, "Settings bundle is null, cannot parse settings. Saved settings will be used");
            }
            return false;
        }
        Logger.m26788d(f40925ac, "parseSettings starting DEACTIVATION");
        if (bundle2.containsKey(f40978w)) {
            Bundle bundle3 = bundle2.getBundle(f40978w);
            if (bundle3.containsKey(f40980y)) {
                this.f41012bN = bundle3.getBoolean(f40980y, false);
                Logger.m26788d(f40925ac, "parseSettings deactivated ", Boolean.valueOf(this.f41012bN));
            } else {
                this.f41012bN = false;
            }
            if (bundle3.containsKey(f40979x)) {
                this.f41024bo = (int) bundle3.getDouble(f40979x, 100.0d);
                Logger.m26788d(f40925ac, "parseSettings activePercentage ", Integer.valueOf(this.f41024bo));
            } else {
                this.f41024bo = 100;
            }
            if (!this.f41012bN && this.f41024bo != 100) {
                Logger.m26788d(f40925ac, "Checking active percentage");
                this.f41012bN = !m26689a(Double.valueOf(this.f41024bo), SafeDK.getInstance().getUserId());
                Logger.m26788d(f40925ac, "After active percentage deactivated=", Boolean.valueOf(this.f41012bN));
            }
        } else {
            this.f41012bN = false;
            this.f41024bo = 100;
            Logger.m26788d(f40925ac, "parseSettings SAFE_DK_DEACTIVATION settings block does not exist. Default configuration values will be used.");
        }
        float f = f40915aL;
        int i = 4;
        char c = 3;
        if (bundle2 != null && bundle2.containsKey(f40928af)) {
            Bundle bundle4 = bundle2.getBundle(f40928af);
            Logger.m26788d(f40925ac, "parseSettings starting IMAGES : ", bundle4.toString());
            if (bundle4.containsKey(f40959d)) {
                this.f40990aI = bundle4.getInt(f40959d, 8192);
                Logger.m26788d(f40925ac, "parseSettings minValidImageSize ", Integer.valueOf(this.f40990aI));
            } else {
                this.f40990aI = 8192;
            }
            if (bundle4.containsKey(f40960e)) {
                this.f40991aK = bundle4.getInt(f40960e, f40914aJ);
                Logger.m26788d(f40925ac, "parseSettings interstitialDimensionsMaxSize ", Integer.valueOf(this.f40991aK));
            } else {
                this.f40991aK = f40914aJ;
            }
            if (bundle4.containsKey(f40961f)) {
                Object obj = bundle4.get(f40961f);
                if (obj instanceof Number) {
                    f = ((Number) obj).floatValue();
                }
                this.f40992aM = f;
                Logger.m26788d(f40925ac, "parseSettings ", f40961f, " ", Float.valueOf(this.f40992aM));
            } else {
                this.f40992aM = f40915aL;
            }
            if (bundle4.containsKey(f40962g)) {
                this.f40993aO = (float) bundle4.getDouble(f40962g, 40.0d);
                Logger.m26788d(f40925ac, "parseSettings maxUniformPixelsPercentageToStopSampling ", Float.valueOf(this.f40993aO));
            } else {
                this.f40993aO = 40.0f;
            }
            if (bundle4.containsKey(f40963h)) {
                this.f40995aS = bundle4.getInt(f40963h, 5);
                Logger.m26788d(f40925ac, "parseSettings maxImagesToStoreOnDevice ", Integer.valueOf(this.f40995aS));
            } else {
                this.f40995aS = 5;
            }
            if (bundle4.containsKey(f40964i)) {
                this.f40996aU = bundle4.getInt(f40964i, 25000);
                Logger.m26788d(f40925ac, "parseSettings minImageSizeToStopSampling ", Long.valueOf(this.f40996aU));
            } else {
                this.f40996aU = C5125m3.f35733h;
            }
            if (bundle4.containsKey(f40965j)) {
                this.f40994aQ = (float) bundle4.getDouble(f40965j, 90.0d);
                Logger.m26788d(f40925ac, "parseSettings minUniformPixelsPercentageForUniformImage ", Float.valueOf(this.f40994aQ));
                CreativeInfoManager.m25876a(AdNetworkConfiguration.SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE, this.f40994aQ);
            }
            if (bundle4.containsKey(f40981z)) {
                this.f40997aW = bundle4.getBoolean(f40981z, false);
                Logger.m26788d(f40925ac, "parseSettings alwaysTakeScreenshot ", Boolean.valueOf(this.f40997aW));
            } else {
                this.f40997aW = false;
            }
            if (bundle4.containsKey(f40937ao)) {
                this.f41015be = bundle4.getBoolean(f40937ao, true);
                Logger.m26788d(f40925ac, "parseSettings handleSVForPC ", Boolean.valueOf(this.f41015be));
            } else {
                this.f41015be = true;
            }
            try {
                if (bundle4.containsKey(f40934al)) {
                    Logger.m26788d(f40925ac, "parseSettings sdkSpecificMinUniformPixelsPercentageForUniformImage ", bundle4.getBundle(f40934al));
                    Bundle bundle5 = bundle4.getBundle(f40934al);
                    for (String str : bundle5.keySet()) {
                        Object[] objArr2 = new Object[i];
                        objArr2[0] = "parseSettings sdkSpecificMinUniformPixelsPercentageForUniformImage key = ";
                        objArr2[1] = str;
                        objArr2[2] = ", value = ";
                        objArr2[c] = Double.valueOf(bundle5.getDouble(str));
                        Logger.m26788d(f40925ac, objArr2);
                        double d = bundle5.getDouble(str);
                        String sdkPackageByPackageUUID = SdksMapping.getSdkPackageByPackageUUID(str);
                        if (sdkPackageByPackageUUID != null) {
                            Logger.m26788d(f40925ac, "parseSettings sdkSpecificMinUniformPixelsPercentageForUniformImage identified UUID = ", str, ", sdkPackageName = ", sdkPackageByPackageUUID, ", value = ", Double.valueOf(d));
                            C5601b m25940k = CreativeInfoManager.m25940k(sdkPackageByPackageUUID);
                            if (m25940k != null) {
                                float f2 = (float) d;
                                m25940k.m25992a(AdNetworkConfiguration.SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE, f2);
                                Logger.m26788d(f40925ac, "parseSettings sdkSpecificMinUniformPixelsPercentageForUniformImage UUID = ", str, ", sdkPackageName = ", sdkPackageByPackageUUID, ", value = ", Float.valueOf(f2));
                            }
                        }
                        i = 4;
                        c = 3;
                    }
                }
            } catch (Throwable th) {
                Logger.m26788d(f40925ac, "parseSettings sdkSpecificMinUniformPixelsPercentageForUniformImage Exception : ", th.getMessage(), th);
            }
        } else {
            this.f40990aI = 8192;
            this.f40991aK = f40914aJ;
            this.f40992aM = f40915aL;
            this.f40993aO = 40.0f;
            this.f40995aS = 5;
            this.f40996aU = C5125m3.f35733h;
            Logger.m26788d(f40925ac, "minUniformPixelsPercentageForUniformImage set to ", Float.valueOf(this.f40994aQ));
            this.f40997aW = false;
            Logger.m26788d(f40925ac, "parseSettings IMAGES settings block does not exist. Default configuration values will be used.");
        }
        Logger.m26788d(f40925ac, "parseSettings starting BANNERS");
        if (bundle2 != null && bundle2.containsKey(f40929ag)) {
            Bundle bundle6 = bundle2.getBundle(f40929ag);
            if (bundle6.containsKey(f40891E)) {
                this.f41026br = (float) bundle6.getDouble(f40891E, 40.0d);
                Logger.m26788d(f40925ac, "parseSettings maxBannerUniformPixelsPercentageToStopSampling ", Float.valueOf(this.f41026br));
            } else {
                this.f41026br = 40.0f;
            }
            if (bundle6.containsKey(f40892F)) {
                this.f41027bt = (float) bundle6.getDouble(f40892F, 90.0d);
                Logger.m26788d(f40925ac, "parseSettings minBannerUniformPixelsPercentageForUniformImage ", Float.valueOf(this.f41027bt));
            } else {
                this.f41027bt = 90.0f;
            }
            if (bundle6.containsKey(f40893G)) {
                this.f41028bv = bundle6.getInt(f40893G, 5);
                Logger.m26788d(f40925ac, "parseSettings maxAttemptsToCaptureBannerImage ", Integer.valueOf(this.f41028bv));
            } else {
                this.f41028bv = 5;
            }
            if (bundle6.containsKey(f40894H)) {
                this.f41029bx = bundle6.getInt(f40894H, 2);
                Logger.m26788d(f40925ac, "parseSettings bannerImageSamplingInterval ", Integer.valueOf(this.f41029bx));
            } else {
                this.f41029bx = 2;
            }
            if (bundle6.containsKey(f40895I)) {
                this.f41030bz = bundle6.getInt(f40895I, 480);
                Logger.m26788d(f40925ac, "parseSettings bannerDimensionsMaxSize ", Integer.valueOf(this.f41030bz));
            } else {
                this.f41030bz = 480;
            }
            if (bundle6.containsKey(f40896J)) {
                this.f41007bB = bundle6.getBoolean(f40896J, true);
                Logger.m26788d(f40925ac, "parseSettings bannerIsEnabled ", Boolean.valueOf(this.f41007bB));
            } else {
                this.f41007bB = true;
            }
        } else {
            this.f41026br = 40.0f;
            this.f41027bt = 90.0f;
            this.f41028bv = 5;
            this.f41029bx = 2;
            this.f41030bz = 480;
            this.f41007bB = true;
            Logger.m26788d(f40925ac, "parseSettings BANNERS settings block does not exist. Default configuration values will be used.");
        }
        Logger.m26788d(f40925ac, "parseSettings starting TIMERS");
        if (bundle2.containsKey(f40932aj)) {
            Bundle bundle7 = bundle2.getBundle(f40932aj);
            if (bundle7.containsKey(f40966k)) {
                this.f40998aY = (int) bundle7.getDouble(f40966k, 10000.0d);
                if (z) {
                    this.f40998aY *= 1000;
                }
                Logger.m26788d(f40925ac, "parseSettings awsUploadTimeout (ms) ", Integer.valueOf(this.f40998aY));
            } else {
                this.f40998aY = 10000;
            }
            if (bundle7.containsKey(f40967l)) {
                this.f41013ba = (int) bundle7.getDouble(f40967l, 15000.0d);
                if (z) {
                    this.f41013ba *= 1000;
                }
                Logger.m26788d(f40925ac, "parseSettings resolveUrlTimeout (ms) ", Integer.valueOf(this.f41013ba));
            } else {
                this.f41013ba = 15000;
            }
            if (bundle7.containsKey(f40968m)) {
                this.f41014bc = ((int) bundle7.getDouble(f40968m, 15000.0d)) * 1000;
                if (z) {
                    this.f41014bc *= 1000;
                }
                Logger.m26788d(f40925ac, "parseSettings clickValidityTimeout (ms) ", Integer.valueOf(this.f41014bc));
            } else {
                this.f41014bc = 15000;
            }
            if (bundle7.containsKey(f40933ak)) {
                this.f40982K = bundle7.getInt(f40933ak, 30) * 1000;
                Logger.m26788d(f40925ac, "parseSettings redirectClickTimeout (ms) value is ", Integer.valueOf(this.f40982K), ", isFromServer=", Boolean.valueOf(z));
            } else {
                this.f40982K = 30000;
            }
        } else {
            this.f40998aY = 10000;
            this.f41013ba = 15000;
            this.f41014bc = 15000;
            this.f40982K = 30000;
            Logger.m26788d(f40925ac, "parseSettings TIMERS settings block does not exist. Default configuration values will be used.");
        }
        Logger.m26788d(f40925ac, "parseSettings starting ANDROID");
        if (bundle2.containsKey("android")) {
            Bundle bundle8 = bundle2.getBundle("android");
            if (bundle8.containsKey(f40969n)) {
                this.f41016bf = bundle8.getStringArrayList(f40969n);
                Logger.m26788d(f40925ac, "parseSettings interstitialActivitiesToInclude ", this.f41016bf);
            }
            if (bundle8.containsKey(f40970o)) {
                this.f41017bg = bundle8.getStringArrayList(f40970o);
                Logger.m26788d(f40925ac, "parseSettings interstitialActivitiesToExclude ", this.f41017bg);
            }
            if ((this.f41016bf != null && this.f41016bf.size() > 0) || (this.f41017bg != null && this.f41017bg.size() > 0)) {
                Iterator<String> it = this.f41016bf.iterator();
                while (it.hasNext()) {
                    BrandSafetyUtils.m25434m(it.next());
                }
                Iterator<String> it2 = this.f41017bg.iterator();
                while (it2.hasNext()) {
                    BrandSafetyUtils.m25435n(it2.next());
                }
            }
            if (bundle8.containsKey(f40887A)) {
                this.f40989aG = bundle8.getBoolean(f40887A, false);
                Logger.m26788d(f40925ac, "parseSettings disableWebViewTracking ", Boolean.valueOf(this.f40989aG));
            }
            if (bundle8.containsKey(f40904S)) {
                try {
                    ArrayList<String> stringArrayList = bundle8.getStringArrayList(f40904S);
                    if (stringArrayList != null && stringArrayList.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<String> it3 = stringArrayList.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(Integer.valueOf(Integer.parseInt(it3.next())));
                        }
                        f40911Z = new ArrayList(arrayList);
                    }
                } catch (Exception e) {
                    Logger.m26788d(f40925ac, "caught exception: ", e);
                }
                Logger.m26788d(f40925ac, "parseSettings chosen interstitial video observer intervals: ", f40911Z);
            }
            if (bundle8.containsKey(f40903R)) {
                try {
                    ArrayList<String> stringArrayList2 = bundle8.getStringArrayList(f40903R);
                    if (stringArrayList2 != null && stringArrayList2.size() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<String> it4 = stringArrayList2.iterator();
                        while (it4.hasNext()) {
                            arrayList2.add(Integer.valueOf(Integer.parseInt(it4.next())));
                        }
                        f40906U = new ArrayList(arrayList2);
                    }
                } catch (Exception e2) {
                    Logger.m26788d(f40925ac, "caught exception: ", e2);
                }
                Logger.m26788d(f40925ac, "parseSettings chosen interstitial resource scanning intervals: ", f40906U);
            } else {
                Logger.m26788d(f40925ac, "parseSettings chosen default interstitial resource scanning intervals: ");
            }
            if (bundle8.containsKey(f40907V)) {
                try {
                    ArrayList<String> stringArrayList3 = bundle8.getStringArrayList(f40907V);
                    if (stringArrayList3 != null && stringArrayList3.size() > 0) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<String> it5 = stringArrayList3.iterator();
                        while (it5.hasNext()) {
                            arrayList3.add(Integer.valueOf(Integer.parseInt(it5.next())));
                        }
                        f40909X = new ArrayList(arrayList3);
                    }
                } catch (Exception e3) {
                    Logger.m26788d(f40925ac, "caught exception: ", e3);
                }
                Logger.m26788d(f40925ac, "parseSettings chosen banner resource scanning intervals: ", f40909X);
            } else {
                Logger.m26788d(f40925ac, "parseSettings chosen default banner resource scanning intervals: ");
            }
            if (bundle8.containsKey(f40924ab)) {
                try {
                    this.f41011bH = bundle8.getBoolean(f40924ab);
                } catch (Exception e4) {
                    Logger.m26788d(f40925ac, "caught exception: ", e4);
                }
            }
        } else {
            Logger.m26788d(f40925ac, "parseSettings ANDROID settings block does not exist. Default configuration values will be used.");
        }
        Logger.m26788d(f40925ac, "parseSettings starting GENERAL");
        if (bundle2.containsKey(f40931ai)) {
            Bundle bundle9 = bundle2.getBundle(f40931ai);
            if (bundle9.containsKey(f40971p)) {
                this.f41018bh = bundle9.getString(f40971p, "https://edge.safedk.com");
                this.f41018bh = m26685a(this.f41018bh);
                Logger.m26788d(f40925ac, "parseSettings edgeServerUrl ", this.f41018bh);
            } else {
                this.f41018bh = "https://edge.safedk.com";
            }
            if (bundle9.containsKey(f40972q)) {
                this.f41019bi = bundle9.getString(f40972q, "https://edge.safedk.com");
                this.f41019bi = m26685a(this.f41019bi);
                Logger.m26788d(f40925ac, "parseSettings backupEdgeServerUrl ", this.f41019bi);
            } else {
                this.f41019bi = "https://edge.safedk.com";
            }
            AppLovinBridge.receiveEdgeUrls(this.f41018bh, this.f41019bi);
            if (bundle9.containsKey(f40973r)) {
                this.f41020bj = bundle9.getStringArrayList(f40973r);
                Logger.m26788d(f40925ac, "parseSettings devicesWithDebugLog ", this.f41020bj);
            }
            if (bundle9.containsKey(f40945bI)) {
                f40947bK = bundle9.getInt(f40945bI);
                Logger.m26788d(f40925ac, "parseSettings fileStorageMaxSize ", Integer.valueOf(f40947bK));
            }
            if (bundle9.containsKey(f40948bL)) {
                f40949bM = bundle9.getBoolean(f40948bL);
                Logger.m26788d(f40925ac, "parseSettings shouldIncludeMintegralRedirectData ", Boolean.valueOf(f40949bM));
            }
        } else {
            Logger.m26788d(f40925ac, "parseSettings GENERAL settings block does not exist. Default configuration values will be used.");
        }
        Logger.m26788d(f40925ac, "parseSettings starting Ad CACHING");
        if (bundle2.containsKey(f40930ah)) {
            Bundle bundle10 = bundle2.getBundle(f40930ah);
            if (bundle10.containsKey(f40974s)) {
                this.f41022bl = (int) bundle10.getDouble(f40974s, 1200000.0d);
                Logger.m26788d(f40925ac, "parseSettings cachedCreativeInfoMaxAge ", Long.valueOf(this.f41022bl));
            } else {
                this.f41022bl = 1200000L;
            }
            CreativeInfoManager.m25877a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE, this.f41022bl);
            if (bundle10.containsKey(f40975t)) {
                this.f41023bm = bundle10.getInt(f40975t);
                Logger.m26788d(f40925ac, "parseSettings cachedMaxNumberOfItems ", Integer.valueOf(this.f41023bm));
            } else {
                this.f41023bm = 20;
            }
            if (bundle10.containsKey(f40977v)) {
                this.f41021bk = bundle10.getStringArrayList(f40977v);
                Logger.m26788d(f40925ac, "parseSettings cacheSupportingSdkUUIDs ", this.f41021bk);
            }
            if (this.f41021bk != null && this.f41021bk.size() > 0) {
                m26687a(this.f41021bk);
            }
            try {
                if (bundle10.containsKey(f40935am)) {
                    Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIMaxAge ", bundle10.getBundle(f40935am));
                    Bundle bundle11 = bundle10.getBundle(f40935am);
                    for (String str2 : bundle11.keySet()) {
                        Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIMaxAge key = ", str2, ", value = ", Double.valueOf(bundle11.getDouble(str2)));
                        long j = (long) bundle11.getDouble(str2);
                        String sdkPackageByPackageUUID2 = SdksMapping.getSdkPackageByPackageUUID(str2);
                        if (sdkPackageByPackageUUID2 != null) {
                            Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIMaxAge identified UUID = ", str2, ", sdkPackageName = ", sdkPackageByPackageUUID2, ", value = ", Long.valueOf(j));
                            C5601b m25940k2 = CreativeInfoManager.m25940k(sdkPackageByPackageUUID2);
                            if (m25940k2 != null) {
                                m25940k2.m25993a(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE, j);
                                Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIMaxAge UUID = ", str2, ", sdkPackageName = ", sdkPackageByPackageUUID2, ", value = ", Long.valueOf(j));
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCreativeInfoMaxAge Exception : ", th2.getMessage(), th2);
            }
            try {
                if (bundle10.containsKey(f40936an)) {
                    Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCreativeInfoMaxAge ", bundle10.getBundle(f40936an));
                    Bundle bundle12 = bundle10.getBundle(f40936an);
                    for (String str3 : bundle12.keySet()) {
                        Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIExpirationBundle key = ", str3, ", value = ", Boolean.valueOf(bundle12.getBoolean(str3)));
                        boolean z2 = bundle12.getBoolean(str3);
                        String sdkPackageByPackageUUID3 = SdksMapping.getSdkPackageByPackageUUID(str3);
                        if (sdkPackageByPackageUUID3 != null) {
                            Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIExpirationBundle identified UUID = ", str3, ", sdkPackageName = ", sdkPackageByPackageUUID3, ", value = ", Boolean.valueOf(z2));
                            C5601b m25940k3 = CreativeInfoManager.m25940k(sdkPackageByPackageUUID3);
                            if (m25940k3 != null) {
                                m25940k3.m25997b(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_EXPIRATION, z2);
                                Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIExpirationBundle UUID = ", str3, ", sdkPackageName = ", sdkPackageByPackageUUID3, ", value = ", Boolean.valueOf(z2));
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                Logger.m26788d(f40925ac, "parseSettings sdkSpecificCachedCIExpirationBundle Exception : ", th3.getMessage(), th3);
            }
        } else {
            this.f41022bl = 1200000L;
            this.f41023bm = 20;
            Logger.m26788d(f40925ac, "parseSettings AD_CACHING settings block does not exist. Default configuration values will be used.");
        }
        return true;
    }

    /* renamed from: a */
    private void m26688a(JSONObject jSONObject) throws JSONException {
        Logger.m26788d(f40925ac, "Attempting to parse sdk specific uniformity threshold. setting : ", jSONObject);
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                int i = jSONObject.getInt(next);
                String sdkPackageByPackageUUID = SdksMapping.getSdkPackageByPackageUUID(next);
                if (sdkPackageByPackageUUID != null) {
                    Logger.m26788d(f40925ac, "Parse sdk specific uniformity threshold setting identified, UUID = ", next, ", sdkPackageName = ", sdkPackageByPackageUUID, ", value = ", Integer.valueOf(i));
                    C5601b m25940k = CreativeInfoManager.m25940k(sdkPackageByPackageUUID);
                    if (m25940k != null) {
                        m25940k.m25992a(AdNetworkConfiguration.SDK_SPECIFIC_MIN_UNIFORM_PIXELS_PERCENTAGE_FOR_UNIFORM_IMAGE, i);
                        Logger.m26788d(f40925ac, "Parse sdk specific uniformity threshold set, UUID = ", next, ", sdkPackageName = ", sdkPackageByPackageUUID, ", value = ", Integer.valueOf(i));
                    }
                }
            }
            return;
        }
        Logger.m26788d(f40925ac, "Cannot parse sdk specific uniformity setting, json is null");
    }

    /* renamed from: a */
    private void m26686a(Bundle bundle) {
        Logger.m26788d(f40925ac, "processSdkVersionsBundle started, bundle=", bundle.toString());
    }

    /* renamed from: a */
    private void m26687a(ArrayList<String> arrayList) {
        this.f40988aF.clear();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            Logger.m26788d(f40925ac, "Adding cacheSupportingSDKUUID ", next, " to cacheSupportedSdk List");
            this.f40988aF.add(next);
        }
    }

    /* renamed from: a */
    private String m26685a(String str) {
        if (str != null && str.length() > 0) {
            try {
                URL url = new URL(str);
                String protocol = url.getProtocol();
                String host = url.getHost();
                int port = url.getPort();
                if (port == -1) {
                    return String.format("%s://%s", protocol, host);
                }
                return String.format("%s://%s:%d", protocol, host, Integer.valueOf(port));
            } catch (MalformedURLException e) {
                Logger.m26790e(f40925ac, "Exception sanitizing server url:", e.getMessage(), e);
            }
        }
        return str;
    }

    /* renamed from: a */
    private boolean m26689a(Double d, String str) {
        Logger.m26788d(f40925ac, "checkActivePercent started, activePercent=", d, ", userId=", str);
        float m26654a = DeviceData.m26654a("", str);
        Logger.m26788d(f40925ac, "checkActivePercent hashValue ==", Float.valueOf(m26654a));
        return ((double) m26654a) <= d.doubleValue();
    }

    /* renamed from: T */
    public long m26704T() {
        return this.f41022bl;
    }

    /* renamed from: U */
    public int m26705U() {
        return this.f41023bm;
    }

    /* renamed from: V */
    public ArrayList<String> m26706V() {
        return this.f40988aF;
    }
}
