package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.Ha */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3423Ha {

    /* renamed from: a */
    private String f28582a;

    /* renamed from: b */
    private JSONObject f28583b;

    /* renamed from: c */
    private String f28584c;

    /* renamed from: d */
    private String f28585d;

    public C3423Ha(JSONObject jSONObject) {
        this.f28582a = jSONObject.optString(C5126m4.g.f35850b);
        this.f28583b = jSONObject.optJSONObject(C5126m4.g.f35851c);
        this.f28584c = jSONObject.optString("success");
        this.f28585d = jSONObject.optString(C5126m4.g.f35853e);
    }

    /* renamed from: a */
    public String m18528a() {
        return this.f28585d;
    }

    /* renamed from: b */
    public String m18529b() {
        return this.f28582a;
    }

    /* renamed from: c */
    public JSONObject m18530c() {
        return this.f28583b;
    }

    /* renamed from: d */
    public String m18531d() {
        return this.f28584c;
    }

    /* renamed from: e */
    public JSONObject m18532e() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(C5126m4.g.f35850b, this.f28582a);
            jsonObjectInit.put(C5126m4.g.f35851c, this.f28583b);
            jsonObjectInit.put("success", this.f28584c);
            jsonObjectInit.put(C5126m4.g.f35853e, this.f28585d);
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }
}
