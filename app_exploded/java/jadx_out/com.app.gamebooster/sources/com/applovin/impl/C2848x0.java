package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.x0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2848x0 extends C2839w0 {
    public C2848x0(JSONObject jSONObject, C2782l c2782l) {
        super(jSONObject, c2782l);
    }

    /* renamed from: f */
    public List m15517f() {
        C2857y0 m15696a;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.f26233b, "transitions", null);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i, (JSONObject) null);
            if (jSONObject != null && (m15696a = C2857y0.m15696a(jSONObject, this.f26232a)) != null) {
                arrayList.add(m15696a);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public String m15518g() {
        return m15481b("message");
    }

    /* renamed from: h */
    public String m15519h() {
        return m15481b(C5126m4.i.f35925G0);
    }

    @Override // com.applovin.impl.C2839w0
    public String toString() {
        return "ConsentFlowState{id=" + m15482c() + ", type=" + m15483d() + ", title=" + m15519h() + ", message=" + m15518g() + ", actions=" + m15517f() + "}";
    }
}
