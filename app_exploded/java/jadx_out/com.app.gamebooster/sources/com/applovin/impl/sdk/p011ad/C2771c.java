package com.applovin.impl.sdk.p011ad;

import com.applovin.impl.AbstractC2627k4;
import com.applovin.impl.C2819u;
import com.applovin.impl.sdk.C2782l;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.List;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.applovin.impl.sdk.ad.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C2771c extends AppLovinAdImpl {

    /* renamed from: d */
    private AppLovinAd f25614d;

    /* renamed from: e */
    private final C2819u f25615e;

    public C2771c(C2819u c2819u, C2782l c2782l) {
        super(new JSONObject(), new JSONObject(), c2782l);
        this.f25615e = c2819u;
    }

    /* renamed from: d */
    private AppLovinAd m14412d() {
        return (AppLovinAd) this.sdk.m14689j().m14488f(this.f25615e);
    }

    /* renamed from: e */
    private String m14413e() {
        C2819u adZone = getAdZone();
        if (adZone == null || adZone.m15269i()) {
            return null;
        }
        return adZone.m15266e();
    }

    /* renamed from: a */
    public void m14414a(AppLovinAd appLovinAd) {
        this.f25614d = appLovinAd;
    }

    /* renamed from: c */
    public AppLovinAd m14415c() {
        AppLovinAd appLovinAd = this.f25614d;
        return appLovinAd != null ? appLovinAd : m14412d();
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2771c.class != obj.getClass()) {
            return false;
        }
        AppLovinAd m14415c = m14415c();
        return m14415c != null ? m14415c.equals(obj) : super.equals(obj);
    }

    /* renamed from: f */
    public AppLovinAd m14416f() {
        return this.f25614d;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public AbstractC2627k4 getAdEventTracker() {
        return null;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl, com.applovin.impl.sdk.AppLovinAdBase
    public long getAdIdNumber() {
        AppLovinAd m14415c = m14415c();
        if (m14415c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) m14415c).getAdIdNumber();
        }
        return 0L;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public C2819u getAdZone() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) m14415c();
        return appLovinAdImpl != null ? appLovinAdImpl.getAdZone() : this.f25615e;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase
    public long getCreatedAtMillis() {
        AppLovinAd m14415c = m14415c();
        if (m14415c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) m14415c).getCreatedAtMillis();
        }
        return 0L;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public String getMediationServeId() {
        AppLovinAd m14415c = m14415c();
        if (m14415c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) m14415c).getMediationServeId();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public String getOpenMeasurementContentUrl() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public String getOpenMeasurementCustomReferenceData() {
        return null;
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public List getOpenMeasurementVerificationScriptResources() {
        return null;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public JSONObject getOriginalFullResponse() {
        AppLovinAd m14415c = m14415c();
        if (m14415c instanceof AppLovinAdImpl) {
            return ((AppLovinAdImpl) m14415c).getOriginalFullResponse();
        }
        return null;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdSize getSize() {
        return getAdZone().m15267f();
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public AppLovinAdType getType() {
        return getAdZone().m15268g();
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl, com.applovin.sdk.AppLovinAd
    public String getZoneId() {
        if (this.f25615e.m15269i()) {
            return null;
        }
        return this.f25615e.m15266e();
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public int hashCode() {
        AppLovinAd m14415c = m14415c();
        return m14415c != null ? m14415c.hashCode() : super.hashCode();
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public boolean isExpired() {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) m14415c();
        return appLovinAdImpl != null && appLovinAdImpl.isExpired();
    }

    @Override // com.applovin.impl.sdk.AppLovinAdBase, com.applovin.impl.InterfaceC2617j4
    public boolean isOpenMeasurementEnabled() {
        return false;
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public boolean isVideoAd() {
        AppLovinAd m14415c = m14415c();
        return (m14415c instanceof AppLovinAdImpl) && ((AppLovinAdImpl) m14415c).isVideoAd();
    }

    @Override // com.applovin.impl.sdk.p011ad.AppLovinAdImpl
    public String toString() {
        StringBuilder sb = new StringBuilder("AppLovinAd{ #");
        sb.append(getAdIdNumber());
        sb.append(", adType=");
        sb.append(getType());
        sb.append(", adSize=");
        sb.append(getSize());
        sb.append(", zoneId='");
        return AbstractC0804Lz.m4595l(m14413e(), "'}", sb);
    }
}
