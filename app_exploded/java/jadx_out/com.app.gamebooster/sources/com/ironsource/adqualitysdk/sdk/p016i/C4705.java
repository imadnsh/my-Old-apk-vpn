package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.亅 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4705 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4691 f33819;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f33820;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f33821;

    public C4705(C4691 c4691, String str, JSONObject jSONObject) {
        this.f33819 = c4691;
        this.f33821 = str;
        this.f33820 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4691 c4691 = this.f33819;
        String str = this.f33821;
        JSONObject jSONObject = this.f33820;
        if (c4691.f33783) {
            return;
        }
        C4490 c4490 = c4691.f33787.f32197.f34403;
        if (c4490 != null) {
            c4490.m20858(str, jSONObject);
            return;
        }
        String str2 = C4869.f34397;
        StringBuilder m35205p = AbstractC8323vk.m35205p(str);
        m35205p.append(StringFog.decrypt("VG2muaiEjbcAI+Tt6ZmJtQ13oK7715+4ByOnovzXi6sRYr2o7A==\n", "dAPJzYj36Nk=\n"));
        AbstractC4050.m20618(str2, m35205p.toString());
    }
}
