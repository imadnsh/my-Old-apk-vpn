package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.e4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4968e4 {

    /* renamed from: a */
    private final C5336t f34917a;

    /* renamed from: b */
    private final C5336t f34918b;

    /* renamed from: c */
    private final C5084k3 f34919c;

    /* renamed from: d */
    private final C5134mc f34920d;

    /* renamed from: e */
    private final C3593R1 f34921e;

    /* renamed from: f */
    private final Map<EnumC12072mN0, C5336t> f34922f;

    public C4968e4(JSONObject jSONObject) {
        AbstractC10379bz0.m10865q(jSONObject, "configurations");
        C5336t c5336t = new C5336t(m21563a(jSONObject, "rewarded"));
        this.f34917a = c5336t;
        C5336t c5336t2 = new C5336t(m21563a(jSONObject, "interstitial"));
        this.f34918b = c5336t2;
        this.f34919c = new C5084k3(m21563a(jSONObject, "banner"));
        this.f34920d = new C5134mc(m21563a(jSONObject, "nativeAd"));
        JSONObject optJSONObject = jSONObject.optJSONObject("application");
        this.f34921e = new C3593R1(optJSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject);
        this.f34922f = AbstractC10949fW0.m29437j0(new Pair(EnumC12072mN0.f52441c, c5336t2), new Pair(EnumC12072mN0.f52442d, c5336t));
    }

    /* renamed from: a */
    public final Map<EnumC12072mN0, C5336t> m21564a() {
        return this.f34922f;
    }

    /* renamed from: b */
    public final C3593R1 m21565b() {
        return this.f34921e;
    }

    /* renamed from: c */
    public final C5084k3 m21566c() {
        return this.f34919c;
    }

    /* renamed from: d */
    public final C5134mc m21567d() {
        return this.f34920d;
    }

    /* renamed from: a */
    private final JSONObject m21563a(JSONObject jSONObject, String str) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("adFormats");
        return (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject(str)) == null) ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject;
    }
}
