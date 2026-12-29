package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.P1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3558P1 {

    /* renamed from: a */
    private final Map<EnumC12072mN0, C5225p> f29533a;

    public C3558P1(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "applicationAuctionSettings");
        EnumC12072mN0[] values = EnumC12072mN0.values();
        int m29786e0 = AbstractC11112gW0.m29786e0(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (EnumC12072mN0 enumC12072mN0 : values) {
            JSONObject optJSONObject = jSONObject.optJSONObject(C3751Zf.m20365a(enumC12072mN0));
            if (optJSONObject == null) {
                optJSONObject = IronSourceNetworkBridge.jsonObjectInit();
            }
            linkedHashMap.put(enumC12072mN0, new C5225p(optJSONObject));
        }
        this.f29533a = linkedHashMap;
    }

    /* renamed from: a */
    public final Map<EnumC12072mN0, C5225p> m19271a() {
        return this.f29533a;
    }
}
