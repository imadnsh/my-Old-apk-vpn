package com.ironsource.adqualitysdk.sdk.p016i;

import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᘂ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4481 implements InterfaceC4379 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f32984;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4431 f32985;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4671 f32986;

    public C4481(C4671 c4671, C4431 c4431, C4740 c4740) {
        this.f32986 = c4671;
        this.f32985 = c4431;
        this.f32984 = c4740;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4379
    /* renamed from: ﾒ */
    public final JSONObject mo20714(String str, JSONObject jSONObject) {
        List asList = Arrays.asList(str, jSONObject);
        C4671 c4671 = this.f32986;
        C4431 c4431 = this.f32985;
        C4740 c4740 = this.f32984;
        c4671.getClass();
        return (JSONObject) c4671.m20968(c4431, c4431.f32835, c4740, asList).f33461;
    }
}
