package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﯦ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4771 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ KeyEvent.Callback f34183;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34184;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34185;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34186;

    public C4771(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, KeyEvent.Callback callback) {
        this.f34186 = interfaceC4237;
        this.f34185 = jSONObject;
        this.f34184 = view;
        this.f34183 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34186.mo20511(this.f34185, this.f34184, this.f34183);
    }
}
