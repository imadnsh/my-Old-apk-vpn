package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.ViewGroup;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ḽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4591 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ ViewOnLayoutChangeListenerC4602 f33484;

    /* renamed from: ｋ */
    public final /* synthetic */ C4594 f33485;

    /* renamed from: ﾇ */
    public final /* synthetic */ ViewGroup f33486;

    public C4591(ViewGroup viewGroup, C4594 c4594, ViewOnLayoutChangeListenerC4602 viewOnLayoutChangeListenerC4602) {
        this.f33486 = viewGroup;
        this.f33485 = c4594;
        this.f33484 = viewOnLayoutChangeListenerC4602;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f33486.addView(this.f33485, new ViewGroup.LayoutParams(-1, -1));
        this.f33486.removeOnLayoutChangeListener(this.f33484);
        this.f33486.addOnLayoutChangeListener(this.f33484);
    }
}
