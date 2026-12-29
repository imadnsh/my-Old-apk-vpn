package com.ironsource;

import com.ironsource.C5126m4;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.tf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5352tf {

    /* renamed from: a */
    private EnumC5371uf f37926a;

    public C5352tf(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "config");
        this.f37926a = EnumC5371uf.f38007b.m24420a(jSONObject.optInt(C5126m4.a.f35779t, EnumC5371uf.f38009d.m24419c()));
    }

    /* renamed from: a */
    public final EnumC5371uf m24291a() {
        return this.f37926a;
    }
}
