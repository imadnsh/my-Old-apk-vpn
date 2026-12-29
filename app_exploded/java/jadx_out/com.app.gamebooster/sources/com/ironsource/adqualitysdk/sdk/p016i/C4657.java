package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ℐ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4657 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4623 f33686;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4198 f33687;

    public C4657(C4623 c4623, C4198 c4198) {
        this.f33686 = c4623;
        this.f33687 = c4198;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean z;
        C4623 c4623 = this.f33686;
        synchronized (c4623) {
            z = c4623.f33571;
        }
        if (z) {
            this.f33687.mo20549();
        } else {
            this.f33686.f33574.add(this.f33687);
        }
    }
}
