package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import java.sql.Timestamp;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41165d)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class VungleCreativeInfo extends CreativeInfo {

    /* renamed from: a */
    private static final String f40303a = "vungle_mraid";
    private static final long serialVersionUID = 0;

    /* renamed from: Y */
    private boolean f40304Y;

    public VungleCreativeInfo() {
        this.f40304Y = false;
    }

    public VungleCreativeInfo(BrandSafetyUtils.AdType adType, String id, String creativeId, String clickUrl, String videoUrl, BrandSafetyEvent.AdFormatType adFormat, String placement_id, String sdkVersion, long expiry, String struct) {
        super(adType, C5666h.f41165d, id, creativeId, clickUrl, videoUrl, struct, sdkVersion);
        this.f40304Y = false;
        m26332a(adFormat);
        this.f40204K = placement_id;
        this.f40209R = new Timestamp(expiry);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: a */
    public boolean mo26289a() {
        return TextUtils.isEmpty(m26315N()) || TextUtils.isEmpty(m26314M());
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: v */
    public boolean mo26415v(String str) {
        return super.mo26415v(str);
    }

    /* renamed from: as */
    public boolean m26463as() {
        return this.f40304Y;
    }

    /* renamed from: i */
    public void m26464i(boolean z) {
        this.f40304Y = z;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        mo25502i.put("isLoopingVideo", this.f40304Y);
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40304Y = jSONObject.optBoolean("isLoopingVideo", false);
        }
    }

    /* renamed from: a */
    public VungleCreativeInfo m26462a(VungleCreativeInfo vungleCreativeInfo) {
        this.f40247bd = this.f40247bd || vungleCreativeInfo.f40247bd;
        if (this.f40203J == null) {
            this.f40203J = vungleCreativeInfo.f40203J;
        }
        if (this.f40229ad == null) {
            this.f40229ad = vungleCreativeInfo.f40229ad;
        }
        if (this.f40205M == null) {
            this.f40205M = vungleCreativeInfo.f40205M;
        }
        return this;
    }
}
