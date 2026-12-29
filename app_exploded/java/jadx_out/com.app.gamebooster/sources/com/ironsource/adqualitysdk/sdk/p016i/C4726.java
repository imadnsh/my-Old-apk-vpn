package com.ironsource.adqualitysdk.sdk.p016i;

import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.טּ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4726 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ C4693 f33941;

    /* renamed from: ﻐ */
    public final /* synthetic */ C4457 f33942;

    /* renamed from: ﻛ */
    public final /* synthetic */ C3946 f33943;

    /* renamed from: ｋ */
    public final /* synthetic */ C4161 f33944;

    /* renamed from: ﾇ */
    public final /* synthetic */ JSONObject f33945;

    public C4726(C4693 c4693, JSONObject jSONObject, C4161 c4161, C3946 c3946, C4457 c4457) {
        this.f33941 = c4693;
        this.f33945 = jSONObject;
        this.f33944 = c4161;
        this.f33943 = c3946;
        this.f33942 = c4457;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        String m20976 = C4693.m20976(this.f33941, this.f33945);
        C4733 c4733 = (C4733) this.f33941.f33791.get(m20976);
        if (c4733 == null) {
            c4733 = new C4733(this.f33945, this.f33944);
            this.f33941.f33791.put(m20976, c4733);
        } else {
            c4733.f31598 = this.f33944;
            C4742 c4742 = new C4742(this.f33945);
            c4733.f31597 = c4742;
            c4733.f34038 = c4742;
            AbstractC3865n.m20533(new C4825(c4733));
        }
        c4733.f33781 = this.f33943;
        c4733.f34044 = this.f33942;
    }
}
