package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41157B)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class BidMachineCreativeInfo extends CreativeInfo {

    /* renamed from: a */
    private static final String f40136a = "advertised_content";
    private static final long serialVersionUID = 0;

    /* renamed from: E */
    private String f40137E;

    public BidMachineCreativeInfo() {
    }

    public BidMachineCreativeInfo(BrandSafetyUtils.AdType adType, String sdk, String id, String sdkVersion, String placementId, String eventId) {
        super(adType, sdk, id, null, null, null, null, sdkVersion);
        this.f40204K = placementId;
        m26387h(eventId);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle mo26290b = super.mo26290b();
        if (!TextUtils.isEmpty(this.f40137E)) {
            mo26290b.putString(f40136a, this.f40137E);
        }
        return mo26290b;
    }

    /* renamed from: a */
    public void m26291a(String str) {
        this.f40137E = str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40137E)) {
            mo25502i.put("advertisedContent", this.f40137E);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40137E = jSONObject.optString("advertisedContent", "");
        }
    }
}
