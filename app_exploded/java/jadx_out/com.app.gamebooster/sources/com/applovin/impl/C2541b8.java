package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.b8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2541b8 implements InterfaceC2834v4 {

    /* renamed from: a */
    private final String f23366a;

    /* renamed from: b */
    private final String f23367b;

    private C2541b8(String str, String str2) {
        this.f23366a = str;
        this.f23367b = str2;
    }

    /* renamed from: a */
    public static C2541b8 m11858a(C2818t8 c2818t8, C2782l c2782l) {
        if (c2818t8 == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c2782l == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            return new C2541b8((String) c2818t8.m15245a().get("apiFramework"), c2818t8.m15250d());
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("VastJavaScriptResource", "Error occurred while initializing", th);
            }
            c2782l.m14617E().m14054a("VastJavaScriptResource", th);
            return null;
        }
    }

    /* renamed from: b */
    public String m11860b() {
        return this.f23366a;
    }

    /* renamed from: c */
    public String m11861c() {
        return this.f23367b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2541b8 c2541b8 = (C2541b8) obj;
            String str = this.f23366a;
            if (str == null ? c2541b8.f23366a != null : !str.equals(c2541b8.f23366a)) {
                return false;
            }
            String str2 = this.f23367b;
            String str3 = c2541b8.f23367b;
            if (str2 != null) {
                return str2.equals(str3);
            }
            if (str3 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f23366a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f23367b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VastJavaScriptResource{apiFramework='");
        sb.append(this.f23366a);
        sb.append("', javascriptResourceUrl='");
        return AbstractC0804Lz.m4595l(this.f23367b, "'}", sb);
    }

    /* renamed from: a */
    public static C2541b8 m11859a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        return new C2541b8(JsonUtils.getString(jSONObject, "api_framework", null), JsonUtils.getString(jSONObject, "javascript_resource_url", null));
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "api_framework", this.f23366a);
        JsonUtils.putString(jSONObject, "javascript_resource_url", this.f23367b);
        return jSONObject;
    }
}
