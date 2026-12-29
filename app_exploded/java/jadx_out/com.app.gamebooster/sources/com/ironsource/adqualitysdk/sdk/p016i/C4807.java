package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.os.Bundle;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺙ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4807 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4733 f34267;

    /* renamed from: ｋ */
    public final /* synthetic */ Bundle f34268;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f34269;

    public C4807(C4733 c4733, Activity activity, Bundle bundle) {
        this.f34267 = c4733;
        this.f34269 = activity;
        this.f34268 = bundle;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (C4733.m21002(this.f34267, this.f34269)) {
            this.f34267.f34044.getClass();
            this.f34267.getClass();
            C4733 c4733 = this.f34267;
            c4733.f34041 = false;
            Bundle bundle = this.f34268;
            if (bundle == null) {
                c4733.f34042 = false;
                return;
            }
            c4733.f34042 = bundle.getBoolean(C4733.f34036);
            C4733 c47332 = this.f34267;
            if (c47332.f34042) {
                c47332.f34041 = true;
            }
            c47332.f34039 = true;
        }
    }
}
