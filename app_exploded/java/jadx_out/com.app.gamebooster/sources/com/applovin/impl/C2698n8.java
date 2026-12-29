package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.ironsource.C3480Kd;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.n8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2698n8 {

    /* renamed from: a */
    private final C2859y2 f25150a;

    /* renamed from: b */
    private final C2577f4 f25151b;

    /* renamed from: c */
    private final List f25152c;

    public C2698n8(JSONObject jSONObject, MaxAdFormat maxAdFormat, C2606i3 c2606i3, C2782l c2782l) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", (JSONObject) null);
        if (jSONObject2 != null) {
            this.f25151b = new C2577f4(jSONObject2, c2782l);
        } else {
            this.f25151b = null;
        }
        this.f25150a = new C2859y2(JsonUtils.getString(jSONObject, "name", ""), JsonUtils.getString(jSONObject, "display_name", ""), jSONObject2 != null, c2606i3);
        JSONArray m34595m = AbstractC13186t92.m34595m(C3480Kd.f28848c, jSONObject);
        this.f25152c = new ArrayList(m34595m.length());
        for (int i = 0; i < m34595m.length(); i++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(m34595m, i, (JSONObject) null);
            if (jSONObject3 != null) {
                this.f25152c.add(new C2577f4(jSONObject3, c2782l));
            }
        }
    }

    /* renamed from: a */
    public C2577f4 m13530a() {
        return this.f25151b;
    }

    /* renamed from: b */
    public C2859y2 m13531b() {
        return this.f25150a;
    }

    /* renamed from: c */
    public List m13532c() {
        return this.f25152c;
    }

    /* renamed from: d */
    public boolean m13533d() {
        return this.f25151b != null;
    }
}
