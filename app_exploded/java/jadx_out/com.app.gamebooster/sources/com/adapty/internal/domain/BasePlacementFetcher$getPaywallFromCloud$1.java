package com.adapty.internal.domain;

import com.adapty.internal.data.models.Variation;
import com.adapty.internal.domain.CheckPoint;
import com.adapty.internal.domain.PlacementSource;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32049d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, m32050d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/adapty/internal/data/models/Variation;", "Lcom/adapty/internal/domain/PlacementSource;", "error", "", "invoke"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BasePlacementFetcher$getPaywallFromCloud$1 extends EI0 implements Function1 {
    final /* synthetic */ String $locale;
    final /* synthetic */ String $placementId;
    final /* synthetic */ PlacementSource.Regular $placementSource;
    final /* synthetic */ VariationType $variationType;
    final /* synthetic */ BasePlacementFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePlacementFetcher$getPaywallFromCloud$1(BasePlacementFetcher basePlacementFetcher, PlacementSource.Regular regular, String str, String str2, VariationType variationType) {
        super(1);
        this.this$0 = basePlacementFetcher;
        this.$placementSource = regular;
        this.$placementId = str;
        this.$locale = str2;
        this.$variationType = variationType;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Pair<Variation, PlacementSource> invoke(Throwable th) {
        FetchPaywallCheckpointHolder fetchPaywallCheckpointHolder;
        Pair<Variation, PlacementSource> pickVariationWithSourceFromDeviceOrNull;
        Variation paywallOrVariationsFallbackFromCloud;
        Variation remoteFallbackEntityByVariationId;
        AbstractC10379bz0.m10865q(th, "error");
        fetchPaywallCheckpointHolder = this.this$0.checkpointHolder;
        CheckPoint andUpdate = fetchPaywallCheckpointHolder.getAndUpdate(this.$placementSource.getPlacementRequestId(), CheckPoint.TimeOut.INSTANCE);
        if (andUpdate instanceof CheckPoint.VariationAssigned) {
            remoteFallbackEntityByVariationId = this.this$0.getRemoteFallbackEntityByVariationId(this.$placementId, this.$locale, ((CheckPoint.VariationAssigned) andUpdate).getVariationId(), this.$variationType);
            this.this$0.saveEntityToCache(this.$placementId, remoteFallbackEntityByVariationId);
            return new Pair<>(remoteFallbackEntityByVariationId, PlacementSource.Fallback.Remote.INSTANCE);
        }
        pickVariationWithSourceFromDeviceOrNull = this.this$0.pickVariationWithSourceFromDeviceOrNull(this.$placementId, this.$locale, this.$variationType, this.$placementSource);
        if (pickVariationWithSourceFromDeviceOrNull != null) {
            return pickVariationWithSourceFromDeviceOrNull;
        }
        paywallOrVariationsFallbackFromCloud = this.this$0.getPaywallOrVariationsFallbackFromCloud(this.$placementId, this.$locale, this.$variationType);
        return new Pair<>(paywallOrVariationsFallbackFromCloud, PlacementSource.Fallback.Remote.INSTANCE);
    }
}
