package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.v7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2837v7 implements InterfaceC2834v4 {

    /* renamed from: a */
    private final String f26225a;

    /* renamed from: b */
    private final List f26226b;

    /* renamed from: c */
    private final String f26227c;

    /* renamed from: d */
    private final Set f26228d;

    private C2837v7(String str, List list, String str2, Set set) {
        this.f26225a = str;
        this.f26226b = list;
        this.f26227c = str2;
        this.f26228d = set;
    }

    /* renamed from: a */
    public static C2837v7 m15468a(C2818t8 c2818t8, AbstractC2864y7 abstractC2864y7, C2782l c2782l) {
        try {
            String str = (String) c2818t8.m15245a().get("vendor");
            C2818t8 m15246b = c2818t8.m15246b("VerificationParameters");
            String m15250d = m15246b != null ? m15246b.m15250d() : null;
            List m15244a = c2818t8.m15244a("JavaScriptResource");
            ArrayList arrayList = new ArrayList(m15244a.size());
            Iterator it = m15244a.iterator();
            while (it.hasNext()) {
                C2541b8 m11858a = C2541b8.m11858a((C2818t8) it.next(), c2782l);
                if (m11858a != null) {
                    arrayList.add(m11858a);
                }
            }
            HashMap hashMap = new HashMap();
            AbstractC2591g8.m12446a(c2818t8, hashMap, abstractC2864y7, c2782l);
            return new C2837v7(str, arrayList, m15250d, (Set) hashMap.get("verificationNotExecuted"));
        } catch (Throwable th) {
            c2782l.m14635Q();
            if (C2803p.m15039a()) {
                c2782l.m14635Q().m15051a("VastAdVerification", "Error occurred while initializing", th);
            }
            c2782l.m14617E().m14054a("VastAdVerification", th);
            return null;
        }
    }

    /* renamed from: b */
    public Set m15470b() {
        return this.f26228d;
    }

    /* renamed from: c */
    public List m15471c() {
        return this.f26226b;
    }

    /* renamed from: d */
    public String m15472d() {
        return this.f26225a;
    }

    /* renamed from: e */
    public String m15473e() {
        return this.f26227c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2837v7 c2837v7 = (C2837v7) obj;
            String str = this.f26225a;
            if (str == null ? c2837v7.f26225a != null : !str.equals(c2837v7.f26225a)) {
                return false;
            }
            List list = this.f26226b;
            if (list == null ? c2837v7.f26226b != null : !list.equals(c2837v7.f26226b)) {
                return false;
            }
            String str2 = this.f26227c;
            if (str2 == null ? c2837v7.f26227c != null : !str2.equals(c2837v7.f26227c)) {
                return false;
            }
            Set set = this.f26228d;
            Set set2 = c2837v7.f26228d;
            if (set != null) {
                return set.equals(set2);
            }
            if (set2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f26225a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List list = this.f26226b;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.f26227c;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Set set = this.f26228d;
        return hashCode3 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "VastAdVerification{vendorId='" + this.f26225a + "'javascriptResources='" + this.f26226b + "'verificationParameters='" + this.f26227c + "'errorEventTrackers='" + this.f26228d + "'}";
    }

    /* renamed from: a */
    public static C2837v7 m15469a(JSONObject jSONObject, C2782l c2782l) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "vendor_id", null);
        JSONArray m34595m = AbstractC13186t92.m34595m("javascript_resources", jSONObject);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m34595m.length(); i++) {
            C2541b8 m11859a = C2541b8.m11859a(JsonUtils.getJSONObject(m34595m, i, (JSONObject) null), c2782l);
            if (m11859a != null) {
                arrayList.add(m11859a);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "verification_parameters", null);
        JSONArray m34595m2 = AbstractC13186t92.m34595m("error_event_trackers", jSONObject);
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < m34595m2.length(); i2++) {
            C2571e8 m12175a = C2571e8.m12175a(JsonUtils.getJSONObject(m34595m2, i2, (JSONObject) null), c2782l);
            if (m12175a != null) {
                hashSet.add(m12175a);
            }
        }
        return new C2837v7(string, arrayList, string2, hashSet);
    }

    @Override // com.applovin.impl.InterfaceC2834v4
    /* renamed from: a */
    public JSONObject mo11577a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "vendor_id", this.f26225a);
        if (this.f26226b != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f26226b.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C2541b8) it.next()).mo11577a());
            }
            JsonUtils.putJsonArray(jSONObject, "javascript_resources", jSONArray);
        }
        JsonUtils.putString(jSONObject, "verification_parameters", this.f26227c);
        if (this.f26228d != null) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it2 = this.f26228d.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(((C2571e8) it2.next()).mo11577a());
            }
            JsonUtils.putJsonArray(jSONObject, "error_event_trackers", jSONArray2);
        }
        return jSONObject;
    }
}
