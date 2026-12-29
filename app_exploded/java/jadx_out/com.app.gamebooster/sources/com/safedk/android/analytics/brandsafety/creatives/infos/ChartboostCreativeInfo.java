package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41164c)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ChartboostCreativeInfo extends CreativeInfo {

    /* renamed from: a */
    private static final String f40138a = "advertised_content";
    private static final long serialVersionUID = 0;

    /* renamed from: E */
    private String f40139E;

    public ChartboostCreativeInfo() {
    }

    public ChartboostCreativeInfo(BrandSafetyUtils.AdType adType, String sdk, String sdkVersion) {
        super(adType, sdk, null, null, null, null, null, sdkVersion);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle mo26290b = super.mo26290b();
        if (!TextUtils.isEmpty(this.f40139E)) {
            mo26290b.putString(f40138a, this.f40139E);
        }
        return mo26290b;
    }

    /* renamed from: a */
    public void m26292a(String str) {
        this.f40139E = str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40139E)) {
            mo25502i.put("advertisedContent", this.f40139E);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40139E = jSONObject.optString("advertisedContent", "");
        }
    }
}
