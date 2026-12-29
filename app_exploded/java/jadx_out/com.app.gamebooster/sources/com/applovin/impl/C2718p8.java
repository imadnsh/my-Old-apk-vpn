package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.p8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2718p8 {

    /* renamed from: a */
    private final String f25237a;

    /* renamed from: b */
    private final String f25238b;

    /* renamed from: c */
    private final List f25239c;

    public C2718p8(JSONObject jSONObject) {
        this.f25237a = JsonUtils.getString(jSONObject, "user_type", "all");
        this.f25238b = JsonUtils.getString(jSONObject, "device_type", "all");
        this.f25239c = JsonUtils.getStringList(jSONObject, "segments", null);
    }

    /* renamed from: a */
    public String m13715a() {
        return this.f25237a;
    }

    /* renamed from: b */
    public String m13716b() {
        return this.f25238b;
    }

    /* renamed from: c */
    public List m13717c() {
        return this.f25239c;
    }
}
