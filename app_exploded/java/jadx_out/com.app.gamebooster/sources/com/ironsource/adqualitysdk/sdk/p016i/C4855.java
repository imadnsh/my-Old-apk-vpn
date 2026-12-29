package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｖ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4855 extends AbstractC4486 {

    /* renamed from: ｋ */
    public static final String f34374 = StringFog.decrypt("s0I+\n", "1jZKPepBi2c=\n");

    /* renamed from: ﻛ */
    public static final String f34373 = StringFog.decrypt("ZjrRmw==\n", "A06l6OdS8QM=\n");

    /* renamed from: ﻐ */
    public static final String f34372 = StringFog.decrypt("mm6dWmfi\n", "7hz8MxORxJc=\n");

    /* renamed from: ﻛ */
    public final String m21040() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optString(f34374);
    }

    /* renamed from: ｋ */
    public final JSONObject m21041() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optJSONObject(f34372);
    }

    /* renamed from: ﾇ */
    public final JSONArray m21042() {
        JSONObject jSONObject;
        synchronized (this) {
            jSONObject = this.f32993;
        }
        return jSONObject.optJSONArray(f34373);
    }
}
