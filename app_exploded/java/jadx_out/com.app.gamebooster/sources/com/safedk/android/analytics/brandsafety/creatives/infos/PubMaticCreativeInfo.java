package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41158C)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PubMaticCreativeInfo extends CreativeInfo {

    /* renamed from: E */
    private String f40284E;

    /* renamed from: a */
    private String f40285a;

    public PubMaticCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, BrandSafetyEvent.AdFormatType adFormatType, String placementId, String sdkVersion, String eventId) {
        super(adType, C5666h.f41161F, id, creativeId, null, null, null, sdkVersion);
        this.f40284E = null;
        this.f40204K = placementId;
        m26332a(adFormatType);
        m26387h(eventId);
    }

    /* renamed from: as */
    public String m26442as() {
        return this.f40285a;
    }

    /* renamed from: d */
    public void m26444d(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) {
                sb.append(",");
            }
        }
        this.f40285a = sb.toString();
    }

    /* renamed from: at */
    public String m26443at() {
        return this.f40284E;
    }

    /* renamed from: a */
    public void m26441a(String str) {
        this.f40284E = str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40285a)) {
            mo25502i.put("allMediaUrls", this.f40285a);
        }
        if (!TextUtils.isEmpty(this.f40284E)) {
            mo25502i.put("innerImpressionUrl", this.f40284E);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40285a = jSONObject.optString("allMediaUrls", "");
            this.f40284E = jSONObject.optString("innerImpressionUrl", "");
        }
    }
}
