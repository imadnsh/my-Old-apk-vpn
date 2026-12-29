package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.ironsource.mediationsdk.C5142d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.o */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2699o {

    /* renamed from: a */
    private final String f25153a;

    /* renamed from: b */
    private final String f25154b;

    /* renamed from: c */
    private final C2718p8 f25155c;

    /* renamed from: d */
    private final List f25156d;

    /* renamed from: e */
    private final List f25157e;

    /* renamed from: f */
    private boolean f25158f = false;

    public C2699o(JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, C2782l c2782l) {
        this.f25153a = JsonUtils.getString(jSONObject, "name", "");
        this.f25154b = JsonUtils.getString(jSONObject, "experiment", null);
        this.f25155c = m13534a(jSONObject);
        this.f25156d = m13535a("bidders", jSONObject, map, maxAdFormat, c2782l);
        this.f25157e = m13535a(C5142d.f36190h, jSONObject, map, maxAdFormat, c2782l);
    }

    /* renamed from: a */
    public List m13536a() {
        return this.f25156d;
    }

    /* renamed from: b */
    public String m13537b() {
        return this.f25154b;
    }

    /* renamed from: c */
    public String m13538c() {
        return this.f25153a;
    }

    /* renamed from: d */
    public C2718p8 m13539d() {
        return this.f25155c;
    }

    /* renamed from: e */
    public List m13540e() {
        return this.f25157e;
    }

    /* renamed from: f */
    public boolean m13541f() {
        return this.f25158f;
    }

    /* renamed from: a */
    private C2718p8 m13534a(JSONObject jSONObject) {
        return new C2718p8(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    /* renamed from: a */
    private List m13535a(String str, JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, C2782l c2782l) {
        C2606i3 c2606i3;
        ArrayList arrayList = new ArrayList();
        JSONArray m34595m = AbstractC13186t92.m34595m(str, jSONObject);
        for (int i = 0; i < m34595m.length(); i++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(m34595m, i, (JSONObject) null);
            if (jSONObject2 != null && (c2606i3 = (C2606i3) map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) != null) {
                if (c2606i3.m12576C()) {
                    this.f25158f = true;
                }
                arrayList.add(new C2698n8(jSONObject2, maxAdFormat, c2606i3, c2782l));
            }
        }
        return arrayList;
    }
}
