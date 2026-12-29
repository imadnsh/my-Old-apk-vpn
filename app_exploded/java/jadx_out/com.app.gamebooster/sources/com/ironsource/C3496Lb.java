package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Lb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3496Lb {

    /* renamed from: a */
    public static final C3496Lb f28889a = new C3496Lb();

    /* renamed from: b */
    private static final String f28890b = "onDestroy";

    /* renamed from: c */
    private static final String f28891c = "onActivityRecreated";

    private C3496Lb() {
    }

    /* renamed from: a */
    public static final String m18955a(String str, boolean z) {
        String jSONObject = f28889a.m18956b(f28890b, str).put(C5126m4.i.f35985q, true).put(C5126m4.i.f35989s, z).toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }

    /* renamed from: b */
    private final JSONObject m18956b(String str, String str2) {
        JSONObject put = IronSourceNetworkBridge.jsonObjectInit().put(C5126m4.i.f35983p, SDKUtils.encodeString(str));
        if (str2 != null && str2.length() != 0) {
            put.put(C5126m4.i.f35977m, SDKUtils.encodeString(str2));
        }
        AbstractC10379bz0.m10862n(put);
        return put;
    }

    /* renamed from: a */
    public static final String m18954a(String str, String str2) {
        AbstractC10379bz0.m10865q(str2, C5126m4.i.f35987r);
        String jSONObject = f28889a.m18956b(f28891c, str).put(C5126m4.i.f35987r, SDKUtils.encodeString(str2)).toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }
}
