package com.ironsource.adqualitysdk.sdk.p016i;

import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.丫 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4700 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4693 f33812;

    /* renamed from: ﻛ */
    public final /* synthetic */ C4883 f33813;

    /* renamed from: ｋ */
    public final /* synthetic */ C4160 f33814;

    /* renamed from: ﾇ */
    public final /* synthetic */ JSONObject f33815;

    public C4700(C4693 c4693, JSONObject jSONObject, C4160 c4160, C4883 c4883) {
        this.f33812 = c4693;
        this.f33815 = jSONObject;
        this.f33814 = c4160;
        this.f33813 = c4883;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        String m20976 = C4693.m20976(this.f33812, this.f33815);
        C3866n0 c3866n0 = (C3866n0) this.f33812.f33789.get(m20976);
        if (c3866n0 == null) {
            c3866n0 = new C3866n0(this.f33815, this.f33814);
            this.f33812.f33789.put(m20976, c3866n0);
        } else {
            JSONObject jSONObject = this.f33815;
            C4160 c4160 = this.f33814;
            c3866n0.f30861 = new C3863m0(jSONObject);
            c3866n0.f30867 = c4160;
        }
        c3866n0.f33781 = this.f33813;
    }
}
