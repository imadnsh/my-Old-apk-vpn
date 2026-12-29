package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﮇ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4761 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4623 f34165;

    public C4761(C4623 c4623) {
        this.f34165 = c4623;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4592 c4592;
        C4623 c4623 = this.f34165;
        synchronized (c4623) {
            c4592 = c4623.f33581;
        }
        if (!c4592.f33489.m20883()) {
            C4691 c4691 = this.f34165.f33572.f32180.f31591.f34400;
            c4691.m20975(c4691.f33788, ISAdQualityInitError.NO_NETWORK_CONNECTION, StringFog.decrypt("L5z329OSUxETmPfW2YhKGwKHvtrY\n", "YfPXtbbmJH4=\n"));
            return;
        }
        if (this.f34165.mo20908()) {
            return;
        }
        C4691 c46912 = this.f34165.f33572.f32180.f31591.f34400;
        c46912.m20975(c46912.f33788, ISAdQualityInitError.CONFIG_LOAD_TIMEOUT, StringFog.decrypt("S4ZcAKsVhkVroWREqSSsCWG6cwKTB8dFbbR5RI4JikxtoGk=\n", "AtUdZPpg5yk=\n"));
    }
}
