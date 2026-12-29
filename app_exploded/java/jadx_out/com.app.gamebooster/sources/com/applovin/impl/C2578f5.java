package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;
import java.util.Set;
import p000.Zn2;

/* renamed from: com.applovin.impl.f5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C2578f5 {

    /* renamed from: b */
    private static C2782l f24129b;

    /* renamed from: c */
    private static SharedPreferences f24130c;

    /* renamed from: a */
    private final SharedPreferences f24131a;

    public C2578f5(C2782l c2782l) {
        this.f24131a = C2782l.m14609p().getSharedPreferences("com.applovin.sdk.preferences." + c2782l.m14692k0(), 0);
        f24129b = c2782l;
    }

    /* renamed from: a */
    public void m12280a(String str, Object obj, SharedPreferences.Editor editor) {
        m12274a(str, obj, (SharedPreferences) null, editor);
    }

    /* renamed from: b */
    public void m12283b(C2568e5 c2568e5, Object obj) {
        m12284b(c2568e5, obj, this.f24131a);
    }

    /* renamed from: a */
    public void m12281a(String str, Object obj, SharedPreferences sharedPreferences) {
        m12274a(str, obj, sharedPreferences, (SharedPreferences.Editor) null);
    }

    /* renamed from: b */
    public void m12284b(C2568e5 c2568e5, Object obj, SharedPreferences sharedPreferences) {
        m12281a(c2568e5.m12152a(), obj, sharedPreferences);
    }

    /* renamed from: a */
    public static void m12274a(String str, Object obj, SharedPreferences sharedPreferences, SharedPreferences.Editor editor) {
        boolean z = editor != null;
        if (!z) {
            editor = sharedPreferences.edit();
        }
        if (obj != null) {
            if (obj instanceof Boolean) {
                editor.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Float) {
                editor.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Integer) {
                editor.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                editor.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                editor.putLong(str, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
            } else if (obj instanceof String) {
                editor.putString(str, (String) obj);
            } else if (obj instanceof Set) {
                editor.putStringSet(str, (Set) obj);
            } else {
                C2803p.m15046h("SharedPreferencesManager", "Unable to put default value of invalid type: " + obj);
                return;
            }
        } else {
            editor.remove(str);
        }
        if (z) {
            return;
        }
        m12273a(editor);
    }

    /* renamed from: b */
    public static void m12275b(C2568e5 c2568e5, Object obj, Context context) {
        m12274a(c2568e5.m12152a(), obj, m12268a(context), (SharedPreferences.Editor) null);
    }

    /* renamed from: b */
    public void m12282b(C2568e5 c2568e5) {
        m12273a(this.f24131a.edit().remove(c2568e5.m12152a()));
    }

    /* renamed from: a */
    public Object m12277a(C2568e5 c2568e5, Object obj) {
        return m12278a(c2568e5, obj, this.f24131a);
    }

    /* renamed from: a */
    public Object m12278a(C2568e5 c2568e5, Object obj, SharedPreferences sharedPreferences) {
        return m12271a(c2568e5.m12152a(), obj, c2568e5.m12153b(), sharedPreferences);
    }

    /* renamed from: a */
    public static Object m12269a(C2568e5 c2568e5, Object obj, Context context) {
        return m12271a(c2568e5.m12152a(), obj, c2568e5.m12153b(), m12268a(context));
    }

    /* renamed from: a */
    public static Object m12270a(C2568e5 c2568e5, Object obj, SharedPreferences sharedPreferences, boolean z) {
        return m12272a(c2568e5.m12152a(), obj, c2568e5.m12153b(), sharedPreferences, z);
    }

    /* renamed from: a */
    public static Object m12271a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return m12272a(str, obj, cls, sharedPreferences, true);
    }

    /* renamed from: a */
    public static Object m12272a(String str, Object obj, Class cls, SharedPreferences sharedPreferences, boolean z) {
        Object stringSet;
        long longValue;
        int intValue;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            if (!sharedPreferences.contains(str)) {
                return obj;
            }
            if (Boolean.class.equals(cls)) {
                if (obj != null) {
                    stringSet = Boolean.valueOf(sharedPreferences.getBoolean(str, ((Boolean) obj).booleanValue()));
                } else {
                    stringSet = Boolean.valueOf(sharedPreferences.getBoolean(str, false));
                }
            } else if (Float.class.equals(cls)) {
                if (obj != null) {
                    stringSet = Float.valueOf(sharedPreferences.getFloat(str, ((Float) obj).floatValue()));
                } else {
                    stringSet = Float.valueOf(sharedPreferences.getFloat(str, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
                }
            } else if (Integer.class.equals(cls)) {
                if (obj != null) {
                    if (obj.getClass().equals(Long.class)) {
                        intValue = ((Long) obj).intValue();
                    } else {
                        intValue = ((Integer) obj).intValue();
                    }
                    stringSet = Integer.valueOf(sharedPreferences.getInt(str, intValue));
                } else {
                    stringSet = Integer.valueOf(sharedPreferences.getInt(str, 0));
                }
            } else if (Long.class.equals(cls)) {
                if (obj != null) {
                    if (obj.getClass().equals(Integer.class)) {
                        longValue = ((Integer) obj).longValue();
                    } else {
                        longValue = ((Long) obj).longValue();
                    }
                    stringSet = Long.valueOf(sharedPreferences.getLong(str, longValue));
                } else {
                    stringSet = Long.valueOf(sharedPreferences.getLong(str, 0L));
                }
            } else if (Double.class.equals(cls)) {
                if (obj != null) {
                    stringSet = Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, Double.doubleToRawLongBits(((Double) obj).doubleValue()))));
                } else {
                    stringSet = Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong(str, 0L)));
                }
            } else if (String.class.equals(cls)) {
                stringSet = sharedPreferences.getString(str, (String) obj);
            } else {
                stringSet = Set.class.isAssignableFrom(cls) ? sharedPreferences.getStringSet(str, (Set) obj) : obj;
            }
            return stringSet != null ? cls.cast(stringSet) : obj;
        } catch (Throwable th) {
            if (z) {
                try {
                    C2803p.m15043c("SharedPreferencesManager", "Error getting value for key: " + str, th);
                } finally {
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                }
            }
            return obj;
        }
    }

    /* renamed from: a */
    public Object m12276a(C2568e5 c2568e5) {
        Object m12277a = m12277a(c2568e5, null);
        m12282b(c2568e5);
        return m12277a;
    }

    /* renamed from: a */
    public void m12279a(SharedPreferences sharedPreferences) {
        m12273a(sharedPreferences.edit().clear());
    }

    /* renamed from: a */
    public static void m12273a(SharedPreferences.Editor editor) {
        try {
            if (AbstractC2817t7.m15235i()) {
                C2782l c2782l = f24129b;
                if (c2782l != null && c2782l.m14706s0() != null) {
                    C2609i6 m14706s0 = f24129b.m14706s0();
                    C2782l c2782l2 = f24129b;
                    Objects.requireNonNull(editor);
                    m14706s0.m12642a((AbstractRunnableC2695n5) new C2854x6(c2782l2, true, "commitSharedPreferencesChanges", new Zn2(editor, 18)), C2609i6.b.OTHER);
                    return;
                }
                editor.apply();
                return;
            }
            editor.commit();
        } catch (Throwable th) {
            C2803p.m15043c("SharedPreferencesManager", "Unable to apply changes", th);
            try {
                f24129b.m14617E().m14049a("SharedPreferencesManager", "persistChanges", th);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    private static SharedPreferences m12268a(Context context) {
        if (f24130c == null) {
            f24130c = context.getSharedPreferences("com.applovin.sdk.shared", 0);
        }
        return f24130c;
    }
}
