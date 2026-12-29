package com.ironsource.adqualitysdk.sdk.p016i;

import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᘅ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4483 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4478 f32987;

    /* renamed from: ﾇ */
    public final /* synthetic */ JSONObject f32988;

    public C4483(C4478 c4478, JSONObject jSONObject) {
        this.f32987 = c4478;
        this.f32988 = jSONObject;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4598 c4598 = this.f32987.f32975;
        JSONObject jSONObject = this.f32988;
        c4598.f33525.f33006.m20559(jSONObject);
        C4490 c4490 = c4598.f33525;
        C4600 c4600 = new C4600(c4598);
        synchronized (c4490.f33015) {
        }
        c4490.m20860(jSONObject);
        c4490.f33015.getClass();
        C4868 c4868 = new C4868(jSONObject);
        C4487 c4487 = new C4487(c4868);
        C4469 m20855 = c4490.m20855();
        c4487.m20841(m20855.m20827(), m20855.m20829());
        c4490.f33015.m21029(c4868, c4600);
        c4490.m20853(c4487.m20839());
    }
}
