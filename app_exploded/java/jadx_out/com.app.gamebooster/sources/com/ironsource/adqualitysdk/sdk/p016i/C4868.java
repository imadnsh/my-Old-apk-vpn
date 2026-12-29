package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.UUID;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｱ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4868 {

    /* renamed from: ﾇ */
    public final String f34393;

    /* renamed from: ﾒ */
    public final JSONObject f34394;

    public C4868(JSONObject jSONObject) {
        String uuid = UUID.randomUUID().toString();
        this.f34394 = jSONObject;
        this.f34393 = uuid;
    }

    /* renamed from: ﾒ */
    public final JSONObject m21075() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        jsonObjectInit.put(StringFog.decrypt("okzdN3/e4DA=\n", "0iOuQzu/lFE=\n"), this.f34394);
        jsonObjectInit.put(StringFog.decrypt("dSjoRA==\n", "AF2BIC4SWeE=\n"), this.f34393);
        return jsonObjectInit;
    }

    public C4868(String str, JSONObject jSONObject) {
        this.f34394 = jSONObject;
        this.f34393 = str;
    }
}
