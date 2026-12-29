package com.ironsource.adqualitysdk.sdk.p016i;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ҫ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4117 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4058 f31857;

    /* renamed from: ｋ */
    public final /* synthetic */ EnumC4132 f31858;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f31859;

    public C4117(C4058 c4058, String str, EnumC4132 enumC4132) {
        this.f31857 = c4058;
        this.f31859 = str;
        this.f31858 = enumC4132;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4123 m20642 = this.f31857.m20642(this.f31859);
        if (m20642 != null) {
            EnumC4125 enumC4125 = m20642.f31879;
            if (enumC4125 == EnumC4125.f31893 || enumC4125 == EnumC4125.f31892 || enumC4125 == EnumC4125.f31894) {
                m20642.f31878 = this.f31858;
                m20642.m20658(EnumC4125.f31889);
                C4058.m20640(this.f31857, this.f31859, m20642);
            }
        }
    }
}
