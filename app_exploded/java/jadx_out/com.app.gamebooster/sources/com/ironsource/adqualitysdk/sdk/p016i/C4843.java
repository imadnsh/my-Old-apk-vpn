package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.＿ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4843 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ KeyEvent.Callback f34347;

    /* renamed from: ﻐ */
    public final /* synthetic */ InterfaceC3808Q0 f34348;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34349;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34350;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34351;

    public C4843(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, InterfaceC3808Q0 interfaceC3808Q0, KeyEvent.Callback callback) {
        this.f34351 = interfaceC4237;
        this.f34350 = jSONObject;
        this.f34349 = view;
        this.f34348 = interfaceC3808Q0;
        this.f34347 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34351.mo20510(this.f34350, this.f34349, this.f34348, this.f34347);
    }
}
