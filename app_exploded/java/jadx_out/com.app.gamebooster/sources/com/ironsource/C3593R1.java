package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.R1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3593R1 {

    /* renamed from: a */
    private final C3747Zb f29633a;

    /* renamed from: b */
    private final C3719Y1 f29634b;

    /* renamed from: c */
    private final boolean f29635c;

    /* renamed from: d */
    private final C3665V1 f29636d;

    /* renamed from: e */
    private final C4928c2 f29637e;

    /* renamed from: f */
    private final C3558P1 f29638f;

    public C3593R1(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "applicationConfigurations");
        JSONObject optJSONObject = jSONObject.optJSONObject(C3629T1.f29863a);
        this.f29633a = new C3747Zb(optJSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject);
        JSONObject optJSONObject2 = jSONObject.optJSONObject("events");
        this.f29634b = new C3719Y1(optJSONObject2 == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject2);
        this.f29635c = jSONObject.optBoolean(C3629T1.f29869g, false);
        JSONObject optJSONObject3 = jSONObject.optJSONObject(C3629T1.f29870h);
        this.f29636d = new C3665V1(optJSONObject3 == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject3);
        JSONObject optJSONObject4 = jSONObject.optJSONObject("settings");
        this.f29637e = new C4928c2(optJSONObject4 == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject4);
        JSONObject optJSONObject5 = jSONObject.optJSONObject(C3629T1.f29868f);
        this.f29638f = new C3558P1(optJSONObject5 == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject5);
    }

    /* renamed from: a */
    public final C3558P1 m19425a() {
        return this.f29638f;
    }

    /* renamed from: b */
    public final C3665V1 m19426b() {
        return this.f29636d;
    }

    /* renamed from: c */
    public final C3719Y1 m19427c() {
        return this.f29634b;
    }

    /* renamed from: d */
    public final C4928c2 m19428d() {
        return this.f29637e;
    }

    /* renamed from: e */
    public final boolean m19429e() {
        return this.f29635c;
    }

    /* renamed from: f */
    public final C3747Zb m19430f() {
        return this.f29633a;
    }
}
