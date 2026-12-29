package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.KeyEvent;
import android.view.View;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ﯩ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4774 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ KeyEvent.Callback f34190;

    /* renamed from: ﻛ */
    public final /* synthetic */ View f34191;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f34192;

    /* renamed from: ﾇ */
    public final /* synthetic */ InterfaceC4237 f34193;

    public C4774(InterfaceC4237 interfaceC4237, JSONObject jSONObject, View view, KeyEvent.Callback callback) {
        this.f34193 = interfaceC4237;
        this.f34192 = jSONObject;
        this.f34191 = view;
        this.f34190 = callback;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f34193.mo20499(this.f34192, this.f34191, this.f34190);
    }
}
