package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.data.serialization.CreateOrUpdateProfileRequestTypeAdapterFactory;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C4933c7;
import com.ironsource.C5126m4;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0000J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/internal/data/models/InstallationMeta;", "", "deviceId", "", "adaptySdkVersion", RemoteConfigConstants.RequestFieldKey.APP_BUILD, "appVersion", C5126m4.i.f35930J, "locale", C4933c7.f34616F, "platform", "timezone", "userAgent", "advertisingId", "appSetId", "androidId", "storeCountry", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "equals", "", C5266r2.f37146d, "hasChanged", "previousMeta", "hashCode", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class InstallationMeta {

    @JQ1("adapty_sdk_version")
    private final String adaptySdkVersion;

    @JQ1("advertising_id")
    private final String advertisingId;

    @JQ1("android_id")
    private final String androidId;

    @JQ1("app_build")
    private final String appBuild;

    @JQ1("android_app_set_id")
    private final String appSetId;

    @JQ1("app_version")
    private final String appVersion;

    @JQ1(C5126m4.i.f35930J)
    private final String device;

    @JQ1(AnalyticsEventTypeAdapter.DEVICE_ID)
    private final String deviceId;

    @JQ1("locale")
    private final String locale;

    @JQ1(C4933c7.f34616F)
    private final String os;

    @JQ1("platform")
    private final String platform;

    @JQ1(CreateOrUpdateProfileRequestTypeAdapterFactory.STORE_COUNTRY)
    private final String storeCountry;

    @JQ1("timezone")
    private final String timezone;

    @JQ1("user_agent")
    private final String userAgent;

    public InstallationMeta(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        AbstractC10379bz0.m10865q(str, "deviceId");
        AbstractC10379bz0.m10865q(str2, "adaptySdkVersion");
        AbstractC10379bz0.m10865q(str3, RemoteConfigConstants.RequestFieldKey.APP_BUILD);
        AbstractC10379bz0.m10865q(str4, "appVersion");
        AbstractC10379bz0.m10865q(str5, C5126m4.i.f35930J);
        AbstractC10379bz0.m10865q(str7, C4933c7.f34616F);
        AbstractC10379bz0.m10865q(str8, "platform");
        AbstractC10379bz0.m10865q(str9, "timezone");
        AbstractC10379bz0.m10865q(str13, "androidId");
        this.deviceId = str;
        this.adaptySdkVersion = str2;
        this.appBuild = str3;
        this.appVersion = str4;
        this.device = str5;
        this.locale = str6;
        this.os = str7;
        this.platform = str8;
        this.timezone = str9;
        this.userAgent = str10;
        this.advertisingId = str11;
        this.appSetId = str12;
        this.androidId = str13;
        this.storeCountry = str14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!InstallationMeta.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.internal.data.models.InstallationMeta");
        InstallationMeta installationMeta = (InstallationMeta) other;
        return AbstractC10379bz0.m10859k(this.deviceId, installationMeta.deviceId) && AbstractC10379bz0.m10859k(this.adaptySdkVersion, installationMeta.adaptySdkVersion) && AbstractC10379bz0.m10859k(this.appBuild, installationMeta.appBuild) && AbstractC10379bz0.m10859k(this.appVersion, installationMeta.appVersion) && AbstractC10379bz0.m10859k(this.device, installationMeta.device) && AbstractC10379bz0.m10859k(this.locale, installationMeta.locale) && AbstractC10379bz0.m10859k(this.os, installationMeta.os) && AbstractC10379bz0.m10859k(this.platform, installationMeta.platform) && AbstractC10379bz0.m10859k(this.timezone, installationMeta.timezone) && AbstractC10379bz0.m10859k(this.userAgent, installationMeta.userAgent) && AbstractC10379bz0.m10859k(this.advertisingId, installationMeta.advertisingId) && AbstractC10379bz0.m10859k(this.appSetId, installationMeta.appSetId) && AbstractC10379bz0.m10859k(this.androidId, installationMeta.androidId);
    }

    public final boolean hasChanged(InstallationMeta previousMeta) {
        if (!equals(previousMeta)) {
            return true;
        }
        String str = this.storeCountry;
        return (str == null || AbstractC10379bz0.m10859k(str, previousMeta.storeCountry)) ? false : true;
    }

    public int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.deviceId.hashCode() * 31, 31, this.adaptySdkVersion), 31, this.appBuild), 31, this.appVersion), 31, this.device);
        String str = this.locale;
        int m34585c2 = AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((m34585c + (str != null ? str.hashCode() : 0)) * 31, 31, this.os), 31, this.platform), 31, this.timezone);
        String str2 = this.userAgent;
        int hashCode = (m34585c2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.advertisingId;
        int hashCode2 = (hashCode + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.appSetId;
        return this.androidId.hashCode() + ((hashCode2 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }
}
