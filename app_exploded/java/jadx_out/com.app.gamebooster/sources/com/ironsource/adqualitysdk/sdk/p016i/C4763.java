package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﮉ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4763 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4733 f34169;

    /* renamed from: ﾇ */
    public final /* synthetic */ Activity f34170;

    public C4763(C4733 c4733, Activity activity) {
        this.f34169 = c4733;
        this.f34170 = activity;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        if (C4733.m21002(this.f34169, this.f34170)) {
            this.f34169.f34044.onActivityPaused(this.f34170);
        }
    }
}
