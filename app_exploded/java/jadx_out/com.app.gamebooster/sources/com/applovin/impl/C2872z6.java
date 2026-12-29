package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.p011ad.AbstractC2770b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.z6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C2872z6 extends AbstractC2540b7 {

    /* renamed from: g */
    private final AbstractC2770b f26420g;

    /* renamed from: h */
    private final AppLovinAdRewardListener f26421h;

    public C2872z6(AbstractC2770b abstractC2770b, AppLovinAdRewardListener appLovinAdRewardListener, C2782l c2782l) {
        super("TaskValidateAppLovinReward", c2782l);
        this.f26420g = abstractC2770b;
        this.f26421h = appLovinAdRewardListener;
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11571a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, BrandSafetyEvent.f40638f, this.f26420g.getAdZone().m15266e());
        String clCode = this.f26420g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: f */
    public String mo11572f() {
        return "2.0/vr";
    }

    @Override // com.applovin.impl.AbstractC2540b7
    /* renamed from: h */
    public boolean mo11573h() {
        return this.f26420g.m14317K0();
    }

    @Override // com.applovin.impl.AbstractC2540b7
    /* renamed from: a */
    public void mo11570a(C2814t4 c2814t4) {
        this.f26420g.m14351a(c2814t4);
        String m15134b = c2814t4.m15134b();
        Map<String, String> m15133a = c2814t4.m15133a();
        if (m15134b.equals("accepted")) {
            this.f26421h.userRewardVerified(this.f26420g, m15133a);
            return;
        }
        if (m15134b.equals("quota_exceeded")) {
            this.f26421h.userOverQuota(this.f26420g, m15133a);
        } else if (m15134b.equals("rejected")) {
            this.f26421h.userRewardRejected(this.f26420g, m15133a);
        } else {
            this.f26421h.validationRequestFailed(this.f26420g, AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR);
        }
    }

    @Override // com.applovin.impl.AbstractC2845w6
    /* renamed from: a */
    public void mo11569a(int i) {
        String str;
        super.mo11569a(i);
        if (i >= 400 && i < 500) {
            this.f26421h.userRewardRejected(this.f26420g, Collections.EMPTY_MAP);
            str = "rejected";
        } else {
            this.f26421h.validationRequestFailed(this.f26420g, i);
            str = "network_timeout";
        }
        this.f26420g.m14351a(C2814t4.m15131a(str));
    }
}
