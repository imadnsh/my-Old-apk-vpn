package com.adapty.internal.data.cache;

import android.content.Context;
import android.content.SharedPreferences;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C9696Ti0;
import p000.E12;

@Metadata(m32049d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 >2\u00020\u0001:\u0001>B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\n2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0&¢\u0006\u0004\b(\u0010)J4\u0010-\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010*\u0018\u00012\u0006\u0010\u0016\u001a\u00020\b2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010+H\u0086\b¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b0\u00101J\u0015\u00102\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b2\u0010\fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0082D¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00109\u001a\n 8*\u0004\u0018\u000107078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001c\u0010<\u001a\n 8*\u0004\u0018\u00010;0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, m32050d2 = {"Lcom/adapty/internal/data/cache/PreferenceManager;", "", "Landroid/content/Context;", "context", "LTi0;", "gson", "<init>", "(Landroid/content/Context;LTi0;)V", "", "str", "", "isNotEmpty", "(Ljava/lang/String;)Z", "", "keys", "LTi2;", "clearData", "(Ljava/util/Set;)V", "containsKeys", "startsWithKeys", "getKeysToRemove", "(Ljava/util/Set;Ljava/util/Set;)Ljava/util/Set;", "key", "defaultValue", "getBoolean", "(Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/Boolean;", "value", "saveBoolean", "(Ljava/lang/String;Z)Z", "", "getLong", "(Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/Long;", "saveLong", "(Ljava/lang/String;J)Z", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "saveString", "(Ljava/lang/String;Ljava/lang/String;)Z", "", AdaptyImmutableMapTypeAdapterFactory.MAP, "saveStrings", "(Ljava/util/Map;)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "classOfT", "getData", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "data", "saveData", "(Ljava/lang/String;Ljava/lang/Object;)V", "contains", "LTi0;", "", "privateMode", "I", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "pref", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences$Editor;", "editor", "Landroid/content/SharedPreferences$Editor;", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class PreferenceManager {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String PREF_NAME = "AdaptySDKPrefs";
    private final SharedPreferences.Editor editor;
    private final C9696Ti0 gson;
    private final SharedPreferences pref;
    private final int privateMode;

    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/cache/PreferenceManager$Companion;", "", "()V", "PREF_NAME", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public PreferenceManager(Context context, C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.gson = c9696Ti0;
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREF_NAME, this.privateMode);
        this.pref = sharedPreferences;
        this.editor = sharedPreferences.edit();
    }

    public static Object getData$default(PreferenceManager preferenceManager, String str, Class cls, int i, Object obj) {
        if ((i & 2) != 0) {
            cls = null;
        }
        AbstractC10379bz0.m10865q(str, "key");
        String string = preferenceManager.pref.getString(str, null);
        if (string == null) {
            return null;
        }
        if (!preferenceManager.isNotEmpty(string)) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        if (cls != null) {
            try {
                Object m7074d = preferenceManager.gson.m7074d(string, cls);
                if (m7074d != null) {
                    return m7074d;
                }
            } catch (Exception unused) {
                return null;
            }
        }
        C9696Ti0 unused2 = preferenceManager.gson;
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNotEmpty(String str) {
        return str.length() > 4;
    }

    public final void clearData(Set<String> keys) {
        AbstractC10379bz0.m10865q(keys, "keys");
        SharedPreferences.Editor editor = this.editor;
        Iterator<T> it = keys.iterator();
        while (it.hasNext()) {
            editor.remove((String) it.next());
        }
        editor.commit();
    }

    public final boolean contains(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.pref.contains(key);
    }

    public final Boolean getBoolean(String key, Boolean defaultValue) {
        AbstractC10379bz0.m10865q(key, "key");
        if (this.pref.contains(key)) {
            return Boolean.valueOf(this.pref.getBoolean(key, defaultValue != null ? defaultValue.booleanValue() : false));
        }
        return defaultValue;
    }

    public final <T> T getData(String key, Class<T> classOfT) {
        AbstractC10379bz0.m10865q(key, "key");
        String string = this.pref.getString(key, null);
        if (string == null) {
            return null;
        }
        if (!isNotEmpty(string)) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        if (classOfT != null) {
            try {
                T t = (T) this.gson.m7074d(string, classOfT);
                if (t != null) {
                    return t;
                }
            } catch (Exception unused) {
                return null;
            }
        }
        C9696Ti0 unused2 = this.gson;
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final Set<String> getKeysToRemove(Set<String> containsKeys, Set<String> startsWithKeys) {
        Object obj;
        AbstractC10379bz0.m10865q(containsKeys, "containsKeys");
        AbstractC10379bz0.m10865q(startsWithKeys, "startsWithKeys");
        Set<String> keySet = this.pref.getAll().keySet();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj2 : keySet) {
            String str = (String) obj2;
            if (str != null) {
                if (!containsKeys.contains(str)) {
                    Iterator<T> it = startsWithKeys.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (E12.m1735v0(str, (String) obj, false)) {
                            break;
                        }
                    }
                    if (obj != null) {
                    }
                }
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public final Long getLong(String key, Long defaultValue) {
        AbstractC10379bz0.m10865q(key, "key");
        if (this.pref.contains(key)) {
            return Long.valueOf(this.pref.getLong(key, defaultValue != null ? defaultValue.longValue() : 0L));
        }
        return defaultValue;
    }

    public final String getString(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.pref.getString(key, null);
    }

    public final boolean saveBoolean(String key, boolean value) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.editor.putBoolean(key, value).commit();
    }

    public final void saveData(String key, Object data) {
        AbstractC10379bz0.m10865q(key, "key");
        this.editor.putString(key, this.gson.m7080j(data)).commit();
    }

    public final boolean saveLong(String key, long value) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.editor.putLong(key, value).commit();
    }

    public final boolean saveString(String key, String value) {
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(value, "value");
        return this.editor.putString(key, value).commit();
    }

    public final boolean saveStrings(Map<String, String> map) {
        AbstractC10379bz0.m10865q(map, AdaptyImmutableMapTypeAdapterFactory.MAP);
        SharedPreferences.Editor editor = this.editor;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            editor.putString(entry.getKey(), entry.getValue());
        }
        return editor.commit();
    }
}
