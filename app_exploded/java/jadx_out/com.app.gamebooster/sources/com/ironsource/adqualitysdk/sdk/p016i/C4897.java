package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﾚ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4897 {

    /* renamed from: ﾇ */
    public final int f34504;

    /* renamed from: ﾒ */
    public final List f34505;

    /* renamed from: ｋ */
    public final HashSet f34503 = new HashSet();

    /* renamed from: ﻛ */
    public final HashSet f34502 = new HashSet();

    /* renamed from: ﻐ */
    public int f34501 = 0;

    public C4897(List list, int i) {
        this.f34505 = list;
        this.f34504 = i;
    }

    /* renamed from: ﾇ */
    public static boolean m21106(Object obj) {
        if (obj == null) {
            return true;
        }
        return obj instanceof String ? ((String) obj).isEmpty() : obj instanceof Number ? ((Number) obj).doubleValue() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : obj instanceof Boolean ? !((Boolean) obj).booleanValue() : obj instanceof Collection ? ((Collection) obj).isEmpty() : obj instanceof Map ? ((Map) obj).isEmpty() : obj.getClass().isArray() && Array.getLength(obj) == 0;
    }

    /* renamed from: ﾒ */
    public final String m21109(Collection collection) {
        StringBuilder sb = new StringBuilder(StringFog.decrypt("YQ==\n", "OuUkCmse3KU=\n"));
        boolean z = true;
        for (Object obj : collection) {
            if (!m21106(obj)) {
                if (!z) {
                    sb.append(StringFog.decrypt("zQ==\n", "4Un2aUMWD4g=\n"));
                }
                sb.append(m21108(obj));
                z = false;
            }
        }
        sb.append(StringFog.decrypt("JQ==\n", "eENxam1RFjA=\n"));
        return sb.toString();
    }

    /* renamed from: ﾒ */
    public final String m21110(Map map) {
        StringBuilder sb = new StringBuilder(StringFog.decrypt("NA==\n", "T56PrtWtkUQ=\n"));
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (!m21106(entry.getValue())) {
                if (!z) {
                    sb.append(StringFog.decrypt("Eg==\n", "PmgTmrWZ/sA=\n"));
                }
                sb.append(m21107(String.valueOf(entry.getKey())));
                sb.append(StringFog.decrypt("Eg==\n", "KOFIUuUj7i8=\n"));
                sb.append(m21108(entry.getValue()));
                z = false;
            }
        }
        sb.append(StringFog.decrypt("rQ==\n", "0PLuM+9454g=\n"));
        return sb.toString();
    }

    /* renamed from: ﾒ */
    public static String m21107(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("sg==\n", "kOwC2ZNPA8s=\n"));
        sb.append(str.replace(StringFog.decrypt("mQ==\n", "xaB6jA+IUcI=\n"), StringFog.decrypt("j0g=\n", "0xSJP8AwkDU=\n")).replace(StringFog.decrypt("rA==\n", "jv5GxYPpdPU=\n"), StringFog.decrypt("940=\n", "q6+bmkn0hZQ=\n")).replace(IOUtils.LINE_SEPARATOR_UNIX, StringFog.decrypt("xDQ=\n", "mFr26f6NCWo=\n")).replace("\r", StringFog.decrypt("B1A=\n", "WyJ+0DIl/+8=\n")).replace("\t", StringFog.decrypt("a/w=\n", "N4iMUVZkZ9E=\n")));
        return AbstractC4697.m20998("1g==\n", "9OAevWI0Zmk=\n", sb);
    }

    /* renamed from: ﾒ */
    public final String m21108(Object obj) {
        String m21107;
        if (obj instanceof WeakReference) {
            obj = ((WeakReference) obj).get();
        } else if (obj instanceof AtomicReference) {
            obj = ((AtomicReference) obj).get();
        }
        if (obj == null) {
            return StringFog.decrypt("27ge4Q==\n", "tc1yjcAhiKI=\n");
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() > 30) {
                if (this.f34502.contains(str)) {
                    return StringFog.decrypt("zMdfBFqq8A==\n", "7vs7cSqU0rM=\n");
                }
                this.f34502.add(str);
            }
            return m21107(str);
        }
        if (!(obj instanceof Number) && !(obj instanceof Boolean)) {
            if (obj instanceof Character) {
                return m21107(String.valueOf(obj));
            }
            int i = 0;
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                ArrayList arrayList = new ArrayList();
                while (i < jSONArray.length()) {
                    Object opt = jSONArray.opt(i);
                    if (opt != null) {
                        arrayList.add(opt);
                    }
                    i++;
                }
                return m21109((Collection) arrayList);
            }
            String str2 = null;
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                Map linkedHashMap = new LinkedHashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    linkedHashMap.put(next, jSONObject.optString(next, null));
                }
                return m21110(linkedHashMap);
            }
            if (obj instanceof Map) {
                return m21110((Map) obj);
            }
            if (obj instanceof Collection) {
                return m21109((Collection) obj);
            }
            if (obj.getClass().isArray()) {
                ArrayList arrayList2 = new ArrayList();
                while (i < Array.getLength(obj)) {
                    arrayList2.add(Array.get(obj, i));
                    i++;
                }
                return m21109((Collection) arrayList2);
            }
            if (obj instanceof Bundle) {
                Bundle bundle = (Bundle) obj;
                HashMap hashMap = new HashMap();
                for (String str3 : bundle.keySet()) {
                    hashMap.put(str3, bundle.get(str3));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(StringFog.decrypt("3Lz5HZ//RXmFpIQ8hvBSZsK8ilys+ld+xryc\n", "p56mfvOeNgo=\n"));
                sb.append(m21110((Map) hashMap));
                return AbstractC4697.m20998("ww==\n", "vuj+dgEXwMM=\n", sb);
            }
            if (obj instanceof SharedPreferences) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(StringFog.decrypt("+6EHJcY36iiiuXoVwjfrPuTTKiPMM+s+7uA9NYh6uwTk4iwniGw=\n", "gINYRqpWmVs=\n"));
                sb2.append(m21110(((SharedPreferences) obj).getAll()));
                return AbstractC4697.m20998("WQ==\n", "JNkDmVmOEdc=\n", sb2);
            }
            if (AbstractC4492.m20865(obj.getClass(), this.f34505)) {
                if (this.f34501 <= this.f34504 && !this.f34503.contains(obj)) {
                    this.f34503.add(obj);
                    this.f34501++;
                    StringBuilder sb3 = new StringBuilder(StringFog.decrypt("wAOQ8Wb0JKWZGw==\n", "uyHPkgqVV9Y=\n"));
                    sb3.append(m21107(obj.getClass().getSimpleName()));
                    try {
                        String obj2 = obj.toString();
                        if (!TextUtils.isEmpty(obj2)) {
                            String hexString = Integer.toHexString(obj.hashCode());
                            if (!obj2.equals(obj.getClass().getName() + StringFog.decrypt("Hw==\n", "Xxfw9Fd47ew=\n") + hexString)) {
                                if (!obj2.equals(obj.getClass().getSimpleName() + StringFog.decrypt("yg==\n", "ihujVuJ4PTw=\n") + hexString)) {
                                    str2 = obj2;
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        sb3.append(StringFog.decrypt("rJHXWKhdElfp3e8O/Q==\n", "gLOILMcOZiU=\n"));
                        if (str2.length() > 30) {
                            if (this.f34502.contains(str2)) {
                                m21107 = StringFog.decrypt("zMdfBFqq8A==\n", "7vs7cSqU0rM=\n");
                                sb3.append(m21107);
                            } else {
                                this.f34502.add(str2);
                            }
                        }
                        m21107 = m21107(str2);
                        sb3.append(m21107);
                    }
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        for (Class<?> cls = obj.getClass(); cls != null && AbstractC4492.m20865(cls, this.f34505); cls = cls.getSuperclass()) {
                            arrayList3.addAll(Arrays.asList(cls.getDeclaredFields()));
                        }
                        Field[] fieldArr = (Field[]) arrayList3.toArray(new Field[0]);
                        int length = fieldArr.length;
                        while (i < length) {
                            Field field = fieldArr[i];
                            if (Modifier.isStatic(field.getModifiers())) {
                                Class<?> type = field.getType();
                                if (!type.isPrimitive()) {
                                    if (type == String.class) {
                                    }
                                }
                                i++;
                            }
                            field.setAccessible(true);
                            Object obj3 = field.get(obj);
                            if (obj3 instanceof WeakReference) {
                                obj3 = ((WeakReference) obj3).get();
                            } else if (obj3 instanceof AtomicReference) {
                                obj3 = ((AtomicReference) obj3).get();
                            }
                            if (!m21106(obj3)) {
                                sb3.append(StringFog.decrypt("KmQ=\n", "BkbWQ+7TWfw=\n"));
                                sb3.append(field.getName());
                                sb3.append(StringFog.decrypt("B94=\n", "JeTLwQAooAY=\n"));
                                sb3.append(m21108(obj3));
                            }
                            i++;
                        }
                    } catch (Throwable unused2) {
                    }
                    this.f34501--;
                    sb3.append(StringFog.decrypt("3Q==\n", "oEkaPlwxeMg=\n"));
                    return sb3.toString();
                }
                return m21107(obj.getClass().getSimpleName() + StringFog.decrypt("/Q==\n", "vW+ahIC3YHE=\n") + Integer.toHexString(obj.hashCode()));
            }
            return m21107(obj.getClass().getSimpleName() + StringFog.decrypt("Ug==\n", "EiPhjPtaWik=\n") + Integer.toHexString(obj.hashCode()));
        }
        return String.valueOf(obj);
    }
}
