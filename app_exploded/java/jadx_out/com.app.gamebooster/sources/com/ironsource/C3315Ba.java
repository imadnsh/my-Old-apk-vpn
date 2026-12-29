package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.Ba */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3315Ba {
    /* renamed from: a */
    public static boolean m17843a(String str) {
        try {
            IronSourceNetworkBridge.jsonObjectInit(str);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static List<String> m17845b(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static JSONObject m17842a(JSONObject... jSONObjectArr) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (jSONObjectArr != null) {
            for (JSONObject jSONObject : jSONObjectArr) {
                if (jSONObject != null) {
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        try {
                            jsonObjectInit.put(next, jSONObject.get(next));
                        } catch (JSONException e) {
                            C3327C4.m17884d().m17887a(e);
                            IronLog.INTERNAL.error(e.toString());
                        }
                    }
                }
            }
        }
        return jsonObjectInit;
    }

    /* renamed from: b */
    public static Object m17844b(Object obj) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                return new JSONArray((Collection) obj);
            }
            if (obj.getClass().isArray()) {
                return new JSONArray((Collection) Arrays.asList(obj));
            }
            if (obj instanceof Map) {
                return new JSONObject((Map) obj);
            }
            if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                return obj;
            }
            if (obj instanceof Enum) {
                return obj.toString();
            }
            return obj.getClass().getPackage().getName().startsWith("java.") ? obj.toString() : obj;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static Map<String, Object> m17840a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    hashMap.put(next, m17838a(jSONObject.get(next)));
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error("Could not put value in map: " + next + ", " + e.getMessage());
                }
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static List<Object> m17839a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                arrayList.add(m17838a(jSONArray.get(i)));
            } catch (JSONException e) {
                C3327C4.m17884d().m17887a(e);
                IronLog.INTERNAL.error("Could not put value into list: " + e.getMessage());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static Object m17838a(Object obj) {
        if (obj instanceof JSONObject) {
            return m17840a((JSONObject) obj);
        }
        return obj instanceof JSONArray ? m17839a((JSONArray) obj) : obj;
    }

    /* renamed from: a */
    public static JSONObject m17841a(Map<String, Object> map) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    jsonObjectInit.put(entry.getKey(), m17844b(entry.getValue()));
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(String.format("Could not map entry to object: %s, %s", entry.getKey(), entry.getValue()));
                }
            }
        }
        return jsonObjectInit;
    }
}
