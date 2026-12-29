package com.ironsource;

import com.ironsource.C5126m4;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.ke */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5095ke {

    /* renamed from: a */
    private final String f35414a;

    /* renamed from: b */
    private final Integer f35415b;

    public C5095ke(JSONObject jSONObject, String str, String str2) {
        AbstractC10379bz0.m10865q(jSONObject, C5126m4.a.f35781v);
        AbstractC10379bz0.m10865q(str, "nameKey");
        AbstractC10379bz0.m10865q(str2, "amountKey");
        this.f35414a = jSONObject.has(str) ? jSONObject.getString(str) : null;
        this.f35415b = jSONObject.has(str2) ? Integer.valueOf(jSONObject.getInt(str2)) : null;
    }

    /* renamed from: a */
    public final Integer m22210a() {
        return this.f35415b;
    }

    /* renamed from: b */
    public final String m22211b() {
        return this.f35414a;
    }
}
