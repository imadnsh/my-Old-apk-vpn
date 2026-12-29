package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭴ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4754 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4733 f34098;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f34099;

    public C4754(C4733 c4733, Activity activity) {
        this.f34098 = c4733;
        this.f34099 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (C4733.m21002(this.f34098, this.f34099)) {
            AbstractC3865n.m20536(new C4755(this));
            C4733 c4733 = this.f34098;
            if (c4733.f34041 && !c4733.f34040 && this.f34099.isFinishing()) {
                C4733 c47332 = this.f34098;
                c47332.m20631(this.f34099);
                c47332.f34042 = false;
            }
        }
    }
}
