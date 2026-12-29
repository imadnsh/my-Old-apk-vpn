package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.Aa */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class C3297Aa extends AbstractC4963e {

    /* renamed from: i */
    private final String f28003i = "https://o-sdk.mediation.unity3d.com/mediation?adUnit=2";

    /* renamed from: j */
    private final String f28004j = "super.dwh.mediation_events";

    /* renamed from: k */
    private final String f28005k = C3597R5.f29674R;

    /* renamed from: l */
    private final String f28006l = "data";

    public C3297Aa(int i) {
        this.f34907g = i;
    }

    @Override // com.ironsource.AbstractC4963e
    /* renamed from: a */
    public String mo17613a() {
        return "https://o-sdk.mediation.unity3d.com/mediation?adUnit=2";
    }

    @Override // com.ironsource.AbstractC4963e
    /* renamed from: c */
    public String mo17615c() {
        return "ironbeast";
    }

    @Override // com.ironsource.AbstractC4963e
    /* renamed from: a */
    public String mo17614a(ArrayList<C3526N5> arrayList, JSONObject jSONObject) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        if (jSONObject == null) {
            this.f34906f = IronSourceNetworkBridge.jsonObjectInit();
        } else {
            this.f34906f = jSONObject;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator<C3526N5> it = arrayList.iterator();
                while (it.hasNext()) {
                    JSONObject m21556a = m21556a(it.next());
                    if (m21556a != null) {
                        jSONArray.put(m21556a);
                    }
                }
            }
            jsonObjectInit.put(C3597R5.f29674R, "super.dwh.mediation_events");
            jsonObjectInit.put("data", m21555a(jSONArray));
            return jsonObjectInit.toString();
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }
}
