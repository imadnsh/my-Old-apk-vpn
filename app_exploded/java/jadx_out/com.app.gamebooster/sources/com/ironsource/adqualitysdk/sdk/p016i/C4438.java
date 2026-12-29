package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.os.Bundle;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᔬ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4438 extends AbstractC4362 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4382 f32846;

    public C4438(C4382 c4382) {
        this.f32846 = c4382;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f32846.f32676.removeCallbacksAndMessages(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f32846.f32676.removeCallbacksAndMessages(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C4382 c4382 = this.f32846;
        c4382.f32676.postDelayed(new C4396(c4382, activity), 500L);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C4382 c4382 = this.f32846;
        if (c4382.f32678) {
            c4382.f32678 = false;
            c4382.f32677.mo20696(activity);
        }
        c4382.f32676.removeCallbacksAndMessages(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f32846.f32676.removeCallbacksAndMessages(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f32846.f32676.removeCallbacksAndMessages(null);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4362, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f32846.f32676.removeCallbacksAndMessages(null);
    }
}
