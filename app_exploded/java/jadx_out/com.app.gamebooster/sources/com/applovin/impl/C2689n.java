package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2689n implements Comparable {

    /* renamed from: a */
    private final String f25109a;

    /* renamed from: b */
    private final String f25110b;

    /* renamed from: c */
    private final MaxAdFormat f25111c;

    /* renamed from: d */
    private final C2699o f25112d;

    /* renamed from: e */
    private final List f25113e;

    public C2689n(JSONObject jSONObject, Map map, C2782l c2782l) {
        this.f25109a = JsonUtils.getString(jSONObject, "name", "");
        this.f25110b = JsonUtils.getString(jSONObject, "display_name", "");
        this.f25111c = MaxAdFormat.formatFromString(JsonUtils.getString(jSONObject, "format", null));
        JSONArray m34595m = AbstractC13186t92.m34595m("waterfalls", jSONObject);
        this.f25113e = new ArrayList(m34595m.length());
        for (int i = 0; i < m34595m.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(m34595m, i, (JSONObject) null);
            if (jSONObject2 != null) {
                this.f25113e.add(new C2699o(jSONObject2, map, this.f25111c, c2782l));
            }
        }
        this.f25112d = this.f25113e.isEmpty() ? null : (C2699o) this.f25113e.get(0);
    }

    /* renamed from: a */
    public MaxAdFormat m13494a() {
        return this.f25111c;
    }

    /* renamed from: b */
    public String m13495b() {
        MaxAdFormat maxAdFormat = this.f25111c;
        return maxAdFormat != null ? maxAdFormat.getLabel() : "Unknown";
    }

    /* renamed from: c */
    public String m13496c() {
        return this.f25109a;
    }

    /* renamed from: d */
    public String m13497d() {
        return this.f25110b;
    }

    /* renamed from: e */
    public String m13498e() {
        return "\n---------- " + this.f25110b + " ----------\nIdentifier - " + this.f25109a + "\nFormat     - " + m13495b();
    }

    /* renamed from: f */
    public C2699o m13499f() {
        return this.f25112d;
    }

    /* renamed from: g */
    public List m13500g() {
        return this.f25113e;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2689n c2689n) {
        return this.f25110b.compareToIgnoreCase(c2689n.f25110b);
    }
}
