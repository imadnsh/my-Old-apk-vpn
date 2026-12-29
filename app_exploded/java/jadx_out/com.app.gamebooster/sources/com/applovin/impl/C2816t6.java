package com.applovin.impl;

import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.t6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2816t6 extends AbstractC2826u6 {

    /* renamed from: g */
    private final C2586g3 f25998g;

    public C2816t6(C2586g3 c2586g3, C2782l c2782l) {
        super("TaskReportMaxReward", c2782l);
        this.f25998g = c2586g3;
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11571a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.f25998g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f25998g.getPlacement());
        JsonUtils.putString(jSONObject, AnalyticsEvent.CUSTOM_DATA, this.f25998g.m13580e());
        String m12359v0 = this.f25998g.m12359v0();
        if (!StringUtils.isValidString(m12359v0)) {
            m12359v0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", m12359v0);
        String m11918C = this.f25998g.m11918C();
        if (!StringUtils.isValidString(m11918C)) {
            m11918C = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", m11918C);
    }

    @Override // com.applovin.impl.AbstractC2826u6
    /* renamed from: b */
    public void mo14120b(JSONObject jSONObject) {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Reported reward successfully for mediated ad: " + this.f25998g);
        }
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: f */
    public String mo11572f() {
        return "2.0/mcr";
    }

    @Override // com.applovin.impl.AbstractC2826u6
    /* renamed from: h */
    public C2814t4 mo14121h() {
        return this.f25998g.m12355r0();
    }

    @Override // com.applovin.impl.AbstractC2826u6
    /* renamed from: i */
    public void mo14122i() {
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "No reward result was found for mediated ad: " + this.f25998g);
        }
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11569a(int i) {
        super.mo11569a(i);
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Failed to report reward for mediated ad: " + this.f25998g + " - error code: " + i);
        }
        this.f25138a.m14637R().m12095a(C2595h2.f24350y0, this.f25998g, CollectionUtils.map(BackendInternalErrorDeserializer.CODE, String.valueOf(i)));
    }
}
