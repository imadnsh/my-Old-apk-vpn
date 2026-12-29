package com.ironsource;

import org.json.JSONObject;

/* renamed from: com.ironsource.r4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5268r4 {

    /* renamed from: a */
    public static final String f37164a = "SSA_CORE.SDKController.runFunction";

    /* renamed from: a */
    public static String m23542a(C5287s4 c5287s4) {
        return String.format("%1$s('%2$s%3$s'%4$s)", f37164a, c5287s4.m23663b(), m23543a(c5287s4.m23664c()), m23544b(c5287s4));
    }

    /* renamed from: b */
    private static String m23544b(C5287s4 c5287s4) {
        return (c5287s4.m23665d() == null || c5287s4.m23662a() == null) ? "" : String.format(", '%1$s', '%2$s'", c5287s4.m23665d(), c5287s4.m23662a());
    }

    /* renamed from: a */
    private static String m23543a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            return jSONObject.toString();
        }
        return "";
    }
}
