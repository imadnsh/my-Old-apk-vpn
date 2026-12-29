package com.ironsource;

import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13386uQ1;
import p000.C1082QD;
import p000.C10987fk0;
import p000.C8700Ax0;

/* renamed from: com.ironsource.Ma */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3513Ma {

    /* renamed from: a */
    private static final int f28976a = 100;

    /* renamed from: a */
    public static final boolean m19039a(JSONObject jSONObject, JSONObject jSONObject2) {
        AbstractC10379bz0.m10865q(jSONObject, "lhs");
        AbstractC10379bz0.m10865q(jSONObject2, "rhs");
        return m19040a(jSONObject, jSONObject2, 0);
    }

    /* renamed from: a */
    public static final boolean m19037a(JSONArray jSONArray, JSONArray jSONArray2) {
        AbstractC10379bz0.m10865q(jSONArray, "lhs");
        AbstractC10379bz0.m10865q(jSONArray2, "rhs");
        return m19038a(jSONArray, jSONArray2, 0);
    }

    /* renamed from: a */
    private static final boolean m19040a(JSONObject jSONObject, JSONObject jSONObject2, int i) {
        if (jSONObject == jSONObject2) {
            return true;
        }
        if (jSONObject.length() != jSONObject2.length() || i > 100) {
            return false;
        }
        Iterator<String> keys = jSONObject.keys();
        AbstractC10379bz0.m10864p(keys, "keys(...)");
        Iterator it = ((C1082QD) AbstractC13386uQ1.m34889f0(keys)).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!jSONObject2.has(str) || !m19036a(jSONObject.get(str), jSONObject2.get(str), i)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static final boolean m19038a(JSONArray jSONArray, JSONArray jSONArray2, int i) {
        if (jSONArray == jSONArray2) {
            return true;
        }
        if (jSONArray.length() != jSONArray2.length() || i > 100) {
            return false;
        }
        Iterable m29598w0 = C10987fk0.m29598w0(0, jSONArray.length());
        if (!(m29598w0 instanceof Collection) || !((Collection) m29598w0).isEmpty()) {
            C8700Ax0 it = m29598w0.iterator();
            while (it.f700c) {
                int nextInt = it.nextInt();
                if (!m19036a(jSONArray.get(nextInt), jSONArray2.get(nextInt), i)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    private static final boolean m19036a(Object obj, Object obj2, int i) {
        if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
            return m19040a((JSONObject) obj, (JSONObject) obj2, i + 1);
        }
        if ((obj instanceof JSONArray) && (obj2 instanceof JSONArray)) {
            return m19038a((JSONArray) obj, (JSONArray) obj2, i + 1);
        }
        if ((obj instanceof Number) && (obj2 instanceof Number)) {
            return ((Number) obj).doubleValue() == ((Number) obj2).doubleValue();
        }
        return AbstractC10379bz0.m10859k(obj, obj2);
    }
}
