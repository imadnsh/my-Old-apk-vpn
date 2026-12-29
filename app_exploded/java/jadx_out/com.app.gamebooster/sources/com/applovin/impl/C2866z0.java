package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.z0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C2866z0 extends C2839w0 {

    /* renamed from: c */
    private Map f26403c;

    public C2866z0(JSONObject jSONObject, C2782l c2782l) {
        super(jSONObject, c2782l);
    }

    /* renamed from: f */
    public Map m15824f() {
        return this.f26403c;
    }

    /* renamed from: g */
    public String m15825g() {
        return JsonUtils.getString(this.f26233b, "name", null);
    }

    @Override // com.applovin.impl.C2839w0
    public String toString() {
        return "ConsentFlowState{id=" + m15482c() + ", type=" + m15483d() + ", name=" + m15825g() + "}";
    }
}
