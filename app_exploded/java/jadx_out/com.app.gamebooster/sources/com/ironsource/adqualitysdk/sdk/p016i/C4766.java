package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.os.Bundle;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﮌ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4766 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4733 f34173;

    /* renamed from: ｋ */
    public final /* synthetic */ Bundle f34174;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f34175;

    public C4766(C4733 c4733, Activity activity, Bundle bundle) {
        this.f34173 = c4733;
        this.f34175 = activity;
        this.f34174 = bundle;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (C4733.m21002(this.f34173, this.f34175)) {
            this.f34173.f34044.getClass();
            Bundle bundle = this.f34174;
            if (bundle != null) {
                bundle.putBoolean(C4733.f34036, this.f34173.f34042);
            }
            this.f34173.f34040 = true;
        }
    }
}
