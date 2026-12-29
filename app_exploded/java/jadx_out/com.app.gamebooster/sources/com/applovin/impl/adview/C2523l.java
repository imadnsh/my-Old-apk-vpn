package com.applovin.impl.adview;

import android.webkit.WebSettings;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.adview.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C2523l {

    /* renamed from: a */
    private final JSONObject f23315a;

    public C2523l(JSONObject jSONObject) {
        this.f23315a = jSONObject;
    }

    /* renamed from: a */
    public Integer m11780a() {
        String string = JsonUtils.getString(this.f23315a, "mixed_content_mode", null);
        if (StringUtils.isValidString(string)) {
            if ("always_allow".equalsIgnoreCase(string)) {
                return 0;
            }
            if ("never_allow".equalsIgnoreCase(string)) {
                return 1;
            }
            if ("compatibility_mode".equalsIgnoreCase(string)) {
                return 2;
            }
        }
        return null;
    }

    /* renamed from: b */
    public WebSettings.PluginState m11781b() {
        String string = JsonUtils.getString(this.f23315a, "plugin_state", null);
        if (StringUtils.isValidString(string)) {
            if ("on".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON;
            }
            if ("on_demand".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON_DEMAND;
            }
            if ("off".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.OFF;
            }
        }
        return null;
    }

    /* renamed from: c */
    public Boolean m11782c() {
        return JsonUtils.getBoolean(this.f23315a, "geolocation_enabled", null);
    }

    /* renamed from: d */
    public Boolean m11783d() {
        return JsonUtils.getBoolean(this.f23315a, "allow_content_access", null);
    }

    /* renamed from: e */
    public Boolean m11784e() {
        return JsonUtils.getBoolean(this.f23315a, "allow_file_access", null);
    }

    /* renamed from: f */
    public Boolean m11785f() {
        return JsonUtils.getBoolean(this.f23315a, "allow_file_access_from_file_urls", null);
    }

    /* renamed from: g */
    public Boolean m11786g() {
        return JsonUtils.getBoolean(this.f23315a, "allow_universal_access_from_file_urls", null);
    }

    /* renamed from: h */
    public Boolean m11787h() {
        return JsonUtils.getBoolean(this.f23315a, "display_zoom_controls", null);
    }

    /* renamed from: i */
    public Boolean m11788i() {
        return JsonUtils.getBoolean(this.f23315a, "load_with_overview_mode", null);
    }

    /* renamed from: j */
    public Boolean m11789j() {
        return JsonUtils.getBoolean(this.f23315a, "need_initial_focus", null);
    }

    /* renamed from: k */
    public Boolean m11790k() {
        return JsonUtils.getBoolean(this.f23315a, "offscreen_pre_raster", null);
    }

    /* renamed from: l */
    public Boolean m11791l() {
        return JsonUtils.getBoolean(this.f23315a, "save_form_data", null);
    }

    /* renamed from: m */
    public Boolean m11792m() {
        return JsonUtils.getBoolean(this.f23315a, "algorithmic_darkening_allowed", null);
    }

    /* renamed from: n */
    public Boolean m11793n() {
        return JsonUtils.getBoolean(this.f23315a, "block_network_image", null);
    }

    /* renamed from: o */
    public Boolean m11794o() {
        return JsonUtils.getBoolean(this.f23315a, "loads_images_automatically", null);
    }

    /* renamed from: p */
    public Boolean m11795p() {
        return JsonUtils.getBoolean(this.f23315a, "use_built_in_zoom_controls", null);
    }

    /* renamed from: q */
    public Boolean m11796q() {
        return JsonUtils.getBoolean(this.f23315a, "use_wide_view_port", null);
    }
}
