package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.adjust.sdk.Constants;
import com.ironsource.C5216o9;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.FileUploadManager;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.C5601b;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.C5651d;
import com.safedk.android.utils.C5662d;
import com.safedk.android.utils.C5669k;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistableBase;
import com.safedk.android.utils.SdksMapping;
import java.net.URLEncoder;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class CreativeInfo extends PersistableBase {

    /* renamed from: A */
    public static final String f40140A = "details?id=";

    /* renamed from: B */
    public static final String f40141B = "isVideoAd";

    /* renamed from: C */
    public static final String f40142C = "isPlayable";

    /* renamed from: D */
    public static final String f40143D = "campaign_id";

    /* renamed from: L */
    public static final String f40144L = "buyer_id";

    /* renamed from: O */
    public static final String f40145O = "exact_webview_prefetch";

    /* renamed from: S */
    public static final String f40146S = "ad_system";

    /* renamed from: T */
    public static final String f40147T = "text_ad";

    /* renamed from: V */
    public static final String f40148V = "image_ad";

    /* renamed from: a */
    private static final String f40149a = "CreativeInfo";

    /* renamed from: aF */
    public static final String f40150aF = "native_banner";

    /* renamed from: aG */
    public static final String f40151aG = "/ad_count_";

    /* renamed from: aH */
    public static final String f40152aH = "/multiple_ads";

    /* renamed from: aI */
    public static final String f40153aI = "/multi_ad";

    /* renamed from: aJ */
    public static final String f40154aJ = "matchingMethodAddress";

    /* renamed from: aK */
    public static final String f40155aK = "title:";

    /* renamed from: aL */
    public static final String f40156aL = "mainImg:";

    /* renamed from: aM */
    public static final String f40157aM = "icon:";

    /* renamed from: aN */
    public static final String f40158aN = "body:";

    /* renamed from: aO */
    public static final String f40159aO = "cta:";

    /* renamed from: aP */
    public static final String f40160aP = "star:";

    /* renamed from: aQ */
    public static final String f40161aQ = "advertiser:";

    /* renamed from: aR */
    public static final String f40162aR = "element:";

    /* renamed from: aS */
    public static final String f40163aS = "comment:";

    /* renamed from: aT */
    public static final String f40164aT = "ad_domain";

    /* renamed from: ak */
    public static final String f40165ak = "end_card_url";

    /* renamed from: al */
    public static final String f40166al = "html";

    /* renamed from: am */
    public static final String f40167am = "vast_ad_tag_uris";

    /* renamed from: an */
    public static final String f40168an = "text_ad_gradient";

    /* renamed from: ao */
    public static final String f40169ao = "event_id";

    /* renamed from: ap */
    public static final String f40170ap = "text:";

    /* renamed from: aq */
    public static final String f40171aq = "video:";

    /* renamed from: aw */
    public static final String f40172aw = "native";

    /* renamed from: b */
    public static final String f40173b = "prefetchTimestamp";

    /* renamed from: c */
    public static final String f40174c = "ad_id";

    /* renamed from: d */
    public static final String f40175d = "creative_id";

    /* renamed from: e */
    public static final String f40176e = "video_url";

    /* renamed from: f */
    public static final String f40177f = "log";

    /* renamed from: g */
    public static final String f40178g = "ci_debug_info";

    /* renamed from: h */
    public static final String f40179h = "exact_";

    /* renamed from: i */
    public static final String f40180i = "exact_fbLabel";

    /* renamed from: j */
    public static final String f40181j = "exact_markup";

    /* renamed from: k */
    public static final String f40182k = "exact_video";

    /* renamed from: l */
    public static final String f40183l = "exact_resource";

    /* renamed from: m */
    public static final String f40184m = "exact_ad_id";

    /* renamed from: n */
    public static final String f40185n = "exact_ad_object";

    /* renamed from: o */
    public static final String f40186o = "heuristic_mediation";

    /* renamed from: p */
    public static final String f40187p = "heuristic_pending";

    /* renamed from: q */
    public static final String f40188q = "downstream_struct";

    /* renamed from: r */
    public static final String f40189r = "vast";

    /* renamed from: s */
    public static final String f40190s = "survey";
    private static final long serialVersionUID = 2;

    /* renamed from: t */
    public static final String f40191t = "text";

    /* renamed from: u */
    public static final String f40192u = "playable";

    /* renamed from: v */
    public static final String f40193v = "image";

    /* renamed from: w */
    public static final String f40194w = "mraid";

    /* renamed from: x */
    public static final String f40195x = "dsp_creative_id";

    /* renamed from: y */
    public static final String f40196y = "exact_event_id";

    /* renamed from: z */
    public static final String f40197z = "prefetch_resource_urls";

    /* renamed from: E */
    private BrandSafetyUtils.AdType f40198E;

    /* renamed from: F */
    protected String f40199F;

    /* renamed from: G */
    protected boolean f40200G;

    /* renamed from: H */
    protected boolean f40201H;

    /* renamed from: I */
    protected boolean f40202I;

    /* renamed from: J */
    protected String f40203J;

    /* renamed from: K */
    protected String f40204K;

    /* renamed from: M */
    protected String f40205M;

    /* renamed from: N */
    protected final HashSet<String> f40206N;

    /* renamed from: P */
    protected final HashSet<String> f40207P;

    /* renamed from: Q */
    public String f40208Q;

    /* renamed from: R */
    Timestamp f40209R;

    /* renamed from: U */
    boolean f40210U;

    /* renamed from: W */
    boolean f40211W;

    /* renamed from: X */
    protected String f40212X;

    /* renamed from: Y */
    private String f40213Y;

    /* renamed from: Z */
    private boolean f40214Z;

    /* renamed from: aA */
    private String f40215aA;

    /* renamed from: aB */
    private String f40216aB;

    /* renamed from: aC */
    private boolean f40217aC;

    /* renamed from: aD */
    private String f40218aD;

    /* renamed from: aE */
    private String f40219aE;

    /* renamed from: aU */
    protected String f40220aU;

    /* renamed from: aV */
    protected String f40221aV;

    /* renamed from: aW */
    protected String f40222aW;

    /* renamed from: aX */
    protected String f40223aX;

    /* renamed from: aY */
    protected final HashSet<String> f40224aY;

    /* renamed from: aZ */
    long f40225aZ;

    /* renamed from: aa */
    private String f40226aa;

    /* renamed from: ab */
    private long f40227ab;

    /* renamed from: ac */
    private String f40228ac;

    /* renamed from: ad */
    protected String f40229ad;

    /* renamed from: ae */
    private int f40230ae;

    /* renamed from: af */
    private final List<String> f40231af;

    /* renamed from: ag */
    private boolean f40232ag;

    /* renamed from: ah */
    private String f40233ah;

    /* renamed from: ai */
    private String f40234ai;

    /* renamed from: aj */
    private List<String> f40235aj;

    /* renamed from: ar */
    protected String f40236ar;

    /* renamed from: as */
    protected String f40237as;

    /* renamed from: at */
    protected String f40238at;

    /* renamed from: au */
    protected final HashSet<String> f40239au;

    /* renamed from: av */
    boolean f40240av;

    /* renamed from: ax */
    public final Set<String> f40241ax;

    /* renamed from: ay */
    public boolean f40242ay;

    /* renamed from: az */
    private transient View f40243az;

    /* renamed from: ba */
    boolean f40244ba;

    /* renamed from: bb */
    boolean f40245bb;

    /* renamed from: bc */
    boolean f40246bc;

    /* renamed from: bd */
    boolean f40247bd;

    /* renamed from: be */
    protected boolean f40248be;

    /* renamed from: bf */
    protected final C5626m f40249bf;

    /* renamed from: bg */
    public final List<String> f40250bg;

    /* renamed from: bh */
    private boolean f40251bh;

    /* renamed from: bi */
    private String f40252bi;

    /* renamed from: bj */
    private boolean f40253bj;

    /* renamed from: bk */
    private boolean f40254bk;

    /* renamed from: bl */
    private List<String> f40255bl;

    public CreativeInfo() {
        this.f40231af = new ArrayList();
        this.f40243az = null;
        this.f40214Z = false;
        this.f40220aU = null;
        this.f40200G = false;
        this.f40201H = false;
        this.f40227ab = 0L;
        this.f40217aC = false;
        this.f40232ag = false;
        this.f40251bh = true;
        this.f40233ah = null;
        this.f40252bi = null;
        this.f40206N = new HashSet<>();
        this.f40207P = new HashSet<>();
        this.f40224aY = new HashSet<>();
        this.f40239au = new LinkedHashSet();
        this.f40210U = false;
        this.f40244ba = false;
        this.f40245bb = false;
        this.f40246bc = false;
        this.f40240av = false;
        this.f40211W = false;
        this.f40247bd = false;
        this.f40248be = false;
        this.f40249bf = new C5626m();
        this.f40250bg = new ArrayList();
        this.f40241ax = new HashSet();
        this.f40242ay = false;
        this.f40254bk = false;
        this.f40255bl = new ArrayList();
    }

    public CreativeInfo(BrandSafetyUtils.AdType adType, String sdk, String id, String creativeId, String clickUrl, String videoUrl, String downstreamStruct, String sdkVersion) {
        this.f40231af = new ArrayList();
        this.f40243az = null;
        this.f40214Z = false;
        this.f40220aU = null;
        this.f40200G = false;
        this.f40201H = false;
        this.f40227ab = 0L;
        this.f40217aC = false;
        this.f40232ag = false;
        this.f40251bh = true;
        this.f40233ah = null;
        this.f40252bi = null;
        this.f40206N = new HashSet<>();
        this.f40207P = new HashSet<>();
        this.f40224aY = new HashSet<>();
        this.f40239au = new LinkedHashSet();
        this.f40210U = false;
        this.f40244ba = false;
        this.f40245bb = false;
        this.f40246bc = false;
        this.f40240av = false;
        this.f40211W = false;
        this.f40247bd = false;
        this.f40248be = false;
        this.f40249bf = new C5626m();
        this.f40250bg = new ArrayList();
        this.f40241ax = new HashSet();
        this.f40242ay = false;
        this.f40254bk = false;
        this.f40255bl = new ArrayList();
        this.f40226aa = sdk;
        this.f40198E = adType;
        this.f40226aa = sdk;
        this.f40213Y = id;
        m26392k(creativeId);
        m26339a(clickUrl, true);
        m26403p(videoUrl);
        this.f40232ag = true;
        this.f40227ab = C5672n.m26980b(SystemClock.elapsedRealtime());
        this.f40199F = downstreamStruct;
        this.f40249bf.m26533a(C5626m.f40457a, new C5626m.a[0]);
        m26353ah();
        m26349ad();
        Logger.m26788d(f40149a, "creative info ctor: expirationTimestamp=", this.f40209R, ", lastAccessTimeMillis=", Long.valueOf(this.f40225aZ));
        if (sdkVersion != null) {
            this.f40208Q = sdkVersion;
        } else {
            this.f40208Q = SdksMapping.getSdkVersionByPackage(sdk);
            Logger.m26788d(f40149a, "package version updated, package : ", sdk, ", sdkVersion : ", this.f40208Q);
        }
    }

    /* renamed from: c */
    public boolean m26372c(String str) {
        return this.f40241ax.contains(str);
    }

    /* renamed from: d */
    public boolean m26376d(String str) {
        boolean contains;
        synchronized (this.f40231af) {
            contains = this.f40231af.contains(str);
        }
        return contains;
    }

    /* renamed from: c */
    public boolean m26371c() {
        return this.f40242ay;
    }

    /* renamed from: d */
    public void m26374d() {
        this.f40242ay = true;
    }

    /* renamed from: e */
    public List<String> m26377e() {
        return this.f40250bg;
    }

    /* renamed from: f */
    public View m26380f() {
        return this.f40243az;
    }

    /* renamed from: a */
    public void m26329a(View view) {
        this.f40243az = view;
    }

    /* renamed from: g */
    public boolean m26385g() {
        return this.f40214Z;
    }

    /* renamed from: h */
    public String m26386h() {
        return this.f40199F;
    }

    /* renamed from: e */
    public void m26378e(String str) {
        this.f40199F = str;
    }

    /* renamed from: f */
    public void m26381f(String str) {
        m26336a(str, "");
    }

    /* renamed from: a */
    public void m26336a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (TextUtils.isEmpty(this.f40199F)) {
            this.f40199F = str;
            return;
        }
        this.f40199F += str2 + str;
    }

    /* renamed from: j */
    public String m26390j() {
        Logger.m26788d(f40149a, "getAdUnitId started with the stored value: ", this.f40220aU);
        return this.f40220aU;
    }

    /* renamed from: g */
    public void m26383g(String str) {
        Logger.m26788d(f40149a, "setAdUnitId started with ad unit id: ", str);
        this.f40220aU = str;
    }

    /* renamed from: k */
    public boolean m26393k() {
        return this.f40202I;
    }

    /* renamed from: l */
    public String m26394l() {
        return this.f40237as;
    }

    /* renamed from: a */
    public void m26344a(boolean z) {
        this.f40217aC = z;
    }

    /* renamed from: m */
    public boolean m26397m() {
        return this.f40217aC;
    }

    /* renamed from: n */
    public String m26398n() {
        return this.f40218aD;
    }

    /* renamed from: h */
    public void m26387h(String str) {
        this.f40218aD = str;
    }

    /* renamed from: i */
    public void m26389i(String str) {
        this.f40223aX = str;
    }

    /* renamed from: o */
    public String mo26400o() {
        return this.f40223aX;
    }

    /* renamed from: j */
    public void m26391j(String str) {
        this.f40204K = str;
    }

    /* renamed from: p */
    public String m26402p() {
        return this.f40205M;
    }

    /* renamed from: q */
    public HashSet<String> m26404q() {
        return this.f40206N;
    }

    /* renamed from: r */
    public HashSet<String> m26406r() {
        return this.f40207P;
    }

    /* renamed from: s */
    public HashSet<String> m26408s() {
        return this.f40224aY;
    }

    /* renamed from: t */
    public String m26410t() {
        return this.f40208Q;
    }

    /* renamed from: u */
    public HashSet<String> m26412u() {
        return this.f40239au;
    }

    /* renamed from: b */
    public void m26367b(boolean z) {
        this.f40240av = z;
    }

    /* renamed from: c */
    public void m26370c(boolean z) {
        this.f40245bb = z;
    }

    /* renamed from: v */
    public boolean m26414v() {
        return this.f40245bb;
    }

    /* renamed from: d */
    public void m26375d(boolean z) {
        this.f40246bc = z;
    }

    /* renamed from: w */
    public boolean m26417w() {
        return this.f40246bc;
    }

    /* renamed from: x */
    public boolean m26419x() {
        return this.f40211W;
    }

    /* renamed from: y */
    public boolean m26421y() {
        return this.f40210U;
    }

    /* renamed from: e */
    public void m26379e(boolean z) {
        this.f40210U = z;
    }

    /* renamed from: z */
    public boolean m26423z() {
        return this.f40240av;
    }

    /* renamed from: A */
    public String m26294A() {
        return this.f40212X;
    }

    /* renamed from: B */
    public boolean m26297B() {
        return this.f40248be;
    }

    /* renamed from: f */
    public void m26382f(boolean z) {
        this.f40248be = z;
    }

    /* renamed from: C */
    public void m26298C() {
        this.f40253bj = true;
    }

    /* renamed from: D */
    public boolean m26300D() {
        return this.f40253bj;
    }

    /* renamed from: E */
    public C5626m m26301E() {
        return this.f40249bf;
    }

    /* renamed from: k */
    public void m26392k(String str) {
        this.f40228ac = str;
    }

    /* renamed from: l */
    public void m26395l(String str) {
        Logger.m26788d(f40149a, "set Dsp Creative Id - set to value: ", str);
        this.f40216aB = str;
    }

    /* renamed from: m */
    public void m26396m(String str) {
        this.f40236ar = str;
    }

    /* renamed from: n */
    public void m26399n(String str) {
        this.f40215aA = str;
    }

    /* renamed from: o */
    public void m26401o(String str) {
        this.f40237as = str;
    }

    /* renamed from: F */
    public String m26303F() {
        return this.f40204K;
    }

    /* renamed from: G */
    public String m26305G() {
        StringBuilder sb = new StringBuilder();
        if (this.f40200G) {
            sb.append(this.f40213Y);
        }
        sb.append(this.f40228ac);
        sb.append(this.f40203J);
        return sb.toString();
    }

    /* renamed from: H */
    public String m26307H() {
        return this.f40203J;
    }

    /* renamed from: p */
    public void m26403p(String str) {
        this.f40203J = m26293D(str);
        Logger.m26788d(f40149a, "setting video url to: ", this.f40203J);
        m26420y(this.f40203J);
    }

    /* renamed from: I */
    public String m26309I() {
        return this.f40219aE;
    }

    /* renamed from: a */
    public void m26332a(BrandSafetyEvent.AdFormatType adFormatType) {
        if (adFormatType == null) {
            Logger.m26788d(f40149a, "adFormat is null , existing");
        } else if (adFormatType == BrandSafetyEvent.AdFormatType.LEADER) {
            this.f40219aE = BrandSafetyEvent.AdFormatType.BANNER.name();
        } else {
            this.f40219aE = adFormatType.name();
        }
    }

    /* renamed from: q */
    public void m26405q(String str) {
        Logger.m26788d(f40149a, "setPackageName: ", str);
        this.f40205M = str;
    }

    /* renamed from: a */
    public void m26338a(String str, Set<String> set) {
        m26343a(Arrays.asList(str), set);
    }

    /* renamed from: a */
    public void m26343a(List<String> list, Set<String> set) {
        Logger.m26788d(f40149a, "add recommendations: ", list, ", resources list: ", set);
        if (list != null) {
            synchronized (this.f40250bg) {
                this.f40250bg.addAll(list);
            }
            Logger.m26788d(f40149a, "add recommendations added : ", list);
        }
        if (set != null) {
            synchronized (this.f40241ax) {
                this.f40241ax.addAll(set);
            }
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                String m26293D = m26293D(it.next());
                if (!TextUtils.isEmpty(m26293D)) {
                    synchronized (this.f40241ax) {
                        this.f40241ax.add(m26293D);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle bundle = new Bundle();
        if (this.f40201H) {
            bundle.putLong(f40173b, this.f40227ab);
        }
        if (!TextUtils.isEmpty(this.f40228ac)) {
            bundle.putString("creative_id", this.f40228ac);
        }
        if (!TextUtils.isEmpty(this.f40216aB)) {
            bundle.putString(f40195x, this.f40216aB);
        }
        if (!TextUtils.isEmpty(this.f40236ar)) {
            bundle.putString(f40144L, this.f40236ar);
        }
        if (!TextUtils.isEmpty(this.f40237as)) {
            bundle.putString(f40146S, this.f40237as);
        }
        if (!TextUtils.isEmpty(this.f40203J)) {
            bundle.putString(f40176e, this.f40203J);
        }
        if (!TextUtils.isEmpty(this.f40238at)) {
            bundle.putString(f40165ak, this.f40238at);
        }
        if (!TextUtils.isEmpty(this.f40234ai)) {
            bundle.putString(f40178g, this.f40234ai);
        }
        if (!TextUtils.isEmpty(this.f40199F)) {
            bundle.putString(f40188q, this.f40199F);
        }
        if (!TextUtils.isEmpty(this.f40204K)) {
            bundle.putString(BrandSafetyEvent.f40638f, this.f40204K);
        }
        bundle.putString("ad_format_type", this.f40219aE);
        if (!TextUtils.isEmpty(this.f40205M)) {
            bundle.putString(BrandSafetyEvent.f40639g, this.f40205M);
        }
        bundle.putString("sdk_version", this.f40208Q);
        if (!TextUtils.isEmpty(this.f40223aX)) {
            bundle.putString(f40164aT, this.f40223aX);
        }
        if (this.f40206N != null && !this.f40206N.isEmpty()) {
            synchronized (this.f40206N) {
                bundle.putStringArrayList(BrandSafetyEvent.f40640h, new ArrayList<>(this.f40206N));
            }
        }
        if (this.f40207P != null && !this.f40207P.isEmpty()) {
            synchronized (this.f40207P) {
                bundle.putStringArrayList(f40197z, new ArrayList<>(this.f40207P));
            }
        }
        if (this.f40239au != null && !this.f40239au.isEmpty()) {
            synchronized (this.f40239au) {
                bundle.putStringArrayList(f40167am, new ArrayList<>(this.f40239au));
            }
        }
        if (this.f40242ay && this.f40250bg != null && !this.f40250bg.isEmpty()) {
            synchronized (this.f40250bg) {
                bundle.putStringArrayList(BrandSafetyEvent.f40653u, new ArrayList<>(this.f40250bg));
            }
        }
        HashSet<FileUploadManager.FileUploadData> m25488a = FileUploadManager.m25472a().m25488a(this);
        if (m25488a != null && m25488a.size() > 0) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            Iterator<FileUploadManager.FileUploadData> it = m25488a.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().m25501h());
            }
            bundle.putParcelableArrayList(FileUploadManager.f38898i, arrayList);
        }
        return bundle;
    }

    /* renamed from: a */
    public boolean mo26289a() {
        return this.f40228ac == null;
    }

    /* renamed from: J */
    public boolean m26311J() {
        return !this.f40232ag;
    }

    /* renamed from: K */
    public BrandSafetyUtils.AdType m26312K() {
        return this.f40198E;
    }

    /* renamed from: a */
    public void m26330a(BrandSafetyUtils.AdType adType) {
        if (adType == null) {
            Logger.m26788d(f40149a, "setAdType - ad type is null, not setting");
            return;
        }
        Logger.m26788d(f40149a, "setAdType - set to ad type: ", adType, " for ci with id: ", this.f40213Y);
        this.f40198E = adType;
        m26349ad();
    }

    /* renamed from: L */
    public String m26313L() {
        return this.f40213Y;
    }

    /* renamed from: r */
    public void m26407r(String str) {
        this.f40213Y = str;
    }

    /* renamed from: M */
    public String m26314M() {
        return this.f40229ad;
    }

    /* renamed from: N */
    public String m26315N() {
        return this.f40228ac;
    }

    /* renamed from: O */
    public String m26316O() {
        return this.f40216aB;
    }

    /* renamed from: P */
    public String m26317P() {
        return this.f40236ar;
    }

    /* renamed from: Q */
    public String m26318Q() {
        return this.f40226aa;
    }

    /* renamed from: s */
    public void m26409s(String str) {
        this.f40226aa = str;
    }

    /* renamed from: R */
    public String m26319R() {
        return this.f40215aA;
    }

    /* renamed from: S */
    public int m26320S() {
        return this.f40230ae;
    }

    /* renamed from: a */
    public void m26328a(int i) {
        this.f40230ae = i;
    }

    /* renamed from: T */
    public void m26321T() {
        Logger.m26788d(f40149a, "resetting click url");
        this.f40229ad = null;
    }

    /* renamed from: a */
    public void m26339a(String str, boolean z) {
        Logger.m26788d(f40149a, "setting click url to: ", str);
        this.f40229ad = str;
        this.f40254bk = z;
    }

    /* renamed from: g */
    public void m26384g(boolean z) {
        this.f40202I = z;
    }

    /* renamed from: a */
    public void m26337a(String str, String str2, String str3) {
        this.f40233ah = str;
        if (str2 != null) {
            this.f40252bi = str2;
        }
    }

    /* renamed from: t */
    public void m26411t(String str) {
        this.f40252bi = str;
    }

    /* renamed from: U */
    public void m26322U() {
        this.f40233ah = null;
        this.f40252bi = null;
    }

    /* renamed from: u */
    public void m26413u(String str) {
        if (str != null) {
            if (this.f40234ai == null) {
                this.f40234ai = str;
                return;
            }
            if (!this.f40234ai.contains(str)) {
                this.f40234ai += C5626m.f40460ac + str;
                return;
            }
            Logger.m26788d(f40149a, "setDebugInfo ci debug info already contains the string. skipping. content : ", str);
        }
    }

    /* renamed from: V */
    public void m26323V() {
        this.f40234ai = null;
    }

    /* renamed from: W */
    public String m26324W() {
        return this.f40234ai;
    }

    /* renamed from: X */
    public String m26325X() {
        return this.f40233ah;
    }

    /* renamed from: Y */
    public String m26326Y() {
        return this.f40252bi;
    }

    /* renamed from: a */
    public boolean m26345a(Map<Integer, CreativeInfo> map) {
        if (this.f40230ae == 0) {
            return false;
        }
        synchronized (map) {
            map.put(Integer.valueOf(this.f40230ae), this);
        }
        return true;
    }

    /* renamed from: b */
    public boolean m26368b(Map<Integer, CreativeInfo> map) {
        CreativeInfo remove;
        if (this.f40230ae == 0) {
            return false;
        }
        synchronized (map) {
            remove = map.remove(Integer.valueOf(this.f40230ae));
        }
        return remove != null;
    }

    /* renamed from: c */
    public boolean m26373c(Map<String, CreativeInfo> map) {
        CreativeInfo remove;
        if (!WebView.class.getCanonicalName().equals(this.f40221aV)) {
            return false;
        }
        synchronized (map) {
            remove = map.remove(this.f40221aV);
        }
        return remove != null;
    }

    /* renamed from: a */
    public void m26342a(List<String> list) {
        this.f40235aj = list;
    }

    /* renamed from: Z */
    public List<String> m26327Z() {
        return this.f40235aj;
    }

    /* renamed from: b */
    public void mo26366b(List<String> list) {
        if (list != null) {
            for (String str : list) {
                if (str != null) {
                    String m26293D = m26293D(str);
                    String m26302E = m26302E(str);
                    if (!TextUtils.isEmpty(m26293D)) {
                        if (mo26288b(str) || mo26288b(m26293D) || mo26288b(m26302E) || str.startsWith(f40162aR)) {
                            Logger.m26788d(f40149a, "classifyPrefetchUrl ", this.f40226aa, " url is a prefetch url ", str);
                            m26420y(m26293D);
                        } else if (mo26415v(m26293D) && !m26293D.equals(this.f40229ad)) {
                            Logger.m26788d(f40149a, "classifyPrefetchUrl ", this.f40226aa, " url is a dsp url ", str);
                            m26418x(m26293D);
                        } else {
                            Logger.m26788d(f40149a, "classifyPrefetchUrl ", this.f40226aa, " url is not a prefetch nor a dsp url and will be discarded : ", str);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public void m26369c(List<String> list) {
        if (list != null) {
            Logger.printFullVerboseLog(f40149a, "add prefetch urls : ", list);
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                m26420y(it.next());
            }
        }
    }

    /* renamed from: v */
    protected boolean mo26415v(String str) {
        return C5614g.m26236a(this.f40226aa, str);
    }

    /* renamed from: b */
    protected boolean mo26288b(String str) {
        return C5672n.m26975a(str, (Map<String, String>) null);
    }

    /* renamed from: w */
    public void m26416w(String str) {
        if (mo26415v(str)) {
            m26418x(str);
        }
    }

    /* renamed from: a */
    public void m26341a(ArrayList<String> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                m26418x(it.next());
            }
        }
    }

    /* renamed from: x */
    public void m26418x(String str) {
        String m26293D = m26293D(str);
        if (!TextUtils.isEmpty(m26293D) && !this.f40239au.contains(m26293D)) {
            if (!this.f40241ax.contains(m26293D)) {
                Logger.m26788d(f40149a, "add dsp domain url - adding the following url: ", m26293D);
                synchronized (this.f40206N) {
                    this.f40206N.add(m26293D);
                }
                return;
            }
            Logger.m26788d(f40149a, "add dsp domain url: avoid adding a recommendation resource", m26293D);
            this.f40242ay = true;
        }
    }

    /* renamed from: y */
    public void m26420y(String str) {
        String m26293D = m26293D(str);
        if (!TextUtils.isEmpty(m26293D)) {
            if (this.f40231af != null) {
                synchronized (this.f40207P) {
                    if (!this.f40231af.contains(m26293D)) {
                        this.f40207P.add(m26293D);
                    }
                }
                return;
            }
            Logger.m26788d(f40149a, "add prefetch Url: Url is in the WebView urls exclusion list , will not be added : ", m26293D);
        }
    }

    /* renamed from: b */
    public void m26365b(ArrayList<String> arrayList) {
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                m26420y(it.next());
            }
        }
    }

    /* renamed from: z */
    public void m26422z(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f40231af != null) {
                synchronized (this.f40207P) {
                    if (!this.f40231af.contains(str)) {
                        Logger.m26788d(f40149a, "adding prefetch text: ", str.trim());
                        this.f40207P.add("text:" + str.trim());
                    }
                }
                return;
            }
            Logger.m26788d(f40149a, "add prefetch text: already in the list, will not be added: ", str);
        }
    }

    /* renamed from: A */
    public void m26295A(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.f40231af != null) {
                synchronized (this.f40207P) {
                    if (!this.f40231af.contains(str)) {
                        this.f40207P.add(f40162aR + str);
                    }
                }
                return;
            }
            Logger.m26788d(f40149a, "add prefetch element: already in the list, will not be added: ", str);
        }
    }

    /* renamed from: B */
    public void m26296B(String str) {
        if (str != null && !str.isEmpty()) {
            synchronized (this.f40224aY) {
                this.f40224aY.add(str);
            }
        }
    }

    /* renamed from: C */
    public void m26299C(String str) {
        String m26293D = m26293D(str);
        if (!TextUtils.isEmpty(m26293D)) {
            synchronized (this.f40239au) {
                this.f40239au.add(m26293D);
            }
        }
        synchronized (this.f40206N) {
            this.f40206N.remove(m26293D);
        }
    }

    public String toString() {
        Bundle mo26290b = mo26290b();
        mo26290b.putBoolean(f40142C, this.f40211W);
        return "ci hash=" + hashCode() + ", matchingObjectAddress=" + this.f40221aV + ", event id=" + this.f40218aD + ", id=" + this.f40213Y + ", stopCollectingResources=" + this.f40217aC + ", " + mo26290b;
    }

    /* renamed from: aa */
    public String m26346aa() {
        Bundle bundle = new Bundle();
        bundle.putString(f40174c, this.f40213Y);
        if (this.f40221aV != null) {
            bundle.putString(f40154aJ, this.f40221aV);
        }
        if (this.f40218aD != null) {
            bundle.putString("event_id", this.f40218aD);
        }
        return "ci hash=" + hashCode() + ", " + bundle;
    }

    /* renamed from: ab */
    public Timestamp m26347ab() {
        return this.f40209R;
    }

    /* renamed from: ac */
    public long m26348ac() {
        return this.f40225aZ;
    }

    /* renamed from: ad */
    public void m26349ad() {
        this.f40225aZ = SystemClock.elapsedRealtime();
    }

    /* renamed from: D */
    public static String m26293D(String str) {
        return TextUtils.isEmpty(str) ? str : C5669k.m26926g(C5672n.m27027z(str));
    }

    /* renamed from: E */
    protected String m26302E(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, Constants.ENCODING);
        } catch (Throwable th) {
            Logger.m26788d(f40149a, "Failure in encode url. This url will be sent as is in the next event. ", th.getMessage(), ". Url=", str);
            return str;
        }
    }

    /* renamed from: ae */
    public void m26350ae() {
        this.f40214Z = true;
    }

    /* renamed from: F */
    public void mo26304F(String str) {
        this.f40212X = str;
    }

    /* renamed from: af */
    public String mo26351af() {
        return this.f40228ac;
    }

    /* renamed from: ag */
    public long m26352ag() {
        return this.f40227ab;
    }

    /* renamed from: ah */
    public void m26353ah() {
        C5601b m25940k = CreativeInfoManager.m25940k(this.f40226aa);
        if (m25940k != null) {
            this.f40209R = new Timestamp(System.currentTimeMillis() + m25940k.m26001e(AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE));
        } else {
            this.f40209R = new Timestamp(System.currentTimeMillis() + new C5651d().m26704T());
        }
        Logger.m26788d(f40149a, "set expiration time - sdk: ", this.f40226aa, ", max age: ", this.f40209R);
    }

    /* renamed from: ai */
    public boolean m26354ai() {
        return this.f40251bh;
    }

    /* renamed from: h */
    public void m26388h(boolean z) {
        this.f40251bh = z;
    }

    /* renamed from: aj */
    public String m26355aj() {
        return this.f40222aW;
    }

    /* renamed from: ak */
    public String m26356ak() {
        return this.f40221aV;
    }

    /* renamed from: a */
    public void m26335a(Object obj) {
        if (obj != null) {
            this.f40222aW = obj.getClass().getCanonicalName();
            this.f40221aV = BrandSafetyUtils.m25366a(obj);
        } else {
            this.f40222aW = null;
            this.f40221aV = null;
        }
        Logger.m26788d(f40149a, "set matching object - type: ", this.f40222aW, ", address: ", this.f40221aV, ", ad id: ", this.f40213Y);
    }

    /* renamed from: b */
    public void m26364b(String str, String str2) {
        this.f40221aV = str;
        this.f40222aW = str2;
    }

    /* renamed from: al */
    public void m26357al() {
        long j = this.f40227ab;
        this.f40227ab = C5672n.m26980b(SystemClock.elapsedRealtime());
        Logger.m26788d(f40149a, "prefetch timestamp reset. old value = ", Long.valueOf(j), ", new value = ", Long.valueOf(this.f40227ab));
    }

    /* renamed from: G */
    public void m26306G(String str) {
        String m26293D = m26293D(str);
        synchronized (this.f40231af) {
            this.f40231af.add(m26293D);
        }
    }

    /* renamed from: am */
    public List<String> m26358am() {
        return this.f40231af;
    }

    /* renamed from: an */
    public boolean m26359an() {
        return this.f40247bd;
    }

    /* renamed from: ao */
    public void m26360ao() {
        this.f40247bd = true;
    }

    /* renamed from: a */
    public void mo26331a(CreativeInfo creativeInfo) {
    }

    /* renamed from: a */
    public void m26340a(String str, C5626m.a... aVarArr) {
        try {
            this.f40249bf.m26533a(str, aVarArr);
        } catch (NullPointerException e) {
            Logger.m26788d(f40149a, "add impression log event failed: type=", str, ", impressionLog=", this.f40249bf);
        }
    }

    /* renamed from: a */
    public void m26334a(Long l, Long l2, String str, C5626m.a... aVarArr) {
        try {
            this.f40249bf.m26532a(l, l2, str, aVarArr);
        } catch (NullPointerException e) {
            Logger.m26788d(f40149a, "add impression log event failed: type=", str, ", impressionLog=", this.f40249bf);
        }
    }

    /* renamed from: ap */
    public boolean m26361ap() {
        return this.f40254bk;
    }

    /* renamed from: H */
    public void m26308H(String str) {
        this.f40238at = str;
    }

    /* renamed from: aq */
    public boolean m26362aq() {
        return this.f40244ba;
    }

    /* renamed from: a */
    public void m26333a(Boolean bool) {
        this.f40244ba = bool.booleanValue();
    }

    /* renamed from: I */
    public void m26310I(String str) {
        if (str != null) {
            this.f40255bl.add(str);
        }
    }

    /* renamed from: ar */
    public List<String> m26363ar() {
        return this.f40255bl;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.f40198E != null) {
            jSONObject.put("adType", this.f40198E.name());
        }
        if (!TextUtils.isEmpty(this.f40213Y)) {
            jSONObject.put("id", this.f40213Y);
        }
        if (!this.f40231af.isEmpty()) {
            synchronized (this.f40231af) {
                jSONObject.put("excludedWebViewResourceUrlsList", C5662d.m26836a(this.f40231af));
            }
        }
        jSONObject.put("mediaFileWithJsAppAttributeExists", this.f40214Z);
        if (!TextUtils.isEmpty(this.f40199F)) {
            jSONObject.put("downstreamStruct", this.f40199F);
        }
        if (!TextUtils.isEmpty(this.f40220aU)) {
            jSONObject.put("adUnitId", this.f40220aU);
        }
        jSONObject.put("shouldReportId", this.f40200G);
        jSONObject.put("shouldReportPrefetchTimestamp", this.f40201H);
        jSONObject.put("isPortraitOrientation", this.f40202I);
        if (!TextUtils.isEmpty(this.f40226aa)) {
            jSONObject.put("sdk", this.f40226aa);
        }
        if (!TextUtils.isEmpty(this.f40215aA)) {
            jSONObject.put("actualSdk", this.f40215aA);
        }
        jSONObject.put(f40173b, this.f40227ab);
        if (!TextUtils.isEmpty(this.f40228ac)) {
            jSONObject.put(C5216o9.f36920s, this.f40228ac);
        }
        if (!TextUtils.isEmpty(this.f40216aB)) {
            jSONObject.put("dspCreativeId", this.f40216aB);
        }
        if (!TextUtils.isEmpty(this.f40236ar)) {
            jSONObject.put("buyerId", this.f40236ar);
        }
        if (!TextUtils.isEmpty(this.f40237as)) {
            jSONObject.put("adSystem", this.f40237as);
        }
        if (!TextUtils.isEmpty(this.f40229ad)) {
            jSONObject.put("clickUrl", this.f40229ad);
        }
        if (!TextUtils.isEmpty(this.f40203J)) {
            jSONObject.put("videoUrl", this.f40203J);
        }
        if (!TextUtils.isEmpty(this.f40238at)) {
            jSONObject.put("endCardUrl", this.f40238at);
        }
        jSONObject.put("stopCollectingResources", this.f40217aC);
        jSONObject.put("contentHashCode", this.f40230ae);
        if (!TextUtils.isEmpty(this.f40218aD)) {
            jSONObject.put("eventId", this.f40218aD);
        }
        jSONObject.put("fill", this.f40232ag);
        jSONObject.put("fresh", this.f40251bh);
        if (!TextUtils.isEmpty(this.f40233ah)) {
            jSONObject.put("matchingMethod", this.f40233ah);
        }
        if (!TextUtils.isEmpty(this.f40252bi)) {
            jSONObject.put("matchingMethodDetails", this.f40252bi);
        }
        if (!TextUtils.isEmpty(this.f40221aV)) {
            jSONObject.put("matchingObjectAddress", this.f40221aV);
        }
        if (!TextUtils.isEmpty(this.f40222aW)) {
            jSONObject.put("matchingObjectType", this.f40222aW);
        }
        if (!TextUtils.isEmpty(this.f40234ai)) {
            jSONObject.put("ciDebugInfo", this.f40234ai);
        }
        if (!TextUtils.isEmpty(this.f40219aE)) {
            jSONObject.put(C5216o9.f36907f, this.f40219aE);
        }
        if (!TextUtils.isEmpty(this.f40204K)) {
            jSONObject.put("placementId", this.f40204K);
        }
        if (!TextUtils.isEmpty(this.f40205M)) {
            jSONObject.put("packageName", this.f40205M);
        }
        if (!TextUtils.isEmpty(this.f40223aX)) {
            jSONObject.put("adDomain", this.f40223aX);
        }
        if (this.f40235aj != null) {
            jSONObject.put("adText", C5662d.m26836a(this.f40235aj));
        }
        jSONObject.put("dspUrlList", C5662d.m26836a(this.f40206N));
        jSONObject.put("prefetchUrlList", C5662d.m26836a(this.f40207P));
        if (!TextUtils.isEmpty(this.f40208Q)) {
            jSONObject.put("sdkVersion", this.f40208Q);
        }
        if (!this.f40239au.isEmpty()) {
            jSONObject.put("vastAdTagUriList", C5662d.m26836a(this.f40239au));
        }
        jSONObject.put("expirationTimestamp", this.f40209R != null ? Long.valueOf(this.f40209R.getTime()) : null);
        jSONObject.put("lastAccessTimeMillis", this.f40225aZ);
        jSONObject.put("isVideoEndCard", this.f40210U);
        jSONObject.put("isWebsiteEndCard", this.f40244ba);
        jSONObject.put("isEcommerceCollageAd", this.f40245bb);
        jSONObject.put("adHasVideoLoadingScreen", this.f40246bc);
        jSONObject.put("isVastAd", this.f40240av);
        jSONObject.put(f40142C, this.f40211W);
        jSONObject.put("isMultipleAds", this.f40247bd);
        if (!TextUtils.isEmpty(this.f40212X)) {
            jSONObject.put("vastAdParameters", this.f40212X);
        }
        jSONObject.put("isEventIDUpdated", this.f40248be);
        jSONObject.put("isShoppingCollageCreative", this.f40253bj);
        jSONObject.put("impressionLog", this.f40249bf.mo25502i());
        if (!this.f40250bg.isEmpty()) {
            jSONObject.put("recommendations", C5662d.m26836a(this.f40250bg));
        }
        if (!this.f40241ax.isEmpty()) {
            jSONObject.put("recommendationsResources", C5662d.m26836a(this.f40241ax));
        }
        jSONObject.put("recommendationDisplayed", this.f40242ay);
        jSONObject.put("isClickUrlFromPrefetch", this.f40254bk);
        if (this.f40224aY != null && !this.f40224aY.isEmpty()) {
            jSONObject.put("prefetchUrlSha256List", C5662d.m26836a(this.f40224aY));
        }
        jSONObject.put("vastDocVersionList", C5662d.m26836a(this.f40255bl));
        return jSONObject;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            long currentTimeMillis = System.currentTimeMillis();
            long m25861a = currentTimeMillis + CreativeInfoManager.m25861a(this.f40226aa, AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_MAX_AGE, 1200000L);
            String optString = jSONObject.optString("adType", "");
            this.f40198E = optString.isEmpty() ? null : BrandSafetyUtils.AdType.valueOf(optString);
            this.f40213Y = jSONObject.optString("id", "");
            this.f40231af.addAll(C5662d.m26839b(jSONObject.optJSONArray("excludedWebViewResourceUrlsList")));
            this.f40214Z = jSONObject.optBoolean("mediaFileWithJsAppAttributeExists", false);
            this.f40199F = jSONObject.optString("downstreamStruct", "");
            this.f40220aU = jSONObject.optString("adUnitId", "");
            this.f40200G = jSONObject.optBoolean("shouldReportId", false);
            this.f40201H = jSONObject.optBoolean("shouldReportPrefetchTimestamp", false);
            this.f40202I = jSONObject.optBoolean("isPortraitOrientation", false);
            this.f40226aa = jSONObject.optString("sdk", "");
            this.f40215aA = jSONObject.optString("actualSdk", "");
            this.f40227ab = jSONObject.optLong(f40173b, currentTimeMillis);
            this.f40228ac = jSONObject.optString(C5216o9.f36920s, "");
            this.f40216aB = jSONObject.optString("dspCreativeId", "");
            this.f40236ar = jSONObject.optString("buyerId", "");
            this.f40237as = jSONObject.optString("adSystem", "");
            this.f40229ad = jSONObject.optString("clickUrl", "");
            this.f40203J = jSONObject.optString("videoUrl", "");
            this.f40238at = jSONObject.optString("endCardUrl", "");
            this.f40217aC = jSONObject.optBoolean("stopCollectingResources", false);
            this.f40230ae = jSONObject.optInt("contentHashCode", 0);
            this.f40218aD = jSONObject.optString("eventId", "");
            this.f40232ag = jSONObject.optBoolean("fill", false);
            this.f40251bh = jSONObject.optBoolean("fresh", true);
            this.f40233ah = jSONObject.optString("matchingMethod", "");
            this.f40252bi = jSONObject.optString("matchingMethodDetails", "");
            this.f40221aV = jSONObject.optString("matchingObjectAddress", "");
            this.f40222aW = jSONObject.optString("matchingObjectType", "");
            this.f40234ai = jSONObject.optString("ciDebugInfo", "");
            this.f40219aE = jSONObject.optString(C5216o9.f36907f, "");
            this.f40204K = jSONObject.optString("placementId", "");
            this.f40205M = jSONObject.optString("packageName", "");
            this.f40223aX = jSONObject.optString("adDomain", "");
            this.f40235aj = C5662d.m26839b(jSONObject.optJSONArray("adText"));
            this.f40206N.addAll(C5662d.m26839b(jSONObject.optJSONArray("dspUrlList")));
            this.f40207P.addAll(C5662d.m26839b(jSONObject.optJSONArray("prefetchUrlList")));
            this.f40208Q = jSONObject.optString("sdkVersion", "");
            this.f40239au.addAll(C5662d.m26839b(jSONObject.optJSONArray("vastAdTagUriList")));
            this.f40209R = new Timestamp(jSONObject.optLong("expirationTimestamp", m25861a));
            this.f40225aZ = jSONObject.optLong("lastAccessTimeMillis", currentTimeMillis);
            this.f40210U = jSONObject.optBoolean("isVideoEndCard", false);
            this.f40244ba = jSONObject.optBoolean("isWebsiteEndCard", false);
            this.f40245bb = jSONObject.optBoolean("isEcommerceCollageAd", false);
            this.f40246bc = jSONObject.optBoolean("adHasVideoLoadingScreen", false);
            this.f40240av = jSONObject.optBoolean("isVastAd", false);
            this.f40211W = jSONObject.optBoolean(f40142C, false);
            this.f40247bd = jSONObject.optBoolean("isMultipleAds", false);
            this.f40212X = jSONObject.optString("vastAdParameters", "");
            this.f40248be = jSONObject.optBoolean("isEventIDUpdated", false);
            this.f40253bj = jSONObject.optBoolean("isShoppingCollageCreative", false);
            this.f40249bf.mo25494a(jSONObject.optJSONObject("impressionLog"));
            this.f40250bg.addAll(C5662d.m26839b(jSONObject.optJSONArray("recommendations")));
            this.f40241ax.addAll(C5662d.m26839b(jSONObject.optJSONArray("recommendationsResources")));
            this.f40242ay = jSONObject.optBoolean("recommendationDisplayed", false);
            this.f40254bk = jSONObject.optBoolean("isClickUrlFromPrefetch", false);
            this.f40224aY.addAll(C5662d.m26839b(jSONObject.optJSONArray("prefetchUrlSha256List")));
            this.f40255bl.addAll(C5662d.m26839b(jSONObject.optJSONArray("vastDocVersionList")));
        }
    }
}
