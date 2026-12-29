package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41158C)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class VerveCreativeInfo extends CreativeInfo {

    /* renamed from: a */
    private static final String f40299a = "VerveCreativeInfo";
    private static final long serialVersionUID = 0;

    /* renamed from: E */
    private String f40300E;

    /* renamed from: Y */
    private String f40301Y;

    /* renamed from: Z */
    private String f40302Z;

    public VerveCreativeInfo() {
        this.f40300E = null;
        this.f40301Y = null;
        this.f40302Z = null;
    }

    public VerveCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, BrandSafetyEvent.AdFormatType adFormatType, String placementId, String sdkVersion, String eventId) {
        super(adType, C5666h.f41158C, id, creativeId, null, null, null, sdkVersion);
        this.f40300E = null;
        this.f40301Y = null;
        this.f40302Z = null;
        this.f40204K = placementId;
        m26332a(adFormatType);
        m26387h(eventId);
    }

    /* renamed from: a */
    public void m26458a(String str) {
        this.f40300E = str;
    }

    /* renamed from: as */
    public String m26459as() {
        return this.f40300E;
    }

    /* renamed from: J */
    public void m26456J(String str) {
        this.f40301Y = str;
    }

    /* renamed from: at */
    public String m26460at() {
        return this.f40301Y;
    }

    /* renamed from: K */
    public void m26457K(String str) {
        this.f40302Z = str;
    }

    /* renamed from: au */
    public String m26461au() {
        return this.f40302Z;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40300E)) {
            mo25502i.put("innerDspCreativeId", this.f40300E);
        }
        if (!TextUtils.isEmpty(this.f40301Y)) {
            mo25502i.put("innerImpressionUrl", this.f40301Y);
        }
        if (!TextUtils.isEmpty(this.f40302Z)) {
            mo25502i.put("impIdCrid", this.f40302Z);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40300E = jSONObject.optString("innerDspCreativeId", "");
            this.f40301Y = jSONObject.optString("innerImpressionUrl", "");
            this.f40302Z = jSONObject.optString("impIdCrid", "");
        }
    }
}
