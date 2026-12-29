package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MintegralCreativeInfo extends CreativeInfo {

    /* renamed from: aa */
    private static final String f40272aa = "MintegralCreativeInfo";
    private static final long serialVersionUID = 0;

    /* renamed from: Z */
    private String f40273Z;

    public MintegralCreativeInfo() {
        this.f40273Z = null;
    }

    public MintegralCreativeInfo(String id, BrandSafetyUtils.AdType adType, String creativeId, String clickUrl, String videoUrl, String imageUrl, BrandSafetyEvent.AdFormatType adFormat, String placementId, String sdkVersion, String downstreamStruct, boolean playableAd, String packageName) {
        super(adType, C5666h.f41176o, id, creativeId, clickUrl, videoUrl, downstreamStruct, sdkVersion);
        this.f40273Z = null;
        m26332a(adFormat);
        this.f40204K = placementId;
        this.f40205M = packageName;
        this.f40211W = playableAd;
        m26420y(imageUrl);
    }

    /* renamed from: as */
    public String m26433as() {
        return this.f40273Z;
    }

    /* renamed from: a */
    public void m26432a(String str) {
        this.f40273Z = str;
        m26413u("k=" + str);
    }

    /* renamed from: b */
    public void m26434b(String str, Set<String> set) {
        m26338a(str, set);
        m26374d();
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40273Z)) {
            mo25502i.put("k", this.f40273Z);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40273Z = jSONObject.optString("k", "");
        }
    }
}
