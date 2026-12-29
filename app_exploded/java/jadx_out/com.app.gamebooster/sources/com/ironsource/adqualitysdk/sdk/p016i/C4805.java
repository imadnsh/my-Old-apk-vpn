package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﺗ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4805 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ KeyEvent.Callback f34263;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34264;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34265;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34266;

    public C4805(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, KeyEvent.Callback callback) {
        this.f34266 = interfaceC4237;
        this.f34265 = jSONObject;
        this.f34264 = view;
        this.f34263 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34266.mo20505(this.f34265, this.f34264, this.f34263);
    }
}
