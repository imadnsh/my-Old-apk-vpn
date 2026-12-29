package com.ironsource.adqualitysdk.sdk.p016i;

import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.爫 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4713 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4693 f33917;

    /* renamed from: ｋ */
    public final /* synthetic */ C3916 f33918;

    /* renamed from: ﾇ */
    public final /* synthetic */ JSONObject f33919;

    public C4713(C4693 c4693, JSONObject jSONObject, C3916 c3916) {
        this.f33917 = c4693;
        this.f33919 = jSONObject;
        this.f33918 = c3916;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        String m20976 = C4693.m20976(this.f33917, this.f33919);
        ViewOnLayoutChangeListenerC3864m1 viewOnLayoutChangeListenerC3864m1 = (ViewOnLayoutChangeListenerC3864m1) this.f33917.f33790.get(m20976);
        if (viewOnLayoutChangeListenerC3864m1 == null) {
            viewOnLayoutChangeListenerC3864m1 = new ViewOnLayoutChangeListenerC3864m1(this.f33919);
            this.f33917.f33790.put(m20976, viewOnLayoutChangeListenerC3864m1);
        } else {
            viewOnLayoutChangeListenerC3864m1.m20531(this.f33919);
        }
        viewOnLayoutChangeListenerC3864m1.f33781 = this.f33918;
    }
}
