package com.unity3d.ads.core.domain;

import com.google.protobuf.AbstractC3086e;
import com.unity3d.ads.MediationInfo;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.EnumC1388Ux;
import p000.LY0;
import p000.MY0;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CommonMediationInfoConverter;", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "Lcom/unity3d/ads/core/domain/MediationProviderParser;", "mediationProviderParser", "<init>", "(Lcom/unity3d/ads/core/domain/MediationProviderParser;)V", "Lcom/unity3d/ads/MediationInfo;", "mediationInfoData", "LMY0;", "invoke", "(Lcom/unity3d/ads/MediationInfo;)LMY0;", "Lcom/unity3d/ads/core/domain/MediationProviderParser;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CommonMediationInfoConverter implements MediationInfoConverter {
    private final MediationProviderParser mediationProviderParser;

    public CommonMediationInfoConverter(MediationProviderParser mediationProviderParser) {
        AbstractC10379bz0.m10865q(mediationProviderParser, "mediationProviderParser");
        this.mediationProviderParser = mediationProviderParser;
    }

    @Override // com.unity3d.ads.core.domain.MediationInfoConverter
    public MY0 invoke(MediationInfo mediationInfoData) {
        AbstractC10379bz0.m10865q(mediationInfoData, "mediationInfoData");
        EnumC1388Ux invoke = this.mediationProviderParser.invoke(mediationInfoData.getName());
        LY0 m4747i = MY0.m4747i();
        AbstractC10379bz0.m10864p(m4747i, "newBuilder(...)");
        AbstractC10379bz0.m10865q(invoke, "value");
        m4747i.m4438d(invoke);
        if (invoke == EnumC1388Ux.MEDIATION_PROVIDER_CUSTOM) {
            String name = mediationInfoData.getName();
            AbstractC10379bz0.m10865q(name, "value");
            m4747i.m4437c(name);
        }
        String version = mediationInfoData.getVersion();
        AbstractC10379bz0.m10865q(version, "value");
        m4747i.m4439e(version);
        String adapterVersion = mediationInfoData.getAdapterVersion();
        AbstractC10379bz0.m10865q(adapterVersion, "value");
        m4747i.m4436b(adapterVersion);
        AbstractC3086e build = m4747i.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (MY0) build;
    }
}
