package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.গ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4249 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4145 f32234;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4656 f32235;

    public C4249(C4145 c4145, C4656 c4656) {
        this.f32234 = c4145;
        this.f32235 = c4656;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        JSONObject jSONObject = (JSONObject) C4145.m20665(this.f32234).get(this.f32235.f33685.f32710);
        jSONObject.put(StringFog.decrypt("t0KbvA==\n", "3izyyLyzw9M=\n"), false);
        jSONObject.put(StringFog.decrypt("bno=\n", "CwLGwkXRALA=\n"), true);
    }
}
