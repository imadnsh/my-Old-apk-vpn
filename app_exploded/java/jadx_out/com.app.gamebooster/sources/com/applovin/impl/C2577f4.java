package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.f4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2577f4 {

    /* renamed from: a */
    private final String f24127a;

    /* renamed from: b */
    private final String f24128b;

    public C2577f4(JSONObject jSONObject, C2782l c2782l) {
        this.f24127a = JsonUtils.getString(jSONObject, "id", "");
        this.f24128b = JsonUtils.getString(jSONObject, "price", null);
    }

    /* renamed from: a */
    public String m12266a() {
        return this.f24127a;
    }

    /* renamed from: b */
    public String m12267b() {
        return this.f24128b;
    }
}
