package com.ironsource;

import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13386uQ1;
import p000.C0676K7;

/* renamed from: com.ironsource.ce */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4940ce {

    /* renamed from: a */
    private final Map<String, C3640Tc> f34793a;

    public C4940ce(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, C3624Se.f29847b);
        Iterator<String> keys = jSONObject.keys();
        AbstractC10379bz0.m10864p(keys, "keys(...)");
        Map<String, C3640Tc> m29446s0 = AbstractC10949fW0.m29446s0(AbstractC13386uQ1.m34898o0(AbstractC13386uQ1.m34889f0(keys), new C0676K7(jSONObject, 2)));
        this.f34793a = m29446s0;
        for (Map.Entry<String, C3640Tc> entry : m29446s0.entrySet()) {
            entry.getKey();
            C3640Tc value = entry.getValue();
            if (m21328b(value)) {
                value.m19796b(m21325a(value));
            }
        }
    }

    /* renamed from: b */
    private final boolean m21328b(C3640Tc c3640Tc) {
        return c3640Tc.m19809o() && c3640Tc.m19806l().length() > 0;
    }

    /* renamed from: a */
    public final Map<String, C3640Tc> m21329a() {
        return this.f34793a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Pair m21327a(JSONObject jSONObject, String str) {
        AbstractC10379bz0.m10862n(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        AbstractC10379bz0.m10864p(jSONObject2, "getJSONObject(...)");
        return new Pair(str, new C3640Tc(str, jSONObject2));
    }

    /* renamed from: a */
    private final C3640Tc m21325a(C3640Tc c3640Tc) {
        return this.f34793a.get(c3640Tc.m19802h());
    }
}
