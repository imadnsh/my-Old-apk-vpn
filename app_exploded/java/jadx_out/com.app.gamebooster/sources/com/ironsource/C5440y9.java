package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.y9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5440y9 {

    /* renamed from: a */
    public static final C5440y9 f38286a = new C5440y9();

    private C5440y9() {
    }

    /* renamed from: a */
    public static final JSONObject m24804a() {
        new C5198na().m23135b(ContextProvider.getInstance().getApplicationContext());
        String jSONObject = new C5422x9().m24684a().toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        C5203nf.m23165c(jSONObject);
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put("data", C4936ca.m21309e(C3292A5.m17585b().m17587c(), jSONObject));
        AbstractC10379bz0.m10862n(put);
        return put;
    }
}
