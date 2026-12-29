package com.applovin.impl;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.adapty.internal.data.serialization.extractors.FallbackVariationsExtractor;
import com.applovin.impl.mediation.C2683h;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.C10502cl2;
import p000.C12732qP1;

/* renamed from: com.applovin.impl.c3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC2546c3 extends C2703o3 implements MaxAd {

    /* renamed from: k */
    private final AtomicBoolean f23386k;

    /* renamed from: l */
    private final AtomicBoolean f23387l;

    /* renamed from: m */
    private final AtomicBoolean f23388m;

    /* renamed from: n */
    private final C2566e3 f23389n;

    /* renamed from: o */
    protected C2683h f23390o;

    /* renamed from: p */
    private final String f23391p;

    /* renamed from: q */
    private MaxAdWaterfallInfo f23392q;

    /* renamed from: r */
    private long f23393r;

    /* renamed from: s */
    private long f23394s;

    /* renamed from: t */
    private long f23395t;

    /* renamed from: u */
    private long f23396u;

    /* renamed from: v */
    private long f23397v;

    /* renamed from: w */
    private long f23398w;

    /* renamed from: x */
    private long f23399x;

    /* renamed from: y */
    private String f23400y;

    /* renamed from: z */
    private String f23401z;

    public AbstractC2546c3(C2566e3 c2566e3, JSONObject jSONObject, JSONObject jSONObject2, C2683h c2683h, C2782l c2782l) {
        super(c2566e3.m12141e(), jSONObject, jSONObject2, c2782l);
        this.f23386k = new AtomicBoolean();
        this.f23387l = new AtomicBoolean();
        this.f23388m = new AtomicBoolean();
        this.f23389n = c2566e3;
        this.f23390o = c2683h;
        this.f23391p = c2683h != null ? c2683h.m13438b() : null;
    }

    /* renamed from: M */
    private long m11902M() {
        return m13556a("load_started_time_ms", 0L);
    }

    /* renamed from: a */
    public static AbstractC2546c3 m11903a(C2566e3 c2566e3, JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        String string = JsonUtils.getString(jSONObject2, "ad_format", null);
        MaxAdFormat formatFromString = MaxAdFormat.formatFromString(string);
        Objects.requireNonNull(formatFromString, "Invalid ad format for string: " + string);
        if (formatFromString.isAdViewAd()) {
            return new C2576f3(c2566e3, jSONObject, jSONObject2, c2782l);
        }
        if (formatFromString == MaxAdFormat.NATIVE) {
            return new C2596h3(c2566e3, jSONObject, jSONObject2, c2782l);
        }
        if (formatFromString.isFullscreenAd()) {
            return new C2586g3(c2566e3, jSONObject, jSONObject2, c2782l);
        }
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unsupported ad format: ", string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ JSONObject m11904b(C2648m5 c2648m5) {
        return JsonUtils.deepCopy(c2648m5.m13023a("ad_values", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ Bundle m11905c(C2648m5 c2648m5) {
        JSONObject m34596n;
        if (c2648m5.m13027a("credentials")) {
            m34596n = AbstractC13186t92.m34596n(c2648m5, "credentials");
        } else {
            m34596n = AbstractC13186t92.m34596n(c2648m5, "server_parameters");
            JsonUtils.putString(m34596n, FallbackVariationsExtractor.placementIdKey, m11935U());
        }
        return JsonUtils.toBundle(m34596n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ JSONObject m11906d(C2648m5 c2648m5) {
        return JsonUtils.deepCopy(c2648m5.m13023a("publisher_extra_info", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static /* synthetic */ Double m11907e(C2648m5 c2648m5) {
        return Double.valueOf(JsonUtils.getDouble(c2648m5.m13023a("revenue_parameters", (JSONObject) null), "revenue", -1.0d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static /* synthetic */ JSONObject m11908f(C2648m5 c2648m5) {
        return JsonUtils.deepCopy(c2648m5.m13023a("revenue_parameters", new JSONObject()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static /* synthetic */ String m11909g(C2648m5 c2648m5) {
        return JsonUtils.getString(c2648m5.m13023a("revenue_parameters", (JSONObject) null), "precision", "");
    }

    /* renamed from: A */
    public String m11916A() {
        return this.f23391p;
    }

    /* renamed from: B */
    public C2683h m11917B() {
        return this.f23390o;
    }

    /* renamed from: C */
    public String m11918C() {
        return m13559a("bcode", "");
    }

    /* renamed from: D */
    public long m11919D() {
        return m13556a("bid_expiration_ms", BundleUtils.getLong("bid_expiration_ms", -1L, m13588l()));
    }

    /* renamed from: E */
    public String m11920E() {
        return m13559a("bid_response", (String) null);
    }

    /* renamed from: F */
    public Bundle m11921F() {
        JSONObject m13562a;
        C2648m5 c2648m5 = this.f25170h;
        if (c2648m5 != null) {
            return (Bundle) c2648m5.m13018a(new C10502cl2(this, 6));
        }
        if (m13576c("credentials")) {
            m13562a = m13562a("credentials", new JSONObject());
        } else {
            m13562a = m13562a("server_parameters", new JSONObject());
            JsonUtils.putString(m13562a, FallbackVariationsExtractor.placementIdKey, m11935U());
        }
        return JsonUtils.toBundle(m13562a);
    }

    /* renamed from: G */
    public long m11922G() {
        return this.f23399x;
    }

    /* renamed from: H */
    public double m11923H() {
        return m13554a("ecpm", -1.0f);
    }

    /* renamed from: I */
    public long m11924I() {
        if (m11902M() > 0) {
            return m11927L() - m11902M();
        }
        return -1L;
    }

    /* renamed from: J */
    public double m11925J() {
        return m13553a("floor", -1.0d);
    }

    /* renamed from: K */
    public long m11926K() {
        return this.f23397v;
    }

    /* renamed from: L */
    public long m11927L() {
        return m13556a("load_completed_time_ms", 0L);
    }

    /* renamed from: N */
    public String m11928N() {
        return this.f23400y;
    }

    /* renamed from: O */
    public int m11929O() {
        return m13555a("mspc", ((Integer) this.f25163a.m14652a(AbstractC2833v3.f26207t8)).intValue());
    }

    /* renamed from: P */
    public JSONObject m11930P() {
        C2648m5 c2648m5 = this.f25170h;
        return c2648m5 != null ? (JSONObject) c2648m5.m13018a(new C12732qP1(28)) : m13562a("publisher_extra_info", new JSONObject());
    }

    /* renamed from: Q */
    public C2566e3 m11931Q() {
        return this.f23389n;
    }

    /* renamed from: R */
    public String m11932R() {
        return JsonUtils.getString(m11933S(), "revenue_event", "");
    }

    /* renamed from: S */
    public JSONObject m11933S() {
        C2648m5 c2648m5 = this.f25170h;
        return c2648m5 != null ? (JSONObject) c2648m5.m13018a(new C12732qP1(25)) : m13562a("revenue_parameters", new JSONObject());
    }

    /* renamed from: T */
    public String m11934T() {
        return m13569b("event_id", "");
    }

    /* renamed from: U */
    public String m11935U() {
        return m13559a(BrandSafetyEvent.f40643k, (String) null);
    }

    /* renamed from: V */
    public long m11936V() {
        return this.f23398w;
    }

    /* renamed from: W */
    public List m11937W() {
        return m13570b("mwf_info_urls");
    }

    /* renamed from: X */
    public String m11938X() {
        return m13569b("waterfall_name", "");
    }

    /* renamed from: Y */
    public String m11939Y() {
        return m13569b("waterfall_test_name", "");
    }

    /* renamed from: Z */
    public boolean m11940Z() {
        return StringUtils.isValidString(m11920E());
    }

    /* renamed from: a */
    public abstract AbstractC2546c3 mo11941a(C2683h c2683h);

    /* renamed from: a0 */
    public boolean m11946a0() {
        C2683h c2683h = this.f23390o;
        return c2683h != null && c2683h.m13448k() && this.f23390o.m13447j();
    }

    /* renamed from: b0 */
    public boolean m11947b0() {
        return m13557a("only_load_when_initialized", Boolean.FALSE).booleanValue();
    }

    /* renamed from: c0 */
    public boolean m11948c0() {
        return m13557a("prefer_load_when_initialized", Boolean.TRUE).booleanValue();
    }

    /* renamed from: d0 */
    public void m11949d0() {
        this.f23399x = SystemClock.elapsedRealtime() - this.f23395t;
    }

    /* renamed from: e0 */
    public void m11950e0() {
        this.f23394s = SystemClock.elapsedRealtime();
        this.f23396u = this.f25163a.m14699o0().getTotalBackgroundDurationMillis();
    }

    /* renamed from: f0 */
    public void m11951f0() {
        long totalBackgroundDurationMillis = this.f25163a.m14699o0().getTotalBackgroundDurationMillis() - this.f23396u;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f23394s;
        this.f23398w = elapsedRealtime;
        this.f23397v = elapsedRealtime - totalBackgroundDurationMillis;
    }

    /* renamed from: g0 */
    public void m11952g0() {
        this.f23395t = SystemClock.elapsedRealtime();
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdReviewCreativeId() {
        return this.f23401z;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String str) {
        return getAdValue(str, null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getCreativeId() {
        return m13559a("creative_id", (String) null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspId() {
        return m13559a("dsp_id", (String) null);
    }

    @Override // com.applovin.mediation.MaxAd
    public String getDspName() {
        return m13559a("dsp_name", (String) null);
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdFormat getFormat() {
        return MaxAdFormat.formatFromString(m13559a("ad_format", m13569b("ad_format", (String) null)));
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxNativeAd getNativeAd() {
        C2683h c2683h = this.f23390o;
        if (c2683h != null) {
            return c2683h.m13442e();
        }
        return null;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkName() {
        return m13559a(BrandSafetyEvent.f40617ad, "");
    }

    @Override // com.applovin.mediation.MaxAd
    public String getNetworkPlacement() {
        return StringUtils.emptyIfNull(m11935U());
    }

    @Override // com.applovin.mediation.MaxAd
    public long getRequestLatencyMillis() {
        return this.f23393r;
    }

    @Override // com.applovin.mediation.MaxAd
    public double getRevenue() {
        if (!((Boolean) this.f25163a.m14652a(AbstractC2833v3.f26213y8)).booleanValue() || !getFormat().isFullscreenAd() || m11961u().get()) {
            C2648m5 c2648m5 = this.f25170h;
            return c2648m5 != null ? ((Double) c2648m5.m13018a(new C12732qP1(29))).doubleValue() : JsonUtils.getDouble(m13562a("revenue_parameters", (JSONObject) null), "revenue", -1.0d);
        }
        this.f25163a.m14635Q();
        if (!C2803p.m15039a()) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        this.f25163a.m14635Q().m15053b("MediatedAd", "Attempting to retrieve revenue when not available yet");
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // com.applovin.mediation.MaxAd
    public String getRevenuePrecision() {
        C2648m5 c2648m5 = this.f25170h;
        return c2648m5 != null ? (String) c2648m5.m13018a(new C12732qP1(26)) : JsonUtils.getString(m13562a("revenue_parameters", (JSONObject) null), "precision", "");
    }

    @Override // com.applovin.mediation.MaxAd
    public AppLovinSdkUtils.Size getSize() {
        int m13555a = m13555a("ad_width", -3);
        int m13555a2 = m13555a("ad_height", -3);
        return (m13555a == -3 || m13555a2 == -3) ? getFormat().getSize() : new AppLovinSdkUtils.Size(m13555a, m13555a2);
    }

    @Override // com.applovin.mediation.MaxAd
    public MaxAdWaterfallInfo getWaterfall() {
        return this.f23392q;
    }

    /* renamed from: h */
    public void m11953h(String str) {
        this.f23401z = str;
    }

    /* renamed from: h0 */
    public void m11954h0() {
        m13574c("load_completed_time_ms", SystemClock.elapsedRealtime());
    }

    /* renamed from: i */
    public void m11955i(String str) {
        this.f23400y = str;
    }

    /* renamed from: i0 */
    public void m11956i0() {
        m13574c("load_started_time_ms", SystemClock.elapsedRealtime());
    }

    /* renamed from: j0 */
    public Boolean m11957j0() {
        return m13557a("destroy_on_ui_thread", (Boolean) null);
    }

    /* renamed from: k0 */
    public Boolean m11958k0() {
        return m13557a("load_on_ui_thread", (Boolean) null);
    }

    /* renamed from: l0 */
    public Boolean m11959l0() {
        return m13557a("show_on_ui_thread", (Boolean) null);
    }

    @Override // com.applovin.impl.C2703o3
    public String toString() {
        return "MediatedAd{thirdPartyAdPlacementId=" + m11935U() + ", adUnitId=" + getAdUnitId() + ", format=" + getFormat().getLabel() + ", networkName='" + getNetworkName() + "'}";
    }

    /* renamed from: z */
    public View m11966z() {
        C2683h c2683h;
        if (!m11946a0() || (c2683h = this.f23390o) == null) {
            return null;
        }
        return c2683h.m13441d();
    }

    @Override // com.applovin.mediation.MaxAd
    public String getAdValue(String str, String str2) {
        JSONObject m11965y = m11965y();
        if (m11965y.has(str)) {
            return JsonUtils.getString(m11965y, str, str2);
        }
        Bundle m13588l = m13588l();
        if (m13588l.containsKey(str)) {
            return m13588l.getString(str);
        }
        JSONObject m11930P = m11930P();
        return m11930P.has(str) ? JsonUtils.getString(m11930P, str, str2) : m13559a(str, str2);
    }

    /* renamed from: t */
    public void m11960t() {
        this.f23390o = null;
        this.f23392q = null;
    }

    /* renamed from: u */
    public AtomicBoolean m11961u() {
        return this.f23386k;
    }

    /* renamed from: v */
    public String m11962v() {
        return m13559a("adomain", (String) null);
    }

    /* renamed from: w */
    public AtomicBoolean m11963w() {
        return this.f23388m;
    }

    /* renamed from: x */
    public AtomicBoolean m11964x() {
        return this.f23387l;
    }

    /* renamed from: y */
    public JSONObject m11965y() {
        C2648m5 c2648m5 = this.f25170h;
        return c2648m5 != null ? (JSONObject) c2648m5.m13018a(new C12732qP1(27)) : m13562a("ad_values", new JSONObject());
    }

    /* renamed from: a */
    public void m11944a(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        this.f23392q = maxAdWaterfallInfo;
    }

    /* renamed from: a */
    public void m11942a(long j) {
        this.f23393r = j;
    }

    /* renamed from: a */
    public void m11945a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject m11930P = m11930P();
        JsonUtils.putAll(m11930P, jSONObject);
        m13563a("publisher_extra_info", (Object) m11930P);
    }

    /* renamed from: a */
    public void mo11943a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("creative_id") && !m13576c("creative_id")) {
            m13575c("creative_id", BundleUtils.getString("creative_id", bundle));
        }
        if (bundle.containsKey("ad_width") && !m13576c("ad_width") && bundle.containsKey("ad_height") && !m13576c("ad_height")) {
            int i = BundleUtils.getInt("ad_width", bundle);
            int i2 = BundleUtils.getInt("ad_height", bundle);
            m13573c("ad_width", i);
            m13573c("ad_height", i2);
        }
        if (bundle.containsKey("publisher_extra_info")) {
            m11945a(BundleUtils.toJSONObject(bundle.getBundle("publisher_extra_info")));
        }
    }
}
