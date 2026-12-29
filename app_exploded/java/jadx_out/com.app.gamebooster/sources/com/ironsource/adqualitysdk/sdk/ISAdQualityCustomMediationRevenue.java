package com.ironsource.adqualitysdk.sdk;

import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4666;
import org.json.JSONObject;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class ISAdQualityCustomMediationRevenue {

    /* renamed from: ﻐ */
    public final JSONObject f30484;

    /* renamed from: ﻛ */
    public final String f30485;

    /* renamed from: ｋ */
    public final double f30486;

    /* renamed from: ﾇ */
    public final ISAdQualityAdType f30487;

    /* renamed from: ﾒ */
    public final ISAdQualityMediationNetwork f30488;

    @Deprecated
    public static class Builder {

        /* renamed from: ﻐ */
        public JSONObject f30489;

        /* renamed from: ﻛ */
        public String f30490;

        /* renamed from: ｋ */
        public double f30491;

        /* renamed from: ﾒ */
        public ISAdQualityMediationNetwork f30493 = ISAdQualityMediationNetwork.UNKNOWN;

        /* renamed from: ﾇ */
        public ISAdQualityAdType f30492 = ISAdQualityAdType.UNKNOWN;

        @Deprecated
        public Builder() {
        }

        @Deprecated
        public ISAdQualityCustomMediationRevenue build() {
            return new ISAdQualityCustomMediationRevenue(this.f30493, this.f30492, this.f30491, this.f30490, this.f30489);
        }

        @Deprecated
        public Builder setAdType(ISAdQualityAdType iSAdQualityAdType) {
            this.f30492 = iSAdQualityAdType;
            return this;
        }

        @Deprecated
        public Builder setCustomData(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f30489 = AbstractC4666.m20963(jSONObject, false);
            }
            return this;
        }

        @Deprecated
        public Builder setMediationNetwork(ISAdQualityMediationNetwork iSAdQualityMediationNetwork) {
            this.f30493 = iSAdQualityMediationNetwork;
            return this;
        }

        @Deprecated
        public Builder setPlacement(String str) {
            this.f30490 = str;
            return this;
        }

        @Deprecated
        public Builder setRevenue(double d) {
            this.f30491 = d;
            return this;
        }
    }

    public ISAdQualityCustomMediationRevenue(ISAdQualityMediationNetwork iSAdQualityMediationNetwork, ISAdQualityAdType iSAdQualityAdType, double d, String str, JSONObject jSONObject) {
        this.f30488 = iSAdQualityMediationNetwork;
        this.f30487 = iSAdQualityAdType;
        this.f30486 = d;
        this.f30485 = str;
        this.f30484 = jSONObject;
    }

    @Deprecated
    public ISAdQualityAdType getAdType() {
        return this.f30487;
    }

    @Deprecated
    public JSONObject getCustomData() {
        return this.f30484;
    }

    @Deprecated
    public ISAdQualityMediationNetwork getMediationNetwork() {
        return this.f30488;
    }

    @Deprecated
    public String getPlacement() {
        return this.f30485;
    }

    @Deprecated
    public double getRevenue() {
        return this.f30486;
    }
}
