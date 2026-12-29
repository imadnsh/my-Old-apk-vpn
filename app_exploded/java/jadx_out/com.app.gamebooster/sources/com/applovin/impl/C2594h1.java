package com.applovin.impl;

import com.adjust.sdk.Constants;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.h1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2594h1 {

    /* renamed from: a */
    private final JSONObject f24233a;

    public C2594h1(JSONObject jSONObject) {
        this.f24233a = jSONObject;
    }

    /* renamed from: a */
    public Integer m12471a() {
        return JsonUtils.getInteger(this.f24233a, "dark_mode_toolbar_color", null);
    }

    /* renamed from: b */
    public String m12472b() {
        return JsonUtils.getString(this.f24233a, "digital_asset_link_url", null);
    }

    /* renamed from: c */
    public Boolean m12473c() {
        return JsonUtils.getBoolean(this.f24233a, "instant_apps_enabled", null);
    }

    /* renamed from: d */
    public String m12474d() {
        return JsonUtils.getString(this.f24233a, Constants.REFERRER, null);
    }

    /* renamed from: e */
    public Integer m12475e() {
        return JsonUtils.getInteger(this.f24233a, "session_url_relation", null);
    }

    /* renamed from: f */
    public Integer m12476f() {
        return JsonUtils.getInteger(this.f24233a, "share_state", null);
    }

    /* renamed from: g */
    public Boolean m12477g() {
        return JsonUtils.getBoolean(this.f24233a, "should_show_title", null);
    }

    /* renamed from: h */
    public Integer m12478h() {
        return JsonUtils.getInteger(this.f24233a, "toolbar_color", null);
    }

    /* renamed from: i */
    public Boolean m12479i() {
        return JsonUtils.getBoolean(this.f24233a, "url_bar_hiding_enabled", null);
    }
}
