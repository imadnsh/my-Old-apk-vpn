package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ⅼ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC4666 {

    /* renamed from: ﾒ */
    public static final String f33714 = StringFog.decrypt("UruZbzTOS2dr\n", "GOjWIWG6Igs=\n");

    /* renamed from: ﾒ */
    public static JSONObject m20963(JSONObject jSONObject, boolean z) {
        if (jSONObject != null) {
            try {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(jSONObject.toString());
                if (z) {
                    jsonObjectInit.remove(AbstractC4760.f34159);
                }
                return jsonObjectInit;
            } catch (JSONException unused) {
            }
        }
        return IronSourceNetworkBridge.jsonObjectInit();
    }

    /* renamed from: ﾒ */
    public static void m20965(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                jSONObject.put(next, jSONObject2.opt(next));
            } catch (JSONException unused) {
            }
        }
        if (z) {
            jSONObject.remove(AbstractC4760.f34159);
        }
    }

    /* renamed from: ﾒ */
    public static List m20961(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object opt = jSONArray.opt(i);
            if (opt != null) {
                arrayList.add(opt);
            }
        }
        return arrayList;
    }

    /* renamed from: ﾒ */
    public static void m20964(JSONObject jSONObject, int i, HashMap hashMap) {
        try {
            JSONArray names = jSONObject.names();
            if (names != null) {
                for (int i2 = 0; i2 < names.length(); i2++) {
                    String optString = names.optString(i2);
                    String str = null;
                    Integer num = hashMap != null ? (Integer) hashMap.get(optString) : null;
                    String m20959 = m20959(jSONObject.opt(optString), num != null ? num.intValue() : i);
                    if (m20959 != null) {
                        if (!m20959.equals("")) {
                            str = m20959;
                        }
                        jSONObject.put(optString, str);
                    }
                }
            }
        } catch (JSONException e) {
            String str2 = f33714;
            AbstractC4050.m20627(str2, str2, StringFog.decrypt("fgrQi1nRHldXEcaFX5gGURsS0YtF\n", "O3ii5CvxaDY=\n"), e, null, false);
        }
    }

    /* renamed from: ﾒ */
    public static String m20959(Object obj, int i) {
        if (obj instanceof JSONObject) {
            m20964((JSONObject) obj, i, (HashMap) null);
        } else {
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String m20959 = m20959(jSONArray.opt(i2), i);
                    if (m20959 != null) {
                        jSONArray.put(i2, m20959);
                    }
                }
            } else if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() <= i) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str.substring(0, i));
                return AbstractC4697.m20998("85HZDs86F1u+3oND32E=\n", "3b/3JrtIYjU=\n", sb);
            }
        }
        return null;
    }

    /* renamed from: ﾒ */
    public static LinkedHashMap m20960(JSONObject jSONObject, C4398 c4398) {
        AbstractC4631 abstractC4631;
        if (jSONObject == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            c4398.getClass();
            try {
                String optString = jSONObject.optString(next);
                if (jSONObject.opt(next) instanceof String) {
                    optString = StringFog.decrypt("Nw==\n", "FfXr+fWt7uI=\n") + optString + StringFog.decrypt("0w==\n", "8T/lLTBWmk4=\n");
                }
                abstractC4631 = new C4695().m20986(AbstractC4364.m20755(c4398.f32717.f32710, optString, optString));
            } catch (Throwable th) {
                String str = c4398.f32717.f32710;
                StringBuilder m20707 = AbstractC4229.m20707("EFHfOwNxWrgnUMQ6FnE=\n", "VSOtVHFRKtk=\n", new StringBuilder(), next);
                m20707.append(StringFog.decrypt("jCXR8Guc6m4=\n", "rEa+nhjo0E4=\n"));
                m20707.append(jSONObject.optString(next));
                AbstractC4455.m20810(str, m20707.toString(), th, null);
                abstractC4631 = null;
            }
            linkedHashMap.put(next, abstractC4631);
        }
        return linkedHashMap;
    }

    /* renamed from: ﾒ */
    public static JSONObject m20962(int i, int i2, long j, long j2) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            if (j > -1) {
                jsonObjectInit.put(StringFog.decrypt("+g==\n", "gltrArQqf7Q=\n"), i);
                jsonObjectInit.put(StringFog.decrypt("kA==\n", "6RAwiyEcO9o=\n"), i2);
                jsonObjectInit.put(StringFog.decrypt("Ew==\n", "ZxeTwaNS9jg=\n"), j);
                jsonObjectInit.put(StringFog.decrypt("4g==\n", "l2JWY8IJxaI=\n"), j2);
                return jsonObjectInit;
            }
            jsonObjectInit.put(StringFog.decrypt("wg==\n", "unwXaMR43f4=\n"), -1);
            jsonObjectInit.put(StringFog.decrypt("ww==\n", "uh2QHSKXA8c=\n"), -1);
            jsonObjectInit.put(StringFog.decrypt("UA==\n", "JNgKZGs7xyI=\n"), -1);
            jsonObjectInit.put(StringFog.decrypt("XQ==\n", "KO/LEZGgb7Y=\n"), -1);
            return jsonObjectInit;
        } catch (JSONException e) {
            String str = f33714;
            AbstractC4050.m20627(str, str, StringFog.decrypt("ARB8wpDn+XwhA3rEjKC6YiURevmNsvlmZAh9wow=\n", "RGIOreLHmg4=\n"), e, null, false);
            return jsonObjectInit;
        }
    }
}
