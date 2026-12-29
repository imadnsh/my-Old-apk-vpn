package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0096\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/GetOperativeEventRequestPolicy;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "invoke", "Lcom/unity3d/ads/gatewayclient/RequestPolicy;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class GetOperativeEventRequestPolicy implements GetRequestPolicy {
    private final SessionRepository sessionRepository;

    public GetOperativeEventRequestPolicy(SessionRepository sessionRepository) {
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        this.sessionRepository = sessionRepository;
    }

    @Override // com.unity3d.ads.core.domain.GetRequestPolicy
    public RequestPolicy invoke() {
        return new RequestPolicy(this.sessionRepository.getNativeConfiguration().m29712F().m31841h().m32382l(), this.sessionRepository.getNativeConfiguration().m29712F().m31841h().m32384n(), this.sessionRepository.getNativeConfiguration().m29712F().m31841h().m32386p(), this.sessionRepository.getNativeConfiguration().m29712F().m31841h().m32383m(), this.sessionRepository.getNativeConfiguration().m29712F().m31841h().m32385o(), this.sessionRepository.getNativeConfiguration().m29712F().m31842i().m32938i(), this.sessionRepository.getNativeConfiguration().m29712F().m31842i().m32940l(), this.sessionRepository.getNativeConfiguration().m29712F().m31842i().m32941m(), this.sessionRepository.getNativeConfiguration().m29712F().m31842i().m32939k(), this.sessionRepository.getNativeConfiguration().m29712F().m31841h().m32387q());
    }
}
