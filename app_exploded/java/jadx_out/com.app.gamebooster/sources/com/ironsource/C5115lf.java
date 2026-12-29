package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.C4949d4;
import com.ironsource.InterfaceC4934c8;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adquality.C5139a;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.lf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5115lf {

    /* renamed from: A */
    protected static final boolean f35521A = false;

    /* renamed from: A0 */
    protected static final String f35522A0 = "parallelInit";

    /* renamed from: A1 */
    protected static final String f35523A1 = "adSourceName";

    /* renamed from: B */
    protected static final int f35524B = 60;

    /* renamed from: B0 */
    protected static final String f35525B0 = "waitUntilAllProvidersFinishInit";

    /* renamed from: B1 */
    protected static final String f35526B1 = "providerNetworkKey";

    /* renamed from: C */
    protected static final int f35527C = 10000;

    /* renamed from: C0 */
    protected static final String f35528C0 = "sharedManagersThread";

    /* renamed from: C1 */
    protected static final String f35529C1 = "spId";

    /* renamed from: D */
    protected static final int f35530D = 10000;

    /* renamed from: D0 */
    protected static final String f35531D0 = "parallelLoad";

    /* renamed from: D1 */
    protected static final String f35532D1 = "mpis";

    /* renamed from: E */
    protected static final int f35533E = -1;

    /* renamed from: E0 */
    protected static final String f35534E0 = "bidderExclusive";

    /* renamed from: E1 */
    protected static final String f35535E1 = "auction";

    /* renamed from: F */
    protected static final int f35536F = 5000;

    /* renamed from: F0 */
    protected static final String f35537F0 = "adapterTimeOutInSeconds";

    /* renamed from: F1 */
    protected static final String f35538F1 = "auctionData";

    /* renamed from: G */
    protected static final int f35539G = 3;

    /* renamed from: G0 */
    protected static final String f35540G0 = "atim";

    /* renamed from: G1 */
    protected static final String f35541G1 = "auctioneerURL";

    /* renamed from: H */
    protected static final int f35542H = 3;

    /* renamed from: H0 */
    protected static final String f35543H0 = "bannerInterval";

    /* renamed from: H1 */
    protected static final String f35544H1 = "extAuctioneerURL";

    /* renamed from: I */
    protected static final int f35545I = 3;

    /* renamed from: I0 */
    protected static final String f35546I0 = "isOneFlow";

    /* renamed from: I1 */
    protected static final String f35547I1 = "objectPerWaterfall";

    /* renamed from: J */
    protected static final int f35548J = 0;

    /* renamed from: J0 */
    protected static final String f35549J0 = "expiredDurationInMinutes";

    /* renamed from: J1 */
    protected static final String f35550J1 = "minTimeBeforeFirstAuction";

    /* renamed from: K */
    protected static final int f35551K = 2;

    /* renamed from: K0 */
    protected static final String f35552K0 = "server";

    /* renamed from: K1 */
    protected static final String f35553K1 = "timeToWaitBeforeAuction";

    /* renamed from: L */
    protected static final int f35554L = 15;

    /* renamed from: L0 */
    protected static final String f35555L0 = "publisher";

    /* renamed from: L1 */
    protected static final String f35556L1 = "timeToWaitBeforeLoad";

    /* renamed from: M */
    protected static final long f35557M = 10000;

    /* renamed from: M0 */
    protected static final String f35558M0 = "console";

    /* renamed from: M1 */
    protected static final String f35559M1 = "auctionRetryInterval";

    /* renamed from: N */
    protected static final long f35560N = 3000;

    /* renamed from: N0 */
    protected static final String f35561N0 = "sendUltraEvents";

    /* renamed from: N1 */
    protected static final String f35562N1 = "isLoadWhileShow";

    /* renamed from: O */
    protected static final boolean f35563O = false;

    /* renamed from: O0 */
    protected static final String f35564O0 = "sendEventsToggle";

    /* renamed from: O1 */
    protected static final String f35565O1 = "auctionTrials";

    /* renamed from: P */
    protected static final boolean f35566P = false;

    /* renamed from: P0 */
    protected static final String f35567P0 = "eventsCompression";

    /* renamed from: P1 */
    protected static final String f35568P1 = "auctionTimeout";

    /* renamed from: Q */
    protected static final int f35569Q = 30000;

    /* renamed from: Q0 */
    protected static final String f35570Q0 = "eventsCompressionLevel";

    /* renamed from: Q1 */
    protected static final String f35571Q1 = "auctionSavedHistory";

    /* renamed from: R */
    protected static final int f35572R = -1;

    /* renamed from: R0 */
    protected static final String f35573R0 = "serverEventsURL";

    /* renamed from: R1 */
    protected static final String f35574R1 = "disableLoadWhileShowSupportFor";

    /* renamed from: S */
    protected static final int f35575S = 5000;

    /* renamed from: S0 */
    protected static final String f35576S0 = "serverEventsType";

    /* renamed from: S1 */
    protected static final String f35577S1 = "tokenPerAdapter";

    /* renamed from: T */
    protected static final int f35578T = 1;

    /* renamed from: T0 */
    protected static final String f35579T0 = "backupThreshold";

    /* renamed from: T1 */
    protected static final String f35580T1 = "enableAuctionFallback";

    /* renamed from: U */
    protected static final boolean f35581U = false;

    /* renamed from: U0 */
    protected static final String f35582U0 = "maxNumberOfEvents";

    /* renamed from: U1 */
    protected static final String f35583U1 = "enableMra";

    /* renamed from: V */
    protected static final int f35584V = 15000;

    /* renamed from: V0 */
    protected static final String f35585V0 = "maxEventsPerBatch";

    /* renamed from: V1 */
    protected static final String f35586V1 = "timeToDeleteOldWaterfallAfterAuction";

    /* renamed from: W */
    protected static final int f35587W = 15000;

    /* renamed from: W0 */
    protected static final String f35588W0 = "optOut";

    /* renamed from: W1 */
    protected static final String f35589W1 = "compressAuctionRequest";

    /* renamed from: X */
    protected static final String f35590X = "providerOrder";

    /* renamed from: X0 */
    protected static final String f35591X0 = "optIn";

    /* renamed from: X1 */
    protected static final String f35592X1 = "compressAuctionResponse";

    /* renamed from: Y */
    protected static final String f35593Y = "providerSettings";

    /* renamed from: Y0 */
    protected static final String f35594Y0 = "triggerEvents";

    /* renamed from: Y1 */
    protected static final String f35595Y1 = "encryptionVersion";

    /* renamed from: Z */
    protected static final String f35596Z = "configurations";

    /* renamed from: Z0 */
    protected static final String f35597Z0 = "nonConnectivityEvents";

    /* renamed from: Z1 */
    protected static final String f35598Z1 = "shouldSendBannerBURLFromImpression";

    /* renamed from: a0 */
    protected static final String f35599a0 = "genericParams";

    /* renamed from: a1 */
    protected static final String f35600a1 = "shouldSendPublisherLogsOnUIThread";

    /* renamed from: a2 */
    protected static final String f35601a2 = "impressionTimeout";

    /* renamed from: b0 */
    protected static final String f35602b0 = "adUnits";

    /* renamed from: b1 */
    protected static final String f35603b1 = "pixel";

    /* renamed from: b2 */
    protected static final String f35604b2 = "optInKeys";

    /* renamed from: c0 */
    protected static final String f35605c0 = "providerLoadName";

    /* renamed from: c1 */
    protected static final String f35606c1 = "pixelEventsUrl";

    /* renamed from: c2 */
    protected static final String f35607c2 = "tokenGenericParams";

    /* renamed from: d0 */
    protected static final String f35608d0 = "application";

    /* renamed from: d1 */
    protected static final String f35609d1 = "pixelEventsEnabled";

    /* renamed from: d2 */
    protected static final String f35610d2 = "compressToken";

    /* renamed from: e0 */
    protected static final String f35611e0 = "rewardedVideo";

    /* renamed from: e1 */
    protected static final String f35612e1 = "placements";

    /* renamed from: e2 */
    protected static final String f35613e2 = "compressExternalToken";

    /* renamed from: f0 */
    protected static final String f35614f0 = "interstitial";

    /* renamed from: f1 */
    protected static final String f35615f1 = "placementId";

    /* renamed from: f2 */
    protected static final String f35616f2 = "instanceType";

    /* renamed from: g0 */
    protected static final String f35617g0 = "banner";

    /* renamed from: g1 */
    protected static final String f35618g1 = "placementName";

    /* renamed from: g2 */
    protected static final String f35619g2 = "maxAdsPerSession";

    /* renamed from: h0 */
    protected static final String f35620h0 = "nativeAd";

    /* renamed from: h1 */
    protected static final String f35621h1 = "delivery";

    /* renamed from: h2 */
    protected static final String f35622h2 = "reward";

    /* renamed from: i0 */
    protected static final String f35623i0 = "integration";

    /* renamed from: i1 */
    protected static final String f35624i1 = "isDefault";

    /* renamed from: i2 */
    protected static final String f35625i2 = "name";

    /* renamed from: j0 */
    protected static final String f35626j0 = "loggers";

    /* renamed from: j1 */
    protected static final String f35627j1 = "capping";

    /* renamed from: j2 */
    protected static final String f35628j2 = "amount";

    /* renamed from: k0 */
    protected static final String f35629k0 = "segment";

    /* renamed from: k1 */
    protected static final String f35630k1 = "pacing";

    /* renamed from: k2 */
    protected static final String f35631k2 = "bannerRefreshRate";

    /* renamed from: l */
    public static final String f35632l = "appKey";

    /* renamed from: l0 */
    protected static final String f35633l0 = "events";

    /* renamed from: l1 */
    protected static final String f35634l1 = "enabled";

    /* renamed from: l2 */
    protected static final String f35635l2 = "protocolVersion";

    /* renamed from: m */
    public static final String f35636m = "userId";

    /* renamed from: m0 */
    protected static final String f35637m0 = "crashReporter";

    /* renamed from: m1 */
    protected static final String f35638m1 = "maxImpressions";

    /* renamed from: m2 */
    protected static final String f35639m2 = "adFormats";

    /* renamed from: n */
    public static final String f35640n = "response";

    /* renamed from: n0 */
    protected static final String f35641n0 = "token";

    /* renamed from: n1 */
    protected static final String f35642n1 = "numOfSeconds";

    /* renamed from: n2 */
    protected static final String f35643n2 = "adUnits";

    /* renamed from: o */
    protected static final String f35644o = "error";

    /* renamed from: o0 */
    protected static final String f35645o0 = "external";

    /* renamed from: o1 */
    protected static final String f35646o1 = "unit";

    /* renamed from: o2 */
    protected static final String f35647o2 = "rewarded";

    /* renamed from: p */
    protected static final int f35648p = 3;

    /* renamed from: p0 */
    protected static final String f35649p0 = "mediationTypes";

    /* renamed from: p1 */
    protected static final String f35650p1 = "virtualItemName";

    /* renamed from: p2 */
    public static final String f35651p2 = "preload";

    /* renamed from: q */
    protected static final boolean f35652q = false;

    /* renamed from: q0 */
    protected static final String f35653q0 = "providerDefaultInstance";

    /* renamed from: q1 */
    protected static final String f35654q1 = "virtualItemCount";

    /* renamed from: r */
    protected static final boolean f35655r = true;

    /* renamed from: r0 */
    protected static final String f35656r0 = "testSuite";

    /* renamed from: r1 */
    protected static final String f35657r1 = "uuidEnabled";

    /* renamed from: s */
    protected static final boolean f35658s = true;

    /* renamed from: s0 */
    protected static final String f35659s0 = "controllerUrl";

    /* renamed from: s1 */
    protected static final String f35660s1 = "abt";

    /* renamed from: t */
    protected static final int f35661t = 2;

    /* renamed from: t0 */
    protected static final String f35662t0 = "AdQuality";

    /* renamed from: t1 */
    protected static final String f35663t1 = "delayLoadFailure";

    /* renamed from: u */
    protected static final int f35664u = 2;

    /* renamed from: u0 */
    protected static final String f35665u0 = "initMode";

    /* renamed from: u1 */
    protected static final String f35666u1 = "keysToInclude";

    /* renamed from: v */
    protected static final int f35667v = 1;

    /* renamed from: v0 */
    protected static final String f35668v0 = "adq_init_blob";

    /* renamed from: v1 */
    protected static final String f35669v1 = "reporterURL";

    /* renamed from: w */
    protected static final int f35670w = 1;

    /* renamed from: w0 */
    protected static final String f35671w0 = "testMode";

    /* renamed from: w1 */
    protected static final String f35672w1 = "reporterKeyword";

    /* renamed from: x */
    protected static final boolean f35673x = true;

    /* renamed from: x0 */
    protected static final String f35674x0 = "settings";

    /* renamed from: x1 */
    protected static final String f35675x1 = "includeANR";

    /* renamed from: y */
    protected static final boolean f35676y = false;

    /* renamed from: y0 */
    protected static final String f35677y0 = "collectBiddingDataTimeout";

    /* renamed from: y1 */
    protected static final String f35678y1 = "timeout";

    /* renamed from: z */
    protected static final boolean f35679z = false;

    /* renamed from: z0 */
    protected static final String f35680z0 = "providers";

    /* renamed from: z1 */
    protected static final String f35681z1 = "setIgnoreDebugger";

    /* renamed from: a */
    private C4921be f35682a;

    /* renamed from: b */
    private C4959de f35683b;

    /* renamed from: c */
    private C4949d4 f35684c;

    /* renamed from: d */
    private String f35685d;

    /* renamed from: e */
    private String f35686e;

    /* renamed from: f */
    private JSONObject f35687f;

    /* renamed from: g */
    private Context f35688g;

    /* renamed from: h */
    private a f35689h;

    /* renamed from: i */
    private InterfaceC4934c8.a f35690i;

    /* renamed from: j */
    private boolean f35691j;

    /* renamed from: k */
    private C4932c6 f35692k;

    /* renamed from: com.ironsource.lf$a */
    public enum a {
        NOT_SET("0"),
        CACHE("1"),
        SERVER(CommonGetHeaderBiddingToken.HB_TOKEN_VERSION);


        /* renamed from: a */
        private final String f35697a;

        a(String str) {
            this.f35697a = str;
        }

        /* renamed from: b */
        public String m22346b() {
            return this.f35697a;
        }
    }

    public C5115lf(Context context, String str, String str2, String str3) {
        this.f35689h = a.NOT_SET;
        this.f35691j = false;
        this.f35688g = context;
        this.f35690i = C4957dc.m21509f0().mo20173z();
        try {
            if (TextUtils.isEmpty(str3)) {
                this.f35687f = IronSourceNetworkBridge.jsonObjectInit();
            } else {
                this.f35687f = IronSourceNetworkBridge.jsonObjectInit(str3);
            }
            this.f35691j = m22329o();
            m22332t();
            m22330r();
            m22331s();
            this.f35685d = TextUtils.isEmpty(str) ? "" : str;
            this.f35686e = TextUtils.isEmpty(str2) ? "" : str2;
            m22316b(this.f35687f);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            m22310a();
        }
    }

    /* renamed from: a */
    public static a m22308a(C5115lf c5115lf) {
        return c5115lf != null ? c5115lf.m22339i() : a.NOT_SET;
    }

    /* renamed from: b */
    private void m22316b(JSONObject jSONObject) {
        this.f35692k = new C4932c6(jSONObject.optJSONObject(C3624Se.f29849d));
    }

    /* renamed from: c */
    private JSONObject m22319c(JSONObject jSONObject, String str) {
        if (jSONObject != null) {
            return jSONObject.optJSONObject(str);
        }
        return null;
    }

    /* renamed from: d */
    private C5378v3 m22321d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("placementId", -1);
        String optString = jSONObject.optString("placementName", "");
        boolean optBoolean = jSONObject.optBoolean(f35624i1, false);
        C3354Dd m22306a = m22306a(jSONObject);
        if (optInt < 0 || TextUtils.isEmpty(optString)) {
            return null;
        }
        C5378v3 c5378v3 = new C5378v3(optInt, optString, optBoolean, m22306a);
        if (m22306a != null) {
            this.f35690i.mo18444b(this.f35688g, c5378v3, IronSource.EnumC5137a.BANNER);
        }
        return c5378v3;
    }

    /* renamed from: f */
    private C5406wc m22324f(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("placementId", -1);
        String optString = jSONObject.optString("placementName", "");
        boolean optBoolean = jSONObject.optBoolean(f35624i1, false);
        C3354Dd m22306a = m22306a(jSONObject);
        if (optInt < 0 || TextUtils.isEmpty(optString)) {
            return null;
        }
        C5406wc c5406wc = new C5406wc(optInt, optString, optBoolean, m22306a);
        if (m22306a != null) {
            this.f35690i.mo18444b(this.f35688g, c5406wc, IronSource.EnumC5137a.NATIVE_AD);
        }
        return c5406wc;
    }

    /* renamed from: m */
    private String m22327m() {
        return this.f35691j ? "rewarded" : "rewardedVideo";
    }

    /* renamed from: n */
    private boolean m22328n() {
        JSONObject m22319c;
        JSONArray optJSONArray;
        JSONObject m22319c2 = m22319c(this.f35687f, "providerOrder");
        JSONArray names = m22319c2.names();
        if (names == null) {
            return true;
        }
        JSONObject m22319c3 = m22319c(m22319c(this.f35687f, "configurations"), m22314b());
        for (int i = 0; i < names.length(); i++) {
            String optString = names.optString(i);
            JSONArray optJSONArray2 = m22319c2.optJSONArray(optString);
            if (optJSONArray2 != null && optJSONArray2.length() != 0 && (m22319c = m22319c(m22319c3, optString)) != null && ((optJSONArray = m22319c.optJSONArray("placements")) == null || optJSONArray.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o */
    private boolean m22329o() {
        int i;
        try {
            i = this.f35687f.optInt(f35635l2, 0);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            i = 0;
        }
        return i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x06e8 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0704 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0752 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x07aa A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x07dd A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x07fe A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x088e A[Catch: Exception -> 0x0089, TRY_LEAVE, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x07cf A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02bb A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x03f2 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0585 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x06b1 A[Catch: Exception -> 0x0089, TryCatch #0 {Exception -> 0x0089, blocks: (B:3:0x000e, B:5:0x007d, B:7:0x0090, B:9:0x009c, B:10:0x00ba, B:14:0x012d, B:16:0x018d, B:19:0x0264, B:21:0x026a, B:24:0x0288, B:27:0x0292, B:29:0x0298, B:31:0x02a4, B:33:0x02a7, B:37:0x02bb, B:39:0x0311, B:41:0x03bb, B:44:0x03c5, B:46:0x03cb, B:48:0x03d5, B:50:0x03d8, B:55:0x03f2, B:57:0x046c, B:59:0x0476, B:61:0x0543, B:64:0x0551, B:66:0x0557, B:68:0x0563, B:70:0x0566, B:74:0x0585, B:76:0x05f2, B:78:0x05fa, B:80:0x067a, B:83:0x0688, B:85:0x068e, B:87:0x069a, B:89:0x069d, B:92:0x06aa, B:94:0x06b1, B:97:0x06bc, B:99:0x06c2, B:101:0x06cc, B:103:0x06d4, B:104:0x06d7, B:105:0x06e1, B:107:0x06e8, B:108:0x06ff, B:110:0x0704, B:111:0x072a, B:113:0x0752, B:116:0x0798, B:118:0x079e, B:121:0x07aa, B:122:0x07c8, B:125:0x07d3, B:127:0x07dd, B:129:0x07ec, B:130:0x07f0, B:131:0x07f5, B:133:0x07fe, B:134:0x0807, B:136:0x0864, B:138:0x086c, B:140:0x088e, B:145:0x07cf, B:148:0x066a, B:149:0x0672, B:151:0x0521, B:152:0x0531, B:154:0x03a7, B:156:0x0277), top: B:2:0x000e }] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m22330r() {
        /*
            Method dump skipped, instructions count: 2237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C5115lf.m22330r():void");
    }

    /* renamed from: s */
    private void m22331s() {
        try {
            JSONObject m22319c = m22319c(this.f35687f, "providerOrder");
            JSONArray m22315b = m22315b(m22319c, m22327m());
            JSONArray m22315b2 = m22315b(m22319c, "interstitial");
            JSONArray m22315b3 = m22315b(m22319c, "banner");
            JSONArray m22315b4 = m22315b(m22319c, "nativeAd");
            this.f35682a = new C4921be();
            if (m22315b != null && m22334c() != null && m22334c().m21366f() != null) {
                for (int i = 0; i < m22315b.length(); i++) {
                    String optString = m22315b.optString(i);
                    this.f35682a.m21248d(optString);
                    NetworkSettings m21543b = C4959de.m21538c().m21543b(optString);
                    if (m21543b != null) {
                        m21543b.setRewardedVideoPriority(i);
                    }
                }
            }
            if (m22315b2 != null && m22334c() != null && m22334c().m21364d() != null) {
                for (int i2 = 0; i2 < m22315b2.length(); i2++) {
                    String optString2 = m22315b2.optString(i2);
                    this.f35682a.m21244b(optString2);
                    NetworkSettings m21543b2 = C4959de.m21538c().m21543b(optString2);
                    if (m21543b2 != null) {
                        m21543b2.setInterstitialPriority(i2);
                    }
                }
            }
            if (m22315b3 != null) {
                for (int i3 = 0; i3 < m22315b3.length(); i3++) {
                    String optString3 = m22315b3.optString(i3);
                    this.f35682a.m21242a(optString3);
                    NetworkSettings m21543b3 = C4959de.m21538c().m21543b(optString3);
                    if (m21543b3 != null) {
                        m21543b3.setBannerPriority(i3);
                    }
                }
            }
            if (m22315b4 != null) {
                for (int i4 = 0; i4 < m22315b4.length(); i4++) {
                    String optString4 = m22315b4.optString(i4);
                    this.f35682a.m21246c(optString4);
                    NetworkSettings m21543b4 = C4959de.m21538c().m21543b(optString4);
                    if (m21543b4 != null) {
                        m21543b4.setNativeAdPriority(i4);
                    }
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: t */
    private void m22332t() {
        JSONObject jSONObject;
        Iterator<String> it;
        try {
            this.f35683b = C4959de.m21538c();
            JSONObject m22319c = m22319c(this.f35687f, "providerSettings");
            Iterator<String> keys = m22319c.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject = m22319c.optJSONObject(next);
                if (optJSONObject != null) {
                    boolean optBoolean = optJSONObject.optBoolean("mpis", false);
                    String optString = optJSONObject.optString("spId", "0");
                    String optString2 = optJSONObject.optString("adSourceName", null);
                    String optString3 = optJSONObject.optString("providerNetworkKey", null);
                    String optString4 = optJSONObject.optString("providerLoadName", next);
                    String optString5 = optJSONObject.optString("providerDefaultInstance", optString4);
                    JSONObject m22319c2 = m22319c(optJSONObject, m22314b());
                    JSONObject m22319c3 = m22319c(optJSONObject, "application");
                    JSONObject m22319c4 = m22319c(m22319c2, m22327m());
                    JSONObject m22319c5 = m22319c(m22319c2, "interstitial");
                    JSONObject m22319c6 = m22319c(m22319c2, "banner");
                    JSONObject m22319c7 = m22319c(m22319c2, "nativeAd");
                    JSONObject m23042b = IronSourceUtils.m23042b(m22319c4, m22319c3);
                    JSONObject m23042b2 = IronSourceUtils.m23042b(m22319c5, m22319c3);
                    JSONObject m23042b3 = IronSourceUtils.m23042b(m22319c6, m22319c3);
                    JSONObject m23042b4 = IronSourceUtils.m23042b(m22319c7, m22319c3);
                    if (this.f35683b.m21542a(next)) {
                        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29231T3, (JSONObject) null));
                        NetworkSettings m21543b = this.f35683b.m21543b(next);
                        JSONObject rewardedVideoSettings = m21543b.getRewardedVideoSettings();
                        JSONObject interstitialSettings = m21543b.getInterstitialSettings();
                        JSONObject bannerSettings = m21543b.getBannerSettings();
                        JSONObject nativeAdSettings = m21543b.getNativeAdSettings();
                        m21543b.setRewardedVideoSettings(IronSourceUtils.m23042b(rewardedVideoSettings, m23042b));
                        m21543b.setInterstitialSettings(IronSourceUtils.m23042b(interstitialSettings, m23042b2));
                        m21543b.setBannerSettings(IronSourceUtils.m23042b(bannerSettings, m23042b3));
                        m21543b.setNativeAdSettings(IronSourceUtils.m23042b(nativeAdSettings, m23042b4));
                        m21543b.setIsMultipleInstances(optBoolean);
                        m21543b.setSubProviderId(optString);
                        m21543b.setAdSourceNameForEvents(optString2);
                        m21543b.setProviderNetworkKey(optString3);
                    } else {
                        if (m22317b(optString4)) {
                            jSONObject = m22319c;
                            NetworkSettings m21543b2 = this.f35683b.m21543b("Mediation");
                            JSONObject rewardedVideoSettings2 = m21543b2.getRewardedVideoSettings();
                            JSONObject interstitialSettings2 = m21543b2.getInterstitialSettings();
                            JSONObject bannerSettings2 = m21543b2.getBannerSettings();
                            JSONObject nativeAdSettings2 = m21543b2.getNativeAdSettings();
                            it = keys;
                            NetworkSettings networkSettings = new NetworkSettings(next, optString4, optString5, optString3, m22319c3, IronSourceUtils.m23042b(IronSourceNetworkBridge.jsonObjectInit(rewardedVideoSettings2.toString()), m23042b), IronSourceUtils.m23042b(IronSourceNetworkBridge.jsonObjectInit(interstitialSettings2.toString()), m23042b2), IronSourceUtils.m23042b(IronSourceNetworkBridge.jsonObjectInit(bannerSettings2.toString()), m23042b3), IronSourceUtils.m23042b(IronSourceNetworkBridge.jsonObjectInit(nativeAdSettings2.toString()), m23042b4));
                            networkSettings.setIsMultipleInstances(optBoolean);
                            networkSettings.setSubProviderId(optString);
                            networkSettings.setAdSourceNameForEvents(optString2);
                            this.f35683b.m21541a(networkSettings);
                        } else {
                            jSONObject = m22319c;
                            it = keys;
                            NetworkSettings networkSettings2 = new NetworkSettings(next, optString4, optString5, optString3, m22319c3, m23042b, m23042b2, m23042b3, m23042b4);
                            networkSettings2.setIsMultipleInstances(optBoolean);
                            networkSettings2.setSubProviderId(optString);
                            networkSettings2.setAdSourceNameForEvents(optString2);
                            this.f35683b.m21541a(networkSettings2);
                        }
                        m22319c = jSONObject;
                        keys = it;
                    }
                }
            }
            this.f35683b.m21544b();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: e */
    public String m22335e() {
        JSONObject jSONObject = this.f35687f;
        if (jSONObject == null || !jSONObject.has("error")) {
            return null;
        }
        return this.f35687f.optString("error");
    }

    /* renamed from: g */
    public C5273r9 m22337g() {
        return new C5273r9(this.f35685d, this.f35686e);
    }

    /* renamed from: h */
    public List<IronSource.EnumC5137a> m22338h() {
        C4921be c4921be;
        C4921be c4921be2;
        C4921be c4921be3;
        C4921be c4921be4;
        if (this.f35687f == null || this.f35684c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f35684c.m21366f() != null && (c4921be4 = this.f35682a) != null && !c4921be4.m21247d().isEmpty()) {
            arrayList.add(IronSource.EnumC5137a.REWARDED_VIDEO);
        }
        if (this.f35684c.m21364d() != null && (c4921be3 = this.f35682a) != null && !c4921be3.m21243b().isEmpty()) {
            arrayList.add(IronSource.EnumC5137a.INTERSTITIAL);
        }
        if (this.f35684c.m21363c() != null && (c4921be2 = this.f35682a) != null && !c4921be2.m21241a().isEmpty()) {
            arrayList.add(IronSource.EnumC5137a.BANNER);
        }
        if (this.f35684c.m21365e() != null && (c4921be = this.f35682a) != null && !c4921be.m21245c().isEmpty()) {
            arrayList.add(IronSource.EnumC5137a.NATIVE_AD);
        }
        return arrayList;
    }

    /* renamed from: i */
    public a m22339i() {
        return this.f35689h;
    }

    /* renamed from: j */
    public JSONObject m22340j() {
        return this.f35687f;
    }

    /* renamed from: k */
    public C4921be m22341k() {
        return this.f35682a;
    }

    /* renamed from: l */
    public C4959de m22342l() {
        return this.f35683b;
    }

    /* renamed from: p */
    public boolean m22343p() {
        return !TextUtils.isEmpty(m22334c().m21367g().m23589b());
    }

    /* renamed from: q */
    public boolean m22344q() {
        JSONObject jSONObject = this.f35687f;
        return (jSONObject == null || jSONObject.has("error") || this.f35682a == null || this.f35683b == null || this.f35684c == null || !m22328n()) ? false : true;
    }

    public String toString() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("appKey", this.f35685d);
            jsonObjectInit.put("userId", this.f35686e);
            jsonObjectInit.put(f35640n, this.f35687f);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jsonObjectInit.toString();
    }

    /* renamed from: b */
    private String m22314b() {
        return this.f35691j ? "adFormats" : C5006g1.f35082c;
    }

    /* renamed from: g */
    private C3336Cd m22325g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("placementId", -1);
        String optString = jSONObject.optString("placementName", "");
        boolean optBoolean = jSONObject.optBoolean(f35624i1, false);
        String optString2 = jSONObject.optString("virtualItemName", "");
        int optInt2 = jSONObject.optInt("virtualItemCount", -1);
        C3354Dd m22306a = m22306a(jSONObject);
        if (optInt < 0 || TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2) || optInt2 <= 0) {
            return null;
        }
        C3336Cd c3336Cd = new C3336Cd(optInt, optString, optBoolean, optString2, optInt2, m22306a);
        if (m22306a != null) {
            this.f35690i.mo18444b(this.f35688g, c3336Cd, IronSource.EnumC5137a.REWARDED_VIDEO);
        }
        return c3336Cd;
    }

    /* renamed from: c */
    public C4949d4 m22334c() {
        return this.f35684c;
    }

    /* renamed from: b */
    private JSONArray m22315b(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        if (!this.f35691j) {
            return jSONObject.optJSONArray(str);
        }
        JSONObject m22319c = m22319c(jSONObject, str);
        String m22309a = m22309a(str);
        if (m22319c == null || m22309a == null) {
            return null;
        }
        return m22319c.optJSONArray(m22309a);
    }

    /* renamed from: c */
    private C5139a m22318c(JSONObject jSONObject) {
        C5139a c5139a = new C5139a();
        JSONObject m22319c = m22319c(jSONObject, "AdQuality");
        if (m22319c != null) {
            c5139a.m22467a(m22319c.optInt("initMode", 0));
            c5139a.m22468b(m22319c.optBoolean(f35671w0, false));
            new C5198na().m23136b(m22319c.optString("adq_init_blob"));
        }
        return c5139a;
    }

    /* renamed from: e */
    private C4917ba m22323e(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("placementId", -1);
        String optString = jSONObject.optString("placementName", "");
        boolean optBoolean = jSONObject.optBoolean(f35624i1, false);
        C3354Dd m22306a = m22306a(jSONObject);
        if (optInt < 0 || TextUtils.isEmpty(optString)) {
            return null;
        }
        C4917ba c4917ba = new C4917ba(optInt, optString, optBoolean, m22306a);
        if (m22306a != null) {
            this.f35690i.mo18444b(this.f35688g, c4917ba, IronSource.EnumC5137a.INTERSTITIAL);
        }
        return c4917ba;
    }

    /* renamed from: a */
    public void m22333a(a aVar) {
        this.f35689h = aVar;
    }

    /* renamed from: a */
    private void m22310a() {
        this.f35687f = IronSourceNetworkBridge.jsonObjectInit();
        this.f35685d = "";
        this.f35686e = "";
        this.f35682a = new C4921be();
        this.f35683b = C4959de.m21538c();
        this.f35684c = new C4949d4.a().m21376a();
        this.f35690i = C4957dc.m21509f0().mo20173z();
        m22316b(this.f35687f);
    }

    /* renamed from: b */
    private boolean m22317b(String str) {
        return this.f35683b.m21542a("Mediation") && StringUtils.toLowerCase("IronSource").equals(StringUtils.toLowerCase(str));
    }

    /* renamed from: d */
    private JSONObject m22322d(JSONObject jSONObject, String str) {
        JSONObject m22319c = m22319c(jSONObject, str);
        return m22319c != null ? m22319c : IronSourceNetworkBridge.jsonObjectInit();
    }

    /* renamed from: f */
    public C4932c6 m22336f() {
        return this.f35692k;
    }

    /* renamed from: d */
    private Context m22320d() {
        return this.f35688g;
    }

    /* renamed from: a */
    private String m22309a(String str) {
        try {
            JSONObject m22319c = m22319c(m22319c(m22319c(m22319c(this.f35687f, "configurations"), "adFormats"), str), C5006g1.f35082c);
            if (m22319c == null) {
                return null;
            }
            Iterator<String> keys = m22319c.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject m22319c2 = m22319c(m22319c, next);
                if (m22319c2 != null && m22319c2.optBoolean(f35624i1)) {
                    return next;
                }
            }
            return null;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return null;
        }
    }

    /* renamed from: b */
    public static C3393Fg m22313b(C5115lf c5115lf) {
        if (c5115lf != null && c5115lf.m22344q()) {
            return c5115lf.m22334c().m21362b().m19533k();
        }
        return C3393Fg.m18377a();
    }

    /* renamed from: h */
    private C5280rg m22326h(JSONObject jSONObject) {
        C5280rg c5280rg = new C5280rg();
        JSONObject m22319c = m22319c(jSONObject, "testSuite");
        if (m22319c != null) {
            c5280rg.m23590b(m22319c.optString("controllerUrl"));
        }
        return c5280rg;
    }

    public C5115lf(C5115lf c5115lf) {
        this.f35689h = a.NOT_SET;
        this.f35691j = false;
        try {
            this.f35688g = c5115lf.m22320d();
            this.f35687f = IronSourceNetworkBridge.jsonObjectInit(c5115lf.f35687f.toString());
            this.f35685d = c5115lf.f35685d;
            this.f35686e = c5115lf.f35686e;
            this.f35691j = c5115lf.f35691j;
            this.f35682a = c5115lf.m22341k();
            this.f35683b = c5115lf.m22342l();
            this.f35684c = c5115lf.m22334c();
            this.f35689h = c5115lf.m22339i();
            this.f35690i = C4957dc.m21509f0().mo20173z();
            m22316b(this.f35687f);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            m22310a();
        }
    }

    /* renamed from: a */
    private C3737Z1 m22307a(JSONObject jSONObject, Boolean bool) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        boolean optBoolean = jSONObject.optBoolean("sendEventsToggle", false);
        boolean optBoolean2 = jSONObject.optBoolean("eventsCompression", false);
        int optInt = jSONObject.optInt("eventsCompressionLevel", -1);
        String optString = jSONObject.optString("serverEventsURL", "");
        String optString2 = jSONObject.optString("serverEventsType", "");
        int optInt2 = jSONObject.optInt("backupThreshold", -1);
        int optInt3 = jSONObject.optInt("maxNumberOfEvents", -1);
        int optInt4 = jSONObject.optInt("maxEventsPerBatch", 5000);
        JSONArray optJSONArray = jSONObject.optJSONArray("optOut");
        int[] iArr4 = null;
        if (optJSONArray != null) {
            int[] iArr5 = new int[optJSONArray.length()];
            for (int i = 0; i < optJSONArray.length(); i++) {
                iArr5[i] = optJSONArray.optInt(i);
            }
            iArr = iArr5;
        } else {
            iArr = null;
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("optIn");
        if (optJSONArray2 != null) {
            int[] iArr6 = new int[optJSONArray2.length()];
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                iArr6[i2] = optJSONArray2.optInt(i2);
            }
            iArr2 = iArr6;
        } else {
            iArr2 = null;
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("triggerEvents");
        if (optJSONArray3 != null) {
            int[] iArr7 = new int[optJSONArray3.length()];
            for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                iArr7[i3] = optJSONArray3.optInt(i3);
            }
            iArr3 = iArr7;
        } else {
            iArr3 = null;
        }
        JSONArray optJSONArray4 = jSONObject.optJSONArray("nonConnectivityEvents");
        if (optJSONArray4 != null) {
            iArr4 = new int[optJSONArray4.length()];
            for (int i4 = 0; i4 < optJSONArray4.length(); i4++) {
                iArr4[i4] = optJSONArray4.optInt(i4);
            }
        }
        return new C3737Z1(bool.booleanValue(), optBoolean, optBoolean2, optInt, optString, optString2, optInt2, optInt3, optInt4, iArr, iArr2, iArr3, iArr4);
    }

    /* renamed from: a */
    private int[] m22312a(JSONObject jSONObject, String str) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return null;
        }
        int[] iArr = new int[optJSONArray.length()];
        for (int i = 0; i < optJSONArray.length(); i++) {
            iArr[i] = optJSONArray.optInt(i);
        }
        return iArr;
    }

    /* renamed from: a */
    private boolean m22311a(JSONObject jSONObject, JSONObject jSONObject2, String str, boolean z) {
        return jSONObject.has(str) ? jSONObject.optBoolean(str, z) : jSONObject2.has(str) ? jSONObject2.optBoolean(str, z) : z;
    }

    /* renamed from: a */
    private int m22304a(JSONObject jSONObject, JSONObject jSONObject2, String str, int i) {
        int i2 = 0;
        if (jSONObject.has(str)) {
            i2 = jSONObject.optInt(str, 0);
        } else if (jSONObject2.has(str)) {
            i2 = jSONObject2.optInt(str, 0);
        }
        return i2 == 0 ? i : i2;
    }

    /* renamed from: a */
    private long m22305a(JSONObject jSONObject, JSONObject jSONObject2, String str, long j) {
        long optLong;
        if (jSONObject.has(str)) {
            optLong = jSONObject.optLong(str, 0L);
        } else {
            optLong = jSONObject2.has(str) ? jSONObject2.optLong(str, 0L) : 0L;
        }
        return optLong == 0 ? j : optLong;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r7.toString().equals(r6) != false) goto L11;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.C3354Dd m22306a(org.json.JSONObject r10) {
        /*
            r9 = this;
            r0 = 0
            if (r10 != 0) goto L4
            return r0
        L4:
            com.ironsource.Dd$a r1 = new com.ironsource.Dd$a
            r1.<init>()
            java.lang.String r2 = "delivery"
            r3 = 1
            boolean r2 = r10.optBoolean(r2, r3)
            r1.m18146a(r2)
            java.lang.String r2 = "capping"
            org.json.JSONObject r2 = r10.optJSONObject(r2)
            java.lang.String r4 = "enabled"
            r5 = 0
            if (r2 == 0) goto L59
            java.lang.String r6 = "unit"
            java.lang.String r6 = r2.optString(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L45
            com.ironsource.Hd r7 = com.ironsource.EnumC3426Hd.PER_DAY
            java.lang.String r8 = r7.toString()
            boolean r8 = r8.equals(r6)
            if (r8 == 0) goto L38
        L36:
            r0 = r7
            goto L45
        L38:
            com.ironsource.Hd r7 = com.ironsource.EnumC3426Hd.PER_HOUR
            java.lang.String r8 = r7.toString()
            boolean r6 = r8.equals(r6)
            if (r6 == 0) goto L45
            goto L36
        L45:
            java.lang.String r6 = "maxImpressions"
            int r6 = r2.optInt(r6, r5)
            boolean r2 = r2.optBoolean(r4, r5)
            if (r2 == 0) goto L55
            if (r6 <= 0) goto L55
            r2 = r3
            goto L56
        L55:
            r2 = r5
        L56:
            r1.m18148a(r2, r0, r6)
        L59:
            java.lang.String r0 = "pacing"
            org.json.JSONObject r10 = r10.optJSONObject(r0)
            if (r10 == 0) goto L74
            java.lang.String r0 = "numOfSeconds"
            int r0 = r10.optInt(r0, r5)
            boolean r10 = r10.optBoolean(r4, r5)
            if (r10 == 0) goto L70
            if (r0 <= 0) goto L70
            goto L71
        L70:
            r3 = r5
        L71:
            r1.m18147a(r3, r0)
        L74:
            com.ironsource.Dd r10 = r1.m18149a()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C5115lf.m22306a(org.json.JSONObject):com.ironsource.Dd");
    }
}
