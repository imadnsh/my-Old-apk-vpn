package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.E12;
import p000.EnumC1388Ux;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CommonMediationProviderParser;", "Lcom/unity3d/ads/core/domain/MediationProviderParser;", "<init>", "()V", "", "mediationProvider", "LUx;", "invoke", "(Ljava/lang/String;)LUx;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CommonMediationProviderParser implements MediationProviderParser {
    @Override // com.unity3d.ads.core.domain.MediationProviderParser
    public EnumC1388Ux invoke(String mediationProvider) {
        if (mediationProvider == null) {
            return EnumC1388Ux.MEDIATION_PROVIDER_UNSPECIFIED;
        }
        boolean m1735v0 = E12.m1735v0(mediationProvider, "AppLovinSdk", true);
        EnumC1388Ux enumC1388Ux = EnumC1388Ux.MEDIATION_PROVIDER_MAX;
        return m1735v0 ? enumC1388Ux : mediationProvider.equalsIgnoreCase("AdMob") ? EnumC1388Ux.MEDIATION_PROVIDER_ADMOB : mediationProvider.equalsIgnoreCase("MAX") ? enumC1388Ux : mediationProvider.equalsIgnoreCase("ironSource") ? EnumC1388Ux.MEDIATION_PROVIDER_LEVELPLAY : EnumC1388Ux.MEDIATION_PROVIDER_CUSTOM;
    }
}
