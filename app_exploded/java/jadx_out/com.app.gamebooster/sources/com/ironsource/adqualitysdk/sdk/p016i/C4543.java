package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.content.Intent;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵇ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4543 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4535 f33295;

    /* renamed from: ｋ */
    public final /* synthetic */ Context f33296;

    /* renamed from: ﾇ */
    public final /* synthetic */ Intent f33297;

    public C4543(C4535 c4535, Intent intent, Context context) {
        this.f33295 = c4535;
        this.f33297 = intent;
        this.f33296 = context;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        try {
            if (this.f33297.getAction().equals(StringFog.decrypt("Nq4657lckXc5pSq7tVqbN3mDEduYcLYNHpYXwY9qthEWjhnQ\n", "V8BeldY19Vk=\n"))) {
                String str = C4535.f33281;
                AbstractC4050.m20625(str, StringFog.decrypt("5QiAg4Tst07IApqajv2oB90EgI3L/bQPxQqR\n", "q2309Oue3G4=\n"));
                if (this.f33297.getBooleanExtra(StringFog.decrypt("QrurgxeN+FxYvZ6FDZo=\n", "LNTo7HnjnT8=\n"), false)) {
                    AbstractC4050.m20625(str, StringFog.decrypt("KeHV1ssLpxsT5pDKy1ijVA/ikMfBQrpeHv3Z0sdYrQ==\n", "fYmwpK4s1Ds=\n"));
                    AbstractC3865n.m20532(new C4585(this));
                } else if (C4535.m20881(this.f33295, this.f33296)) {
                    AbstractC3865n.m20532(new C4566(this));
                } else {
                    AbstractC3865n.m20532(new C4558(this));
                }
            }
        } catch (Exception e) {
            AbstractC4831.m21035(C4535.f33281, StringFog.decrypt("qmrXWRdeervPd8tkAB12vJl9\n", "7xilNmV+E9U=\n"), (Throwable) e, false);
        }
    }
}
