package com.ironsource;

import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5225p {

    /* renamed from: a */
    private final Boolean f36972a;

    public C5225p(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "adFormatAuctionSettings");
        this.f36972a = jSONObject.has(C5244q.f37041a) ? Boolean.valueOf(jSONObject.optBoolean(C5244q.f37041a)) : null;
    }

    /* renamed from: a */
    public final Boolean m23364a() {
        return this.f36972a;
    }
}
