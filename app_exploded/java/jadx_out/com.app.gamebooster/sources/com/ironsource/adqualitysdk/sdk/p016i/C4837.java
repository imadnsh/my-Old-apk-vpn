package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﻳ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4837 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ KeyEvent.Callback f34338;

    /* renamed from: ﻐ */
    public final /* synthetic */ InterfaceC3808Q0 f34339;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34340;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34341;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34342;

    public C4837(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, InterfaceC3808Q0 interfaceC3808Q0, KeyEvent.Callback callback) {
        this.f34342 = interfaceC4237;
        this.f34341 = jSONObject;
        this.f34340 = view;
        this.f34339 = interfaceC3808Q0;
        this.f34338 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34342.mo20504(this.f34341, this.f34340, this.f34339, this.f34338);
    }
}
