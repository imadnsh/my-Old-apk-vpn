package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import java.util.Set;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.亠 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4706 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ String f33822;

    /* renamed from: ｋ */
    public final /* synthetic */ ISAdQualityInitError f33823;

    /* renamed from: ﾇ */
    public final /* synthetic */ Set f33824;

    public C4706(Set set, ISAdQualityInitError iSAdQualityInitError, String str) {
        this.f33824 = set;
        this.f33823 = iSAdQualityInitError;
        this.f33822 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        for (ISAdQualityInitListener iSAdQualityInitListener : this.f33824) {
            if (iSAdQualityInitListener != null) {
                iSAdQualityInitListener.adQualitySdkInitFailed(this.f33823, this.f33822);
            }
        }
        this.f33824.clear();
    }
}
