package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﹰ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4781 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ KeyEvent.Callback f34203;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34204;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34205;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34206;

    public C4781(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, KeyEvent.Callback callback) {
        this.f34206 = interfaceC4237;
        this.f34205 = jSONObject;
        this.f34204 = view;
        this.f34203 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34206.mo20477(this.f34205, this.f34204, this.f34203);
    }
}
