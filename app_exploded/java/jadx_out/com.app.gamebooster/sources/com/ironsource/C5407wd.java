package com.ironsource;

import com.ironsource.C5126m4;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.wd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5407wd {

    /* renamed from: a */
    private final Boolean f38171a;

    /* renamed from: b */
    private final Integer f38172b;

    /* renamed from: c */
    private final EnumC3685W3 f38173c;

    public C5407wd(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, C5126m4.a.f35781v);
        this.f38171a = jSONObject.has("enabled") ? Boolean.valueOf(jSONObject.getBoolean("enabled")) : null;
        this.f38172b = jSONObject.has("numOfSeconds") ? Integer.valueOf(jSONObject.getInt("numOfSeconds")) : null;
        this.f38173c = EnumC3685W3.f30106f;
    }

    /* renamed from: a */
    public final Boolean m24605a() {
        return this.f38171a;
    }

    /* renamed from: b */
    public final Integer m24606b() {
        return this.f38172b;
    }

    /* renamed from: c */
    public final EnumC3685W3 m24607c() {
        return this.f38173c;
    }
}
