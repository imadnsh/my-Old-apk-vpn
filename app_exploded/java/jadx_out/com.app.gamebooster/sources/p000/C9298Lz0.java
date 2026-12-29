package p000;

import com.adjust.sdk.Constants;
import com.android.billingclient.api.BillingClient;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C4933c7;
import com.ironsource.C5216o9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Lz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9298Lz0 {

    /* renamed from: a */
    public static final C9298Lz0 f9065a = new C9298Lz0();

    private C9298Lz0() {
    }

    /* renamed from: a */
    public static C7795oH m4610a(JSONObject jSONObject) {
        Map map;
        LinkedHashMap linkedHashMap;
        JSONObject m4377d0;
        JSONObject m4377d02 = LV1.m4377d0("identity", jSONObject);
        if (m4377d02 != null) {
            HashMap m4388j0 = LV1.m4388j0(m4377d02);
            map = new LinkedHashMap(AbstractC11112gW0.m29786e0(m4388j0.size()));
            for (Map.Entry entry : m4388j0.entrySet()) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        } else {
            map = C13157t00.f57499a;
        }
        JSONObject m4377d03 = LV1.m4377d0("properties", jSONObject);
        if (m4377d03 == null || (m4377d0 = LV1.m4377d0("tags", m4377d03)) == null) {
            linkedHashMap = null;
        } else {
            HashMap m4388j02 = LV1.m4388j0(m4377d0);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC11112gW0.m29786e0(m4388j02.size()));
            for (Map.Entry entry2 : m4388j02.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), String.valueOf(entry2.getValue()));
            }
            linkedHashMap = linkedHashMap2;
        }
        C13137st1 c13137st1 = new C13137st1(linkedHashMap, m4377d03 != null ? LV1.m4380f0("language", m4377d03) : null, m4377d03 != null ? LV1.m4380f0("timezone_id", m4377d03) : null, m4377d03 != null ? LV1.m4380f0(C5216o9.f36910i, m4377d03) : null, m4377d03 != null ? LV1.m4374b0(C4933c7.f34729s, m4377d03) : null, m4377d03 != null ? LV1.m4374b0(Constants.LONG, m4377d03) : null);
        C9190Jz0 c9190Jz0 = C9190Jz0.f7542i;
        AbstractC10379bz0.m10865q(c9190Jz0, "into");
        ArrayList arrayList = new ArrayList();
        if (jSONObject.has(BillingClient.FeatureType.SUBSCRIPTIONS)) {
            JSONArray jSONArray = jSONObject.getJSONArray(BillingClient.FeatureType.SUBSCRIPTIONS);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                AbstractC10379bz0.m10862n(jSONObject2);
                Object invoke = c9190Jz0.invoke(jSONObject2);
                if (invoke != null) {
                    arrayList.add(invoke);
                }
            }
        }
        String m4380f0 = LV1.m4380f0("ryw_token", jSONObject);
        return new C7795oH(map, c13137st1, arrayList, m4380f0 != null ? new C13374uK1(m4380f0, LV1.m4379e0("ryw_delay", jSONObject)) : null);
    }

    /* renamed from: b */
    public static JSONObject m4611b(A22 a22) {
        AbstractC10379bz0.m10865q(a22, FirebaseAnalytics.Param.SUBSCRIPTION);
        JSONObject jSONObject = new JSONObject();
        String str = a22.f24a;
        if (str != null) {
            jSONObject.put("id", str);
        }
        C22 c22 = a22.f25b;
        String m998a = c22 != null ? c22.m998a() : null;
        if (m998a != null) {
            jSONObject.put("type", m998a);
        }
        String str2 = a22.f26c;
        if (str2 != null) {
            jSONObject.put("token", str2);
        }
        Boolean bool = a22.f27d;
        if (bool != null) {
            jSONObject.put("enabled", bool);
        }
        Integer num = a22.f28e;
        if (num != null) {
            jSONObject.put("notification_types", num);
        }
        String str3 = a22.f29f;
        if (str3 != null) {
            jSONObject.put("sdk", str3);
        }
        String str4 = a22.f30g;
        if (str4 != null) {
            jSONObject.put("device_model", str4);
        }
        String str5 = a22.f31h;
        if (str5 != null) {
            jSONObject.put("device_os", str5);
        }
        Boolean bool2 = a22.f32i;
        if (bool2 != null) {
            jSONObject.put("rooted", bool2);
        }
        Integer num2 = a22.f33j;
        if (num2 != null) {
            jSONObject.put("net_type", num2);
        }
        String str6 = a22.f34k;
        if (str6 != null) {
            jSONObject.put(C4933c7.f34692f1, str6);
        }
        String str7 = a22.f35l;
        if (str7 != null) {
            jSONObject.put("app_version", str7);
        }
        return jSONObject;
    }
}
