package com.adapty.internal.utils;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.data.models.Onboarding;
import com.adapty.internal.data.models.RemoteConfigDto;
import com.adapty.models.AdaptyOnboarding;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/utils/OnboardingMapper;", "", "placementMapper", "Lcom/adapty/internal/utils/PlacementMapper;", "remoteConfigMapper", "Lcom/adapty/internal/utils/RemoteConfigMapper;", "(Lcom/adapty/internal/utils/PlacementMapper;Lcom/adapty/internal/utils/RemoteConfigMapper;)V", AdaptyImmutableMapTypeAdapterFactory.MAP, "Lcom/adapty/models/AdaptyOnboarding;", "onboarding", "Lcom/adapty/internal/data/models/Onboarding;", "requestedLocale", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OnboardingMapper {
    private final PlacementMapper placementMapper;
    private final RemoteConfigMapper remoteConfigMapper;

    public OnboardingMapper(PlacementMapper placementMapper, RemoteConfigMapper remoteConfigMapper) {
        AbstractC10379bz0.m10865q(placementMapper, "placementMapper");
        AbstractC10379bz0.m10865q(remoteConfigMapper, "remoteConfigMapper");
        this.placementMapper = placementMapper;
        this.remoteConfigMapper = remoteConfigMapper;
    }

    public final AdaptyOnboarding map(Onboarding onboarding, String requestedLocale) {
        AbstractC10379bz0.m10865q(onboarding, "onboarding");
        AbstractC10379bz0.m10865q(requestedLocale, "requestedLocale");
        String id = onboarding.getId();
        String name = onboarding.getName();
        String variationId = onboarding.getVariationId();
        RemoteConfigDto remoteConfig = onboarding.getRemoteConfig();
        return new AdaptyOnboarding(name, variationId, remoteConfig != null ? this.remoteConfigMapper.map(remoteConfig) : null, this.placementMapper.map(onboarding.getPlacement()), id, onboarding.getViewConfig(), requestedLocale, onboarding.getSnapshotAt());
    }
}
