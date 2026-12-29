package com.applovin.impl;

import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.p3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2713p3 extends AbstractC2747s0 {

    /* renamed from: e */
    private static final String[] f25227e = {"ads", "settings", "auto_init_adapters", "test_mode_idfas", "test_mode_auto_init_adapters", "ad_unit_signal_providers"};

    /* renamed from: f */
    private static final String[] f25228f = {"ads", "settings", "signal_providers", "ad_unit_signal_providers"};

    /* renamed from: a */
    public static String m13689a(C2782l c2782l) {
        return AbstractC2747s0.m14030a((String) c2782l.m14652a(AbstractC2833v3.f26149C7), "1.0/mediate", c2782l);
    }

    /* renamed from: b */
    public static String m13690b(C2782l c2782l) {
        return AbstractC2747s0.m14030a((String) c2782l.m14652a(AbstractC2833v3.f26147B7), "1.0/mediate", c2782l);
    }

    /* renamed from: d */
    public static void m13691d(JSONObject jSONObject, C2782l c2782l) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers")) {
            C2825u5.m15290a(jSONObject, c2782l);
        }
    }

    /* renamed from: e */
    public static void m13692e(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject.length() == 0) {
            return;
        }
        if (!JsonUtils.valueExists(jSONObject, "auto_init_adapters") && !JsonUtils.valueExists(jSONObject, "test_mode_auto_init_adapters")) {
            c2782l.m14676c(C2568e5.f23993G);
            return;
        }
        JSONObject shallowCopy = JsonUtils.shallowCopy(jSONObject);
        JsonUtils.removeObjectsForKeys(shallowCopy, f25228f);
        c2782l.m14671b(C2568e5.f23993G, shallowCopy.toString());
    }

    /* renamed from: f */
    public static void m13693f(JSONObject jSONObject, C2782l c2782l) {
        if (JsonUtils.valueExists(jSONObject, "signal_providers")) {
            JSONObject shallowCopy = JsonUtils.shallowCopy(jSONObject);
            JsonUtils.removeObjectsForKeys(shallowCopy, f25227e);
            c2782l.m14671b(C2568e5.f23992F, shallowCopy.toString());
            C2825u5.m15289a(shallowCopy);
        }
    }

    /* renamed from: g */
    public static void m13694g(JSONObject jSONObject, C2782l c2782l) {
        if (JsonUtils.valueExists(jSONObject, "ad_unit_signal_providers") && JsonUtils.valueExists(jSONObject, "signal_providers")) {
            try {
                HashSet hashSet = new HashSet();
                JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
                for (int i = 0; i < jSONArray.length(); i++) {
                    hashSet.add(JsonUtils.getString(jSONArray.getJSONObject(i), "name", null));
                }
                HashSet hashSet2 = new HashSet();
                JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
                Iterator it = JsonUtils.toList(jSONObject2.names()).iterator();
                while (it.hasNext()) {
                    hashSet2.addAll(JsonUtils.getList(jSONObject2, (String) it.next(), null));
                }
                if (hashSet.equals(hashSet2)) {
                    return;
                }
                Set differenceSet = CollectionUtils.getDifferenceSet(hashSet, hashSet2);
                C2803p.m15046h("MediationConnectionUtils", "\"signal_providers\" contains extra network(s): " + differenceSet);
                Set differenceSet2 = CollectionUtils.getDifferenceSet(hashSet2, hashSet);
                C2803p.m15046h("MediationConnectionUtils", "\"ad_unit_signal_providers\" contains extra network(s): " + differenceSet2);
                c2782l.m14617E().m12564a(C2595h2.f24322m1, "signalProvidersMismatch", CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "extraSignalProviderNetworks=" + differenceSet + ",extraAdUnitSignalProviderNetworks=" + differenceSet2));
                AbstractC2644m1.m12970a("Networks within \"signal_providers\" and \"ad_unit_signal_providers\" do not match.", new Object[0]);
            } catch (JSONException e) {
                C2803p.m15043c("MediationConnectionUtils", "Failed to parse JSON", e);
                c2782l.m14617E().m14049a("MediationConnectionUtils", "verifyBidderNetworksMatchFromJson", e);
                AbstractC2644m1.m12972a((Throwable) e, "Failed to parse JSON in verifyBidderNetworksMatchFromJson", new Object[0]);
            }
        }
    }

    /* renamed from: h */
    public static String m13695h(C2782l c2782l) {
        C2548c5 c2548c5 = AbstractC2833v3.f26174O8;
        return AbstractC2747s0.m14030a((String) c2782l.m14652a(((Boolean) c2782l.m14652a(c2548c5)).booleanValue() ? AbstractC2833v3.f26172N8 : AbstractC2833v3.f26149C7), ((Boolean) c2782l.m14652a(c2548c5)).booleanValue() ? "2.0/mediate_debug" : "1.0/mediate_debug", c2782l);
    }

    /* renamed from: i */
    public static String m13696i(C2782l c2782l) {
        C2548c5 c2548c5 = AbstractC2833v3.f26174O8;
        return AbstractC2747s0.m14030a((String) c2782l.m14652a(((Boolean) c2782l.m14652a(c2548c5)).booleanValue() ? AbstractC2833v3.f26170M8 : AbstractC2833v3.f26147B7), ((Boolean) c2782l.m14652a(c2548c5)).booleanValue() ? "2.0/mediate_debug" : "1.0/mediate_debug", c2782l);
    }
}
