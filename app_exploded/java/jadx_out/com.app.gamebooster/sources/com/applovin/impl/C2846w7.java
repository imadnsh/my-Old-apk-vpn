package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.w7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2846w7 implements InterfaceC2834v4 {

    /* renamed from: a */
    private final List f26271a;

    private C2846w7(List list) {
        this.f26271a = list;
    }

    /* renamed from: a */
    public static C2846w7 m15510a(C2818t8 c2818t8, C2846w7 c2846w7, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        try {
            List m15512b = c2846w7 != null ? c2846w7.m15512b() : new ArrayList();
            Iterator it = c2818t8.m15244a("Verification").iterator();
            while (it.hasNext()) {
                C2837v7 m15468a = C2837v7.m15468a((C2818t8) it.next(), abstractC2864y7, c2782l);
                if (m15468a != null) {
                    m15512b.add(m15468a);
                }
            }
            return new C2846w7(m15512b);
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("VastAdVerifications", "Error occurred while initializing", th);
            }
            c2782l.m14617E().m14054a("VastAdVerifications", th);
            return null;
        }
    }

    /* renamed from: b */
    public List m15512b() {
        return this.f26271a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2846w7) {
            return this.f26271a.equals(((C2846w7) obj).f26271a);
        }
        return false;
    }

    public int hashCode() {
        return this.f26271a.hashCode();
    }

    public String toString() {
        return "VastAdVerification{verifications='" + this.f26271a + "'}";
    }

    /* renamed from: a */
    public static C2846w7 m15511a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray m34595m = AbstractC13186t92.m34595m("verifications", jSONObject);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m34595m.length(); i++) {
            C2837v7 m15469a = C2837v7.m15469a(JsonUtils.getJSONObject(m34595m, i, (JSONObject) null), c2782l);
            if (m15469a != null) {
                arrayList.add(m15469a);
            }
        }
        return new C2846w7(arrayList);
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        if (this.f26271a != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f26271a.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C2837v7) it.next()).mo11577a());
            }
            JsonUtils.putJsonArray(jSONObject, "verifications", jSONArray);
        }
        return jSONObject;
    }
}
