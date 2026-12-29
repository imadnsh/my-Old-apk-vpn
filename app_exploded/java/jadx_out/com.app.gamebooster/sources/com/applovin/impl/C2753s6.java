package com.applovin.impl;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.s6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2753s6 extends AbstractC2826u6 {

    /* renamed from: g */
    private final AbstractC2770b f25485g;

    public C2753s6(AbstractC2770b abstractC2770b, C2782l c2782l) {
        super("TaskReportAppLovinReward", c2782l);
        this.f25485g = abstractC2770b;
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11571a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, BrandSafetyEvent.f40638f, this.f25485g.getAdZone().m15266e());
        JsonUtils.putInt(jSONObject, "fire_percent", this.f25485g.m14330R());
        String clCode = this.f25485g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.AbstractC2826u6
    /* renamed from: b */
    public void mo14120b(JSONObject jSONObject) {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Reported reward successfully for ad: " + this.f25485g);
        }
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: f */
    public String mo11572f() {
        return "2.0/cr";
    }

    @Override // com.applovin.impl.AbstractC2826u6
    /* renamed from: h */
    public C2814t4 mo14121h() {
        return this.f25485g.m14378j();
    }

    @Override // com.applovin.impl.AbstractC2826u6
    /* renamed from: i */
    public void mo14122i() {
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "No reward result was found for ad: " + this.f25485g);
        }
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11569a(int i) {
        super.mo11569a(i);
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Failed to report reward for ad: " + this.f25485g + " - error code: " + i);
        }
        this.f25138a.m14683g().m12183a(C2595h2.f24254K, this.f25485g, CollectionUtils.map(BackendInternalErrorDeserializer.CODE, String.valueOf(i)));
    }
}
