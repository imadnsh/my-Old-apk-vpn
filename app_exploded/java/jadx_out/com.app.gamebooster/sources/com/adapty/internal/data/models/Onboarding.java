package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.extractors.SingleVariationExtractor;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/internal/data/models/Onboarding;", "Lcom/adapty/internal/data/models/Variation;", "name", "", "variationId", "id", "placement", "Lcom/adapty/internal/data/models/Placement;", "remoteConfig", "Lcom/adapty/internal/data/models/RemoteConfigDto;", "weight", "", "viewConfig", "Lcom/adapty/internal/data/models/OnboardingBuilder;", "crossPlacementInfo", "Lcom/adapty/internal/data/models/CrossPlacementInfo;", "snapshotAt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/data/models/Placement;Lcom/adapty/internal/data/models/RemoteConfigDto;ILcom/adapty/internal/data/models/OnboardingBuilder;Lcom/adapty/internal/data/models/CrossPlacementInfo;J)V", "getId", "()Ljava/lang/String;", "getName", "getViewConfig", "()Lcom/adapty/internal/data/models/OnboardingBuilder;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Onboarding extends Variation {

    @JQ1("onboarding_id")
    private final String id;

    @JQ1("onboarding_name")
    private final String name;

    @JQ1(SingleVariationExtractor.onboardingBuilderKey)
    private final OnboardingBuilder viewConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Onboarding(String str, String str2, String str3, Placement placement, RemoteConfigDto remoteConfigDto, int i, OnboardingBuilder onboardingBuilder, CrossPlacementInfo crossPlacementInfo, long j) {
        super(str2, placement, remoteConfigDto, i, crossPlacementInfo, j, null);
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "variationId");
        AbstractC10379bz0.m10865q(str3, "id");
        AbstractC10379bz0.m10865q(placement, "placement");
        AbstractC10379bz0.m10865q(onboardingBuilder, "viewConfig");
        this.name = str;
        this.id = str3;
        this.viewConfig = onboardingBuilder;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final OnboardingBuilder getViewConfig() {
        return this.viewConfig;
    }
}
