package com.ironsource;

import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Oc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3551Oc implements InterfaceC3410Gf<JSONObject>, InterfaceC3374Ef<C3515Mc> {

    /* renamed from: a */
    private final Map<String, C5246q1> f29519a = new LinkedHashMap();

    @Override // com.ironsource.InterfaceC5271r7
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo19251a(EnumC3392Ff enumC3392Ff) {
        AbstractC10379bz0.m10865q(enumC3392Ff, C5126m4.a.f35779t);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        for (Map.Entry<String, C5246q1> entry : this.f29519a.entrySet()) {
            String key = entry.getKey();
            JSONArray mo19251a = entry.getValue().mo19251a(enumC3392Ff);
            if (mo19251a.length() > 0) {
                jsonObjectInit.put(key, mo19251a);
            }
        }
        return jsonObjectInit;
    }

    @Override // com.ironsource.InterfaceC3374Ef
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo18243a(C3515Mc c3515Mc) {
        AbstractC10379bz0.m10865q(c3515Mc, "record");
        String m19055c = c3515Mc.m19055c();
        Map<String, C5246q1> map = this.f29519a;
        C5246q1 c5246q1 = map.get(m19055c);
        if (c5246q1 == null) {
            c5246q1 = new C5246q1();
            map.put(m19055c, c5246q1);
        }
        c5246q1.m23435a(c3515Mc.m19052a(new C3533Nc()));
    }
}
