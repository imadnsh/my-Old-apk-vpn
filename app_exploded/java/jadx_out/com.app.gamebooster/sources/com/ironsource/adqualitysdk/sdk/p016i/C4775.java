package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﯾ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4775 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ KeyEvent.Callback f34194;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34195;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34196;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34197;

    public C4775(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, KeyEvent.Callback callback) {
        this.f34197 = interfaceC4237;
        this.f34196 = jSONObject;
        this.f34195 = view;
        this.f34194 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34197.mo20475(this.f34196, this.f34195, this.f34194);
    }
}
