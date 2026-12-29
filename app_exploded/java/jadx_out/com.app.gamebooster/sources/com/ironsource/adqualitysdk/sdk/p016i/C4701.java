package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.丶 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4701 implements InterfaceC4750 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4668 f33816;

    public C4701(C4668 c4668) {
        this.f33816 = c4668;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4750
    /* renamed from: ﾒ */
    public final void mo20743(String str) {
        C4668 c4668 = this.f33816;
        c4668.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            c4668.f33720 = IronSourceNetworkBridge.jsonObjectInit(str);
        } catch (JSONException unused) {
        }
    }
}
