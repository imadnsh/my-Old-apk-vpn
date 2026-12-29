package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41162a)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class AppLovinCreativeInfo extends CreativeInfo {

    /* renamed from: E */
    private static final String f40133E = "is_js_tag_ad";

    /* renamed from: a */
    private static final String f40134a = "AppLovinCreativeInfo";
    private static final long serialVersionUID = 0;

    /* renamed from: Y */
    private boolean f40135Y;

    public AppLovinCreativeInfo() {
        this.f40135Y = false;
    }

    public AppLovinCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, String clickUrl, String videoUrl, BrandSafetyEvent.AdFormatType adFormatType, String placementId, String sdkVersion, String downstreamStruct, String dspName, String eventId, String appPackageName, boolean isPlayable, boolean isJsTagAd) {
        super(adType, C5666h.f41162a, id, creativeId, clickUrl, videoUrl, downstreamStruct, sdkVersion);
        this.f40135Y = false;
        this.f40204K = placementId;
        m26332a(adFormatType);
        this.f40236ar = dspName;
        this.f40211W = isPlayable;
        if (m26402p() == null && appPackageName != null) {
            m26405q(appPackageName);
        }
        m26387h(eventId);
        this.f40135Y = isJsTagAd;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: a */
    public boolean mo26289a() {
        return TextUtils.isEmpty(m26315N()) || TextUtils.isEmpty(m26314M());
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle mo26290b = super.mo26290b();
        if (this.f40135Y) {
            mo26290b.putBoolean(f40133E, true);
            Logger.m26788d(f40134a, f40133E, " field is ", Boolean.valueOf(this.f40135Y));
        }
        return mo26290b;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        mo25502i.put("isJsTagAd", this.f40135Y);
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40135Y = jSONObject.optBoolean("isJsTagAd", false);
        }
    }
}
