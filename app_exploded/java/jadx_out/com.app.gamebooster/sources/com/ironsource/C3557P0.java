package com.ironsource;

import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;

/* renamed from: com.ironsource.P0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3557P0 implements InterfaceC3410Gf<JSONObject>, InterfaceC3374Ef<C3521N0> {

    /* renamed from: a */
    private final Map<String, C3551Oc> f29532a = new LinkedHashMap();

    @Override // com.ironsource.InterfaceC5271r7
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo19251a(EnumC3392Ff enumC3392Ff) {
        AbstractC10379bz0.m10865q(enumC3392Ff, C5126m4.a.f35779t);
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        for (Map.Entry<String, C3551Oc> entry : this.f29532a.entrySet()) {
            String key = entry.getKey();
            JSONObject mo19251a = entry.getValue().mo19251a(enumC3392Ff);
            if (mo19251a.length() > 0) {
                jsonObjectInit.put(AbstractC13814x12.m35619e1(key, "_"), mo19251a);
            }
        }
        return jsonObjectInit;
    }

    @Override // com.ironsource.InterfaceC3374Ef
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo18243a(C3521N0 c3521n0) {
        AbstractC10379bz0.m10865q(c3521n0, "record");
        String m19087d = c3521n0.m19087d();
        Map<String, C3551Oc> map = this.f29532a;
        C3551Oc c3551Oc = map.get(m19087d);
        if (c3551Oc == null) {
            c3551Oc = new C3551Oc();
            map.put(m19087d, c3551Oc);
        }
        c3551Oc.mo18243a(c3521n0.m19083a(new C3539O0()));
    }
}
