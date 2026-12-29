package com.adapty.internal.crossplatform;

import com.adapty.models.AdaptyPlacementFetchPolicy;
import com.adapty.utils.TimeInterval;
import com.ironsource.C3415H2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/GetPlacementArgs;", "", "placementId", "", "locale", "fetchPolicy", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", C3415H2.f28559t, "Lcom/adapty/utils/TimeInterval;", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/utils/TimeInterval;)V", "getFetchPolicy", "()Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "getLoadTimeout", "()Lcom/adapty/utils/TimeInterval;", "getLocale", "()Ljava/lang/String;", "getPlacementId", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class GetPlacementArgs {
    private final AdaptyPlacementFetchPolicy fetchPolicy;
    private final TimeInterval loadTimeout;
    private final String locale;
    private final String placementId;

    public GetPlacementArgs(String str, String str2, AdaptyPlacementFetchPolicy adaptyPlacementFetchPolicy, TimeInterval timeInterval) {
        AbstractC10379bz0.m10865q(str, "placementId");
        this.placementId = str;
        this.locale = str2;
        this.fetchPolicy = adaptyPlacementFetchPolicy;
        this.loadTimeout = timeInterval;
    }

    public final AdaptyPlacementFetchPolicy getFetchPolicy() {
        return this.fetchPolicy;
    }

    public final TimeInterval getLoadTimeout() {
        return this.loadTimeout;
    }

    public final String getLocale() {
        return this.locale;
    }

    public final String getPlacementId() {
        return this.placementId;
    }
}
