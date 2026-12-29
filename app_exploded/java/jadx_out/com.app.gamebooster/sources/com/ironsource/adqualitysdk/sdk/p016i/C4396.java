package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᓙ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4396 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4382 f32714;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f32715;

    public C4396(C4382 c4382, Activity activity) {
        this.f32714 = c4382;
        this.f32715 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4382 c4382 = this.f32714;
        c4382.f32678 = true;
        InterfaceC4216 interfaceC4216 = c4382.f32677;
        if (interfaceC4216 != null) {
            interfaceC4216.mo20697(this.f32715);
        }
    }
}
