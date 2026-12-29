package com.adapty.internal.data.models;

import com.adapty.internal.data.serialization.extractors.FallbackVariationsExtractor;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/data/models/FallbackVariations;", "", "placementId", "", "data", "", "Lcom/adapty/internal/data/models/Variation;", "(Ljava/lang/String;Ljava/util/List;)V", "getData", "()Ljava/util/List;", "getPlacementId", "()Ljava/lang/String;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class FallbackVariations {
    private final List<Variation> data;

    @JQ1(FallbackVariationsExtractor.placementIdKey)
    private final String placementId;

    /* JADX WARN: Multi-variable type inference failed */
    public FallbackVariations(String str, List<? extends Variation> list) {
        AbstractC10379bz0.m10865q(str, "placementId");
        AbstractC10379bz0.m10865q(list, "data");
        this.placementId = str;
        this.data = list;
    }

    public final List<Variation> getData() {
        return this.data;
    }

    public final String getPlacementId() {
        return this.placementId;
    }
}
