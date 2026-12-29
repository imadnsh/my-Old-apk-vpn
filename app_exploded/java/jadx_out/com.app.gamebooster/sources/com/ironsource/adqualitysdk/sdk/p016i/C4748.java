package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﭠ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4748 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ KeyEvent.Callback f34088;

    /* renamed from: ﻐ */
    public final /* synthetic */ C3798L0 f34089;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34090;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34091;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34092;

    public C4748(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, C3798L0 c3798l0, KeyEvent.Callback callback) {
        this.f34092 = interfaceC4237;
        this.f34091 = jSONObject;
        this.f34090 = view;
        this.f34089 = c3798l0;
        this.f34088 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34092.mo20508(this.f34091, this.f34090, this.f34089, this.f34088);
    }
}
