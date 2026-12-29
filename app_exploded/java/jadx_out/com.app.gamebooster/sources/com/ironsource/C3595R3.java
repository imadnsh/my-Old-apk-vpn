package com.ironsource;

import com.ironsource.C5126m4;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.R3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3595R3 {

    /* renamed from: a */
    private final Boolean f29639a;

    /* renamed from: b */
    private final Integer f29640b;

    /* renamed from: c */
    private final EnumC3685W3 f29641c;

    public C3595R3(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, C5126m4.a.f35781v);
        this.f29639a = jSONObject.has("enabled") ? Boolean.valueOf(jSONObject.getBoolean("enabled")) : null;
        this.f29640b = jSONObject.has("maxImpressions") ? Integer.valueOf(jSONObject.getInt("maxImpressions")) : null;
        this.f29641c = jSONObject.has("unit") ? EnumC3685W3.f30103c.m20034a(jSONObject.optString("unit")) : null;
    }

    /* renamed from: a */
    public final Boolean m19439a() {
        return this.f29639a;
    }

    /* renamed from: b */
    public final Integer m19440b() {
        return this.f29640b;
    }

    /* renamed from: c */
    public final EnumC3685W3 m19441c() {
        return this.f29641c;
    }
}
