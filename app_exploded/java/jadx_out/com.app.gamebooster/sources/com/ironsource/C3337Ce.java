package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.Ce */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3337Ce {

    /* renamed from: a */
    private JSONObject f28226a;

    public C3337Ce() {
        this.f28226a = IronSourceNetworkBridge.jsonObjectInit();
    }

    /* renamed from: f */
    private void m17935f(String str) {
        try {
            this.f28226a = IronSourceNetworkBridge.jsonObjectInit(str);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            this.f28226a = IronSourceNetworkBridge.jsonObjectInit();
        }
    }

    /* renamed from: a */
    public JSONObject m17939a() {
        return this.f28226a;
    }

    /* renamed from: b */
    public Object m17942b(String str) {
        try {
            return m17939a().get(str);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }

    /* renamed from: c */
    public boolean m17944c(String str) {
        return this.f28226a.optBoolean(str);
    }

    /* renamed from: d */
    public String m17945d(String str) {
        return this.f28226a.optString(str, null);
    }

    /* renamed from: e */
    public boolean m17946e(String str) {
        return m17939a().isNull(str);
    }

    public String toString() {
        JSONObject jSONObject = this.f28226a;
        return jSONObject == null ? "" : jSONObject.toString();
    }

    /* renamed from: a */
    public boolean m17941a(String str) {
        return m17939a().has(str);
    }

    public C3337Ce(String str) {
        m17935f(str);
    }

    /* renamed from: b */
    public static Object m17933b(Object obj) throws JSONException {
        if (obj instanceof Map) {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            Map map = (Map) obj;
            for (Object obj2 : map.keySet()) {
                if (obj2 != null) {
                    jsonObjectInit.put(obj2.toString(), m17933b(map.get(obj2)));
                }
            }
            return jsonObjectInit;
        }
        if (!(obj instanceof Iterable)) {
            return obj;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    /* renamed from: a */
    public String m17937a(String str, String str2) {
        return this.f28226a.optString(str, str2);
    }

    /* renamed from: a */
    public int m17936a(String str, int i) {
        return this.f28226a.optInt(str, i);
    }

    /* renamed from: a */
    public static boolean m17932a(JSONObject jSONObject) {
        return jSONObject.names() == null;
    }

    /* renamed from: a */
    public List m17938a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(m17931a(jSONArray.get(i)));
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m17940a(String str, JSONObject jSONObject) {
        try {
            this.f28226a.put(str, jSONObject);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* renamed from: a */
    private Object m17931a(Object obj) throws JSONException {
        if (obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return m17934b((JSONObject) obj);
        }
        return obj instanceof JSONArray ? m17938a((JSONArray) obj) : obj;
    }

    /* renamed from: b */
    public void m17943b(String str, String str2) {
        try {
            this.f28226a.put(str, str2);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
        }
    }

    /* renamed from: b */
    private Map<String, Object> m17934b(JSONObject jSONObject) throws JSONException {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            hashMap.put(next, m17931a(jSONObject.get(next)));
        }
        return hashMap;
    }
}
