package com.applovin.impl;

import android.content.Context;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.AbstractC2870z4;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2851x3;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.C2804q;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.ironsource.C5266r2;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.a6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2503a6 extends AbstractRunnableC2695n5 {

    /* renamed from: g */
    private final C2566e3 f23179g;

    /* renamed from: h */
    private final JSONArray f23180h;

    /* renamed from: i */
    private final Context f23181i;

    /* renamed from: j */
    private final AbstractC2671a.a f23182j;

    public C2503a6(C2566e3 c2566e3, JSONArray jSONArray, Context context, C2782l c2782l, AbstractC2671a.a aVar) {
        super("TaskFetchMediatedAd", c2782l, c2566e3.m12138b());
        this.f23179g = c2566e3;
        this.f23180h = jSONArray;
        this.f23181i = context;
        this.f23182j = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11554b(JSONObject jSONObject) {
        try {
            AbstractC2747s0.m14043c(jSONObject, this.f25138a);
            AbstractC2747s0.m14041b(jSONObject, this.f25138a);
            AbstractC2747s0.m14032a(jSONObject, this.f25138a);
            AbstractC2713p3.m13693f(jSONObject, this.f25138a);
            AbstractC2713p3.m13691d(jSONObject, this.f25138a);
            AbstractC2713p3.m13692e(jSONObject, this.f25138a);
            AbstractC2713p3.m13694g(jSONObject, this.f25138a);
            this.f25138a.m14697n().m14530a();
            MaxAdFormat m12136a = this.f23179g.m12136a();
            MaxAdFormat formatFromString = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "ad_format", null));
            if (m12136a == formatFromString) {
                m11553a(jSONObject);
                return;
            }
            String m12138b = this.f23179g.m12138b();
            if (formatFromString == null) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Mediated ad response is missing the ad format field for ad unit " + m12138b);
                }
                if (jSONObject.has("ads")) {
                    HashMap hashMap = new HashMap(3);
                    CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "Missing ad format field", hashMap);
                    CollectionUtils.putStringIfValid("ad_unit_id", m12138b, hashMap);
                    CollectionUtils.putStringIfValid("mcode", JsonUtils.getString(jSONObject, "mcode", ""), hashMap);
                    this.f25138a.m14617E().m12564a(C2595h2.f24322m1, this.f25139b, hashMap);
                }
                this.f23182j.onAdLoadFailed(m12138b, MaxAdapterError.NO_FILL);
                return;
            }
            String label = formatFromString.getLabel();
            String label2 = m12136a.getLabel();
            String str = "Incorrect format (" + label + ") loaded for (" + label2 + ") ad. Please verify if the ad unit ID (" + m12138b + ") is assigned to the correct ad format.";
            if (AbstractC2817t7.m15185a(m12136a, formatFromString)) {
                C2803p.m15048j(this.f25139b, str);
                m11553a(jSONObject);
                return;
            }
            AbstractC2644m1.m12970a(str, new Object[0]);
            C2803p.m15046h(this.f25139b, str);
            this.f23182j.onAdLoadFailed(m12138b, new MaxAdapterError(MaxAdapterError.INVALID_CONFIGURATION, 0, str));
            HashMap<String, String> hashMap2 = CollectionUtils.hashMap("ad_unit_id", m12138b);
            CollectionUtils.putStringIfValid("name", label2, hashMap2);
            CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, label, hashMap2);
            this.f25138a.m14617E().m12564a(C2595h2.f24298e1, "incompatible_ad_format", hashMap2);
        } catch (Throwable th) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Unable to process mediated ad response for ad unit " + this.f23179g.m12138b(), th);
            }
            throw new RuntimeException("Unable to process ad: " + th);
        }
    }

    /* renamed from: c */
    private void m11555c(JSONObject jSONObject) {
        JSONObject andResetCustomPostBodyData = this.f25138a.m14650Z().getAndResetCustomPostBodyData();
        if (andResetCustomPostBodyData == null || !AbstractC2817t7.m15233h(C2782l.m14609p())) {
            return;
        }
        JsonUtils.putAll(jSONObject, andResetCustomPostBodyData);
    }

    /* renamed from: d */
    private void m11556d(JSONObject jSONObject) {
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23603W4)).booleanValue()) {
            C2860y3 m14667a0 = this.f25138a.m14667a0();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            C2842w3 c2842w3 = C2842w3.f26255f;
            JsonUtils.putAll(jSONObject3, (Map<String, ?>) m14667a0.m15794a(c2842w3, C2851x3.a.AD_UNIT_ID));
            JsonUtils.putJSONObject(jSONObject2, "arpau", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            JsonUtils.putAll(jSONObject4, (Map<String, ?>) m14667a0.m15794a(c2842w3, C2851x3.a.AD_FORMAT));
            JsonUtils.putJSONObject(jSONObject2, "arpaf", jSONObject4);
            JSONObject jSONObject5 = new JSONObject();
            JsonUtils.putAll(jSONObject5, (Map<String, ?>) m14667a0.m15794a(C2842w3.f26256g, C2851x3.a.AD));
            JsonUtils.putJSONObject(jSONObject2, "ttdasipa_ms", jSONObject5);
            JsonUtils.putJSONObject(jSONObject, "mediation_stats", jSONObject2);
        }
    }

    /* renamed from: e */
    private String m11557e() {
        return AbstractC2713p3.m13689a(this.f25138a);
    }

    /* renamed from: f */
    private String m11559f() {
        return AbstractC2713p3.m13690b(this.f25138a);
    }

    /* renamed from: g */
    private JSONObject m11561g() {
        Map m14801a = this.f25138a.m14612B().m14801a((Map) null, false, true);
        m14801a.putAll(this.f23179g.m12139c());
        JSONObject jSONObject = new JSONObject(m14801a);
        m11558e(jSONObject);
        m11564h(jSONObject);
        m11560f(jSONObject);
        m11555c(jSONObject);
        m11562g(jSONObject);
        m11556d(jSONObject);
        return jSONObject;
    }

    /* renamed from: h */
    private Map m11563h() {
        HashMap hashMap = new HashMap(4);
        hashMap.put("AppLovin-Ad-Unit-Id", this.f23179g.m12138b());
        hashMap.put("AppLovin-Ad-Format", this.f23179g.m12136a().getLabel());
        Map m12140d = this.f23179g.m12140d();
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Attempt", m12140d.get("retry_attempt"), hashMap);
        CollectionUtils.putObjectToStringIfValid("AppLovin-Retry-Delay-Sec", m12140d.get("retry_delay_sec"), hashMap);
        return hashMap;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2503a6 c2503a6;
        MaxAdFormat m12136a = this.f23179g.m12136a();
        String m12138b = this.f23179g.m12138b();
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Fetching next ad for " + m12136a.getLabel() + " ad unit " + m12138b);
        }
        AbstractC2702o2.m13546a();
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23642b4)).booleanValue() && AbstractC2817t7.m15238k() && C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "User is connected to a VPN");
        }
        this.f25138a.m14637R().m12096a(C2595h2.f24318l0, m12136a, m12138b, (MaxError) null);
        if (((Boolean) this.f25138a.m14652a(C2548c5.f23603W4)).booleanValue()) {
            C2860y3 m14667a0 = this.f25138a.m14667a0();
            C2842w3 c2842w3 = C2842w3.f26255f;
            m14667a0.m15795a(c2842w3, C2851x3.m15655a(m12138b));
            m14667a0.m15795a(c2842w3, C2851x3.m15654a(m12136a));
        }
        AbstractC2817t7.m15169a(this.f25138a, this.f25139b);
        try {
            JSONObject m11561g = m11561g();
            HashMap hashMap = new HashMap();
            if (!((Boolean) this.f25138a.m14652a(C2548c5.f23516L5)).booleanValue() && !((Boolean) this.f25138a.m14652a(C2548c5.f23500J5)).booleanValue()) {
                hashMap.put(C5626m.f40488x, UUID.randomUUID().toString());
            }
            if (!((Boolean) this.f25138a.m14652a(C2548c5.f23814u5)).booleanValue()) {
                hashMap.put("sdk_key", this.f25138a.m14692k0());
            }
            if (this.f25138a.m14710u0().m12941c()) {
                hashMap.put("test_mode", "1");
            }
            List m12940b = this.f25138a.m14710u0().m12940b();
            String str = this.f25138a.m14700p0().getExtraParameters().get("fan");
            if (m12940b != null && !m12940b.isEmpty()) {
                String join = String.join(",", m12940b);
                hashMap.put("filter_ad_network", join);
                if (!this.f25138a.m14710u0().m12941c()) {
                    hashMap.put("fhkZsVqYC7", "1");
                }
                if (this.f25138a.m14710u0().m12942d()) {
                    hashMap.put("force_ad_network", join);
                }
            } else if (StringUtils.isValidString(str)) {
                hashMap.put("filter_ad_network", str);
            }
            c2503a6 = this;
            try {
                a aVar = c2503a6.new a(C2797a.m14888a(this.f25138a).mo14924c("POST").mo14915a(m11563h()).mo14920b(m11559f()).mo14914a(m11557e()).mo14921b(hashMap).mo14916a(m11561g).mo14922b(((Boolean) this.f25138a.m14652a(AbstractC2833v3.f26166K8)).booleanValue()).mo14913a((Object) new JSONObject()).mo14923c(((Long) this.f25138a.m14652a(AbstractC2833v3.f26153E7)).intValue()).mo14911a(((Integer) this.f25138a.m14652a(C2548c5.f23668e3)).intValue()).mo14919b(((Long) this.f25138a.m14652a(AbstractC2833v3.f26151D7)).intValue()).mo14912a(AbstractC2870z4.a.m15871a(((Integer) this.f25138a.m14652a(C2548c5.f23428A5)).intValue())).m14928f(true).mo14918a(), this.f25138a, m12138b, m12136a);
                aVar.m14006c(AbstractC2833v3.f26147B7);
                aVar.m14005b(AbstractC2833v3.f26149C7);
                c2503a6.f25138a.m14706s0().m12641a(aVar);
            } catch (Throwable th) {
                th = th;
                if (C2803p.m15039a()) {
                    c2503a6.f25140c.m15051a(c2503a6.f25139b, "Unable to fetch ad for Ad Unit ID: " + m12138b, th);
                }
                m11552a("", 0, th.getMessage());
            }
        } catch (Throwable th2) {
            th = th2;
            c2503a6 = this;
        }
    }

    /* renamed from: com.applovin.impl.a6$a */
    public class a extends AbstractC2743r6 {

        /* renamed from: n */
        final /* synthetic */ String f23183n;

        /* renamed from: o */
        final /* synthetic */ MaxAdFormat f23184o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2797a c2797a, C2782l c2782l, String str, MaxAdFormat maxAdFormat) {
            super(c2797a, c2782l);
            this.f23183n = str;
            this.f23184o = maxAdFormat;
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11567a(String str, JSONObject jSONObject, int i) {
            if (i != 200) {
                C2503a6.this.m11552a(str, i, (String) null);
                return;
            }
            JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.f25395m.m13923a());
            JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.f25395m.m13924b());
            HashMap hashMap = new HashMap(6);
            CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), hashMap);
            CollectionUtils.putStringIfValid(BackendInternalErrorDeserializer.CODE, String.valueOf(i), hashMap);
            CollectionUtils.putStringIfValid("ad_unit_id", this.f23183n, hashMap);
            CollectionUtils.putStringIfValid("ad_format", this.f23184o.getLabel(), hashMap);
            CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.f25395m.m13923a()), hashMap);
            CollectionUtils.putStringIfValid("response_size", String.valueOf(this.f25395m.m13924b()), hashMap);
            this.f25138a.m14637R().m12568d(C2595h2.f24321m0, hashMap);
            C2503a6.this.m11554b(jSONObject);
        }

        @Override // com.applovin.impl.AbstractC2743r6, com.applovin.impl.C2737r0.e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo11565a(String str, int i, String str2, JSONObject jSONObject) {
            C2503a6.this.m11552a(str, i, str2);
            this.f25138a.m14617E().m14051a("fetchMediatedAd", str, i, str2);
        }
    }

    /* renamed from: e */
    private void m11558e(JSONObject jSONObject) {
        String m12138b = this.f23179g.m12138b();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ad_unit_id", m12138b);
        jSONObject2.put("ad_format", this.f23179g.m12136a().getLabel());
        Map map = CollectionUtils.map(this.f23179g.m12140d());
        C2804q m14677c0 = this.f25138a.m14677c0();
        CollectionUtils.putStringIfValid("previous_request_id", m14677c0.m15060b(m12138b), map);
        CollectionUtils.putStringIfValid("previous_loaded_request_id", m14677c0.m15058a(m12138b), map);
        C2804q.a m15062c = m14677c0.m15062c(m12138b);
        if (m15062c != null) {
            if (Boolean.parseBoolean(this.f25138a.m14700p0().getExtraParameters().get("esc"))) {
                map.put("previous_winning_network", "APPLOVIN_NETWORK");
                map.put("previous_winning_network_name", "AppLovin");
            } else {
                map.put("previous_winning_network", m15062c.m15064a());
                map.put("previous_winning_network_name", m15062c.m15067c());
            }
            if (this.f25138a.m14640T() != null) {
                Queue<AbstractC2546c3> m13341c = this.f25138a.m14640T().m13341c(m12138b);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (AbstractC2546c3 abstractC2546c3 : m13341c) {
                    arrayList.add(abstractC2546c3.m13572c());
                    arrayList2.add(abstractC2546c3.getNetworkName());
                }
                CollectionUtils.putStringIfValid("queued_ad_networks", String.join(",", arrayList), map);
                CollectionUtils.putStringIfValid("queued_ad_network_names", String.join(",", arrayList2), map);
            }
        }
        jSONObject2.put("extra_parameters", CollectionUtils.toJson(map));
        jSONObject.put("ad_info", jSONObject2);
    }

    /* renamed from: f */
    private void m11560f(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C5266r2.f37147e, new JSONArray(this.f25138a.m14643V().m13373a()));
            jSONObject2.put("installed", AbstractC2501a4.m11543b(this.f25138a));
            jSONObject2.put("initialized", this.f25138a.m14642U().m13366b());
            jSONObject2.put("initialized_classnames", new JSONArray((Collection) this.f25138a.m14642U().m13362a()));
            jSONObject2.put("loaded_classnames", new JSONArray(this.f25138a.m14643V().m13376c()));
            jSONObject2.put("failed_classnames", new JSONArray(this.f25138a.m14643V().m13375b()));
            jSONObject.put("adapters_info", jSONObject2);
        } catch (Exception e) {
            if (C2803p.m15039a()) {
                this.f25140c.m15051a(this.f25139b, "Failed to populate adapter classNames", e);
            }
            throw new RuntimeException("Failed to populate classNames: " + e);
        }
    }

    /* renamed from: a */
    private void m11553a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        AbstractRunnableC2695n5 c2629k6;
        if (((Boolean) this.f25138a.m14652a(AbstractC2833v3.f26176P8)).booleanValue()) {
            jSONObject2 = jSONObject;
            c2629k6 = new C2639l6(this.f23179g, jSONObject2, this.f23181i, this.f25138a, this.f23182j);
        } else {
            jSONObject2 = jSONObject;
            c2629k6 = new C2629k6(this.f23179g, jSONObject, this.f23181i, this.f25138a, this.f23182j);
        }
        long j = JsonUtils.getLong(jSONObject2, "process_waterfall_delay_ms", -1L);
        if (j > 0) {
            this.f25138a.m14706s0().m12644a(c2629k6, C2609i6.b.MEDIATION, j, true);
        } else {
            this.f25138a.m14706s0().m12641a(c2629k6);
        }
    }

    /* renamed from: h */
    private void m11564h(JSONObject jSONObject) {
        JSONArray jSONArray = this.f23180h;
        if (jSONArray != null) {
            jSONObject.put("signal_data", jSONArray);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11552a(String str, int i, String str2) {
        MaxErrorImpl maxErrorImpl;
        String m12138b = this.f23179g.m12138b();
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Unable to fetch ad for ad unit " + m12138b + ": server returned " + i);
        }
        if (i == -1009) {
            maxErrorImpl = new MaxErrorImpl(-1009, str2);
        } else if (i == -1001) {
            maxErrorImpl = new MaxErrorImpl(-1001, str2);
        } else if (StringUtils.isValidString(str2)) {
            maxErrorImpl = new MaxErrorImpl(-1000, str2);
        } else {
            maxErrorImpl = new MaxErrorImpl(-1);
        }
        HashMap hashMap = new HashMap(5);
        CollectionUtils.putStringIfValid("url", StringUtils.getHost(str), hashMap);
        CollectionUtils.putStringIfValid(BackendInternalErrorDeserializer.CODE, String.valueOf(i), hashMap);
        CollectionUtils.putStringIfValid("error_message", str2, hashMap);
        CollectionUtils.putStringIfValid("ad_unit_id", m12138b, hashMap);
        CollectionUtils.putStringIfValid("ad_format", this.f23179g.m12136a().getLabel(), hashMap);
        this.f25138a.m14637R().m12568d(C2595h2.f24324n0, hashMap);
        AbstractC2850x2.m15547a(this.f23182j, m12138b, maxErrorImpl);
    }

    /* renamed from: g */
    private void m11562g(JSONObject jSONObject) {
        JsonUtils.putObject(jSONObject, "sdk_extra_parameters", new JSONObject(this.f25138a.m14700p0().getExtraParameters()));
    }
}
