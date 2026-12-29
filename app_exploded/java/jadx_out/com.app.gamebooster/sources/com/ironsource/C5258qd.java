package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.qd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
class C5258qd extends AbstractC4963e {

    /* renamed from: i */
    private final String f37103i = C3318Bd.f28150a;

    public C5258qd(int i) {
        this.f34907g = i;
    }

    @Override // com.ironsource.AbstractC4963e
    /* renamed from: a */
    public String mo17613a() {
        return C3318Bd.f28150a;
    }

    @Override // com.ironsource.AbstractC4963e
    /* renamed from: c */
    public String mo17615c() {
        return "outcome";
    }

    @Override // com.ironsource.AbstractC4963e
    /* renamed from: a */
    public String mo17614a(ArrayList<C3526N5> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            this.f34906f = IronSourceNetworkBridge.jsonObjectInit();
        } else {
            this.f34906f = jSONObject;
        }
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
        return m21555a(jSONArray);
    }
}
