package com.unity3d.ads.core.data.model;

import com.ironsource.C5216o9;
import com.ironsource.C5266r2;
import com.unity3d.ads.AdFormat;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.C13157t00;

@Metadata(m32049d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, m32050d2 = {"Lcom/unity3d/ads/core/data/model/LoadConfigurationInternal;", "", "placementId", "", "adMarkup", "mediationAdUnitId", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", HandleInvocationsFromAdViewer.KEY_EXTRAS, "", "adType", "Lcom/unity3d/ads/core/data/model/LoadAdType;", C5216o9.f36907f, "Lcom/unity3d/ads/AdFormat;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/unity3d/ads/MediationInfo;Ljava/util/Map;Lcom/unity3d/ads/core/data/model/LoadAdType;Lcom/unity3d/ads/AdFormat;)V", "getPlacementId", "()Ljava/lang/String;", "getAdMarkup", "getMediationAdUnitId", "getMediationInfo", "()Lcom/unity3d/ads/MediationInfo;", "getExtras", "()Ljava/util/Map;", "getAdType", "()Lcom/unity3d/ads/core/data/model/LoadAdType;", "getAdFormat", "()Lcom/unity3d/ads/AdFormat;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class LoadConfigurationInternal {
    private final AdFormat adFormat;
    private final String adMarkup;
    private final LoadAdType adType;
    private final Map<String, String> extras;
    private final String mediationAdUnitId;
    private final MediationInfo mediationInfo;
    private final String placementId;

    public LoadConfigurationInternal(String str, String str2, String str3, MediationInfo mediationInfo, Map<String, String> map, LoadAdType loadAdType, AdFormat adFormat) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(map, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        AbstractC10379bz0.m10865q(loadAdType, "adType");
        AbstractC10379bz0.m10865q(adFormat, C5216o9.f36907f);
        this.placementId = str;
        this.adMarkup = str2;
        this.mediationAdUnitId = str3;
        this.mediationInfo = mediationInfo;
        this.extras = map;
        this.adType = loadAdType;
        this.adFormat = adFormat;
    }

    public static /* synthetic */ LoadConfigurationInternal copy$default(LoadConfigurationInternal loadConfigurationInternal, String str, String str2, String str3, MediationInfo mediationInfo, Map map, LoadAdType loadAdType, AdFormat adFormat, int i, Object obj) {
        if ((i & 1) != 0) {
            str = loadConfigurationInternal.placementId;
        }
        if ((i & 2) != 0) {
            str2 = loadConfigurationInternal.adMarkup;
        }
        if ((i & 4) != 0) {
            str3 = loadConfigurationInternal.mediationAdUnitId;
        }
        if ((i & 8) != 0) {
            mediationInfo = loadConfigurationInternal.mediationInfo;
        }
        if ((i & 16) != 0) {
            map = loadConfigurationInternal.extras;
        }
        if ((i & 32) != 0) {
            loadAdType = loadConfigurationInternal.adType;
        }
        if ((i & 64) != 0) {
            adFormat = loadConfigurationInternal.adFormat;
        }
        LoadAdType loadAdType2 = loadAdType;
        AdFormat adFormat2 = adFormat;
        Map map2 = map;
        String str4 = str3;
        return loadConfigurationInternal.copy(str, str2, str4, mediationInfo, map2, loadAdType2, adFormat2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAdMarkup() {
        return this.adMarkup;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMediationAdUnitId() {
        return this.mediationAdUnitId;
    }

    /* renamed from: component4, reason: from getter */
    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    public final Map<String, String> component5() {
        return this.extras;
    }

    /* renamed from: component6, reason: from getter */
    public final LoadAdType getAdType() {
        return this.adType;
    }

    /* renamed from: component7, reason: from getter */
    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    public final LoadConfigurationInternal copy(String placementId, String adMarkup, String mediationAdUnitId, MediationInfo mediationInfo, Map<String, String> extras, LoadAdType adType, AdFormat adFormat) {
        AbstractC10379bz0.m10865q(placementId, "placementId");
        AbstractC10379bz0.m10865q(extras, HandleInvocationsFromAdViewer.KEY_EXTRAS);
        AbstractC10379bz0.m10865q(adType, "adType");
        AbstractC10379bz0.m10865q(adFormat, C5216o9.f36907f);
        return new LoadConfigurationInternal(placementId, adMarkup, mediationAdUnitId, mediationInfo, extras, adType, adFormat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadConfigurationInternal)) {
            return false;
        }
        LoadConfigurationInternal loadConfigurationInternal = (LoadConfigurationInternal) other;
        return AbstractC10379bz0.m10859k(this.placementId, loadConfigurationInternal.placementId) && AbstractC10379bz0.m10859k(this.adMarkup, loadConfigurationInternal.adMarkup) && AbstractC10379bz0.m10859k(this.mediationAdUnitId, loadConfigurationInternal.mediationAdUnitId) && AbstractC10379bz0.m10859k(this.mediationInfo, loadConfigurationInternal.mediationInfo) && AbstractC10379bz0.m10859k(this.extras, loadConfigurationInternal.extras) && this.adType == loadConfigurationInternal.adType && this.adFormat == loadConfigurationInternal.adFormat;
    }

    public final AdFormat getAdFormat() {
        return this.adFormat;
    }

    public final String getAdMarkup() {
        return this.adMarkup;
    }

    public final LoadAdType getAdType() {
        return this.adType;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getMediationAdUnitId() {
        return this.mediationAdUnitId;
    }

    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public int hashCode() {
        int hashCode = this.placementId.hashCode() * 31;
        String str = this.adMarkup;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mediationAdUnitId;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MediationInfo mediationInfo = this.mediationInfo;
        return this.adFormat.hashCode() + ((this.adType.hashCode() + AbstractC0804Lz.m4588e((hashCode3 + (mediationInfo != null ? mediationInfo.hashCode() : 0)) * 31, 31, this.extras)) * 31);
    }

    public String toString() {
        return "LoadConfigurationInternal(placementId=" + this.placementId + ", adMarkup=" + this.adMarkup + ", mediationAdUnitId=" + this.mediationAdUnitId + ", mediationInfo=" + this.mediationInfo + ", extras=" + this.extras + ", adType=" + this.adType + ", adFormat=" + this.adFormat + ')';
    }

    public /* synthetic */ LoadConfigurationInternal(String str, String str2, String str3, MediationInfo mediationInfo, Map map, LoadAdType loadAdType, AdFormat adFormat, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : mediationInfo, (i & 16) != 0 ? C13157t00.f57499a : map, (i & 32) != 0 ? LoadAdType.FULLSCREEN : loadAdType, (i & 64) != 0 ? AdFormat.UNSPECIFIED : adFormat);
    }
}
