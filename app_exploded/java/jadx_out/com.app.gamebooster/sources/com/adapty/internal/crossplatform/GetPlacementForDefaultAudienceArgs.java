package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/GetPlacementForDefaultAudienceArgs;", "", "placementId", "", "locale", "fetchPolicy", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)V", "getFetchPolicy", "()Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "getLocale", "()Ljava/lang/String;", "getPlacementId", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class GetPlacementForDefaultAudienceArgs {
    private final AdaptyPlacementFetchPolicy fetchPolicy;
    private final String locale;
    private final String placementId;

    public GetPlacementForDefaultAudienceArgs(String str, String str2, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy) {
        AbstractC10379bz0.m10865q(str, "placementId");
        this.placementId = str;
        this.locale = str2;
        this.fetchPolicy = adaptyPlacementFetchPolicy;
    }

    public final AdaptyPlacementFetchPolicy getFetchPolicy() {
        return this.fetchPolicy;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getPlacementId() {
        return this.placementId;
    }
}
