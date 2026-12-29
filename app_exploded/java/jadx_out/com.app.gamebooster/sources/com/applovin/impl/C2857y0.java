package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.C5126m4;
import com.unity3d.ads.BuildConfig;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2857y0 {

    /* renamed from: a */
    private final JSONObject f26318a;

    /* renamed from: com.applovin.impl.y0$a */
    public enum a {
        NEUTRAL,
        POSITIVE,
        NEGATIVE
    }

    private C2857y0(JSONObject jSONObject) {
        this.f26318a = jSONObject;
    }

    /* renamed from: a */
    public static C2857y0 m15696a(JSONObject jSONObject, C2782l c2782l) {
        String string = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject, C5126m4.i.f35925G0, (JSONObject) null), "key", null);
        if ("TOS".equalsIgnoreCase(string) && c2782l.m14717y().m15414h() == null) {
            return null;
        }
        if ("PP".equalsIgnoreCase(string) && c2782l.m14717y().m15412f() == null) {
            return null;
        }
        return new C2857y0(jSONObject);
    }

    /* renamed from: b */
    public String m15698b() {
        return JsonUtils.getString(this.f26318a, "event", null);
    }

    /* renamed from: c */
    public a m15699c() {
        String string = JsonUtils.getString(this.f26318a, "style", null);
        return BuildConfig.FLAVOR.equalsIgnoreCase(string) ? a.POSITIVE : ("destructive".equalsIgnoreCase(string) || "cancel".equalsIgnoreCase(string)) ? a.NEGATIVE : a.NEUTRAL;
    }

    /* renamed from: d */
    public String m15700d() {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f26318a, C5126m4.i.f35925G0, (JSONObject) null);
        return C2782l.m14576a(JsonUtils.getString(jSONObject, "key", ""), JsonUtils.optList(JsonUtils.getJSONArray(jSONObject, "replacements", null), null));
    }

    public String toString() {
        return "ConsentFlowStateAlertAction{title=" + m15700d() + ", destinationStateId=" + m15697a() + ", event=" + m15698b() + "}";
    }

    /* renamed from: a */
    public int m15697a() {
        return JsonUtils.getInt(this.f26318a, "destination_state_id", -1);
    }
}
