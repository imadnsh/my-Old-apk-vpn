package com.ironsource.mediationsdk.adunit.adapter.utility;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C3327C4;
import com.ironsource.C3586Qb;
import com.ironsource.C5216o9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdInfo {
    private final C5216o9 impressionData;
    private final C3586Qb loadArmData;

    public AdInfo(C5216o9 c5216o9, C3586Qb c3586Qb) {
        this.impressionData = c5216o9;
        this.loadArmData = c3586Qb;
    }

    public final String getAb() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23229a() == null) ? "" : this.impressionData.m23229a();
    }

    public final String getAdNetwork() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23231c() == null) ? "" : this.impressionData.m23231c();
    }

    public final String getAuctionId() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23233e() == null) ? "" : this.impressionData.m23233e();
    }

    public final String getCountry() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23234f() == null) ? "" : this.impressionData.m23234f();
    }

    public final String getEncryptedCPM() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23236h() == null) ? "" : this.impressionData.m23236h();
    }

    public final String getInstanceId() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23237i() == null) ? "" : this.impressionData.m23237i();
    }

    public final String getInstanceName() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23238j() == null) ? "" : this.impressionData.m23238j();
    }

    public final String getPrecision() {
        C3586Qb c3586Qb = this.loadArmData;
        if (c3586Qb != null) {
            return c3586Qb.m19406c();
        }
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23242n() == null) ? "" : this.impressionData.m23242n();
    }

    public final double getRevenue() {
        C3586Qb c3586Qb = this.loadArmData;
        if (c3586Qb != null) {
            return c3586Qb.m19407d();
        }
        C5216o9 c5216o9 = this.impressionData;
        if (c5216o9 == null) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        c5216o9.m23243o();
        return this.impressionData.m23243o();
    }

    public final String getSegmentName() {
        C5216o9 c5216o9 = this.impressionData;
        return (c5216o9 == null || c5216o9.m23244p() == null) ? "" : this.impressionData.m23244p();
    }

    public String toString() {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put("auctionId", getAuctionId());
            jsonObjectInit.put(C5216o9.f36910i, getCountry());
            jsonObjectInit.put(C5216o9.f36911j, getAb());
            jsonObjectInit.put(C5216o9.f36912k, getSegmentName());
            jsonObjectInit.put(C5216o9.f36914m, getAdNetwork());
            jsonObjectInit.put("instanceName", getInstanceName());
            jsonObjectInit.put("instanceId", getInstanceId());
            jsonObjectInit.put("revenue", getRevenue());
            jsonObjectInit.put("precision", getPrecision());
            jsonObjectInit.put(C5216o9.f36919r, getEncryptedCPM());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("error while parsing ad info " + e.getMessage());
        }
        String jSONObject = jsonObjectInit.toString();
        AbstractC10379bz0.m10864p(jSONObject, "toString(...)");
        return jSONObject;
    }
}
