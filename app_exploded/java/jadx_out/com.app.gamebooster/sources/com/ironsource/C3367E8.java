package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.InterfaceC3349D8;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.E8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3367E8 implements InterfaceC3349D8, InterfaceC3349D8.a {

    /* renamed from: a */
    private JSONObject f28332a = IronSourceNetworkBridge.jsonObjectInit();

    /* renamed from: b */
    private JSONObject f28333b = IronSourceNetworkBridge.jsonObjectInit();

    /* renamed from: c */
    private JSONObject f28334c = IronSourceNetworkBridge.jsonObjectInit();

    /* renamed from: e */
    private final Object m18202e(String str) {
        if (this.f28334c.has(str)) {
            return this.f28334c.get(str);
        }
        if (this.f28333b.has(str)) {
            return this.f28333b.get(str);
        }
        if (this.f28332a.has(str)) {
            return this.f28332a.get(str);
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3349D8
    /* renamed from: a */
    public JSONObject mo18112a(String str) {
        AbstractC10379bz0.m10865q(str, "configKey");
        Object m18202e = m18202e(str);
        if (m18202e instanceof JSONObject) {
            return (JSONObject) m18202e;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3349D8
    /* renamed from: b */
    public Integer mo18113b(String str) {
        AbstractC10379bz0.m10865q(str, "configKey");
        Object m18202e = m18202e(str);
        if (m18202e instanceof Integer) {
            return (Integer) m18202e;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3349D8
    /* renamed from: c */
    public Boolean mo18114c(String str) {
        AbstractC10379bz0.m10865q(str, "configKey");
        Object m18202e = m18202e(str);
        if (m18202e instanceof Boolean) {
            return (Boolean) m18202e;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3349D8
    /* renamed from: d */
    public String mo18115d(String str) {
        AbstractC10379bz0.m10865q(str, "configKey");
        Object m18202e = m18202e(str);
        if (m18202e instanceof String) {
            return (String) m18202e;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3349D8.a
    /* renamed from: a */
    public void mo18116a(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "controllerConfig");
        this.f28332a = jSONObject;
        JSONObject optJSONObject = jSONObject.optJSONObject(C5126m4.a.f35761b);
        if (optJSONObject == null) {
            optJSONObject = IronSourceNetworkBridge.jsonObjectInit();
        }
        this.f28333b = optJSONObject;
        JSONObject optJSONObject2 = this.f28332a.optJSONObject(C5126m4.a.f35762c);
        if (optJSONObject2 == null) {
            optJSONObject2 = IronSourceNetworkBridge.jsonObjectInit();
        }
        this.f28334c = optJSONObject2;
    }
}
