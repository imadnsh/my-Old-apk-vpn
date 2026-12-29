package com.safedk.android.utils;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.safedk.android.utils.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5668j {

    /* renamed from: a */
    public static final String f41189a = "sdk_key";

    /* renamed from: b */
    public static final String f41190b = "userUUID";

    /* renamed from: c */
    public static final String f41191c = "configuration";

    /* renamed from: d */
    public static final String f41192d = "last_reported_device_at";

    /* renamed from: e */
    public static final String f41193e = "last_reported_version";

    /* renamed from: f */
    public static final String f41194f = "configETag";

    /* renamed from: g */
    public static final String f41195g = "sdk_version";

    /* renamed from: h */
    public static final String f41196h = "versionCode";

    /* renamed from: i */
    public static final int f41197i = -1;

    /* renamed from: j */
    public static final String f41198j = "";

    /* renamed from: k */
    private static final String f41199k = "SharedPreferencesUtils";

    /* renamed from: l */
    private static final String f41200l = "offlineMode";

    /* renamed from: m */
    private static final String f41201m = "age";

    /* renamed from: n */
    private static final String f41202n = "region";

    /* renamed from: o */
    private static final String f41203o = "last_foreground_time";

    /* renamed from: p */
    private static final String f41204p = "last_foreground_report";

    /* renamed from: q */
    private static final String f41205q = "sdk_versions";

    /* renamed from: r */
    private static final String f41206r = "is_reported";

    /* renamed from: v */
    private static final String f41207v = "safedk_stored_version";

    /* renamed from: w */
    private static final String f41208w = "§§";

    /* renamed from: s */
    private final SharedPreferences f41209s;

    /* renamed from: t */
    private boolean f41210t;

    /* renamed from: u */
    private JSONObject f41211u;

    public C5668j(SharedPreferences sharedPreferences, boolean z) {
        this.f41209s = sharedPreferences;
        this.f41210t = z;
    }

    /* renamed from: a */
    private void m26880a(Map<String, String> map) {
        try {
            this.f41211u = new JSONObject(this.f41209s.getString(f41205q, JsonUtils.EMPTY_JSON));
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(key);
                Logger.m26788d(f41199k, "addDiscoveredVersionsToVersionsJson sdkPackage=", key, ", version=", value, ", uuid=", sdkUUIDByPackage);
                if (sdkUUIDByPackage != null) {
                    try {
                    } catch (JSONException e) {
                        Logger.m26788d(f41199k, "error in addDiscoveredVersionsToVersionsJson", e);
                    }
                    if (sdkUUIDByPackage.length() > 0 && value != null && value.length() > 0) {
                        this.f41211u.put(sdkUUIDByPackage, value);
                    }
                }
                Logger.m26788d(f41199k, "UUID for sdkPackage ", key, "is empty and will not be added to sdkVersionsJson");
            }
            m26881a(this.f41211u);
        } catch (Throwable th) {
            Logger.m26790e(f41199k, "Exception in addDiscoveredVersionsToVersionsJson", th);
        }
    }

    /* renamed from: a */
    private void m26881a(JSONObject jSONObject) {
        SharedPreferences.Editor edit = this.f41209s.edit();
        edit.putString(f41205q, jSONObject.toString());
        Logger.m26788d(f41199k, "saveSdkVersions saved (", Integer.valueOf(jSONObject.length()), " items) : ", jSONObject.toString());
        edit.apply();
    }

    /* renamed from: a */
    public String m26884a() {
        return this.f41209s.getString(f41190b, null);
    }

    /* renamed from: b */
    public boolean m26889b() {
        return this.f41209s.getBoolean(f41200l, this.f41210t);
    }

    /* renamed from: c */
    public Integer m26890c() {
        int i = this.f41209s.getInt("age", -1);
        if (i < 0) {
            return null;
        }
        return new Integer(i);
    }

    /* renamed from: d */
    public String m26892d() {
        return this.f41209s.getString(f41202n, null);
    }

    /* renamed from: e */
    public Bundle m26893e() {
        Logger.m26788d(f41199k, "getConfiguration started");
        return m26877a(this.f41209s, f41191c);
    }

    /* renamed from: f */
    public long m26894f() {
        return this.f41209s.getLong(f41192d, 0L);
    }

    /* renamed from: g */
    public int m26895g() {
        return this.f41209s.getInt(f41193e, 0);
    }

    /* renamed from: h */
    public long m26896h() {
        return this.f41209s.getLong(f41203o, 0L);
    }

    /* renamed from: i */
    public long m26897i() {
        return this.f41209s.getLong(f41204p, 0L);
    }

    /* renamed from: j */
    public JSONObject m26898j() {
        return this.f41211u;
    }

    /* renamed from: a */
    public void m26886a(long j) {
        SharedPreferences.Editor edit = this.f41209s.edit();
        edit.putLong(f41203o, j);
        edit.apply();
    }

    /* renamed from: k */
    public String m26899k() {
        return this.f41209s.getString(f41194f, null);
    }

    /* renamed from: a */
    public void m26888a(String str) {
        SharedPreferences.Editor edit = this.f41209s.edit();
        edit.putString(f41190b, str);
        edit.apply();
    }

    /* renamed from: l */
    public boolean m26900l() {
        return this.f41209s.contains(f41191c);
    }

    /* renamed from: a */
    public void m26887a(Bundle bundle) {
        try {
            SharedPreferences.Editor edit = this.f41209s.edit();
            String m26903o = m26903o();
            String m26884a = m26884a();
            edit.clear();
            m26879a(edit, f41191c, bundle);
            if (m26903o != null) {
                edit.putString(f41207v, m26903o);
            }
            if (m26884a != null) {
                edit.putString(f41190b, m26884a);
            }
            edit.apply();
        } catch (Throwable th) {
            Logger.m26790e(f41199k, "Caught exception : ", th.getMessage(), th);
        }
    }

    /* renamed from: a */
    public static void m26879a(SharedPreferences.Editor editor, String str, Bundle bundle) {
        String str2 = str + f41208w;
        for (String str3 : bundle.keySet()) {
            Object obj = bundle.get(str3);
            if (obj == null) {
                editor.remove(str2 + str3);
            } else if (obj instanceof Integer) {
                editor.putInt(str2 + str3, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                editor.putLong(str2 + str3, ((Long) obj).longValue());
            } else if (obj instanceof Boolean) {
                editor.putBoolean(str2 + str3, ((Boolean) obj).booleanValue());
            } else if (obj instanceof CharSequence) {
                editor.putString(str2 + str3, ((CharSequence) obj).toString());
            } else {
                if (obj instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) obj;
                    if (arrayList.size() > 0 && (arrayList.get(0) instanceof String)) {
                        editor.putStringSet(str2 + str3, new HashSet(arrayList));
                    }
                }
                if (obj instanceof Bundle) {
                    m26879a(editor, str2 + str3, (Bundle) obj);
                }
            }
        }
    }

    /* renamed from: a */
    public static Bundle m26877a(SharedPreferences sharedPreferences, String str) {
        Logger.m26788d(f41199k, "loadPreferencesBundle started, key=", str);
        Bundle bundle = new Bundle();
        Map<String, ?> all = sharedPreferences.getAll();
        String str2 = str + f41208w;
        HashSet<String> hashSet = new HashSet();
        for (String str3 : all.keySet()) {
            if (str3.startsWith(str2)) {
                String m26882b = m26882b(str3, str2);
                if (!m26882b.contains(f41208w)) {
                    Object obj = all.get(str3);
                    if (obj != null) {
                        if (obj instanceof Integer) {
                            bundle.putInt(m26882b, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            bundle.putLong(m26882b, ((Long) obj).longValue());
                        } else if (obj instanceof Boolean) {
                            bundle.putBoolean(m26882b, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof CharSequence) {
                            bundle.putString(m26882b, ((CharSequence) obj).toString());
                        } else if (obj instanceof HashSet) {
                            bundle.putStringArrayList(m26882b, new ArrayList<>((HashSet) obj));
                        }
                    }
                } else {
                    hashSet.add(m26878a(m26882b, f41208w));
                }
            }
        }
        for (String str4 : hashSet) {
            bundle.putBundle(str4, m26877a(sharedPreferences, str2 + str4));
        }
        return bundle;
    }

    /* renamed from: a */
    public static String m26878a(String str, String str2) {
        if (m26883b(str) || str2 == null) {
            return str;
        }
        if (str2.length() == 0) {
            return "";
        }
        int indexOf = str.indexOf(str2);
        if (indexOf == -1) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    /* renamed from: b */
    public static boolean m26883b(String str) {
        return str == null || str.length() == 0;
    }

    /* renamed from: b */
    public static String m26882b(String str, String str2) {
        if (m26883b(str) || m26883b(str2)) {
            return str;
        }
        if (str.startsWith(str2)) {
            return str.substring(str2.length());
        }
        return str;
    }

    /* renamed from: a */
    public void m26885a(int i, String str) {
        try {
            SharedPreferences.Editor edit = this.f41209s.edit();
            edit.putInt(f41196h, i);
            edit.putString("sdk_key", str);
            Logger.m26788d(f41199k, "save sdk key ", str, ", version code ", Integer.valueOf(i));
            edit.apply();
        } catch (Throwable th) {
            Logger.m26788d(f41199k, "Caught exception", th);
        }
    }

    /* renamed from: m */
    public String m26901m() {
        String string = this.f41209s.getString("sdk_key", null);
        Logger.m26788d(f41199k, "read sdk key ", string);
        return string;
    }

    /* renamed from: n */
    public int m26902n() {
        int i = this.f41209s.getInt(f41196h, 0);
        Logger.m26788d(f41199k, "read version code ", Integer.valueOf(i));
        return i;
    }

    /* renamed from: c */
    public void m26891c(String str) {
        SharedPreferences.Editor edit = this.f41209s.edit();
        edit.putString(f41207v, str);
        edit.apply();
    }

    /* renamed from: o */
    public String m26903o() {
        return this.f41209s.getString(f41207v, null);
    }
}
