package com.applovin.impl.sdk;

import android.os.Bundle;
import android.view.View;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.AbstractC2501a4;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2621j8;
import com.applovin.impl.AbstractC2636l3;
import com.applovin.impl.AbstractC2697n7;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2576f3;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2596h3;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2612j;
import com.applovin.impl.C2700o0;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.network.C2797a;
import com.applovin.impl.sdk.network.C2800d;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C3335Cc;
import com.ironsource.C5115lf;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.creatives.infos.PangleCreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.C5651d;
import com.safedk.android.utils.SdksMapping;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.applovin.impl.sdk.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2781k implements AppLovinCommunicatorSubscriber, AppLovinCommunicatorPublisher {

    /* renamed from: a */
    private final C2782l f25689a;

    /* renamed from: b */
    private final AppLovinCommunicator f25690b;

    public C2781k(C2782l c2782l) {
        this.f25689a = c2782l;
        AppLovinCommunicator appLovinCommunicator = AppLovinCommunicator.getInstance(C2782l.m14609p());
        this.f25690b = appLovinCommunicator;
        if (((Boolean) c2782l.m14652a(C2548c5.f23834w7)).booleanValue()) {
            appLovinCommunicator.m11461a(c2782l);
            appLovinCommunicator.subscribe(this, AbstractC2697n7.f25149a);
        }
    }

    /* renamed from: a */
    public void m14554a(JSONObject jSONObject, boolean z) {
        if (m14545b("safedk_init") && C2612j.m12677c()) {
            Bundle bundle = new Bundle();
            bundle.putString("sdk_key", this.f25689a.m14692k0());
            bundle.putString("applovin_random_token", this.f25689a.m14690j0());
            bundle.putString("compass_random_token", this.f25689a.m14711v());
            bundle.putString("device_type", AppLovinSdkUtils.isTablet(C2782l.m14609p()) ? "tablet" : "phone");
            bundle.putString("init_success", String.valueOf(z));
            bundle.putParcelableArrayList(SdksMapping.KEY_INSTALLED_MEDIATION_ADAPTERS, JsonUtils.toBundle(AbstractC2501a4.m11543b(this.f25689a)));
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "communicator_settings", (JSONObject) null);
            Bundle bundle2 = (Bundle) bundle.clone();
            bundle2.putString("user_id", this.f25689a.m14718y0().m14133e());
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "safedk_settings", new JSONObject());
            if (!((Boolean) this.f25689a.m14652a(C2548c5.f23843x7)).booleanValue()) {
                JSONObject jSONObject4 = new JSONObject();
                JsonUtils.putBoolean(jSONObject4, C5651d.f40980y, true);
                JsonUtils.putJSONObject(jSONObject3, C5651d.f40978w, jSONObject4);
            }
            bundle2.putBundle("settings", JsonUtils.toBundle(jSONObject3));
            this.f25689a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25689a.m14635Q().m15050a("CommunicatorService", "Sending \"safedk_init\" message: " + bundle);
            }
            m14547a(bundle2, "safedk_init");
        }
    }

    /* renamed from: b */
    public void m14558b(String str, String str2) {
        if (m14545b("user_info") && C2612j.m12677c()) {
            Bundle bundle = new Bundle(2);
            bundle.putString("user_id", StringUtils.emptyIfNull(str));
            bundle.putString("applovin_random_token", str2);
            m14547a(bundle, "user_info");
        }
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public String getCommunicatorId() {
        return "applovin_sdk";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        Map<String, Object> map;
        long j;
        int i;
        long j2;
        Map<String, Object> map2;
        if (((Boolean) this.f25689a.m14652a(C2548c5.f23834w7)).booleanValue()) {
            if ("send_http_request".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                Bundle messageData = appLovinCommunicatorMessage.getMessageData();
                Map<String, String> stringMap = BundleUtils.toStringMap(messageData.getBundle("query_params"));
                Map<String, Object> map3 = BundleUtils.toMap(messageData.getBundle("post_body"));
                Map<String, String> stringMap2 = BundleUtils.toStringMap(messageData.getBundle("headers"));
                String string = messageData.getString("id", "");
                if (!map3.containsKey("sdk_key")) {
                    map3.put("sdk_key", this.f25689a.m14692k0());
                }
                this.f25689a.m14686h0().m14950e(new C2800d.b().m14993d(messageData.getString("url")).m14983a(messageData.getString("backup_url")).m14988b(stringMap).m14991c(map3).m14984a(stringMap2).m14985a(((Boolean) this.f25689a.m14652a(C2548c5.f23814u5)).booleanValue()).m14987b(string).m14986a());
                return;
            }
            if (!"send_http_request_v2".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                if ("set_ad_request_query_params".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                    this.f25689a.m14693l().addCustomQueryParams(AbstractC2817t7.m15163a((Map) BundleUtils.toMap(appLovinCommunicatorMessage.getMessageData())));
                    return;
                } else if ("set_ad_request_post_body".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                    this.f25689a.m14693l().setCustomPostBody(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
                    return;
                } else {
                    if ("set_mediate_request_post_body_data".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
                        this.f25689a.m14650Z().setCustomPostBodyData(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
                        return;
                    }
                    return;
                }
            }
            Bundle messageData2 = appLovinCommunicatorMessage.getMessageData();
            String string2 = messageData2.getString("http_method", "POST");
            long millis = messageData2.containsKey("timeout_sec") ? TimeUnit.SECONDS.toMillis(messageData2.getLong("timeout_sec")) : ((Long) this.f25689a.m14652a(C2548c5.f23785r3)).longValue();
            int i2 = messageData2.getInt("retry_count", ((Integer) this.f25689a.m14652a(C2548c5.f23794s3)).intValue());
            long millis2 = messageData2.containsKey("retry_delay_sec") ? TimeUnit.SECONDS.toMillis(messageData2.getLong("retry_delay_sec")) : ((Long) this.f25689a.m14652a(C2548c5.f23803t3)).longValue();
            Map<String, String> stringMap3 = BundleUtils.toStringMap(messageData2.getBundle("query_params"));
            if (C3335Cc.f28222a.equalsIgnoreCase(string2)) {
                if (messageData2.getBoolean("include_data_collector_info", true)) {
                    map2 = null;
                    stringMap3.putAll(BundleUtils.toStringMap(CollectionUtils.toBundle(this.f25689a.m14612B().m14801a((Map) null, false, false))));
                } else {
                    map2 = null;
                }
                j = millis;
                i = i2;
                j2 = millis2;
                map = map2;
            } else {
                map = BundleUtils.toMap(messageData2.getBundle("post_body"));
                if (messageData2.getBoolean("include_data_collector_info", true)) {
                    Map m14794H = this.f25689a.m14612B().m14794H();
                    Map m14808p = this.f25689a.m14612B().m14808p();
                    j2 = millis2;
                    if (m14808p.containsKey("idfv") && m14808p.containsKey("idfv_scope")) {
                        i = i2;
                        String str = (String) m14808p.get("idfv");
                        j = millis;
                        Integer num = (Integer) m14808p.get("idfv_scope");
                        num.getClass();
                        m14808p.remove("idfv");
                        m14808p.remove("idfv_scope");
                        m14794H.put("idfv", str);
                        m14794H.put("idfv_scope", num);
                    } else {
                        j = millis;
                        i = i2;
                    }
                    m14794H.put("server_installed_at", this.f25689a.m14652a(C2548c5.f23754o));
                    m14794H.put("sdk_key", this.f25689a.m14692k0());
                    map.put(PangleCreativeInfo.f40277a, m14794H);
                    map.put(C5126m4.i.f35930J, m14808p);
                } else {
                    j = millis;
                    i = i2;
                    j2 = millis2;
                }
            }
            this.f25689a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2700o0(appLovinCommunicatorMessage.getPublisherId(), C2797a.m14888a(this.f25689a).mo14920b(messageData2.getString("url")).mo14914a(messageData2.getString("backup_url")).mo14921b(stringMap3).mo14924c(string2).mo14915a((Map) BundleUtils.toStringMap(messageData2.getBundle("headers"))).mo14916a(map != null ? new JSONObject(map) : null).mo14923c((int) j).mo14911a(i).mo14919b((int) j2).mo14913a((Object) new JSONObject()).mo14917a(messageData2.getBoolean("is_encoding_enabled", false)).mo14918a(), this.f25689a), C2609i6.b.OTHER);
        }
    }

    /* renamed from: b */
    public void m14557b(AbstractC2546c3 abstractC2546c3, String str) {
        if (m14545b("max_ad_events")) {
            Bundle m14544a = m14544a(abstractC2546c3);
            m14544a.putString("type", str);
            this.f25689a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25689a.m14635Q().m15050a("CommunicatorService", "Sending \"max_ad_events\" message: " + m14544a);
            }
            m14547a(m14544a, "max_ad_events");
        }
    }

    /* renamed from: b */
    public void m14556b(AbstractC2546c3 abstractC2546c3) {
        if (m14545b("max_revenue_events")) {
            Bundle m14544a = m14544a(abstractC2546c3);
            m14544a.putAll(JsonUtils.toBundle(abstractC2546c3.m11933S()));
            m14544a.putString("country_code", this.f25689a.m14713w().getCountryCode());
            m14547a(m14544a, "max_revenue_events");
        }
    }

    /* renamed from: b */
    public void m14559b(List list) {
        if (m14545b("test_mode_networks_updated")) {
            if (list == null || list.isEmpty()) {
                m14547a(Bundle.EMPTY, "test_mode_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("test_mode_networks", new ArrayList<>(list));
            m14547a(bundle, "test_mode_networks_updated");
        }
    }

    /* renamed from: a */
    public void m14548a(AbstractC2546c3 abstractC2546c3, String str) {
        if (m14545b("ad_callback_blocked_after_hidden")) {
            Bundle m14544a = m14544a(abstractC2546c3);
            m14544a.putString("callback_name", str);
            m14547a(m14544a, "ad_callback_blocked_after_hidden");
        }
    }

    /* renamed from: b */
    private boolean m14545b(String str) {
        if (((Boolean) this.f25689a.m14652a(C2548c5.f23834w7)).booleanValue()) {
            return this.f25689a.m14674c(C2548c5.f23825v7).contains(str) || this.f25690b.hasSubscriber(str);
        }
        return false;
    }

    /* renamed from: a */
    public void m14549a(MaxAdapter.InitializationStatus initializationStatus, String str) {
        if (m14545b("adapter_initialization_status")) {
            Bundle m4658g = MA2.m4658g("adapter_class", str);
            m4658g.putInt("init_status", initializationStatus.getCode());
            m14547a(m4658g, "adapter_initialization_status");
        }
    }

    /* renamed from: a */
    public void m14546a() {
        if (m14545b("privacy_setting_updated")) {
            m14547a(new Bundle(), "privacy_setting_updated");
        }
    }

    /* renamed from: a */
    public void m14550a(String str, String str2) {
        if (m14545b("network_sdk_version_updated")) {
            Bundle bundle = new Bundle();
            bundle.putString("adapter_class", str2);
            bundle.putString("sdk_version", str);
            m14547a(bundle, "network_sdk_version_updated");
        }
    }

    /* renamed from: a */
    public void m14553a(List list) {
        if (m14545b("live_networks_updated")) {
            if (list == null || list.isEmpty()) {
                m14547a(Bundle.EMPTY, "live_networks_updated");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("live_networks", new ArrayList<>(list));
            m14547a(bundle, "live_networks_updated");
        }
    }

    /* renamed from: a */
    public void m14552a(String str, String str2, String str3) {
        if (m14545b("responses")) {
            String maybeConvertToIndentedString = JsonUtils.maybeConvertToIndentedString(str3, 2);
            String maybeConvertToIndentedString2 = JsonUtils.maybeConvertToIndentedString(str, 2);
            Bundle bundle = new Bundle();
            bundle.putString("request_url", str2);
            bundle.putString("request_body", maybeConvertToIndentedString);
            bundle.putString(C5115lf.f35640n, maybeConvertToIndentedString2);
            m14547a(bundle, "responses");
        }
    }

    /* renamed from: a */
    public void m14551a(String str, String str2, int i, Object obj, String str3, boolean z) {
        if (m14545b("receive_http_response")) {
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            bundle.putString("url", str2);
            bundle.putInt(BackendInternalErrorDeserializer.CODE, i);
            bundle.putBundle("body", JsonUtils.toBundle(obj));
            bundle.putBoolean("success", z);
            BundleUtils.putString("error_message", str3, bundle);
            m14547a(bundle, "receive_http_response");
        }
    }

    /* renamed from: a */
    public void m14547a(Bundle bundle, String str) {
        if (m14545b(str)) {
            this.f25690b.getMessagingService().publish(CommunicatorMessageImpl.create(bundle, str, this, this.f25689a.m14674c(C2548c5.f23825v7).contains(str)));
        }
    }

    /* renamed from: a */
    public boolean m14555a(String str) {
        return AbstractC2697n7.f25149a.contains(str);
    }

    /* renamed from: a */
    private Bundle m14544a(AbstractC2546c3 abstractC2546c3) {
        View view;
        Bundle bundle = new Bundle();
        bundle.putString("id", abstractC2546c3.m11934T());
        bundle.putString(BrandSafetyEvent.f40617ad, abstractC2546c3.m13572c());
        bundle.putString(BrandSafetyEvent.f40644l, abstractC2546c3.getAdUnitId());
        bundle.putString(BrandSafetyEvent.f40643k, abstractC2546c3.m11935U());
        bundle.putString("ad_format", abstractC2546c3.getFormat().getLabel());
        BundleUtils.putStringIfValid("creative_id", abstractC2546c3.getCreativeId(), bundle);
        BundleUtils.putStringIfValid("adomain", abstractC2546c3.m11962v(), bundle);
        BundleUtils.putStringIfValid("dsp_name", abstractC2546c3.getDspName(), bundle);
        if ("CUSTOM_NETWORK_SDK".equalsIgnoreCase(abstractC2546c3.m13572c())) {
            bundle.putString("custom_sdk_network_name", abstractC2546c3.getNetworkName());
        }
        bundle.putAll(JsonUtils.toBundle(abstractC2546c3.m11965y()));
        if (abstractC2546c3 instanceof AbstractC2636l3) {
            if (abstractC2546c3 instanceof C2576f3) {
                view = ((C2576f3) abstractC2546c3).m11966z();
            } else {
                if (abstractC2546c3 instanceof C2596h3) {
                    C2596h3 c2596h3 = (C2596h3) abstractC2546c3;
                    if (!c2596h3.m12487A0()) {
                        view = c2596h3.m12490v0() != null ? c2596h3.m12490v0() : c2596h3.m12491w0();
                    }
                }
                view = null;
            }
            bundle.putString("ad_view", view != null ? AbstractC2621j8.m12750a(view) : "N/A");
            return bundle;
        }
        if (abstractC2546c3 instanceof C2586g3) {
            Bundle bundle2 = ((C2586g3) abstractC2546c3).m12357t0().getBundle("applovin_ad_view_info");
            bundle.putString("ad_view", BundleUtils.getString("ad_view_address", "N/A", bundle2));
            bundle.putString("video_view", BundleUtils.getString("video_view_address", "N/A", bundle2));
        }
        return bundle;
    }
}
