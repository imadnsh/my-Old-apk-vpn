package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.preference.PreferenceManager;
import com.applovin.impl.C2737r0;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5047i4;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.s0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2747s0 {

    /* renamed from: a */
    private static final int[] f25405a = {7, 4, 2, 1, 11};

    /* renamed from: b */
    private static final int[] f25406b = {5, 6, 12, 10, 3, 9, 8, 14};

    /* renamed from: c */
    private static final int[] f25407c = {15, 13};

    /* renamed from: d */
    private static final int[] f25408d = {20};

    /* renamed from: a */
    public static boolean m14034a(int i) {
        return i < 200 || i >= 300;
    }

    /* renamed from: b */
    public static String m14040b(String str, C2782l c2782l) {
        return m14030a((String) c2782l.m14652a(C2548c5.f23746n0), str, c2782l);
    }

    /* renamed from: c */
    public static Map m14042c(C2782l c2782l) {
        HashMap hashMap = new HashMap();
        String str = (String) c2782l.m14652a(C2548c5.f23709j);
        if (StringUtils.isValidString(str)) {
            hashMap.put("device_token", str);
        } else if (!((Boolean) c2782l.m14652a(C2548c5.f23814u5)).booleanValue()) {
            hashMap.put("api_key", c2782l.m14692k0());
        }
        hashMap.putAll(AbstractC2817t7.m15163a(c2782l.m14612B().m14805e()));
        return hashMap;
    }

    /* renamed from: d */
    public static String m14044d(C2782l c2782l) {
        return m14030a((String) c2782l.m14652a(C2548c5.f23737m0), "4.0/ad", c2782l);
    }

    /* renamed from: e */
    public static String m14045e(C2782l c2782l) {
        return m14030a((String) c2782l.m14652a(C2548c5.f23728l0), "4.0/ad", c2782l);
    }

    /* renamed from: f */
    public static Long m14046f(C2782l c2782l) {
        C2737r0.d m13915a = c2782l.m14715x().m13915a();
        if (m13915a == null) {
            return null;
        }
        double m15206c = AbstractC2817t7.m15206c(m13915a.m13928b());
        double m15215d = AbstractC2817t7.m15215d(m13915a.m13926a());
        if (m15215d == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return null;
        }
        return Long.valueOf((long) (m15206c / m15215d));
    }

    /* renamed from: g */
    public static String m14047g(C2782l c2782l) {
        NetworkInfo m14038b = m14038b(C2782l.m14609p());
        if (m14038b != null) {
            int type = m14038b.getType();
            int subtype = m14038b.getSubtype();
            if (type == 1) {
                return C5047i4.f35225b;
            }
            if (type == 0) {
                return m14035a(subtype, f25405a) ? "2g" : m14035a(subtype, f25406b) ? C5047i4.f35224a : m14035a(subtype, f25407c) ? "4g" : m14035a(subtype, f25408d) ? "5g" : "mobile";
            }
        }
        return "unknown";
    }

    /* renamed from: a */
    public static String m14029a(String str, C2782l c2782l) {
        return m14030a((String) c2782l.m14652a(C2548c5.f23755o0), str, c2782l);
    }

    /* renamed from: b */
    public static void m14041b(JSONObject jSONObject, C2782l c2782l) {
        String string = JsonUtils.getString(jSONObject, "persisted_data", null);
        if (StringUtils.isValidString(string)) {
            c2782l.m14671b(C2568e5.f23994H, string);
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15054d("ConnectionUtils", "Updated persisted data");
            }
        }
    }

    /* renamed from: a */
    public static void m14033a(JSONObject jSONObject, boolean z, C2782l c2782l) {
        c2782l.m14709u().m14554a(jSONObject, z);
    }

    /* renamed from: a */
    public static void m14031a(int i, C2782l c2782l) {
        if (i == 401) {
            C2803p.m15046h("AppLovinSdk", "SDK key \"" + c2782l.m14692k0() + "\" is rejected by AppLovin. Please make sure the SDK key is correct.");
            return;
        }
        if (i == 418) {
            c2782l.m14702q0().m12107a(C2548c5.f23664e, Boolean.TRUE);
            c2782l.m14702q0().m12112e();
        } else if (i >= 400 && i < 500) {
            if (((Boolean) c2782l.m14652a(C2548c5.f23682g)).booleanValue()) {
                c2782l.m14644V0();
            }
        } else if (i == -1 && ((Boolean) c2782l.m14652a(C2548c5.f23682g)).booleanValue()) {
            c2782l.m14644V0();
        }
    }

    /* renamed from: b */
    private static NetworkInfo m14038b(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        return null;
    }

    /* renamed from: c */
    public static void m14043c(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            throw new IllegalArgumentException("No response specified");
        }
        if (c2782l != null) {
            try {
                if (jSONObject.has("settings")) {
                    C2558d5 m14702q0 = c2782l.m14702q0();
                    if (jSONObject.isNull("settings")) {
                        return;
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject("settings");
                    m14702q0.m12108a(jSONObject2);
                    m14702q0.m12112e();
                    String m11998b = C2548c5.f23557Q6.m11998b();
                    if (JsonUtils.valueExists(jSONObject2, m11998b)) {
                        C2578f5.m12275b(C2568e5.f23996J, JsonUtils.getBoolean(jSONObject2, m11998b, Boolean.FALSE), C2782l.m14609p());
                        return;
                    }
                    return;
                }
                return;
            } catch (JSONException e) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("ConnectionUtils", "Unable to parse settings out of API response", e);
                    return;
                }
                return;
            }
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    /* renamed from: b */
    public static String m14039b(C2782l c2782l) {
        return m14030a((String) c2782l.m14652a(C2548c5.f23728l0), ((Boolean) c2782l.m14652a(C2548c5.f23767p3)).booleanValue() ? "5.0/ad" : "4.0/ad", c2782l);
    }

    /* renamed from: a */
    public static String m14030a(String str, String str2, C2782l c2782l) {
        if (str == null || str.length() < 4) {
            throw new IllegalArgumentException("Invalid domain specified");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("No endpoint specified");
        }
        if (c2782l != null) {
            return str.concat(str2);
        }
        throw new IllegalArgumentException("No sdk specified");
    }

    /* renamed from: a */
    public static void m14032a(JSONObject jSONObject, C2782l c2782l) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "filesystem_values", (JSONObject) null);
        if (jSONObject2 != null) {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(C2782l.m14609p()).edit();
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object object = JsonUtils.getObject(jSONObject2, next, null);
                if (object != null) {
                    C2578f5.m12274a(next, object, (SharedPreferences) null, edit);
                }
            }
            if (((Boolean) c2782l.m14652a(C2548c5.f23525M6)).booleanValue()) {
                C2578f5.m12273a(edit);
            } else {
                edit.apply();
            }
        }
    }

    /* renamed from: a */
    public static byte[] m14037a(InputStream inputStream, C2782l c2782l) {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[((Integer) c2782l.m14652a(C2548c5.f23704i3)).intValue()];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: a */
    public static boolean m14036a(Context context) {
        if (context.getSystemService("connectivity") == null) {
            return true;
        }
        NetworkInfo m14038b = m14038b(context);
        if (m14038b != null) {
            return m14038b.isConnected();
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m14035a(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m14028a(C2782l c2782l) {
        return m14030a((String) c2782l.m14652a(C2548c5.f23737m0), ((Boolean) c2782l.m14652a(C2548c5.f23767p3)).booleanValue() ? "5.0/ad" : "4.0/ad", c2782l);
    }
}
