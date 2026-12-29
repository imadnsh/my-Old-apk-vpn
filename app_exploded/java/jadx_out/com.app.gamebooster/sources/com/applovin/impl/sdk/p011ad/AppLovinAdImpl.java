package com.applovin.impl.sdk.p011ad;

import com.applovin.impl.C2548c5;
import com.applovin.impl.C2648m5;
import com.applovin.impl.C2819u;
import com.applovin.impl.InterfaceC2821u1;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AppLovinAdImpl extends AppLovinAdBase implements AppLovinAd, InterfaceC2821u1 {

    /* renamed from: a */
    private C2819u f25573a;

    /* renamed from: b */
    private boolean f25574b;

    /* renamed from: c */
    private C2771c f25575c;

    public AppLovinAdImpl(JSONObject jSONObject, JSONObject jSONObject2, C2782l c2782l) {
        super(jSONObject, jSONObject2, c2782l);
    }

    /* renamed from: b */
    private long m14230b() {
        return getLongFromAdObject("ad_expiration_ms", ((Long) this.sdk.m14652a(C2548c5.f23693h1)).longValue());
    }

    public boolean canExpire() {
        return getSize() == AppLovinAdSize.INTERSTITIAL && m14230b() > 0;
    }

    public boolean equals(Object obj) {
        AppLovinAd m14415c;
        if ((obj instanceof C2771c) && (m14415c = ((C2771c) obj).m14415c()) != null) {
            obj = m14415c;
        }
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && getAdIdNumber() == ((AppLovinAdImpl) obj).getAdIdNumber();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getAdIdNumber() {
        return getLongFromAdObject(CreativeInfo.f40174c, -1L);
    }

    public C2819u getAdZone() {
        C2819u c2819u = this.f25573a;
        if (c2819u != null) {
            if (c2819u.m15267f() != null && this.f25573a.m15268g() != null) {
                return this.f25573a;
            }
            if (getSize() == null && getType() == null) {
                return this.f25573a;
            }
        }
        C2819u m15253a = C2819u.m15253a(getSize(), getType(), getStringFromFullResponse(BrandSafetyEvent.f40638f, null), getBooleanFromFullResponse("is_bidding", false), getBooleanFromFullResponse("is_direct_sold", false));
        this.f25573a = m15253a;
        return m15253a;
    }

    public C2771c getDummyAd() {
        return this.f25575c;
    }

    public String getMediationServeId() {
        return getStringFromFullResponse("event_id", null);
    }

    public abstract JSONObject getOriginalFullResponse();

    public String getRawFullResponse() {
        String jSONObject;
        C2648m5 c2648m5 = this.synchronizedFullResponse;
        if (c2648m5 != null) {
            return c2648m5.toString();
        }
        synchronized (this.fullResponseLock) {
            jSONObject = this.fullResponse.toString();
        }
        return jSONObject;
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return AppLovinAdSize.fromString(getStringFromFullResponse("ad_size", null));
    }

    @Override // com.applovin.impl.InterfaceC2821u1
    public long getTimeToLiveMillis() {
        if (!canExpire()) {
            return Long.MAX_VALUE;
        }
        return m14230b() - (System.currentTimeMillis() - getCreatedAtMillis());
    }

    @Override // com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return AppLovinAdType.fromString(getStringFromFullResponse("ad_type", null));
    }

    @Override // com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (getAdZone().m15269i()) {
            return null;
        }
        return getStringFromFullResponse(BrandSafetyEvent.f40638f, null);
    }

    public boolean hasShown() {
        return getBooleanFromAdObject("shown", Boolean.FALSE);
    }

    public boolean hasVideoUrl() {
        this.sdk.m14635Q();
        if (!C2803p.m15039a()) {
            return false;
        }
        this.sdk.m14635Q().m15053b("AppLovinAd", "Attempting to invoke hasVideoUrl() from base ad class");
        return false;
    }

    public int hashCode() {
        return (int) getAdIdNumber();
    }

    public boolean isExpired() {
        return this.f25574b;
    }

    public boolean isVideoAd() {
        return this.adObject.has("is_video_ad") ? getBooleanFromAdObject("is_video_ad", Boolean.FALSE) : hasVideoUrl();
    }

    public void setDummyAd(C2771c c2771c) {
        this.f25575c = c2771c;
    }

    @Override // com.applovin.impl.InterfaceC2821u1
    public void setExpired() {
        this.f25574b = true;
    }

    public void setHasShown(boolean z) {
        try {
            C2648m5 c2648m5 = this.synchronizedAdObject;
            if (c2648m5 != null) {
                c2648m5.m13025a("shown", (Object) Boolean.valueOf(z));
                return;
            }
            synchronized (this.adObjectLock) {
                this.adObject.put("shown", z);
            }
        } catch (Throwable unused) {
        }
    }

    public String toString() {
        return "AppLovinAd{adIdNumber=" + getAdIdNumber() + ", zoneId=\"" + getZoneId() + "\"}";
    }
}
