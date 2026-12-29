package com.safedk.android.analytics.brandsafety.creatives.infos;

import android.os.Bundle;
import android.text.TextUtils;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5610r;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.annotations.AdNetworkIdentifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@AdNetworkIdentifier(packageName = "com.unity3d.ads")
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class UnityAdsCreativeInfo extends CreativeInfo {

    /* renamed from: E */
    private static final String f40290E = "UnityAdsCreativeInfo";

    /* renamed from: Z */
    private static final String f40291Z = "playableUrl";

    /* renamed from: ah */
    private static final String[] f40292ah = {C5666h.f41169h, "com.unity3d.ads"};
    private static final long serialVersionUID = 0;

    /* renamed from: Y */
    private String f40293Y;

    /* renamed from: a */
    private String f40294a;

    /* renamed from: ac */
    private String f40295ac;

    /* renamed from: ae */
    private String f40296ae;

    /* renamed from: af */
    private String f40297af;

    /* renamed from: ag */
    private String f40298ag;

    public UnityAdsCreativeInfo() {
        this.f40294a = null;
    }

    public UnityAdsCreativeInfo(String id, String creativeId, String clickUrl, String videoUrl, String playableAd, String contentType, String adDomain, BrandSafetyEvent.AdFormatType adFormat, String placementId, String sdkVersion, String bundleId, String buyerId, String endCardUrl) {
        super(BrandSafetyUtils.m25352a(adFormat), "com.unity3d.ads", id, creativeId, clickUrl, videoUrl, contentType, sdkVersion);
        this.f40294a = null;
        this.f40295ac = playableAd;
        this.f40223aX = adDomain;
        m26332a(adFormat);
        this.f40204K = placementId;
        if (TextUtils.isEmpty(this.f40205M)) {
            this.f40205M = bundleId;
        }
        this.f40236ar = buyerId;
        this.f40238at = endCardUrl;
        this.f40211W = !TextUtils.isEmpty(this.f40295ac);
    }

    /* renamed from: as */
    public String m26449as() {
        return this.f40294a;
    }

    /* renamed from: at */
    public String m26450at() {
        return this.f40296ae;
    }

    /* renamed from: au */
    public String m26451au() {
        return this.f40297af;
    }

    /* renamed from: av */
    public String m26452av() {
        return this.f40238at;
    }

    /* renamed from: aw */
    public String m26453aw() {
        return this.f40295ac;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: o */
    public String mo26400o() {
        return this.f40223aX;
    }

    /* renamed from: c */
    public void m26455c(String str, String str2) {
        this.f40296ae = str;
        this.f40297af = str2;
    }

    /* renamed from: a */
    public void m26448a(String str) {
        this.f40298ag = str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    public Bundle mo26290b() {
        Bundle mo26290b = super.mo26290b();
        if (m26315N() == null || (this.f40202I && !TextUtils.isEmpty(this.f40296ae))) {
            mo26290b.putString("creative_id", this.f40296ae);
        }
        if (TextUtils.isEmpty(this.f40203J) || (this.f40202I && !TextUtils.isEmpty(this.f40297af))) {
            mo26290b.putString(CreativeInfo.f40176e, this.f40297af);
        }
        return mo26290b;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: a */
    public boolean mo26289a() {
        return TextUtils.isEmpty(m26315N()) || TextUtils.isEmpty(m26314M());
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: v */
    protected boolean mo26415v(String str) {
        if (this.f40199F.contains(C5610r.f39951b) || this.f40199F.contains(C5610r.f39966c) || this.f40199F.contains(C5610r.f39967d)) {
            return C5614g.m26238a(f40292ah, str);
        }
        return super.mo26415v(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: b */
    protected boolean mo26288b(String str) {
        if (this.f40199F.contains(C5610r.f39951b) || this.f40199F.contains(C5610r.f39966c) || this.f40199F.contains(C5610r.f39967d)) {
            return AdMobCreativeInfo.m26287a(str) || C5672n.m26975a(str, (Map<String, String>) null) || C5672n.m27010i(str);
        }
        return super.mo26288b(str);
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: af */
    public String mo26351af() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(m26315N());
        if (this.f40296ae != null) {
            str = ", " + this.f40296ae;
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: J */
    public void m26446J(String str) {
        this.f40294a = str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo
    /* renamed from: a */
    public void mo26331a(CreativeInfo creativeInfo) {
        Logger.m26788d(f40290E, "merge scar-admob CI started");
        m26399n(creativeInfo.m26318Q());
        m26369c(new ArrayList(creativeInfo.m26406r()));
        Iterator<String> it = creativeInfo.m26404q().iterator();
        while (it.hasNext()) {
            m26418x(it.next());
        }
        Iterator<String> it2 = creativeInfo.m26412u().iterator();
        while (it2.hasNext()) {
            m26299C(it2.next());
        }
        Logger.m26788d(f40290E, "merge scar-admob CI admob's click url is: ", creativeInfo.m26314M());
        if (creativeInfo.m26314M() != null) {
            m26339a(creativeInfo.m26314M(), creativeInfo.m26361ap());
        }
        Logger.m26788d(f40290E, "merge scar-admob CI admob's video url is: ", creativeInfo.m26307H());
        if (creativeInfo.m26307H() != null) {
            m26403p(creativeInfo.m26307H());
        }
        if (creativeInfo.m26385g()) {
            m26350ae();
            mo26304F(creativeInfo.m26294A());
        }
        if (creativeInfo.m26315N() != null) {
            m26392k(creativeInfo.m26315N());
        }
        if (creativeInfo.m26324W() != null) {
            m26413u(creativeInfo.m26324W());
        }
    }

    /* renamed from: ax */
    public String m26454ax() {
        return this.f40293Y;
    }

    /* renamed from: K */
    public void m26447K(String str) {
        this.f40293Y = str;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject mo25502i = super.mo25502i();
        if (!TextUtils.isEmpty(this.f40295ac)) {
            mo25502i.put(f40291Z, this.f40295ac);
        }
        if (!TextUtils.isEmpty(this.f40294a)) {
            mo25502i.put("clickString", this.f40294a);
        }
        if (!TextUtils.isEmpty(this.f40296ae)) {
            mo25502i.put("portraitCreativeId", this.f40296ae);
        }
        if (!TextUtils.isEmpty(this.f40297af)) {
            mo25502i.put("portraitVideoUrl", this.f40297af);
        }
        if (!TextUtils.isEmpty(this.f40298ag)) {
            mo25502i.put("streamVideoUrl", this.f40298ag);
        }
        if (!TextUtils.isEmpty(this.f40293Y)) {
            mo25502i.put("debugBundleId", this.f40293Y);
        }
        return mo25502i;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo, com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            super.mo25494a(jSONObject);
            this.f40295ac = jSONObject.optString(f40291Z, "");
            this.f40294a = jSONObject.optString("clickString", "");
            this.f40296ae = jSONObject.optString("portraitCreativeId", "");
            this.f40297af = jSONObject.optString("portraitVideoUrl", "");
            this.f40298ag = jSONObject.optString("streamVideoUrl", "");
            this.f40293Y = jSONObject.optString("debugBundleId", "");
        }
    }
}
