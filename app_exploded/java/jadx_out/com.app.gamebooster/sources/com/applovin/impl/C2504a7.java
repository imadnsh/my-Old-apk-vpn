package com.applovin.impl;

import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.a7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2504a7 extends AbstractC2540b7 {

    /* renamed from: g */
    private final C2586g3 f23186g;

    public C2504a7(C2586g3 c2586g3, C2782l c2782l) {
        super("TaskValidateMaxReward", c2782l);
        this.f23186g = c2586g3;
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11571a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.f23186g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f23186g.getPlacement());
        JsonUtils.putString(jSONObject, AnalyticsEvent.CUSTOM_DATA, this.f23186g.m13580e());
        JsonUtils.putString(jSONObject, "ad_format", this.f23186g.getFormat().getLabel());
        String m12359v0 = this.f23186g.m12359v0();
        if (!StringUtils.isValidString(m12359v0)) {
            m12359v0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", m12359v0);
        String m11918C = this.f23186g.m11918C();
        if (!StringUtils.isValidString(m11918C)) {
            m11918C = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", m11918C);
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: f */
    public String mo11572f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.AbstractC2540b7
    /* renamed from: h */
    public boolean mo11573h() {
        return this.f23186g.m12343A0();
    }

    @Override // com.applovin.impl.AbstractC2540b7
    /* renamed from: a */
    public void mo11570a(C2814t4 c2814t4) {
        this.f23186g.m12348a(c2814t4);
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11569a(int i) {
        String str;
        super.mo11569a(i);
        if (i >= 400 && i < 500) {
            str = "rejected";
        } else {
            str = "network_timeout";
        }
        this.f23186g.m12348a(C2814t4.m15131a(str));
        HashMap<String, String> hashMap = CollectionUtils.hashMap("error_message", str);
        hashMap.put(BackendInternalErrorDeserializer.CODE, String.valueOf(i));
        this.f25138a.m14637R().m12095a(C2595h2.f24352z0, this.f23186g, hashMap);
    }
}
