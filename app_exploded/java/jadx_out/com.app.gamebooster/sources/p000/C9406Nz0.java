package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Nz0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9406Nz0 {

    /* renamed from: a */
    public static final C9406Nz0 f10562a = new C9406Nz0();

    private C9406Nz0() {
    }

    /* renamed from: a */
    public static JSONObject m5079a(Bundle bundle) {
        AbstractC10379bz0.m10865q(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            try {
                jSONObject.put(str, bundle.get(str));
            } catch (JSONException e) {
                PS0.m5635b("bundleAsJSONObject error for key: " + str, e);
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static Object m5080b(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        boolean z = obj instanceof Map;
        C9406Nz0 c9406Nz0 = f10562a;
        if (!z) {
            if (!(obj instanceof List)) {
                return obj;
            }
            JSONArray jSONArray = new JSONArray();
            for (Object obj2 : (Iterable) obj) {
                c9406Nz0.getClass();
                jSONArray.put(m5080b(obj2));
            }
            return jSONArray;
        }
        Set entrySet = ((Map) obj).entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : entrySet) {
            if (((Map.Entry) obj3).getKey() instanceof String) {
                arrayList.add(obj3);
            }
        }
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            AbstractC10379bz0.m10863o(key, "null cannot be cast to non-null type kotlin.String");
            Object value = entry.getValue();
            c9406Nz0.getClass();
            linkedHashMap.put((String) key, m5080b(value));
        }
        return m5082d(linkedHashMap);
    }

    /* renamed from: c */
    public static boolean m5081c(Object obj) {
        boolean z;
        boolean z2;
        if (!(obj == null ? true : obj instanceof Boolean ? true : obj instanceof Number ? true : obj instanceof String ? true : obj instanceof JSONObject ? true : obj instanceof JSONArray)) {
            boolean z3 = obj instanceof Map;
            C9406Nz0 c9406Nz0 = f10562a;
            if (!z3) {
                if (obj instanceof List) {
                    Iterable iterable = (Iterable) obj;
                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        for (Object obj2 : iterable) {
                            c9406Nz0.getClass();
                            if (!m5081c(obj2)) {
                            }
                        }
                    }
                }
                return false;
            }
            Map map = (Map) obj;
            Set keySet = map.keySet();
            if (!(keySet instanceof Collection) || !keySet.isEmpty()) {
                Iterator it = keySet.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof String)) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (z) {
                Collection values = map.values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    for (Object obj3 : values) {
                        c9406Nz0.getClass();
                        if (!m5081c(obj3)) {
                            z2 = false;
                            break;
                        }
                    }
                }
                z2 = true;
                if (z2) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: d */
    public static JSONObject m5082d(HashMap hashMap) {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : hashMap.entrySet()) {
            jSONObject.put((String) entry.getKey(), m5080b(entry.getValue()));
        }
        return jSONObject;
    }

    /* renamed from: e */
    public static LinkedHashSet m5083e(JSONArray jSONArray) {
        AbstractC10379bz0.m10865q(jSONArray, "jsonArray");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            AbstractC10379bz0.m10864p(string, "getString(...)");
            linkedHashSet.add(string);
        }
        return linkedHashSet;
    }

    /* renamed from: f */
    public static Object m5084f(Object obj) {
        Class<?> cls = obj.getClass();
        return cls.equals(Integer.TYPE) ? Long.valueOf(((Integer) obj).intValue()) : cls.equals(Float.TYPE) ? Double.valueOf(((Float) obj).floatValue()) : obj;
    }

    /* renamed from: g */
    public static String m5085g(JSONObject jSONObject) {
        String group;
        AbstractC10379bz0.m10865q(jSONObject, "json");
        String jSONObject2 = jSONObject.toString();
        AbstractC10379bz0.m10864p(jSONObject2, "toString(...)");
        if (jSONObject.has("external_user_id")) {
            Matcher matcher = Pattern.compile("(?<=\"external_user_id\":\").*?(?=\")").matcher(jSONObject2);
            if (matcher.find() && (group = matcher.group(0)) != null) {
                String replaceAll = matcher.replaceAll(Matcher.quoteReplacement(E12.m1732s0(group, "\\/", "/")));
                AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
                return replaceAll;
            }
        }
        return jSONObject2;
    }
}
