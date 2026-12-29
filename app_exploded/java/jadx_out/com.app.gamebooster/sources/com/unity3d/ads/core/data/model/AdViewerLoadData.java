package com.unity3d.ads.core.data.model;

import com.ironsource.C5266r2;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.GD0;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/AdViewerLoadData;", "", "webViewUrl", "", "adData", "impressionConfiguration", HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWebViewUrl", "()Ljava/lang/String;", "getAdData", "getImpressionConfiguration", "getAdDataRefreshToken", "component1", "component2", "component3", "component4", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class AdViewerLoadData {
    private final String adData;
    private final String adDataRefreshToken;
    private final String impressionConfiguration;
    private final String webViewUrl;

    public AdViewerLoadData(String str, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str, "webViewUrl");
        AbstractC10379bz0.m10865q(str2, "adData");
        AbstractC10379bz0.m10865q(str3, "impressionConfiguration");
        AbstractC10379bz0.m10865q(str4, HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN);
        this.webViewUrl = str;
        this.adData = str2;
        this.impressionConfiguration = str3;
        this.adDataRefreshToken = str4;
    }

    public static /* synthetic */ AdViewerLoadData copy$default(AdViewerLoadData adViewerLoadData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = adViewerLoadData.webViewUrl;
        }
        if ((i & 2) != 0) {
            str2 = adViewerLoadData.adData;
        }
        if ((i & 4) != 0) {
            str3 = adViewerLoadData.impressionConfiguration;
        }
        if ((i & 8) != 0) {
            str4 = adViewerLoadData.adDataRefreshToken;
        }
        return adViewerLoadData.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getWebViewUrl() {
        return this.webViewUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAdData() {
        return this.adData;
    }

    /* renamed from: component3, reason: from getter */
    public final String getImpressionConfiguration() {
        return this.impressionConfiguration;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAdDataRefreshToken() {
        return this.adDataRefreshToken;
    }

    public final AdViewerLoadData copy(String webViewUrl, String adData, String impressionConfiguration, String adDataRefreshToken) {
        AbstractC10379bz0.m10865q(webViewUrl, "webViewUrl");
        AbstractC10379bz0.m10865q(adData, "adData");
        AbstractC10379bz0.m10865q(impressionConfiguration, "impressionConfiguration");
        AbstractC10379bz0.m10865q(adDataRefreshToken, HandleInvocationsFromAdViewer.KEY_AD_DATA_REFRESH_TOKEN);
        return new AdViewerLoadData(webViewUrl, adData, impressionConfiguration, adDataRefreshToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdViewerLoadData)) {
            return false;
        }
        AdViewerLoadData adViewerLoadData = (AdViewerLoadData) other;
        return AbstractC10379bz0.m10859k(this.webViewUrl, adViewerLoadData.webViewUrl) && AbstractC10379bz0.m10859k(this.adData, adViewerLoadData.adData) && AbstractC10379bz0.m10859k(this.impressionConfiguration, adViewerLoadData.impressionConfiguration) && AbstractC10379bz0.m10859k(this.adDataRefreshToken, adViewerLoadData.adDataRefreshToken);
    }

    public final String getAdData() {
        return this.adData;
    }

    public final String getAdDataRefreshToken() {
        return this.adDataRefreshToken;
    }

    public final String getImpressionConfiguration() {
        return this.impressionConfiguration;
    }

    public final String getWebViewUrl() {
        return this.webViewUrl;
    }

    public int hashCode() {
        return this.adDataRefreshToken.hashCode() + AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.webViewUrl.hashCode() * 31, 31, this.adData), 31, this.impressionConfiguration);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AdViewerLoadData(webViewUrl=");
        sb.append(this.webViewUrl);
        sb.append(", adData=");
        sb.append(this.adData);
        sb.append(", impressionConfiguration=");
        sb.append(this.impressionConfiguration);
        sb.append(", adDataRefreshToken=");
        return GD0.m2531m(sb, this.adDataRefreshToken, ')');
    }
}
