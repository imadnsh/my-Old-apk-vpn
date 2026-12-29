package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ԅ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4133 extends AbstractC4486 {

    /* renamed from: ｋ */
    public final String f31911 = StringFog.decrypt("XkB3jbeao/FPXA==\n", "PS8Z49L5154=\n");

    /* renamed from: ﻛ */
    public final String f31910 = StringFog.decrypt("Zw==\n", "FMjSA+qMjTI=\n") + UUID.randomUUID().toString().replace(StringFog.decrypt("Xg==\n", "c8TJMrc2ybo=\n"), "");

    public C4133(C4668 c4668) {
        this.f32992 = c4668;
    }

    /* renamed from: ﾇ */
    public final boolean m20659() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.has(this.f31911);
    }

    /* renamed from: ﾒ */
    public final String m20660(String str) {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(this.f31911);
        if (optJSONObject == null) {
            optJSONObject = IronSourceNetworkBridge.jsonObjectInit();
        }
        JSONObject optJSONObject2 = optJSONObject.optJSONObject(str);
        if (optJSONObject2 != null) {
            return optJSONObject2.optString(StringFog.decrypt("TB+1ywfmwDldJr7XEezbOA==\n", "L3DbpWKFtFY=\n"));
        }
        return null;
    }
}
