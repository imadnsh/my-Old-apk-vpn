package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.d8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2561d8 implements InterfaceC2834v4 {

    /* renamed from: a */
    private String f23959a;

    /* renamed from: b */
    private String f23960b;

    private C2561d8() {
    }

    /* renamed from: a */
    public static C2561d8 m12118a(C2818t8 c2818t8, C2561d8 c2561d8, C2782l c2782l) {
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c2561d8 == null) {
            try {
                c2561d8 = new C2561d8();
            } catch (Throwable th) {
                c2782l.m14635Q();
                if (C2803p.m15039a()) {
                    c2782l.m14635Q().m15051a("VastSystemInfo", "Error occurred while initializing", th);
                }
                c2782l.m14617E().m14054a("VastSystemInfo", th);
                return null;
            }
        }
        if (!StringUtils.isValidString(c2561d8.f23959a)) {
            String m15250d = c2818t8.m15250d();
            if (StringUtils.isValidString(m15250d)) {
                c2561d8.f23959a = m15250d;
            }
        }
        if (!StringUtils.isValidString(c2561d8.f23960b)) {
            String str = (String) c2818t8.m15245a().get("version");
            if (StringUtils.isValidString(str)) {
                c2561d8.f23960b = str;
            }
        }
        return c2561d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2561d8)) {
            return false;
        }
        C2561d8 c2561d8 = (C2561d8) obj;
        String str = this.f23959a;
        if (str == null ? c2561d8.f23959a != null : !str.equals(c2561d8.f23959a)) {
            return false;
        }
        String str2 = this.f23960b;
        String str3 = c2561d8.f23960b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.f23959a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23960b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastSystemInfo{name='");
        sb.append(this.f23959a);
        sb.append("', version='");
        return AbstractC0804Lz.m4595l(this.f23960b, "'}", sb);
    }

    /* renamed from: a */
    public static C2561d8 m12119a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        C2561d8 c2561d8 = new C2561d8();
        c2561d8.f23959a = JsonUtils.getString(jSONObject, "name", null);
        c2561d8.f23960b = JsonUtils.getString(jSONObject, "version", null);
        return c2561d8;
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "name", this.f23959a);
        JsonUtils.putString(jSONObject, "version", this.f23960b);
        return jSONObject;
    }
}
