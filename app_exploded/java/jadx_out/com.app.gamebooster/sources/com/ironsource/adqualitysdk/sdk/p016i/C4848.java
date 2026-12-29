package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｋ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4848 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4733 f34362;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f34363;

    public C4848(C4733 c4733, Activity activity) {
        this.f34362 = c4733;
        this.f34363 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (C4733.m21002(this.f34362, this.f34363)) {
            AbstractC3865n.m20536(new C4884(this));
            C4733 c4733 = this.f34362;
            if (c4733.f34041 && c4733.f34042 && this.f34363.isFinishing()) {
                C4733 c47332 = this.f34362;
                c47332.m20631(this.f34363);
                c47332.f34042 = false;
            }
        }
    }
}
