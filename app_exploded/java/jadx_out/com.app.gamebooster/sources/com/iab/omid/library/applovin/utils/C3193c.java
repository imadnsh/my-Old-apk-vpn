package com.iab.omid.library.applovin.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import com.iab.omid.library.applovin.adsession.OutputDeviceStatus;
import com.iab.omid.library.applovin.internal.C3175e;
import com.iab.omid.library.applovin.walking.C3203a;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.utils.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C3193c {

    /* renamed from: a */
    private static WindowManager f27716a;

    /* renamed from: b */
    private static String[] f27717b = {"x", "y", "width", "height"};

    /* renamed from: c */
    static float f27718c = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.applovin.utils.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f27719a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f27719a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.applovin.utils.c$b */
    public static class b {

        /* renamed from: a */
        final float f27720a;

        /* renamed from: b */
        final float f27721b;

        public b(float f, float f2) {
            this.f27720a = f;
            this.f27721b = f2;
        }
    }

    /* renamed from: a */
    public static float m17042a(int i) {
        return i / f27718c;
    }

    /* renamed from: b */
    public static Map<String, String> m17054b(JSONObject jSONObject) {
        try {
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    hashMap.put(next, (String) obj);
                }
            }
            return hashMap;
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON to Map", e);
        }
    }

    /* renamed from: c */
    public static void m17058c(JSONObject jSONObject) {
        b m17043a = m17043a(jSONObject);
        try {
            jSONObject.put("width", m17043a.f27720a);
            jSONObject.put("height", m17043a.f27721b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private static boolean m17060d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: e */
    private static boolean m17061e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m17062f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f27717b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m17063g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m17064h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m17062f(jSONObject, jSONObject2) && m17063g(jSONObject, jSONObject2) && m17061e(jSONObject, jSONObject2) && m17060d(jSONObject, jSONObject2) && m17059c(jSONObject, jSONObject2) && m17057b(jSONObject, jSONObject2);
    }

    /* renamed from: a */
    private static b m17043a(JSONObject jSONObject) {
        float f;
        float f2;
        if (f27716a != null) {
            Point point = new Point(0, 0);
            f27716a.getDefaultDisplay().getRealSize(point);
            f = m17042a(point.x);
            f2 = m17042a(point.y);
        } else {
            f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            f2 = 0.0f;
        }
        return new b(f, f2);
    }

    /* renamed from: b */
    public static void m17055b(JSONObject jSONObject, Boolean bool) {
        if (bool.booleanValue()) {
            try {
                jSONObject.put("isPipActive", bool);
            } catch (JSONException e) {
                C3194d.m17066a("Error with setting is picture-in-picture active", e);
            }
        }
    }

    /* renamed from: c */
    private static boolean m17059c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m17053a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            if (!optJSONArray.optString(i, "").equals(optJSONArray2.optString(i, ""))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static JSONObject m17044a(int i, int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m17042a(i));
            jSONObject.put("y", m17042a(i2));
            jSONObject.put("width", m17042a(i3));
            jSONObject.put("height", m17042a(i4));
            return jSONObject;
        } catch (JSONException e) {
            C3194d.m17066a("Error with creating viewStateObject", e);
            return jSONObject;
        }
    }

    /* renamed from: b */
    public static void m17056b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e) {
            C3194d.m17066a("Error with setting not visible reason", e);
        }
    }

    /* renamed from: a */
    public static void m17045a(Context context) {
        if (context != null) {
            f27718c = context.getResources().getDisplayMetrics().density;
            f27716a = (WindowManager) context.getSystemService("window");
        }
    }

    /* renamed from: b */
    private static boolean m17057b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m17053a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            if (!m17064h(optJSONArray.optJSONObject(i), optJSONArray2.optJSONObject(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static void m17046a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m17052a(outputDeviceStatus));
        } catch (JSONException e) {
            C3194d.m17066a("Error with setting output device status", e);
        }
    }

    /* renamed from: a */
    public static void m17047a(JSONObject jSONObject, C3203a.a aVar) {
        C3175e m17132a = aVar.m17132a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m17134b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m17132a.m16938d());
            jSONObject.put("friendlyObstructionPurpose", m17132a.m16936b());
            jSONObject.put("friendlyObstructionReason", m17132a.m16935a());
        } catch (JSONException e) {
            C3194d.m17066a("Error with setting friendly obstruction", e);
        }
    }

    /* renamed from: a */
    public static void m17048a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e) {
            C3194d.m17066a("Error with setting has window focus", e);
        }
    }

    /* renamed from: a */
    public static void m17049a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e) {
            C3194d.m17066a("Error with setting ad session id", e);
        }
    }

    /* renamed from: a */
    public static void m17050a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e) {
            C3194d.m17066a("JSONException during JSONObject.put for name [" + str + C5126m4.j.f36039e, e);
        }
    }

    /* renamed from: a */
    public static void m17051a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
                jSONObject.put("childViews", optJSONArray);
            }
            optJSONArray.put(jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    private static boolean m17052a(OutputDeviceStatus outputDeviceStatus) {
        return a.f27719a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m17053a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }
}
