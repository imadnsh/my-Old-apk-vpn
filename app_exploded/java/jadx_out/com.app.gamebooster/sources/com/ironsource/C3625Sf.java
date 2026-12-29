package com.ironsource;

import com.ironsource.C5126m4;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;

/* renamed from: com.ironsource.Sf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3625Sf {

    /* renamed from: a */
    private final JSONObject f29859a;

    public C3625Sf(JSONObject jSONObject) {
        this.f29859a = jSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : jSONObject;
    }

    /* renamed from: a */
    public boolean m19633a() {
        return this.f29859a.optBoolean("uxt", false);
    }

    /* renamed from: b */
    public boolean m19634b() {
        return this.f29859a.optBoolean(C5126m4.a.f35774o, false);
    }

    /* renamed from: c */
    public boolean m19635c() {
        return this.f29859a.optBoolean(C5126m4.a.f35775p, false);
    }

    /* renamed from: d */
    public boolean m19636d() {
        return this.f29859a.optBoolean(C5126m4.a.f35771l, false);
    }

    /* renamed from: e */
    public boolean m19637e() {
        return this.f29859a.optBoolean(C5126m4.a.f35773n, false);
    }
}
