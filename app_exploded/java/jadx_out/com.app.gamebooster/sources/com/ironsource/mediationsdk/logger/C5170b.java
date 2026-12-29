package com.ironsource.mediationsdk.logger;

import com.ironsource.C3327C4;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.logger.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
class C5170b {

    /* renamed from: a */
    private IronSourceLogger.IronSourceTag f36455a;

    /* renamed from: b */
    private String f36456b;

    /* renamed from: c */
    private String f36457c;

    /* renamed from: d */
    private int f36458d;

    public C5170b(IronSourceLogger.IronSourceTag ironSourceTag, String str, String str2, int i) {
        this.f36455a = ironSourceTag;
        this.f36456b = str;
        this.f36457c = str2;
        this.f36458d = i;
    }

    /* renamed from: a */
    public int m22832a() {
        return this.f36458d;
    }

    /* renamed from: b */
    public JSONObject m22833b() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("timestamp", this.f36456b);
            jsonObjectInit.put("tag", this.f36455a);
            jsonObjectInit.put("level", this.f36458d);
            jsonObjectInit.put("message", this.f36457c);
            return jsonObjectInit;
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return jsonObjectInit;
        }
    }
}
