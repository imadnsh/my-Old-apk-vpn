package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8264us;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetUniversalRequestCommonAttributes;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestCommonAttributes;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "coherenceLibraryManager", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;)V", "", "isInitializationRequest", "Lus;", "invoke", "(Z)Lus;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidGetUniversalRequestCommonAttributes implements GetUniversalRequestCommonAttributes {
    private final CoherenceLibraryManager coherenceLibraryManager;
    private final SessionRepository sessionRepository;

    public AndroidGetUniversalRequestCommonAttributes(SessionRepository sessionRepository, CoherenceLibraryManager coherenceLibraryManager) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(coherenceLibraryManager, "coherenceLibraryManager");
        this.sessionRepository = sessionRepository;
        this.coherenceLibraryManager = coherenceLibraryManager;
    }

    @Override // com.unity3d.ads.core.domain.GetUniversalRequestCommonAttributes
    public AbstractC8264us invoke(boolean isInitializationRequest) {
        if (!this.sessionRepository.getNativeConfiguration().m29732z().m28709m()) {
            return null;
        }
        byte[] commonAttributes = this.coherenceLibraryManager.getCommonAttributes(!isInitializationRequest ? 1 : 0);
        if (commonAttributes != null) {
            return AbstractC8264us.m34999f(0, commonAttributes, commonAttributes.length);
        }
        return null;
    }
}
