package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41183v)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SmaatoCreativeInfo extends CreativeInfo {

    /* renamed from: E */
    private static final String f40286E = "SmaatoCreativeInfo";

    /* renamed from: Y */
    private static final String f40287Y = "iurl";
    private static final long serialVersionUID = 0;

    /* renamed from: Z */
    private String f40288Z;

    /* renamed from: a */
    public boolean f40289a;

    public SmaatoCreativeInfo() {
        this.f40289a = false;
    }

    public SmaatoCreativeInfo(String id, String creativeId, BrandSafetyUtils.AdType adType, BrandSafetyEvent.AdFormatType adFormat, String placementId, String adDomain, String iurl, String downstreamStruct, String sdkVersion, String clickUrl) {
        super(adType, C5666h.f41183v, id, creativeId, clickUrl, null, downstreamStruct, sdkVersion);
        this.f40289a = false;
        m26332a(adFormat);
        this.f40204K = placementId;
        this.f40223aX = adDomain;
        this.f40288Z = iurl;
    }

    /* renamed from: as */
    public String m26445as() {
        return this.f40288Z;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle mo26290b = super.mo26290b();
        if (!TextUtils.isEmpty(this.f40288Z)) {
            mo26290b.putString(f40287Y, this.f40288Z);
        }
        return mo26290b;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40288Z)) {
            mo25502i.put(f40287Y, this.f40288Z);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40288Z = jSONObject.optString(f40287Y, "");
        }
    }
}
