package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.C2912R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.b1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC2534b1 {
    /* renamed from: a */
    public static List m11806a(C2782l c2782l) {
        c2782l.m14635Q();
        if (C2803p.m15039a()) {
            c2782l.m14635Q().m15050a("ConsentFlowStateProvider", "Generating consent flow states...");
        }
        String m15149a = AbstractC2817t7.m15149a(C2912R.raw.applovin_consent_flow_unified_cmp, C2782l.m14609p(), c2782l);
        if (TextUtils.isEmpty(m15149a)) {
            throw new IllegalStateException("Unable to retrieve consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(m15149a, null);
        if (jsonObjectFromJsonString == null) {
            throw new IllegalStateException("Unable to parse consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        JSONArray m34595m = AbstractC13186t92.m34595m("states", jsonObjectFromJsonString);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < m34595m.length(); i++) {
            arrayList.add(C2839w0.m15476a(JsonUtils.getJSONObject(m34595m, i, new JSONObject()), c2782l));
        }
        return arrayList;
    }
}
