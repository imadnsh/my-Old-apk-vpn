package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᴝ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4509 implements InterfaceC4216 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4490 f33039;

    public C4509(C4490 c4490) {
        this.f33039 = c4490;
    }

    /* renamed from: ﾒ */
    public static JSONObject m20868(C4509 c4509, Activity activity) {
        c4509.getClass();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(StringFog.decrypt("i9pgupM1hw==\n", "6rkU9PJY4oU=\n"), activity.getClass().getName());
            return jsonObjectInit;
        } catch (JSONException unused) {
            AbstractC4050.m20618(StringFog.decrypt("LUShJOg2bYAf\n", "bCrASJFCBOM=\n"), StringFog.decrypt("ovzgHQaeKImD5/wVVN8qmY74+wYNnieMius=\n", "546ScnS+Se0=\n"));
            return jsonObjectInit;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4216
    /* renamed from: ﾇ */
    public final void mo20696(Activity activity) {
        AbstractC3865n.m20533(new C4513(this, activity));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4216
    /* renamed from: ﾒ */
    public final void mo20697(Activity activity) {
        AbstractC3865n.m20533(new C4515(this, activity));
    }
}
