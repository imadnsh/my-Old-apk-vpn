package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ῖ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4642 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4623 f33640;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4211 f33641;

    public C4642(C4623 c4623, C4211 c4211) {
        this.f33640 = c4623;
        this.f33641 = c4211;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        boolean z;
        C4623 c4623 = this.f33640;
        c4623.f33575 = this.f33641;
        synchronized (c4623) {
            z = c4623.f33571;
        }
        if (z) {
            this.f33641.mo20549();
        }
    }
}
