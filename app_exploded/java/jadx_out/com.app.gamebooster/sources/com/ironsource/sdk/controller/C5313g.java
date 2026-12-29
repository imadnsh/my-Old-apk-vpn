package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.C3327C4;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.sdk.controller.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C5313g {

    /* renamed from: c */
    private static final String f37480c = "com.ironsource.sdk.controller.g";

    /* renamed from: d */
    private static final String f37481d = "functionName";

    /* renamed from: e */
    private static final String f37482e = "params";

    /* renamed from: f */
    private static final String f37483f = "hash";

    /* renamed from: a */
    private final C5308b f37484a;

    /* renamed from: b */
    private final C5325s f37485b;

    public C5313g(C5308b c5308b, C5325s c5325s) {
        this.f37484a = c5308b;
        this.f37485b = c5325s;
    }

    /* renamed from: a */
    private void m23873a(Exception exc) {
        if (!(exc instanceof NoSuchMethodException)) {
            m23874a(exc.getLocalizedMessage());
            return;
        }
        IronLog.INTERNAL.error(exc.toString());
        Logger.m24169i(f37480c, "messageHandler failed with exception " + exc.getMessage());
    }

    /* renamed from: b */
    private void m23876b(String str, String str2, String str3) {
        this.f37484a.m23769a(m23872a(str, str2, str3));
    }

    @JavascriptInterface
    public void messageHandler(String str, String str2, String str3) {
        try {
            Logger.m24169i(f37480c, "messageHandler(" + str + " " + str3 + ")");
            if (this.f37485b.m23913a(str, str2, str3)) {
                m23875a(str, str2);
            } else {
                m23876b(str, str2, str3);
            }
        } catch (Exception e) {
            m23873a(e);
        }
    }

    /* renamed from: a */
    private void m23875a(String str, String str2) throws Exception {
        this.f37484a.m23770a(str, str2);
    }

    /* renamed from: a */
    private void m23874a(String str) {
        this.f37484a.m23771b(str);
    }

    /* renamed from: a */
    private String m23872a(String str, String str2, String str3) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("functionName", SDKUtils.encodeString(str));
            jsonObjectInit.put("params", SDKUtils.encodeString(str2));
            jsonObjectInit.put(f37483f, SDKUtils.encodeString(str3));
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        return jsonObjectInit.toString();
    }
}
