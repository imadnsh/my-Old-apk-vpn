package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᖾ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4475 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4474 f32967;

    /* renamed from: ﻛ */
    public final /* synthetic */ C4632 f32968;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONArray f32969;

    /* renamed from: ﾇ */
    public final /* synthetic */ boolean f32970;

    public C4475(C4474 c4474, boolean z, JSONArray jSONArray, C4632 c4632) {
        this.f32967 = c4474;
        this.f32970 = z;
        this.f32969 = jSONArray;
        this.f32968 = c4632;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        JSONObject mo20616 = this.f32967.mo20616(null, this.f32970, false, false);
        try {
            mo20616.put(StringFog.decrypt("vFeWBQjq\n", "2SHza3yZhRA=\n"), this.f32969);
        } catch (JSONException e) {
            String decrypt = StringFog.decrypt("srdYFMwWzDiAnE8d2xbiPp28SxnBDdc=\n", "89k5eLVipVs=\n");
            AbstractC4050.m20627(decrypt, decrypt, StringFog.decrypt("tBmjaEwr8MuUCqVuUGyz3IcOv3NzbufY\n", "8WvRBz4Lk7k=\n"), e, null, false);
        }
        AbstractC3865n.m20533(new C4476(this, mo20616));
    }
}
