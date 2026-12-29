package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41177p)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class FyberCreativeInfo extends CreativeInfo {

    /* renamed from: Y */
    private static final String f40256Y = "FyberCreativeInfo";

    /* renamed from: aa */
    private static final String f40257aa = "alternative_click_url";

    /* renamed from: ac */
    private static final List<String> f40258ac = Arrays.asList("www.serveroute.com/log_string", "column=", "line=", "ad_exchange=inneractive&mraid_version=");
    private static final long serialVersionUID = 0;

    /* renamed from: ag */
    private String f40259ag;

    /* renamed from: b_ */
    private String f40260b_;

    public FyberCreativeInfo() {
    }

    public FyberCreativeInfo(String id, String creativeId, String campaignId, String clickUrl, String videoUrl, BrandSafetyEvent.AdFormatType adFormat, BrandSafetyUtils.AdType adType, String spotId, String sdkVersion, String adNetwork, String adDomain, String alternativeClickUrl, String eventId) {
        super(adType, C5666h.f41177p, id, creativeId, clickUrl, videoUrl, "", sdkVersion);
        this.f40204K = spotId;
        Logger.m26788d(f40256Y, "FyberCreativeInfo ctor started");
        m26332a(adFormat);
        this.f40260b_ = campaignId;
        this.f40236ar = adNetwork;
        this.f40223aX = adDomain;
        this.f40259ag = alternativeClickUrl;
        m26387h(eventId);
    }

    /* renamed from: as */
    public String m26424as() {
        return this.f40260b_;
    }

    /* renamed from: at */
    public String m26425at() {
        return this.f40259ag;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: a */
    public boolean mo26289a() {
        return false;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle mo26290b = super.mo26290b();
        if (!TextUtils.isEmpty(this.f40260b_)) {
            mo26290b.putString("campaign_id", this.f40260b_);
        }
        if (!TextUtils.isEmpty(this.f40259ag)) {
            mo26290b.putString(f40257aa, this.f40259ag);
        }
        return mo26290b;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0016 A[SYNTHETIC] */
    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo26366b(java.util.List<java.lang.String> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "FyberCreativeInfo"
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.String r3 = "classifyPrefetchUrl started, urlList="
            r4 = 0
            r2[r4] = r3
            r3 = 1
            r2[r3] = r8
            com.safedk.android.utils.Logger.m26788d(r0, r2)
            if (r8 == 0) goto L5e
            java.util.Iterator r8 = r8.iterator()
        L16:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r8.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = m26293D(r0)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L5d
            boolean r2 = r7.mo26288b(r0)
            if (r2 == 0) goto L39
            r7.m26420y(r0)
        L37:
            r2 = 1
            goto L4e
        L39:
            boolean r2 = r7.mo26415v(r0)
            if (r2 == 0) goto L4d
            java.lang.String r2 = r7.m26314M()
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L4d
            r7.m26418x(r0)
            goto L37
        L4d:
            r2 = 0
        L4e:
            if (r2 != 0) goto L5d
            java.lang.String r2 = "FyberCreativeInfo"
            java.lang.Object[] r5 = new java.lang.Object[r1]
            java.lang.String r6 = "classifyPrefetchUrl url is unclassified and will be dropped : "
            r5[r4] = r6
            r5[r3] = r0
            com.safedk.android.utils.Logger.m26788d(r2, r5)
        L5d:
            goto L16
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.infos.FyberCreativeInfo.mo26366b(java.util.List):void");
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40260b_)) {
            mo25502i.put("campaignId", this.f40260b_);
        }
        if (!TextUtils.isEmpty(this.f40259ag)) {
            mo25502i.put("alternativeClickUrl", this.f40259ag);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40260b_ = jSONObject.optString("campaignId", "");
            this.f40259ag = jSONObject.optString("alternativeClickUrl", "");
        }
    }
}
