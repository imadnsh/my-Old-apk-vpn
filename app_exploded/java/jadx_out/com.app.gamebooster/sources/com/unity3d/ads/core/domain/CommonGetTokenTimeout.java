package com.unity3d.ads.core.domain;

import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C11051g51;
import p000.EnumC1388Ux;
import p000.X41;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/CommonGetTokenTimeout;", "Lcom/unity3d/ads/core/domain/GetTokenTimeout;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "mediationRepository", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "mediationProviderParser", "Lcom/unity3d/ads/core/domain/MediationProviderParser;", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/MediationRepository;Lcom/unity3d/ads/core/domain/MediationProviderParser;)V", "invoke", "Lcom/unity3d/ads/core/domain/TokenTimeout;", "mediationInfo", "Lcom/unity3d/ads/MediationInfo;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CommonGetTokenTimeout implements GetTokenTimeout {
    private final MediationProviderParser mediationProviderParser;
    private final MediationRepository mediationRepository;
    private final SessionRepository sessionRepository;

    public CommonGetTokenTimeout(SessionRepository sessionRepository, MediationRepository mediationRepository, MediationProviderParser mediationProviderParser) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(mediationRepository, "mediationRepository");
        AbstractC10379bz0.m10865q(mediationProviderParser, "mediationProviderParser");
        this.sessionRepository = sessionRepository;
        this.mediationRepository = mediationRepository;
        this.mediationProviderParser = mediationProviderParser;
    }

    @Override // com.unity3d.ads.core.domain.GetTokenTimeout
    public TokenTimeout invoke(MediationInfo mediationInfo) {
        EnumC1388Ux enumC1388Ux;
        C11051g51 nativeConfiguration = this.sessionRepository.getNativeConfiguration();
        if (mediationInfo == null || (enumC1388Ux = this.mediationProviderParser.invoke(mediationInfo.getName())) == null) {
            enumC1388Ux = (EnumC1388Ux) this.mediationRepository.getMediationProvider().invoke();
        }
        X41 m29981e = nativeConfiguration.m29710D().m28998e().m29981e();
        int m7832i = nativeConfiguration.m29721n().m7832i();
        return (m29981e.m8127g() && m29981e.m8126f() > 0 && enumC1388Ux == EnumC1388Ux.MEDIATION_PROVIDER_ADMOB) ? new TokenTimeout(m29981e.m8126f(), TokenTimeoutSource.OVERRIDE) : m7832i > 0 ? new TokenTimeout(m7832i, TokenTimeoutSource.BASE) : new TokenTimeout(UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS, TokenTimeoutSource.DEFAULT);
    }
}
