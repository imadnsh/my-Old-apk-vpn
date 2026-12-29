package com.applovin.impl;

import com.applovin.impl.C2588g5;
import com.applovin.impl.sdk.C2782l;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.i5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2608i5 extends C2703o3 {

    /* renamed from: k */
    private final C2566e3 f24466k;

    public C2608i5(C2566e3 c2566e3, JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        super(c2566e3.m12141e(), jSONObject, jSONObject2, c2782l);
        this.f24466k = c2566e3;
    }

    /* renamed from: A */
    public boolean m12619A() {
        return m13557a("use_cached_adapter", Boolean.TRUE).booleanValue();
    }

    /* renamed from: t */
    public C2588g5.b m12620t() {
        return C2588g5.b.values()[m13555a("signal_cache_level", ((Integer) this.f25163a.m14652a(AbstractC2833v3.f26190c8)).intValue())];
    }

    @Override // com.applovin.impl.C2703o3
    public String toString() {
        return "SignalProviderSpec{adObject=" + m13561a() + '}';
    }

    /* renamed from: u */
    public C2566e3 m12621u() {
        return this.f24466k;
    }

    /* renamed from: v */
    public long m12622v() {
        return m13556a("signal_expiration_ms", ((Long) this.f25163a.m14652a(AbstractC2833v3.f26189b8)).longValue());
    }

    /* renamed from: w */
    public boolean m12623w() {
        return m13557a("only_collect_signal_when_initialized", Boolean.FALSE).booleanValue();
    }

    /* renamed from: x */
    public boolean m12624x() {
        return m13557a("prefer_collect_signal_when_initialized", Boolean.TRUE).booleanValue();
    }

    /* renamed from: y */
    public boolean m12625y() {
        return m13557a("fail_collection_for_empty_signal", (Boolean) this.f25163a.m14652a(AbstractC2833v3.f26164J8)).booleanValue();
    }

    /* renamed from: z */
    public boolean m12626z() {
        return m13557a("ignore_init_failure", Boolean.FALSE).booleanValue();
    }
}
