package com.ironsource;

import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Re */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3606Re {

    /* renamed from: a */
    private final C5115lf f29752a;

    /* renamed from: b */
    private final C4902ae f29753b;

    /* renamed from: c */
    private final C4940ce f29754c;

    /* renamed from: d */
    private final C4968e4 f29755d;

    /* renamed from: e */
    private final C4932c6 f29756e;

    public C3606Re(C5115lf c5115lf) {
        AbstractC10379bz0.m10865q(c5115lf, "fullResponse");
        this.f29752a = c5115lf;
        JSONObject optJSONObject = c5115lf.m22340j().optJSONObject(C3624Se.f29846a);
        this.f29753b = new C4902ae(optJSONObject == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject);
        JSONObject optJSONObject2 = c5115lf.m22340j().optJSONObject(C3624Se.f29847b);
        this.f29754c = new C4940ce(optJSONObject2 == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject2);
        JSONObject optJSONObject3 = c5115lf.m22340j().optJSONObject("configurations");
        this.f29755d = new C4968e4(optJSONObject3 == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject3);
        JSONObject optJSONObject4 = c5115lf.m22340j().optJSONObject(C3624Se.f29849d);
        this.f29756e = new C4932c6(optJSONObject4 == null ? IronSourceNetworkBridge.jsonObjectInit() : optJSONObject4);
    }

    /* renamed from: a */
    public final C4968e4 m19500a() {
        return this.f29755d;
    }

    /* renamed from: b */
    public final C4932c6 m19501b() {
        return this.f29756e;
    }

    /* renamed from: c */
    public final C5115lf m19502c() {
        return this.f29752a;
    }

    /* renamed from: d */
    public final C4902ae m19503d() {
        return this.f29753b;
    }

    /* renamed from: e */
    public final C4940ce m19504e() {
        return this.f29754c;
    }
}
