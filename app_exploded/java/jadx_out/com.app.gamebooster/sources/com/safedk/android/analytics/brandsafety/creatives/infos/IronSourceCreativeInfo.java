package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = C5666h.f41167f)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class IronSourceCreativeInfo extends CreativeInfo {

    /* renamed from: Y */
    private static final String f40266Y = "playableAd";

    /* renamed from: Z */
    private static final String f40267Z = "creativeURL&quot;:&quot;";

    /* renamed from: a */
    private static final String f40268a = "cpvi";
    private static final long serialVersionUID = 0;

    /* renamed from: aa */
    private String f40269aa;

    /* renamed from: ab */
    private String f40270ab;

    /* renamed from: ac */
    private String f40271ac;

    public IronSourceCreativeInfo() {
    }

    public IronSourceCreativeInfo(String id, String creativeId, String clickUrl, String videoUrl, String sdkAdType, String playableAd, BrandSafetyEvent.AdFormatType adFormat, String placementId, String endCardUrl, String sdkVersion, String buyerID) {
        super(BrandSafetyUtils.AdType.INTERSTITIAL, C5666h.f41167f, id, creativeId, clickUrl, videoUrl, sdkAdType, sdkVersion);
        this.f40269aa = playableAd;
        m26420y(this.f40269aa);
        m26332a(adFormat);
        this.f40204K = placementId;
        this.f40270ab = sdkAdType;
        this.f40236ar = buyerID;
        this.f40211W = !TextUtils.isEmpty(playableAd);
        this.f40238at = endCardUrl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0035, code lost:
    
        if (r3.equals(com.safedk.android.analytics.brandsafety.creatives.infos.IronSourceCreativeInfo.f40266Y) == false) goto L21;
     */
    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo26289a() {
        /*
            r7 = this;
            java.lang.String r0 = r7.m26315N()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L19
            java.lang.String r0 = r7.m26314M()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L17
            goto L19
        L17:
            r0 = 0
            goto L1b
        L19:
            r0 = 1
        L1b:
            if (r0 != 0) goto L55
            java.lang.String r3 = r7.f40270ab
            r4 = -1
            int r5 = r3.hashCode()
            r6 = 3060704(0x2eb3e0, float:4.28896E-39)
            if (r5 == r6) goto L38
            r2 = 1967260497(0x75420351, float:2.4594064E32)
            if (r5 == r2) goto L2f
            goto L42
        L2f:
            java.lang.String r2 = "playableAd"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L42
            goto L43
        L38:
            java.lang.String r1 = "cpvi"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L42
            r1 = 0
            goto L43
        L42:
            r1 = -1
        L43:
            switch(r1) {
                case 0: goto L4e;
                case 1: goto L47;
                default: goto L46;
            }
        L46:
            goto L55
        L47:
            java.lang.String r0 = r7.f40269aa
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            goto L55
        L4e:
            java.lang.String r0 = r7.f40203J
            boolean r0 = android.text.TextUtils.isEmpty(r0)
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.infos.IronSourceCreativeInfo.mo26289a():boolean");
    }

    /* renamed from: as */
    public String m26429as() {
        return this.f40271ac;
    }

    /* renamed from: at */
    public String m26430at() {
        return this.f40270ab;
    }

    /* renamed from: au */
    public String m26431au() {
        return this.f40269aa;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: F */
    public void mo26304F(String str) {
        super.mo26304F(str);
        if (str != null && str.indexOf(f40267Z) > -1) {
            this.f40271ac = str.split(f40267Z)[1].split("&quot;,&quot;")[0];
        }
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40269aa)) {
            mo25502i.put("playableUrl", this.f40269aa);
        }
        if (!TextUtils.isEmpty(this.f40270ab)) {
            mo25502i.put("sdkAdType", this.f40270ab);
        }
        if (!TextUtils.isEmpty(this.f40271ac)) {
            mo25502i.put("creativeUrl", this.f40271ac);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40269aa = jSONObject.optString("playableUrl", "");
            this.f40270ab = jSONObject.optString("sdkAdType", "");
            this.f40271ac = jSONObject.optString("creativeUrl", "");
        }
    }
}
