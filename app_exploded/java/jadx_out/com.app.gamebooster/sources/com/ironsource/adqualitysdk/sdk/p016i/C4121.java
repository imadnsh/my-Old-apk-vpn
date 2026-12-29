package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ү */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4121 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4058 f31868;

    /* renamed from: ｋ */
    public final /* synthetic */ EnumC4132 f31869;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f31870;

    public C4121(C4058 c4058, String str, EnumC4132 enumC4132) {
        this.f31868 = c4058;
        this.f31870 = str;
        this.f31869 = enumC4132;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4123 m20642 = this.f31868.m20642(this.f31870);
        if (m20642 != null) {
            m20642.f31878 = this.f31869;
            m20642.m20658(EnumC4125.f31889);
            C4058.m20640(this.f31868, this.f31870, m20642);
        }
    }
}
