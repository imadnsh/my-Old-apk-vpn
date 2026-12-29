package com.safedk.android.analytics.events;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.RedirectData;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.utils.C5662d;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SimpleConcurrentHashSet;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class BrandSafetyEvent extends StatsEvent {

    /* renamed from: a */
    public static final String f40601a = "click_url";

    /* renamed from: aI */
    public static final String f40602aI = "revenue_event";

    /* renamed from: aP */
    public static final String f40609aP = "webview_resource_urls";

    /* renamed from: aQ */
    public static final String f40610aQ = "webview_resource_urls_expanded";

    /* renamed from: aR */
    public static final String f40611aR = "ci_matching_method";

    /* renamed from: aS */
    public static final String f40612aS = "vast_versions";

    /* renamed from: a_ */
    private static final String f40614a_ = "BrandSafetyEvent";

    /* renamed from: ac */
    public static final String f40616ac = "max_network_name";

    /* renamed from: ad */
    public static final String f40617ad = "network_name";

    /* renamed from: ae */
    public static final String f40618ae = "dsp_name";

    /* renamed from: af */
    public static final String f40619af = "custom_js_network_name";

    /* renamed from: ag */
    public static final String f40620ag = "is_first_session";

    /* renamed from: ah */
    public static final String f40621ah = "event_id";

    /* renamed from: ao */
    public static final String f40622ao = "max_creative_id";

    /* renamed from: ap */
    public static final String f40623ap = "creative_id";

    /* renamed from: aq */
    public static final String f40624aq = "did_fail_display_received";

    /* renamed from: ar */
    public static final String f40625ar = "will_display_received";

    /* renamed from: as */
    public static final String f40626as = "is_banner_view_detected";

    /* renamed from: at */
    public static final String f40627at = "image_slot";

    /* renamed from: au */
    public static final String f40628au = "interval_between_display_messages";

    /* renamed from: av */
    public static final String f40629av = "detected_view_proportions";

    /* renamed from: aw */
    public static final String f40630aw = "device_orientation";

    /* renamed from: ay */
    public static final String f40631ay = "multi_ad_uuid";

    /* renamed from: b */
    public static final String f40632b = "foreground_activity";

    /* renamed from: bf */
    private static final String f40633bf = "REWARD";

    /* renamed from: c */
    public static final String f40635c = "impression_id";

    /* renamed from: d */
    public static final String f40636d = "viewing_time";

    /* renamed from: g */
    public static final String f40639g = "app_package_name";

    /* renamed from: h */
    public static final String f40640h = "dsp_domains";

    /* renamed from: i */
    public static final String f40641i = "ad_format";

    /* renamed from: j */
    public static final String f40642j = "ad_format_type";

    /* renamed from: k */
    public static final String f40643k = "third_party_ad_placement_id";

    /* renamed from: m */
    public static final String f40645m = "sdk_version";

    /* renamed from: n */
    public static final String f40646n = "impression";

    /* renamed from: o */
    public static final String f40647o = "image_file_size";

    /* renamed from: p */
    public static final String f40648p = "image_uniformity";

    /* renamed from: q */
    public static final String f40649q = "image_id";

    /* renamed from: r */
    public static final String f40650r = "image_orientation";

    /* renamed from: s */
    public static final String f40651s = "is_animated";
    private static final long serialVersionUID = 2;

    /* renamed from: t */
    public static final String f40652t = "is_clicked";

    /* renamed from: u */
    public static final String f40653u = "ad_recommendations";

    /* renamed from: v */
    public static final String f40654v = "is_next_session";

    /* renamed from: L */
    private int f40655L;

    /* renamed from: M */
    private String f40656M;

    /* renamed from: N */
    private String f40657N;

    /* renamed from: O */
    private transient Bundle f40658O;

    /* renamed from: P */
    private String f40659P;

    /* renamed from: Q */
    private String f40660Q;

    /* renamed from: R */
    private long f40661R;

    /* renamed from: S */
    private String f40662S;

    /* renamed from: T */
    private String f40663T;

    /* renamed from: U */
    private String f40664U;

    /* renamed from: V */
    private boolean f40665V;

    /* renamed from: W */
    private String f40666W;

    /* renamed from: X */
    private boolean f40667X;

    /* renamed from: Y */
    private long f40668Y;

    /* renamed from: Z */
    private float f40669Z;

    /* renamed from: aA */
    private String f40670aA;

    /* renamed from: aB */
    private String f40671aB;

    /* renamed from: aC */
    private String f40672aC;

    /* renamed from: aD */
    private String f40673aD;

    /* renamed from: aE */
    private String f40674aE;

    /* renamed from: aF */
    private boolean f40675aF;

    /* renamed from: aG */
    private boolean f40676aG;

    /* renamed from: aH */
    private boolean f40677aH;

    /* renamed from: aU */
    String f40678aU;

    /* renamed from: aV */
    HashSet<String> f40679aV;

    /* renamed from: aW */
    Boolean f40680aW;

    /* renamed from: aX */
    HashSet<String> f40681aX;

    /* renamed from: aY */
    HashSet<String> f40682aY;

    /* renamed from: aZ */
    HashSet<String> f40683aZ;

    /* renamed from: aa */
    private BrandSafetyUtils.ScreenShotOrientation f40684aa;

    /* renamed from: ai */
    private boolean f40685ai;

    /* renamed from: aj */
    private boolean f40686aj;

    /* renamed from: ak */
    private int f40687ak;

    /* renamed from: al */
    private long f40688al;

    /* renamed from: am */
    private float f40689am;

    /* renamed from: an */
    private String f40690an;

    /* renamed from: ba */
    HashSet<String> f40691ba;

    /* renamed from: bb */
    Boolean f40692bb;

    /* renamed from: bc */
    HashSet<String> f40693bc;

    /* renamed from: bd */
    List<String> f40694bd;

    /* renamed from: be */
    List<String> f40695be;

    /* renamed from: bh */
    private String f40696bh;

    /* renamed from: bi */
    private String f40697bi;

    /* renamed from: bj */
    private String f40698bj;

    /* renamed from: bk */
    private String f40699bk;

    /* renamed from: bl */
    private boolean f40700bl;

    /* renamed from: bm */
    private RedirectData f40701bm;

    /* renamed from: bn */
    private int f40702bn;

    /* renamed from: e */
    public static final String f40637e = "slot_number";

    /* renamed from: f */
    public static final String f40638f = "zone_id";

    /* renamed from: l */
    public static final String f40644l = "max_ad_unit_id";

    /* renamed from: ab */
    private static final Set<String> f40615ab = new HashSet(Arrays.asList("impression_id", StatsEvent.f40761z, "sdk_uuid", f40637e, "ad_format_type", f40638f, f40644l));

    /* renamed from: aJ */
    public static final String f40603aJ = "is_cross_origin_iframe_in_webview";

    /* renamed from: aK */
    public static final String f40604aK = "webpage_resource_url_list";

    /* renamed from: aL */
    public static final String f40605aL = "network_resource_url_list";

    /* renamed from: aM */
    public static final String f40606aM = "expanded_webpage_resource_url_list";

    /* renamed from: aN */
    public static final String f40607aN = "expanded_network_resource_url_list";

    /* renamed from: aT */
    public static final String f40613aT = "is_hidden_iframe_in_webview";

    /* renamed from: aO */
    public static final String f40608aO = "webpage_hidden_resource_urls";

    /* renamed from: bg */
    private static final Set<String> f40634bg = new HashSet(Arrays.asList(f40603aJ, f40604aK, f40605aL, f40606aM, f40607aN, f40613aT, f40608aO));

    public enum AdFormatType {
        INTER,
        REWARD,
        BANNER,
        LEADER,
        MREC,
        APPOPEN,
        NATIVE
    }

    public BrandSafetyEvent() {
        this.f40659P = null;
        this.f40660Q = null;
        this.f40665V = false;
        this.f40666W = null;
        this.f40667X = false;
        this.f40674aE = null;
        this.f40678aU = null;
        this.f40675aF = false;
        this.f40699bk = null;
        this.f40680aW = null;
        this.f40692bb = null;
        this.f40676aG = false;
        this.f40700bl = false;
        this.f40685ai = false;
        this.f40686aj = false;
        this.f40687ak = 0;
        this.f40688al = 0L;
        this.f40689am = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f40690an = null;
        this.f40677aH = false;
        this.f40701bm = null;
        this.f40702bn = 0;
        this.f40694bd = Arrays.asList(BrandSafetyUtils.f38776j, f40633bf, BrandSafetyUtils.f38778l);
        this.f40695be = null;
        this.f40764E = StatsCollector.EventType.BrandSafety;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0388 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0371 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x035e A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x034b A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0338 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0279 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02da A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e1 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x032e A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0341 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0354 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0367 A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x037e A[Catch: all -> 0x03b6, TryCatch #4 {all -> 0x03b6, blocks: (B:60:0x0250, B:62:0x0254, B:64:0x0260, B:65:0x0273, B:67:0x0279, B:68:0x028c, B:70:0x02ca, B:72:0x02d0, B:74:0x02d4, B:76:0x02da, B:77:0x02e1, B:78:0x02ff, B:81:0x0314, B:82:0x0328, B:84:0x032e, B:85:0x033d, B:87:0x0341, B:88:0x0350, B:90:0x0354, B:91:0x0363, B:93:0x0367, B:94:0x0376, B:96:0x037e, B:97:0x038d, B:98:0x038f, B:100:0x0388, B:101:0x0371, B:102:0x035e, B:103:0x034b, B:104:0x0338, B:14:0x03b4), top: B:4:0x0061 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BrandSafetyEvent(java.lang.String r21, int r22, java.lang.String r23, boolean r24, java.lang.String r25, com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo r26, long r27, java.lang.String r29, java.lang.String r30, java.lang.String r31, long r32, boolean r34, android.os.Bundle r35, com.safedk.android.analytics.brandsafety.BrandSafetyUtils.ScreenShotOrientation r36, boolean r37, long r38, float r40, int r41, boolean r42, boolean r43, java.lang.String r44, java.lang.String r45, boolean r46, java.lang.String r47, java.lang.String r48, java.lang.String r49, com.safedk.android.analytics.brandsafety.RedirectData r50, int r51, java.util.HashSet<java.lang.String> r52, java.lang.Boolean r53, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r54, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r55, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r56, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r57, java.lang.Boolean r58, com.safedk.android.utils.SimpleConcurrentHashSet<java.lang.String> r59) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.events.BrandSafetyEvent.<init>(java.lang.String, int, java.lang.String, boolean, java.lang.String, com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, long, java.lang.String, java.lang.String, java.lang.String, long, boolean, android.os.Bundle, com.safedk.android.analytics.brandsafety.BrandSafetyUtils$ScreenShotOrientation, boolean, long, float, int, boolean, boolean, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, com.safedk.android.analytics.brandsafety.RedirectData, int, java.util.HashSet, java.lang.Boolean, com.safedk.android.utils.SimpleConcurrentHashSet, com.safedk.android.utils.SimpleConcurrentHashSet, com.safedk.android.utils.SimpleConcurrentHashSet, com.safedk.android.utils.SimpleConcurrentHashSet, java.lang.Boolean, com.safedk.android.utils.SimpleConcurrentHashSet):void");
    }

    public BrandSafetyEvent(String sdk, int slotNumber, String hashValue, boolean clicked, String clickUrl, CreativeInfo creativeInfo, long timestamp, String foregroundActivityName, String impressionMd5, String multiAdUuid, boolean isMature, Bundle applovinData, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, long imageFileSize, float imageUniformity, int imageSlot, boolean willDisplayReceived, boolean isBannerViewDetected, long intervalBetweenDisplayMessages, float detectedViewProportions, String deviceOrientation, boolean isScarAdMobAd, boolean isFirstSession, String eventId, String maxCreativeId, boolean didFailDisplayReceived, String revenueEventValue, String debugInfo, String impressionLog, RedirectData redirectData, int redirectCount, HashSet<String> dspUrlList, Boolean isCrossOriginIframeInWebpage, SimpleConcurrentHashSet<String> webPageResourceUrlList, SimpleConcurrentHashSet<String> networkResourceUrlList, SimpleConcurrentHashSet<String> expandedWebPageResourceUrlList, SimpleConcurrentHashSet<String> expandedNetworkResourceUrlList, Boolean isHiddenIframeInWebpage, SimpleConcurrentHashSet<String> hiddenWebPageResourceUrlList) {
        this(sdk, slotNumber, hashValue, clicked, clickUrl, creativeInfo, timestamp, foregroundActivityName, impressionMd5, multiAdUuid, 0L, isMature, applovinData, screenShotOrientation, false, imageFileSize, imageUniformity, imageSlot, isScarAdMobAd, isFirstSession, eventId, maxCreativeId, didFailDisplayReceived, revenueEventValue, debugInfo, impressionLog, redirectData, redirectCount, dspUrlList, isCrossOriginIframeInWebpage, webPageResourceUrlList, networkResourceUrlList, expandedWebPageResourceUrlList, expandedNetworkResourceUrlList, isHiddenIframeInWebpage, hiddenWebPageResourceUrlList);
        this.f40676aG = true;
        this.f40685ai = willDisplayReceived;
        this.f40686aj = isBannerViewDetected;
        this.f40688al = intervalBetweenDisplayMessages;
        this.f40689am = detectedViewProportions;
        this.f40690an = deviceOrientation;
    }

    public BrandSafetyEvent(String sdk, int slotNumber, String hashValue, boolean clicked, String clickUrl, CreativeInfo creativeInfo, long timestamp, String foregroundActivityName, String impressionMd5, String multiAdUuid, boolean isMature, Bundle applovinData, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, long imageFileSize, float imageUniformity, int imageSlot, boolean willDisplayReceived, boolean isAdViewDetected, long intervalBetweenDisplayMessages, float detectedViewProportions, String deviceOrientation, boolean isFirstSession, String eventId, String maxCreativeId, boolean didFailDisplayReceived, String revenueEventValue, String debugInfo, String impressionLog) {
        this(sdk, slotNumber, hashValue, clicked, clickUrl, creativeInfo, timestamp, foregroundActivityName, impressionMd5, multiAdUuid, 0L, isMature, applovinData, screenShotOrientation, false, imageFileSize, imageUniformity, imageSlot, false, isFirstSession, eventId, maxCreativeId, didFailDisplayReceived, revenueEventValue, debugInfo, impressionLog, null, 0, null, false, null, null, null, null, false, null);
        this.f40700bl = true;
        this.f40685ai = willDisplayReceived;
        this.f40686aj = isAdViewDetected;
        this.f40688al = intervalBetweenDisplayMessages;
        this.f40689am = detectedViewProportions;
        this.f40690an = deviceOrientation;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a */
    public StatsCollector.EventType mo26601a() {
        return StatsCollector.EventType.BrandSafety;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: b */
    public String mo26604b() {
        return this.f40660Q;
    }

    /* renamed from: c */
    public void m26605c() {
        this.f40666W = null;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a */
    public synchronized void mo26602a(StatsEvent statsEvent) {
        boolean z;
        BrandSafetyEvent brandSafetyEvent = (BrandSafetyEvent) statsEvent;
        boolean z2 = false;
        Logger.m26788d(f40614a_, "doAggregation removing dsp urls list. local dspUrlList = ", this.f40679aV, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        this.f40679aV = new HashSet<>();
        Bundle bundle = brandSafetyEvent.f40658O;
        if (bundle != null) {
            Logger.m26788d(f40614a_, "Aggregating downstream struct. eventCreativeValues=", bundle);
            this.f40658O = bundle;
            this.f40657N = brandSafetyEvent.f40657N;
        } else {
            Logger.m26788d(f40614a_, "doAggregation setting dsp urls list");
            if (brandSafetyEvent.f40679aV != null) {
                this.f40679aV.addAll(brandSafetyEvent.f40679aV);
            }
        }
        String str = brandSafetyEvent.f40656M;
        if (!TextUtils.isEmpty(str)) {
            this.f40656M = str;
        }
        long m26638l = statsEvent.m26638l();
        if (m26638l != 0 && m26638l < this.f40766G) {
            this.f40766G = m26638l;
        }
        long j = brandSafetyEvent.f40661R;
        if (j > 0 && j > this.f40661R) {
            this.f40661R = j;
        }
        if (brandSafetyEvent.f40666W != null) {
            Logger.m26788d(f40614a_, "doAggregation updating screenShotHashValue to '", brandSafetyEvent.f40666W, "' , image_file_size to ", Long.valueOf(brandSafetyEvent.f40668Y), " and image_max_uniform_pixels to ", Float.valueOf(brandSafetyEvent.f40669Z));
            this.f40666W = brandSafetyEvent.f40666W;
            this.f40668Y = brandSafetyEvent.f40668Y;
            this.f40669Z = brandSafetyEvent.f40669Z;
            this.f40687ak = brandSafetyEvent.f40687ak;
            BrandSafetyUtils.ScreenShotOrientation screenShotOrientation = brandSafetyEvent.f40684aa;
            if (screenShotOrientation != null && screenShotOrientation != BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED) {
                Logger.m26788d(f40614a_, "doAggregation updating screenShotOrientation to '", screenShotOrientation, "'");
                this.f40684aa = screenShotOrientation;
            }
        } else {
            Logger.m26788d(f40614a_, "doAggregation updating image hash to null");
            this.f40666W = null;
            this.f40668Y = 0L;
            this.f40687ak = 0;
            this.f40684aa = null;
            this.f40669Z = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        boolean z3 = brandSafetyEvent.f40665V;
        if (z3) {
            this.f40665V = z3 && (brandSafetyEvent.f40696bh == null || (this.f40663T != null && this.f40694bd.contains(this.f40663T) && CreativeInfoManager.m25904a(this.f40762C, AdNetworkConfiguration.ALLOW_FULL_SCREEN_MULTI_CLICK_URL_UPDATES, false)));
        } else if (brandSafetyEvent.f40696bh != null) {
            this.f40665V = false;
            Logger.m26788d(f40614a_, "doAggregation reset clicked due to multi ad");
        }
        this.f40667X = brandSafetyEvent.f40667X;
        this.f40671aB = brandSafetyEvent.f40671aB;
        this.f40696bh = brandSafetyEvent.f40696bh;
        if (this.f40674aE == null && brandSafetyEvent.f40674aE != null) {
            this.f40674aE = brandSafetyEvent.f40674aE;
            Logger.m26788d(f40614a_, "doAggregation updating eventId to ", this.f40674aE);
        }
        if (this.f40762C != null && !this.f40762C.equals(brandSafetyEvent.f40762C) && this.f40658O != null) {
            Logger.m26788d(f40614a_, "doAggregation incompatible SDK. current: ", this.f40762C, ", new: ", brandSafetyEvent.f40762C);
            String string = this.f40658O.getString(CreativeInfo.f40178g, "");
            this.f40658O.putString(CreativeInfo.f40178g, string + "|sdk=" + this.f40762C + ";newSdk=" + brandSafetyEvent.f40762C);
        }
        if (this.f40678aU == null && brandSafetyEvent.f40678aU != null) {
            this.f40678aU = brandSafetyEvent.f40678aU;
            Logger.m26788d(f40614a_, "doAggregation updating revenueEventValue to ", this.f40678aU);
        }
        if (this.f40659P == null) {
            this.f40659P = brandSafetyEvent.f40659P;
            Logger.m26788d(f40614a_, "doAggregation updating foregroundActivityName to ", this.f40659P);
        }
        this.f40685ai = brandSafetyEvent.f40685ai;
        this.f40686aj = brandSafetyEvent.f40686aj;
        this.f40688al = brandSafetyEvent.f40688al;
        this.f40701bm = brandSafetyEvent.f40701bm;
        this.f40702bn = brandSafetyEvent.f40702bn;
        this.f40689am = brandSafetyEvent.f40689am;
        this.f40697bi = brandSafetyEvent.f40697bi;
        this.f40698bj = brandSafetyEvent.f40698bj;
        this.f40675aF = brandSafetyEvent.f40675aF;
        if (brandSafetyEvent.f40681aX != null) {
            synchronized (this.f40681aX) {
                this.f40681aX.addAll(brandSafetyEvent.f40681aX);
            }
        }
        if (brandSafetyEvent.f40682aY != null) {
            synchronized (this.f40682aY) {
                this.f40682aY.addAll(brandSafetyEvent.f40682aY);
            }
        }
        if (brandSafetyEvent.f40691ba != null) {
            synchronized (this.f40691ba) {
                this.f40691ba.addAll(brandSafetyEvent.f40691ba);
            }
        }
        if (brandSafetyEvent.f40683aZ != null) {
            synchronized (this.f40683aZ) {
                this.f40683aZ.addAll(brandSafetyEvent.f40683aZ);
            }
        }
        if (brandSafetyEvent.f40693bc != null) {
            synchronized (this.f40693bc) {
                this.f40693bc.addAll(brandSafetyEvent.f40693bc);
            }
        }
        if (brandSafetyEvent.f40680aW != null) {
            if (this.f40680aW == null) {
                z = brandSafetyEvent.f40680aW.booleanValue();
            } else {
                if (!this.f40680aW.booleanValue() && !brandSafetyEvent.f40680aW.booleanValue()) {
                    z = false;
                }
                z = true;
            }
            this.f40680aW = Boolean.valueOf(z);
        }
        if (brandSafetyEvent.f40692bb != null) {
            if (this.f40692bb == null) {
                z2 = brandSafetyEvent.f40692bb.booleanValue();
            } else {
                if (!this.f40692bb.booleanValue() && !brandSafetyEvent.f40692bb.booleanValue()) {
                }
                z2 = true;
            }
            this.f40692bb = Boolean.valueOf(z2);
        }
        if (brandSafetyEvent.f40699bk != null) {
            this.f40699bk = brandSafetyEvent.f40699bk;
        }
        this.f40677aH = brandSafetyEvent.f40677aH;
        if (brandSafetyEvent.f40695be != null) {
            this.f40695be = brandSafetyEvent.f40695be;
        }
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: d */
    public synchronized Bundle mo26606d() {
        Bundle mo26606d;
        mo26606d = super.mo26606d();
        if (this.f40655L > 0) {
            mo26606d.putInt(f40637e, this.f40655L);
        }
        if (!TextUtils.isEmpty(this.f40656M)) {
            mo26606d.putString(f40601a, this.f40656M);
        }
        if (this.f40658O != null && !this.f40658O.isEmpty()) {
            mo26606d.putAll(this.f40658O);
        } else if (this.f40677aH) {
            mo26606d.putString(CreativeInfo.f40188q, "/scar-admob");
        } else if (this.f40679aV != null && !this.f40679aV.isEmpty()) {
            mo26606d.putStringArrayList(f40640h, new ArrayList<>(this.f40679aV));
        }
        if (!TextUtils.isEmpty(this.f40659P)) {
            mo26606d.putString("foreground_activity", this.f40659P);
        }
        mo26606d.putString("impression_id", this.f40660Q);
        if (!TextUtils.isEmpty(this.f40696bh)) {
            mo26606d.putString(f40631ay, this.f40696bh);
        }
        if (this.f40661R > 0) {
            mo26606d.putLong(f40636d, this.f40661R);
        }
        if (!TextUtils.isEmpty(this.f40662S)) {
            mo26606d.putString(f40644l, this.f40662S);
        }
        if (!TextUtils.isEmpty(this.f40670aA)) {
            mo26606d.putString(f40616ac, this.f40670aA);
        }
        if (!TextUtils.isEmpty(this.f40671aB)) {
            mo26606d.putString(f40622ao, this.f40671aB);
        }
        if (!TextUtils.isEmpty(this.f40673aD)) {
            mo26606d.putString(f40619af, this.f40673aD);
        }
        if (!TextUtils.isEmpty(this.f40672aC) && !mo26606d.containsKey(CreativeInfo.f40144L)) {
            mo26606d.putString(CreativeInfo.f40144L, this.f40672aC);
        }
        if (!TextUtils.isEmpty(this.f40762C)) {
            if (mo26606d.getString("ad_format_type") == null || "com.unity3d.ads".equals(this.f40762C) || C5666h.f41177p.equals(this.f40762C)) {
                mo26606d.putString("ad_format_type", this.f40663T);
            }
            if (mo26606d.getString(f40638f) == null || "com.unity3d.ads".equals(this.f40762C) || C5666h.f41177p.equals(this.f40762C)) {
                mo26606d.putString(f40638f, this.f40664U);
            }
        } else {
            Logger.m26788d(f40614a_, "Sdk field value is null.");
        }
        if (mo26606d.getString("ad_format_type") == null && this.f40701bm != null && this.f40701bm.f39064t != null) {
            mo26606d.putString("ad_format_type", this.f40701bm.f39064t.name());
        }
        mo26606d.putString(StatsEvent.f40761z, "impression");
        if (!TextUtils.isEmpty(this.f40666W)) {
            mo26606d.putString("image_id", this.f40666W);
            if (!this.f40676aG && !this.f40700bl) {
                mo26606d.putBoolean(f40651s, this.f40667X);
            }
            if (this.f40684aa != null) {
                mo26606d.putString("image_orientation", this.f40684aa.name().toLowerCase());
            }
            mo26606d.putLong(f40647o, this.f40668Y);
            mo26606d.putFloat(f40648p, this.f40669Z);
            mo26606d.putInt(f40627at, this.f40687ak);
        }
        mo26606d.putBoolean(f40652t, this.f40665V);
        mo26606d.putBoolean(f40654v, this.f40769J);
        if (!TextUtils.isEmpty(this.f40697bi)) {
            String string = mo26606d.getString(CreativeInfo.f40178g);
            if (string != null) {
                mo26606d.putString(CreativeInfo.f40178g, string + C5626m.f40460ac + this.f40697bi);
            } else {
                mo26606d.putString(CreativeInfo.f40178g, this.f40697bi);
            }
        }
        if (!TextUtils.isEmpty(this.f40698bj)) {
            mo26606d.putString(CreativeInfo.f40177f, this.f40698bj);
        }
        Logger.m26788d(f40614a_, "add impression log to bundle: ", this.f40698bj);
        if (this.f40676aG || this.f40700bl) {
            mo26606d.putBoolean(f40625ar, this.f40685ai);
            mo26606d.putBoolean(f40626as, this.f40686aj);
            if (this.f40676aG && this.f40688al != Long.MAX_VALUE) {
                mo26606d.putLong(f40628au, this.f40688al);
            }
            if (this.f40689am > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                mo26606d.putFloat(f40629av, this.f40689am);
            }
            mo26606d.putString(f40630aw, this.f40690an);
        }
        if (!this.f40700bl && this.f40701bm != null) {
            mo26606d.putAll(this.f40701bm.m25661a());
            this.f40701bm.m25662a("RedirectCount=" + this.f40702bn);
            if (!TextUtils.isEmpty(this.f40701bm.f39061q)) {
                String string2 = mo26606d.getString(CreativeInfo.f40178g);
                if (string2 != null) {
                    mo26606d.putString(CreativeInfo.f40178g, string2 + C5626m.f40460ac + this.f40701bm.f39061q);
                } else {
                    mo26606d.putString(CreativeInfo.f40178g, this.f40701bm.f39061q);
                }
            }
        }
        mo26606d.putBoolean(f40620ag, this.f40771az);
        if (!TextUtils.isEmpty(this.f40674aE)) {
            mo26606d.putString("event_id", this.f40674aE);
        }
        mo26606d.putBoolean(f40624aq, this.f40675aF);
        if (!TextUtils.isEmpty(this.f40678aU)) {
            mo26606d.putString("revenue_event", this.f40678aU);
        }
        if (this.f40680aW != null) {
            mo26606d.putBoolean(f40603aJ, this.f40680aW.booleanValue());
        }
        if (this.f40692bb != null) {
            mo26606d.putBoolean(f40613aT, this.f40692bb.booleanValue());
        }
        if (this.f40691ba != null && !this.f40691ba.isEmpty()) {
            if (this.f40701bm != null && !this.f40701bm.f39054j && !this.f40701bm.f39055k) {
                synchronized (this.f40681aX) {
                    this.f40681aX.addAll(this.f40691ba);
                }
                synchronized (this.f40691ba) {
                    this.f40691ba.clear();
                }
            } else {
                mo26606d.putStringArrayList(f40606aM, new ArrayList<>(this.f40691ba));
            }
        }
        if (this.f40681aX != null && !this.f40681aX.isEmpty()) {
            mo26606d.putStringArrayList(f40604aK, new ArrayList<>(this.f40681aX));
        }
        if (this.f40683aZ != null && !this.f40683aZ.isEmpty()) {
            if (this.f40701bm != null && !this.f40701bm.f39054j && !this.f40701bm.f39055k) {
                synchronized (this.f40682aY) {
                    this.f40682aY.addAll(this.f40683aZ);
                }
                synchronized (this.f40683aZ) {
                    this.f40683aZ.clear();
                }
            } else {
                mo26606d.putStringArrayList(f40607aN, new ArrayList<>(this.f40683aZ));
            }
        }
        if (this.f40682aY != null && !this.f40682aY.isEmpty()) {
            mo26606d.putStringArrayList(f40605aL, new ArrayList<>(this.f40682aY));
        }
        if (this.f40693bc != null && !this.f40693bc.isEmpty()) {
            mo26606d.putStringArrayList(f40608aO, new ArrayList<>(this.f40693bc));
        }
        if (!TextUtils.isEmpty(this.f40699bk)) {
            mo26606d.putString(f40611aR, this.f40699bk);
        }
        Logger.m26788d(f40614a_, "add matching method to bundle: ", this.f40699bk);
        if (this.f40695be != null) {
            mo26606d.putStringArrayList(f40612aS, new ArrayList<>(this.f40695be));
        }
        return mo26606d;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: e */
    public Set<String> mo26607e() {
        HashSet hashSet = new HashSet(f40615ab);
        if (this.f40762C != null && this.f40762C.equals(C5666h.f41169h)) {
            hashSet.add(f40601a);
        }
        return hashSet;
    }

    /* renamed from: f */
    public static Set<String> m26599f() {
        return f40634bg;
    }

    /* renamed from: b */
    private static Map<String, Object> m26598b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (bundle.size() == 0) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap(bundle.size());
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null) {
                if (obj instanceof Bundle) {
                    hashMap.put(str, m26598b((Bundle) obj));
                } else if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (!arrayList.isEmpty() && (arrayList.get(0) instanceof Bundle)) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (next instanceof Bundle) {
                                arrayList2.add(m26598b((Bundle) next));
                            }
                        }
                        hashMap.put(str, arrayList2);
                    } else {
                        hashMap.put(str, arrayList);
                    }
                } else {
                    hashMap.put(str, obj);
                }
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    private static Bundle m26596a(Map<String, Object> map) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                bundle.putString(str, (String) obj);
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof ArrayList) {
                bundle.putStringArrayList(str, (ArrayList) obj);
            }
        }
        return bundle;
    }

    /* renamed from: b */
    private String m26597b(String str) {
        String adFormatType;
        Logger.m26788d(f40614a_, "getAdFormatTypeFromMaxAdFormType called, input=", str);
        if (BrandSafetyUtils.f38776j.equals(str)) {
            adFormatType = AdFormatType.INTER.toString();
        } else if (BrandSafetyUtils.f38777k.equals(str)) {
            adFormatType = AdFormatType.REWARD.toString();
        } else if ("BANNER".equals(str) || BrandSafetyUtils.f38780n.equals(str)) {
            adFormatType = AdFormatType.BANNER.toString();
        } else if (BrandSafetyUtils.f38778l.equals(str)) {
            adFormatType = AdFormatType.APPOPEN.toString();
        } else if (BrandSafetyUtils.f38781o.equals(str)) {
            adFormatType = AdFormatType.MREC.toString();
        } else if ("NATIVE".equals(str)) {
            adFormatType = AdFormatType.NATIVE.toString();
        } else {
            adFormatType = null;
        }
        Logger.m26788d(f40614a_, "getAdFormatTypeFromMaxAdFormType returned  ", adFormatType);
        return adFormatType;
    }

    /* renamed from: g */
    public String m26608g() {
        return this.f40678aU;
    }

    /* renamed from: a */
    public void m26603a(String str) {
        this.f40678aU = str;
    }

    /* renamed from: h */
    public String m26609h() {
        return this.f40666W;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0124 A[Catch: Exception -> 0x0291, TryCatch #0 {Exception -> 0x0291, blocks: (B:3:0x0007, B:5:0x001c, B:7:0x0022, B:8:0x0026, B:11:0x0047, B:13:0x005e, B:15:0x0064, B:16:0x0067, B:18:0x006f, B:20:0x0075, B:21:0x0078, B:23:0x0082, B:24:0x008e, B:27:0x0098, B:28:0x009e, B:31:0x00d8, B:34:0x00e9, B:36:0x00f8, B:44:0x010d, B:46:0x0113, B:48:0x0118, B:50:0x011e, B:52:0x0124, B:53:0x012c, B:55:0x0135, B:57:0x013d, B:59:0x0143, B:61:0x0152, B:63:0x0158, B:64:0x0162, B:66:0x01f8, B:67:0x0201, B:69:0x0209, B:70:0x021a, B:72:0x0222, B:74:0x0235, B:76:0x0248, B:77:0x025a, B:78:0x026b, B:85:0x0270, B:87:0x0276, B:88:0x027a, B:90:0x0280, B:93:0x028c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135 A[Catch: Exception -> 0x0291, TryCatch #0 {Exception -> 0x0291, blocks: (B:3:0x0007, B:5:0x001c, B:7:0x0022, B:8:0x0026, B:11:0x0047, B:13:0x005e, B:15:0x0064, B:16:0x0067, B:18:0x006f, B:20:0x0075, B:21:0x0078, B:23:0x0082, B:24:0x008e, B:27:0x0098, B:28:0x009e, B:31:0x00d8, B:34:0x00e9, B:36:0x00f8, B:44:0x010d, B:46:0x0113, B:48:0x0118, B:50:0x011e, B:52:0x0124, B:53:0x012c, B:55:0x0135, B:57:0x013d, B:59:0x0143, B:61:0x0152, B:63:0x0158, B:64:0x0162, B:66:0x01f8, B:67:0x0201, B:69:0x0209, B:70:0x021a, B:72:0x0222, B:74:0x0235, B:76:0x0248, B:77:0x025a, B:78:0x026b, B:85:0x0270, B:87:0x0276, B:88:0x027a, B:90:0x0280, B:93:0x028c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f8 A[Catch: Exception -> 0x0291, TryCatch #0 {Exception -> 0x0291, blocks: (B:3:0x0007, B:5:0x001c, B:7:0x0022, B:8:0x0026, B:11:0x0047, B:13:0x005e, B:15:0x0064, B:16:0x0067, B:18:0x006f, B:20:0x0075, B:21:0x0078, B:23:0x0082, B:24:0x008e, B:27:0x0098, B:28:0x009e, B:31:0x00d8, B:34:0x00e9, B:36:0x00f8, B:44:0x010d, B:46:0x0113, B:48:0x0118, B:50:0x011e, B:52:0x0124, B:53:0x012c, B:55:0x0135, B:57:0x013d, B:59:0x0143, B:61:0x0152, B:63:0x0158, B:64:0x0162, B:66:0x01f8, B:67:0x0201, B:69:0x0209, B:70:0x021a, B:72:0x0222, B:74:0x0235, B:76:0x0248, B:77:0x025a, B:78:0x026b, B:85:0x0270, B:87:0x0276, B:88:0x027a, B:90:0x0280, B:93:0x028c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0209 A[Catch: Exception -> 0x0291, TryCatch #0 {Exception -> 0x0291, blocks: (B:3:0x0007, B:5:0x001c, B:7:0x0022, B:8:0x0026, B:11:0x0047, B:13:0x005e, B:15:0x0064, B:16:0x0067, B:18:0x006f, B:20:0x0075, B:21:0x0078, B:23:0x0082, B:24:0x008e, B:27:0x0098, B:28:0x009e, B:31:0x00d8, B:34:0x00e9, B:36:0x00f8, B:44:0x010d, B:46:0x0113, B:48:0x0118, B:50:0x011e, B:52:0x0124, B:53:0x012c, B:55:0x0135, B:57:0x013d, B:59:0x0143, B:61:0x0152, B:63:0x0158, B:64:0x0162, B:66:0x01f8, B:67:0x0201, B:69:0x0209, B:70:0x021a, B:72:0x0222, B:74:0x0235, B:76:0x0248, B:77:0x025a, B:78:0x026b, B:85:0x0270, B:87:0x0276, B:88:0x027a, B:90:0x0280, B:93:0x028c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0222 A[Catch: Exception -> 0x0291, TryCatch #0 {Exception -> 0x0291, blocks: (B:3:0x0007, B:5:0x001c, B:7:0x0022, B:8:0x0026, B:11:0x0047, B:13:0x005e, B:15:0x0064, B:16:0x0067, B:18:0x006f, B:20:0x0075, B:21:0x0078, B:23:0x0082, B:24:0x008e, B:27:0x0098, B:28:0x009e, B:31:0x00d8, B:34:0x00e9, B:36:0x00f8, B:44:0x010d, B:46:0x0113, B:48:0x0118, B:50:0x011e, B:52:0x0124, B:53:0x012c, B:55:0x0135, B:57:0x013d, B:59:0x0143, B:61:0x0152, B:63:0x0158, B:64:0x0162, B:66:0x01f8, B:67:0x0201, B:69:0x0209, B:70:0x021a, B:72:0x0222, B:74:0x0235, B:76:0x0248, B:77:0x025a, B:78:0x026b, B:85:0x0270, B:87:0x0276, B:88:0x027a, B:90:0x0280, B:93:0x028c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0235 A[Catch: Exception -> 0x0291, TryCatch #0 {Exception -> 0x0291, blocks: (B:3:0x0007, B:5:0x001c, B:7:0x0022, B:8:0x0026, B:11:0x0047, B:13:0x005e, B:15:0x0064, B:16:0x0067, B:18:0x006f, B:20:0x0075, B:21:0x0078, B:23:0x0082, B:24:0x008e, B:27:0x0098, B:28:0x009e, B:31:0x00d8, B:34:0x00e9, B:36:0x00f8, B:44:0x010d, B:46:0x0113, B:48:0x0118, B:50:0x011e, B:52:0x0124, B:53:0x012c, B:55:0x0135, B:57:0x013d, B:59:0x0143, B:61:0x0152, B:63:0x0158, B:64:0x0162, B:66:0x01f8, B:67:0x0201, B:69:0x0209, B:70:0x021a, B:72:0x0222, B:74:0x0235, B:76:0x0248, B:77:0x025a, B:78:0x026b, B:85:0x0270, B:87:0x0276, B:88:0x027a, B:90:0x0280, B:93:0x028c), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ff  */
    @Override // com.safedk.android.analytics.events.base.StatsEvent
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.os.Bundle mo26600a(android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.events.BrandSafetyEvent.mo26600a(android.os.Bundle):android.os.Bundle");
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        mo25502i.put("slotNumber", this.f40655L);
        if (!TextUtils.isEmpty(this.f40656M)) {
            mo25502i.put("clickUrl", this.f40656M);
        }
        if (!TextUtils.isEmpty(this.f40657N)) {
            mo25502i.put("addedCreativeInfoKey", this.f40657N);
        }
        if (!TextUtils.isEmpty(this.f40659P)) {
            mo25502i.put("foregroundActivityName", this.f40659P);
        }
        if (!TextUtils.isEmpty(this.f40660Q)) {
            mo25502i.put("impressionId", this.f40660Q);
        }
        if (!TextUtils.isEmpty(this.f40696bh)) {
            mo25502i.put("multiAdUuid", this.f40696bh);
        }
        mo25502i.put("viewingTime", this.f40661R);
        if (!TextUtils.isEmpty(this.f40662S)) {
            mo25502i.put("maxAdUnitId", this.f40662S);
        }
        if (!TextUtils.isEmpty(this.f40670aA)) {
            mo25502i.put("maxNetworkName", this.f40670aA);
        }
        if (!TextUtils.isEmpty(this.f40663T)) {
            mo25502i.put("applovinDataAdFormatType", this.f40663T);
        }
        if (!TextUtils.isEmpty(this.f40664U)) {
            mo25502i.put("applovinData3rdPartyPlacementId", this.f40664U);
        }
        if (!TextUtils.isEmpty(this.f40671aB)) {
            mo25502i.put("maxCreativeId", this.f40671aB);
        }
        if (!TextUtils.isEmpty(this.f40672aC)) {
            mo25502i.put("dspName", this.f40672aC);
        }
        if (!TextUtils.isEmpty(this.f40673aD)) {
            mo25502i.put("customJsNetworkName", this.f40673aD);
        }
        mo25502i.put("clicked", this.f40665V);
        if (!TextUtils.isEmpty(this.f40666W)) {
            mo25502i.put("screenShotHashValue", this.f40666W);
        }
        mo25502i.put("isAnimated", this.f40667X);
        mo25502i.put("imageFileSize", this.f40668Y);
        mo25502i.put("imageUniformity", this.f40669Z);
        if (!TextUtils.isEmpty(this.f40674aE)) {
            mo25502i.put("eventId", this.f40674aE);
        }
        if (!TextUtils.isEmpty(this.f40678aU)) {
            mo25502i.put("revenueEventValue", this.f40678aU);
        }
        if (this.f40684aa != null) {
            mo25502i.put("screenShotOrientation", this.f40684aa.name());
        }
        mo25502i.put("didFailDisplayReceived", this.f40675aF);
        if (!TextUtils.isEmpty(this.f40697bi)) {
            mo25502i.put("debugInfo", this.f40697bi);
        }
        if (!TextUtils.isEmpty(this.f40698bj)) {
            mo25502i.put("impressionLog", this.f40698bj);
        }
        mo25502i.put(C5126m4.f35757w, this.f40676aG);
        mo25502i.put("isNative", this.f40700bl);
        mo25502i.put("willDisplayReceived", this.f40685ai);
        mo25502i.put("isBannerViewDetected", this.f40686aj);
        mo25502i.put("imageSlot", this.f40687ak);
        mo25502i.put("intervalBetweenDisplayMessages", this.f40688al);
        mo25502i.put("detectedViewProportions", this.f40689am);
        if (!TextUtils.isEmpty(this.f40690an)) {
            mo25502i.put(C5126m4.j.f36006A, this.f40690an);
        }
        mo25502i.put("isScarAdMobAd", this.f40677aH);
        if (this.f40701bm != null) {
            mo25502i.put("redirectData", this.f40701bm.mo25502i());
        }
        mo25502i.put("redirectCount", this.f40702bn);
        if (this.f40679aV != null) {
            mo25502i.put("dspUrlList", C5662d.m26836a(this.f40679aV));
        }
        if (this.f40680aW != null) {
            mo25502i.put("isCrossOriginIframeInWebpage", this.f40680aW);
        }
        if (this.f40692bb != null) {
            mo25502i.put("isHiddenIframeInWebpage", this.f40692bb);
        }
        if (this.f40681aX != null) {
            mo25502i.put("webPageResourceUrlList", C5662d.m26836a(this.f40681aX));
        }
        if (this.f40682aY != null) {
            mo25502i.put("networkResourceUrlList", C5662d.m26836a(this.f40682aY));
        }
        if (this.f40683aZ != null) {
            mo25502i.put("expandedNetworkResourceUrlList", C5662d.m26836a(this.f40683aZ));
        }
        if (this.f40691ba != null) {
            mo25502i.put("expandedWebPageResourceUrlList", C5662d.m26836a(this.f40691ba));
        }
        if (this.f40693bc != null) {
            mo25502i.put("hiddenWebPageResourceUrlList", C5662d.m26836a(this.f40693bc));
        }
        if (!TextUtils.isEmpty(this.f40699bk)) {
            mo25502i.put("matchingMethod", this.f40699bk);
        }
        if (this.f40658O != null) {
            mo25502i.put("addedCreativeInfoValues", C5662d.m26837a(this.f40658O));
        }
        if (this.f40695be != null) {
            mo25502i.put("vastDocVersionList", C5662d.m26836a(this.f40695be));
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.events.base.StatsEvent, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40655L = jSONObject.optInt("slotNumber", 0);
            this.f40656M = jSONObject.optString("clickUrl", "");
            this.f40657N = jSONObject.optString("addedCreativeInfoKey", "");
            this.f40659P = jSONObject.optString("foregroundActivityName", "");
            this.f40660Q = jSONObject.optString("impressionId", "");
            this.f40696bh = jSONObject.optString("multiAdUuid", "");
            this.f40661R = jSONObject.optLong("viewingTime", 0L);
            this.f40662S = jSONObject.optString("maxAdUnitId", "");
            this.f40670aA = jSONObject.optString("maxNetworkName", "");
            this.f40663T = jSONObject.optString("applovinDataAdFormatType", "");
            this.f40664U = jSONObject.optString("applovinData3rdPartyPlacementId", "");
            this.f40671aB = jSONObject.optString("maxCreativeId", "");
            this.f40672aC = jSONObject.optString("dspName", "");
            this.f40673aD = jSONObject.optString("customJsNetworkName", "");
            this.f40665V = jSONObject.optBoolean("clicked", false);
            this.f40666W = jSONObject.optString("screenShotHashValue", "");
            this.f40667X = jSONObject.optBoolean("isAnimated", false);
            this.f40668Y = jSONObject.optLong("imageFileSize", 0L);
            this.f40669Z = (float) jSONObject.optDouble("imageUniformity", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            this.f40674aE = jSONObject.optString("eventId", "");
            this.f40678aU = jSONObject.optString("revenueEventValue", "");
            this.f40684aa = BrandSafetyUtils.ScreenShotOrientation.valueOf(jSONObject.optString("screenShotOrientation", BrandSafetyUtils.ScreenShotOrientation.NOT_INITIALIZED.name()));
            this.f40675aF = jSONObject.optBoolean("didFailDisplayReceived", false);
            this.f40697bi = jSONObject.optString("debugInfo", "");
            this.f40698bj = jSONObject.optString("impressionLog", "");
            this.f40699bk = jSONObject.optString("matchingMethod", "");
            this.f40676aG = jSONObject.optBoolean(C5126m4.f35757w, false);
            this.f40700bl = jSONObject.optBoolean("isNative", false);
            this.f40685ai = jSONObject.optBoolean("willDisplayReceived", false);
            this.f40686aj = jSONObject.optBoolean("isBannerViewDetected", false);
            this.f40687ak = jSONObject.optInt("imageSlot", 0);
            this.f40688al = jSONObject.optLong("intervalBetweenDisplayMessages", 0L);
            this.f40689am = (float) jSONObject.optDouble("detectedViewProportions", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            this.f40690an = jSONObject.optString(C5126m4.j.f36006A, "");
            this.f40677aH = jSONObject.optBoolean("isScarAdMobAd", false);
            this.f40702bn = jSONObject.optInt("redirectCount", 0);
            if (jSONObject.has("isCrossOriginIframeInWebpage") && !jSONObject.isNull("isCrossOriginIframeInWebpage")) {
                this.f40680aW = Boolean.valueOf(jSONObject.optBoolean("isCrossOriginIframeInWebpage"));
            }
            if (jSONObject.has("isHiddenIframeInWebpage") && !jSONObject.isNull("isHiddenIframeInWebpage")) {
                this.f40692bb = Boolean.valueOf(jSONObject.optBoolean("isHiddenIframeInWebpage"));
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("dspUrlList");
            if (optJSONArray != null) {
                this.f40679aV = new HashSet<>(C5662d.m26839b(optJSONArray));
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("webPageResourceUrlList");
            if (optJSONArray2 != null) {
                this.f40681aX = new HashSet<>(C5662d.m26839b(optJSONArray2));
            }
            JSONArray optJSONArray3 = jSONObject.optJSONArray("networkResourceUrlList");
            if (optJSONArray3 != null) {
                this.f40682aY = new HashSet<>(C5662d.m26839b(optJSONArray3));
            }
            JSONArray optJSONArray4 = jSONObject.optJSONArray("expandedNetworkResourceUrlList");
            if (optJSONArray4 != null) {
                this.f40683aZ = new HashSet<>(C5662d.m26839b(optJSONArray4));
            }
            JSONArray optJSONArray5 = jSONObject.optJSONArray("expandedWebPageResourceUrlList");
            if (optJSONArray5 != null) {
                this.f40691ba = new HashSet<>(C5662d.m26839b(optJSONArray5));
            }
            JSONArray optJSONArray6 = jSONObject.optJSONArray("hiddenWebageResourceUrlList");
            if (optJSONArray6 != null) {
                this.f40693bc = new HashSet<>(C5662d.m26839b(optJSONArray6));
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("redirectData");
            if (optJSONObject != null) {
                this.f40701bm = new RedirectData();
                this.f40701bm.mo25494a(optJSONObject);
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("addedCreativeInfoValues");
            if (optJSONObject2 != null) {
                this.f40658O = m26596a(C5662d.m26840b(optJSONObject2));
            }
            JSONArray optJSONArray7 = jSONObject.optJSONArray("vastDocVersionList");
            if (optJSONArray7 != null) {
                this.f40695be = C5662d.m26839b(optJSONArray7);
            }
        }
    }
}
