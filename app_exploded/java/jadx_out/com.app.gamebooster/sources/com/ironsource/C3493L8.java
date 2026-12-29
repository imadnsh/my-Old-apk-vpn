package com.ironsource;

import android.util.Base64;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5607h;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.L8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3493L8 implements InterfaceC3671V7 {
    @Override // com.ironsource.InterfaceC3671V7
    /* renamed from: a */
    public String mo18946a(Map<String, Object> map) {
        try {
            return C5607h.f39797q + Base64.encodeToString(IronSourceNetworkBridge.jsonObjectInit().put(C3597R5.f29674R, C3597R5.f29675S).put("data", new JSONObject(map)).toString().getBytes(), 2);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
            return "";
        }
    }
}
