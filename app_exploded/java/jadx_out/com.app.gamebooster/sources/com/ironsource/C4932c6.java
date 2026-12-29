package com.ironsource;

import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.c6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4932c6 {

    /* renamed from: a */
    private final JSONObject f34600a;

    public C4932c6(JSONObject jSONObject) {
        this.f34600a = jSONObject;
    }

    /* renamed from: a */
    public final Boolean m21293a(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        JSONObject jSONObject = this.f34600a;
        Object opt = jSONObject != null ? jSONObject.opt(str) : null;
        if (opt instanceof Boolean) {
            return (Boolean) opt;
        }
        return null;
    }

    /* renamed from: b */
    public final Integer m21294b(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        JSONObject jSONObject = this.f34600a;
        Object opt = jSONObject != null ? jSONObject.opt(str) : null;
        if (opt instanceof Integer) {
            return (Integer) opt;
        }
        return null;
    }

    /* renamed from: c */
    public final String m21295c(String str) {
        AbstractC10379bz0.m10865q(str, "key");
        JSONObject jSONObject = this.f34600a;
        Object opt = jSONObject != null ? jSONObject.opt(str) : null;
        if (opt instanceof String) {
            return (String) opt;
        }
        return null;
    }
}
