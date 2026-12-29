package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᘣ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4487 implements Comparable {

    /* renamed from: ﾒ */
    public final C4868 f32994;

    public C4487(C4868 c4868) {
        this.f32994 = c4868;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        JSONObject jSONObject;
        C4487 c4487 = (C4487) obj;
        synchronized (this) {
            jSONObject = this.f32994.f34394;
        }
        long optLong = jSONObject.optLong(StringFog.decrypt("udY=\n", "zaU0w2m9PYM=\n"));
        long m20840 = c4487.m20840();
        if (optLong < m20840) {
            return -1;
        }
        if (optLong != m20840) {
            return 1;
        }
        long m20838 = m20838();
        long m208382 = c4487.m20838();
        if (m20838 < m208382) {
            return -1;
        }
        return m20838 == m208382 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4487.class != obj.getClass()) {
            return false;
        }
        return this.f32994.f34393.equals(((C4487) obj).f32994.f34393);
    }

    public final int hashCode() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32994.f34394;
        }
        if (jSONObject != null) {
            return m20839().hashCode();
        }
        return 0;
    }

    public final String toString() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32994.f34394;
        }
        return jSONObject.toString();
    }

    /* renamed from: ﻛ */
    public final String m20837() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32994.f34394;
        }
        return jSONObject.optString(StringFog.decrypt("GBWi\n", "bXzGNXQmi1k=\n"), null);
    }

    /* renamed from: ｋ */
    public final long m20838() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32994.f34394;
        }
        return jSONObject.optInt(StringFog.decrypt("dWQ=\n", "EAqJxzlm1Qo=\n"));
    }

    /* renamed from: ﾇ */
    public final synchronized JSONObject m20839() {
        return this.f32994.f34394;
    }

    /* renamed from: ﾒ */
    public final synchronized void m20841(int i, HashMap hashMap) {
        JSONObject jSONObject = this.f32994.f34394;
        if (jSONObject != null) {
            AbstractC4666.m20964(jSONObject, i, hashMap);
        }
    }

    /* renamed from: ﾒ */
    public final long m20840() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32994.f34394;
        }
        return jSONObject.optLong(StringFog.decrypt("udY=\n", "zaU0w2m9PYM=\n"));
    }

    /* renamed from: ﾒ */
    public final void m20842(String str) {
        JSONObject jSONObject;
        try {
            synchronized (this) {
                jSONObject = this.f32994.f34394;
            }
            jSONObject.put(StringFog.decrypt("l8M8\n", "4qpY7bYhldw=\n"), str);
        } catch (JSONException unused) {
        }
    }
}
