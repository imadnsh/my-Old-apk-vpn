package com.iab.omid.library.vungle.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.view.WindowManager;
import com.iab.omid.library.vungle.adsession.OutputDeviceStatus;
import com.iab.omid.library.vungle.internal.C3244e;
import com.iab.omid.library.vungle.walking.C3273a;
import com.ironsource.C5126m4;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.utils.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3263c {

    /* renamed from: a */
    private static final ExecutorService f27885a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    private static WindowManager f27886b = null;

    /* renamed from: c */
    private static volatile Point f27887c = null;

    /* renamed from: d */
    private static DisplayManager.DisplayListener f27888d = null;

    /* renamed from: e */
    private static String[] f27889e = {"x", "y", "width", "height"};

    /* renamed from: f */
    public static float f27890f = Resources.getSystem().getDisplayMetrics().density;

    /* renamed from: com.iab.omid.library.vungle.utils.c$a */
    public class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            Point m17381c = C3263c.m17381c();
            if (m17381c != null) {
                Point unused = C3263c.f27887c = m17381c;
            }
        }
    }

    /* renamed from: com.iab.omid.library.vungle.utils.c$b */
    public class b implements DisplayManager.DisplayListener {
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            C3263c.m17384d();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }
    }

    /* renamed from: com.iab.omid.library.vungle.utils.c$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27891a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f27891a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* renamed from: com.iab.omid.library.vungle.utils.c$d */
    public static class d {

        /* renamed from: a */
        public final float f27892a;

        /* renamed from: b */
        public final float f27893b;

        public d(float f, float f2) {
            this.f27892a = f;
            this.f27893b = f2;
        }
    }

    /* renamed from: a */
    public static float m17360a(int i) {
        return i / f27890f;
    }

    /* renamed from: b */
    public static Map<String, String> m17375b(JSONObject jSONObject) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static Point m17381c() {
        if (f27886b == null) {
            return null;
        }
        Point point = new Point(0, 0);
        f27886b.getDefaultDisplay().getRealSize(point);
        return point;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static void m17384d() {
        f27885a.submit(new a());
    }

    /* renamed from: e */
    private static boolean m17386e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* renamed from: f */
    private static boolean m17387f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f27889e) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    private static boolean m17388g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* renamed from: h */
    public static boolean m17389h(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m17387f(jSONObject, jSONObject2) && m17388g(jSONObject, jSONObject2) && m17386e(jSONObject, jSONObject2) && m17385d(jSONObject, jSONObject2) && m17383c(jSONObject, jSONObject2) && m17380b(jSONObject, jSONObject2);
    }

    /* renamed from: c */
    public static void m17382c(JSONObject jSONObject) {
        d m17363a = m17363a(jSONObject);
        try {
            jSONObject.put("width", m17363a.f27892a);
            jSONObject.put("height", m17363a.f27893b);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    private static boolean m17385d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* renamed from: b */
    private static void m17377b(Context context) {
        DisplayManager displayManager;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            return;
        }
        m17366a(displayManager);
        b bVar = new b();
        f27888d = bVar;
        displayManager.registerDisplayListener(bVar, null);
    }

    /* renamed from: c */
    private static boolean m17383c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m17374a(optJSONArray, optJSONArray2)) {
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
    private static d m17363a(JSONObject jSONObject) {
        float f;
        float f2;
        if (f27886b != null) {
            Point point = f27887c;
            if (point == null) {
                point = m17381c();
                f27887c = point;
            }
            if (point != null) {
                f = m17360a(point.x);
                f2 = m17360a(point.y);
                return new d(f, f2);
            }
        }
        f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        f2 = 0.0f;
        return new d(f, f2);
    }

    /* renamed from: b */
    public static void m17378b(JSONObject jSONObject, Boolean bool) {
        if (bool.booleanValue()) {
            try {
                jSONObject.put("isPipActive", bool);
            } catch (JSONException e) {
                C3264d.m17391a("Error with setting is picture-in-picture active", e);
            }
        }
    }

    /* renamed from: a */
    public static JSONObject m17364a(int i, int i2, int i3, int i4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m17360a(i));
            jSONObject.put("y", m17360a(i2));
            jSONObject.put("width", m17360a(i3));
            jSONObject.put("height", m17360a(i4));
            return jSONObject;
        } catch (JSONException e) {
            C3264d.m17391a("Error with creating viewStateObject", e);
            return jSONObject;
        }
    }

    /* renamed from: b */
    public static void m17379b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e) {
            C3264d.m17391a("Error with setting not visible reason", e);
        }
    }

    /* renamed from: a */
    public static void m17365a(Context context) {
        if (context != null) {
            f27890f = context.getResources().getDisplayMetrics().density;
            f27886b = (WindowManager) context.getSystemService("window");
            f27887c = null;
            m17384d();
            m17377b(context);
        }
    }

    /* renamed from: b */
    private static boolean m17380b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray optJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (optJSONArray == null && optJSONArray2 == null) {
            return true;
        }
        if (!m17374a(optJSONArray, optJSONArray2)) {
            return false;
        }
        for (int i = 0; i < optJSONArray.length(); i++) {
            if (!m17389h(optJSONArray.optJSONObject(i), optJSONArray2.optJSONObject(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static void m17366a(DisplayManager displayManager) {
        DisplayManager.DisplayListener displayListener = f27888d;
        if (displayListener != null) {
            displayManager.unregisterDisplayListener(displayListener);
            f27888d = null;
        }
    }

    /* renamed from: a */
    public static void m17367a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m17373a(outputDeviceStatus));
        } catch (JSONException e) {
            C3264d.m17391a("Error with setting output device status", e);
        }
    }

    /* renamed from: a */
    public static void m17368a(JSONObject jSONObject, C3273a.a aVar) {
        C3244e m17457a = aVar.m17457a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m17459b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", m17457a.m17252d());
            jSONObject.put("friendlyObstructionPurpose", m17457a.m17250b());
            jSONObject.put("friendlyObstructionReason", m17457a.m17249a());
        } catch (JSONException e) {
            C3264d.m17391a("Error with setting friendly obstruction", e);
        }
    }

    /* renamed from: a */
    public static void m17369a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e) {
            C3264d.m17391a("Error with setting has window focus", e);
        }
    }

    /* renamed from: a */
    public static void m17370a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e) {
            C3264d.m17391a("Error with setting ad session id", e);
        }
    }

    /* renamed from: a */
    public static void m17371a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e) {
            C3264d.m17391a("JSONException during JSONObject.put for name [" + str + C5126m4.j.f36039e, e);
        }
    }

    /* renamed from: a */
    public static void m17372a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m17373a(OutputDeviceStatus outputDeviceStatus) {
        return c.f27891a[outputDeviceStatus.ordinal()] == 1;
    }

    /* renamed from: a */
    private static boolean m17374a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }
}
