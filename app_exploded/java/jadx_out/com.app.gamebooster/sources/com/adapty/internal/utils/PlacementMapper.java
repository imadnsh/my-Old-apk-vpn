package com.adapty.internal.utils;

import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.data.models.Placement;
import com.adapty.models.AdaptyPlacement;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/utils/PlacementMapper;", "", "()V", AdaptyImmutableMapTypeAdapterFactory.MAP, "Lcom/adapty/models/AdaptyPlacement;", "placement", "Lcom/adapty/internal/data/models/Placement;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class PlacementMapper {
    public final AdaptyPlacement map(Placement placement) {
        AbstractC10379bz0.m10865q(placement, "placement");
        String id = placement.getId();
        String abTestName = placement.getAbTestName();
        String audienceName = placement.getAudienceName();
        int revision = placement.getRevision();
        Boolean isTrackingPurchases = placement.isTrackingPurchases();
        return new AdaptyPlacement(id, abTestName, audienceName, revision, isTrackingPurchases != null ? isTrackingPurchases.booleanValue() : false, placement.getPlacementAudienceVersionId());
    }
}
