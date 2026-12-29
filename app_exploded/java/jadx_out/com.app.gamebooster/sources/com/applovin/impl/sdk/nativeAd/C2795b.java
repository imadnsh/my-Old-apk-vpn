package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.adapty.p007ui.internal.mapping.viewconfig.ViewConfigurationMapper;
import com.applovin.impl.AbstractC2696n6;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2827u7;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.nativeAd.C2794a;
import com.applovin.impl.sdk.network.C2801e;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.GD0;
import p000.RunnableC11336hr2;

/* renamed from: com.applovin.impl.sdk.nativeAd.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2795b extends AbstractRunnableC2695n5 implements C2794a.a, AppLovinAdLoadListener {

    /* renamed from: A */
    private final List f25823A;

    /* renamed from: B */
    private final List f25824B;

    /* renamed from: g */
    private final JSONObject f25825g;

    /* renamed from: h */
    private final JSONObject f25826h;

    /* renamed from: i */
    private final AppLovinNativeAdLoadListener f25827i;

    /* renamed from: j */
    private String f25828j;

    /* renamed from: k */
    private String f25829k;

    /* renamed from: l */
    private String f25830l;

    /* renamed from: m */
    private Double f25831m;

    /* renamed from: n */
    private String f25832n;

    /* renamed from: o */
    private Uri f25833o;

    /* renamed from: p */
    private Uri f25834p;

    /* renamed from: q */
    private C2827u7 f25835q;

    /* renamed from: r */
    private Uri f25836r;

    /* renamed from: s */
    private Uri f25837s;

    /* renamed from: t */
    private Uri f25838t;

    /* renamed from: u */
    private Uri f25839u;

    /* renamed from: v */
    private final List f25840v;

    /* renamed from: w */
    private final List f25841w;

    /* renamed from: x */
    private final List f25842x;

    /* renamed from: y */
    private final List f25843y;

    /* renamed from: z */
    private final List f25844z;

    public C2795b(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, C2782l c2782l) {
        super("TaskRenderNativeAd", c2782l);
        this.f25828j = "";
        this.f25829k = "";
        this.f25830l = "";
        this.f25831m = null;
        this.f25832n = "";
        this.f25833o = null;
        this.f25834p = null;
        this.f25836r = null;
        this.f25837s = null;
        this.f25838t = null;
        this.f25839u = null;
        this.f25840v = new ArrayList();
        this.f25841w = new ArrayList();
        this.f25842x = new ArrayList();
        this.f25843y = new ArrayList();
        this.f25844z = new ArrayList();
        this.f25823A = new ArrayList();
        this.f25824B = new ArrayList();
        this.f25825g = jSONObject;
        this.f25826h = jSONObject2;
        this.f25827i = appLovinNativeAdLoadListener;
    }

    /* renamed from: a */
    private void m14880a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String string = JsonUtils.getString(jSONObject, "url", null);
        if (StringUtils.isValidString(string)) {
            this.f25838t = Uri.parse(string);
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Processed click destination URL: " + this.f25838t);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "fallback", null);
        if (StringUtils.isValidString(string2)) {
            this.f25839u = Uri.parse(string2);
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Processed click destination backup URL: " + this.f25839u);
            }
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", null);
        if (jSONArray != null) {
            if (!JsonUtils.getBoolean(this.f25825g, "use_requests_for_native_ad_click_postbacks", (Boolean) this.f25138a.m14652a(C2548c5.f23601W2)).booleanValue()) {
                try {
                    this.f25840v.addAll(JsonUtils.toList(jSONArray));
                    if (C2803p.m15039a()) {
                        this.f25140c.m15050a(this.f25139b, "Processed click tracking URLs: " + this.f25840v);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (C2803p.m15039a()) {
                        this.f25140c.m15051a(this.f25139b, "Failed to render click tracking URLs", th);
                        return;
                    }
                    return;
                }
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i, null);
                if (objectAtIndex instanceof String) {
                    String str = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str)) {
                        this.f25842x.add(new C2801e.a(this.f25138a).mo14920b(str).mo14922b(false).mo14917a(false).m15015h(m14886f()).mo14918a());
                    }
                }
            }
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Processed click tracking requests: " + this.f25842x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14881b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Preparing native ad view components...");
        }
        try {
            appLovinNativeAdImpl.setUpNativeAdViewComponents();
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Successfully prepared native ad view components");
            }
            appLovinNativeAdImpl.getAdEventTracker().mo12822h();
            this.f25827i.onNativeAdLoaded(appLovinNativeAdImpl);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Failed to prepare native ad view components", th);
            }
            m14882b(th.getMessage());
            this.f25138a.m14617E().m14049a(this.f25139b, "prepareNativeComponents", th);
        }
    }

    /* renamed from: c */
    private void m14883c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread(new RunnableC11336hr2(14, this, appLovinNativeAdImpl));
    }

    /* renamed from: f */
    private boolean m14886f() {
        return JsonUtils.getBoolean(this.f25825g, "fire_native_ad_postbacks_from_webview", (Boolean) this.f25138a.m14652a(C2548c5.f23593V2)).booleanValue();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "VAST ad rendered successfully");
        }
        this.f25835q = (C2827u7) appLovinAd;
        m14884e();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i) {
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "VAST ad failed to render");
        }
        m14884e();
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r3 = 0;
        String string = JsonUtils.getString(this.f25825g, "privacy_icon_url", null);
        if (URLUtil.isValidUrl(string)) {
            this.f25836r = Uri.parse(string);
        }
        String string2 = JsonUtils.getString(this.f25825g, "privacy_url", null);
        if (URLUtil.isValidUrl(string2)) {
            this.f25837s = Uri.parse(string2);
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f25825g, "ortb_response", (JSONObject) null);
        if (jSONObject == null || jSONObject.length() == 0) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "No oRtb response provided: " + this.f25825g);
            }
            m14882b("No oRtb response provided");
            return;
        }
        String string3 = JsonUtils.getString(jSONObject, "version", null);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "value", (JSONObject) null);
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Rendering native ad for oRTB version: ", string3, this.f25140c, this.f25139b);
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
        m14880a(JsonUtils.getJSONObject(jSONObject3, "link", (JSONObject) null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, ViewConfigurationMapper.ASSETS, null);
        if (jSONArray == null || jSONArray.length() == 0) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unable to retrieve assets - failing ad load: " + this.f25825g);
            }
            m14882b("Unable to retrieve assets");
            return;
        }
        String str = "";
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            if (jSONObject4.has(C5126m4.i.f35925G0)) {
                this.f25828j = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, C5126m4.i.f35925G0, (JSONObject) null), "text", null);
                if (C2803p.m15039a()) {
                    AbstractC13186t92.m34601s(new StringBuilder("Processed title: "), this.f25828j, this.f25140c, this.f25139b);
                }
            } else if (jSONObject4.has("link")) {
                m14880a(JsonUtils.getJSONObject(jSONObject4, "link", (JSONObject) null));
            } else if (jSONObject4.has(C5626m.f40484t)) {
                int i2 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, C5626m.f40484t, (JSONObject) null);
                int i3 = JsonUtils.getInt(jSONObject5, "type", -1);
                String string4 = JsonUtils.getString(jSONObject5, "url", null);
                if (i3 == 1 || 3 == i2) {
                    this.f25833o = Uri.parse(string4);
                    if (C2803p.m15039a()) {
                        this.f25140c.m15050a(this.f25139b, "Processed icon URL: " + this.f25833o);
                    }
                } else if (i3 == 3 || 2 == i2) {
                    this.f25834p = Uri.parse(string4);
                    if (C2803p.m15039a()) {
                        this.f25140c.m15050a(this.f25139b, "Processed main image URL: " + this.f25834p);
                    }
                } else {
                    if (C2803p.m15039a()) {
                        this.f25140c.m15057k(this.f25139b, "Unrecognized image: " + jSONObject4);
                    }
                    int i4 = JsonUtils.getInt(jSONObject5, "w", -1);
                    int i5 = JsonUtils.getInt(jSONObject5, "h", -1);
                    if (i4 <= 0 || i5 <= 0) {
                        if (C2803p.m15039a()) {
                            this.f25140c.m15057k(this.f25139b, "Skipping...");
                        }
                    } else if (i4 / i5 > 1.0d) {
                        if (C2803p.m15039a()) {
                            this.f25140c.m15050a(this.f25139b, GD0.m2525g(i4, "Inferring main image from ", i5, "x", "..."));
                        }
                        this.f25834p = Uri.parse(string4);
                    } else {
                        if (C2803p.m15039a()) {
                            this.f25140c.m15050a(this.f25139b, GD0.m2525g(i4, "Inferring icon image from ", i5, "x", "..."));
                        }
                        this.f25833o = Uri.parse(string4);
                    }
                }
            } else if (jSONObject4.has("video")) {
                String string5 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", (JSONObject) null), "vasttag", null);
                if (StringUtils.isValidString(string5)) {
                    if (C2803p.m15039a()) {
                        this.f25140c.m15050a(this.f25139b, "Processed VAST video");
                    }
                } else if (C2803p.m15039a()) {
                    this.f25140c.m15057k(this.f25139b, "Ignoring invalid \"vasttag\" for video: " + jSONObject4);
                }
                str = string5;
            } else if (jSONObject4.has("data")) {
                int i6 = JsonUtils.getInt(jSONObject4, "id", -1);
                JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", (JSONObject) null);
                int i7 = JsonUtils.getInt(jSONObject6, "type", -1);
                String string6 = JsonUtils.getString(jSONObject6, "value", null);
                if (i7 == 1 || i6 == 8) {
                    this.f25829k = string6;
                    if (C2803p.m15039a()) {
                        AbstractC13186t92.m34601s(new StringBuilder("Processed advertiser: "), this.f25829k, this.f25140c, this.f25139b);
                    }
                } else if (i7 == 2 || i6 == 4) {
                    this.f25830l = string6;
                    if (C2803p.m15039a()) {
                        AbstractC13186t92.m34601s(new StringBuilder("Processed body: "), this.f25830l, this.f25140c, this.f25139b);
                    }
                } else if (i7 == 12 || i6 == 5) {
                    this.f25832n = string6;
                    if (C2803p.m15039a()) {
                        AbstractC13186t92.m34601s(new StringBuilder("Processed cta: "), this.f25832n, this.f25140c, this.f25139b);
                    }
                } else if (i7 == 3 || i6 == 6) {
                    double m15136a = AbstractC2817t7.m15136a(string6, -1.0d);
                    if (m15136a != -1.0d) {
                        this.f25831m = Double.valueOf(m15136a);
                        if (C2803p.m15039a()) {
                            this.f25140c.m15050a(this.f25139b, "Processed star rating: " + this.f25831m);
                        }
                    } else if (C2803p.m15039a()) {
                        AbstractC13186t92.m34600r("Received invalid star rating: ", string6, this.f25140c, this.f25139b);
                    }
                } else if (C2803p.m15039a()) {
                    this.f25140c.m15057k(this.f25139b, "Skipping unsupported data: " + jSONObject4);
                }
            } else if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Unsupported asset object: " + jSONObject4);
            }
        }
        String string7 = JsonUtils.getString(jSONObject3, "jstracker", null);
        if (StringUtils.isValidString(string7)) {
            this.f25841w.add(string7);
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Processed jstracker: ", string7, this.f25140c, this.f25139b);
            }
        }
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", null);
        if (jSONArray2 != null) {
            for (int i8 = 0; i8 < jSONArray2.length(); i8++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray2, i8, null);
                if (objectAtIndex instanceof String) {
                    String str2 = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str2)) {
                        this.f25843y.add(new C2801e.a(this.f25138a).mo14920b(str2).mo14922b(false).mo14917a(false).m15015h(m14886f()).mo14918a());
                        if (C2803p.m15039a()) {
                            AbstractC13186t92.m34600r("Processed imptracker URL: ", str2, this.f25140c, this.f25139b);
                        }
                    }
                }
            }
        }
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", null);
        if (jSONArray3 != null) {
            int i9 = 0;
            while (i9 < jSONArray3.length()) {
                JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray3, i9, (JSONObject) r3);
                int i10 = JsonUtils.getInt(jSONObject7, "event", -1);
                int i11 = JsonUtils.getInt(jSONObject7, "method", -1);
                String string8 = JsonUtils.getString(jSONObject7, "url", r3);
                if (!TextUtils.isEmpty(string8)) {
                    if (i11 == 1 || i11 == 2) {
                        if (i11 == 2 && string8.startsWith("<script")) {
                            this.f25841w.add(string8);
                        } else {
                            C2801e mo14918a = new C2801e.a(this.f25138a).mo14920b(string8).mo14922b(false).mo14917a(false).m15015h(m14886f() || i11 == 2).mo14918a();
                            if (i10 == 1) {
                                this.f25843y.add(mo14918a);
                                if (C2803p.m15039a()) {
                                    AbstractC13186t92.m34600r("Processed impression URL: ", string8, this.f25140c, this.f25139b);
                                }
                                i9++;
                                r3 = 0;
                            } else {
                                if (i10 == 2) {
                                    this.f25844z.add(mo14918a);
                                    if (C2803p.m15039a()) {
                                        AbstractC13186t92.m34600r("Processed viewable MRC50 URL: ", string8, this.f25140c, this.f25139b);
                                    }
                                } else if (i10 == 3) {
                                    this.f25823A.add(mo14918a);
                                    if (C2803p.m15039a()) {
                                        AbstractC13186t92.m34600r("Processed viewable MRC100 URL: ", string8, this.f25140c, this.f25139b);
                                    }
                                } else {
                                    if (i10 == 4) {
                                        this.f25824B.add(mo14918a);
                                        if (C2803p.m15039a()) {
                                            AbstractC13186t92.m34600r("Processed viewable video 50 URL: ", string8, this.f25140c, this.f25139b);
                                        }
                                    } else if (i10 == 555) {
                                        if (C2803p.m15039a()) {
                                            AbstractC13186t92.m34600r("Ignoring processing of OMID URL: ", string8, this.f25140c, this.f25139b);
                                        }
                                    } else if (C2803p.m15039a()) {
                                        this.f25140c.m15053b(this.f25139b, "Unsupported event tracker: " + jSONObject7);
                                    }
                                    i9++;
                                    r3 = 0;
                                }
                                i9++;
                                r3 = 0;
                            }
                        }
                    } else if (C2803p.m15039a()) {
                        this.f25140c.m15053b(this.f25139b, "Unsupported method for event tracker: " + jSONObject7);
                    }
                }
                i9++;
                r3 = 0;
            }
        }
        if (!StringUtils.isValidString(str)) {
            m14884e();
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Processing VAST video...");
        }
        this.f25138a.m14706s0().m12641a(AbstractC2696n6.m13523a(str, JsonUtils.shallowCopy(this.f25825g), JsonUtils.shallowCopy(this.f25826h), this, this.f25138a));
    }

    /* renamed from: e */
    private void m14884e() {
        AppLovinNativeAdImpl build = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.f25825g), JsonUtils.shallowCopy(this.f25826h), this.f25138a).setTitle(this.f25828j).setAdvertiser(this.f25829k).setBody(this.f25830l).setCallToAction(this.f25832n).setStarRating(this.f25831m).setIconUri(this.f25833o).setMainImageUri(this.f25834p).setPrivacyIconUri(this.f25836r).setVastAd(this.f25835q).setPrivacyDestinationUri(this.f25837s).setClickDestinationUri(this.f25838t).setClickDestinationBackupUri(this.f25839u).setClickTrackingUrls(this.f25840v).setJsTrackers(this.f25841w).setClickTrackingRequests(this.f25842x).setImpressionRequests(this.f25843y).setViewableMRC50Requests(this.f25844z).setViewableMRC100Requests(this.f25823A).setViewableVideo50Requests(this.f25824B).build();
        build.getAdEventTracker().m12819e();
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Starting cache task for type: " + build.getType() + "...");
        }
        this.f25138a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2794a(build, this.f25138a, this), C2609i6.b.CORE);
    }

    /* renamed from: b */
    private void m14882b(String str) {
        this.f25827i.onNativeAdLoadFailed(new AppLovinError(-6, str));
    }

    @Override // com.applovin.impl.sdk.nativeAd.C2794a.a
    /* renamed from: a */
    public void mo14879a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Successfully cached and loaded ad");
        }
        m14883c(appLovinNativeAdImpl);
    }
}
