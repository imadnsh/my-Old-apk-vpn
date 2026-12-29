package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᕪ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4457 extends AbstractC4362 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4740 f32874;

    public C4457(C4740 c4740) {
        this.f32874 = c4740;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C4740 c4740 = this.f32874;
        c4740.m21014(AbstractC4760.f34126, C4740.m21003(c4740, activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C4740 c4740 = this.f32874;
        c4740.m21014(AbstractC4760.f34125, C4740.m21003(c4740, activity));
    }
}
